'use client';

import React, { useEffect, useState } from 'react';
import AgoraRTC, {
  IAgoraRTCClient,
  IAgoraRTCRemoteUser,
  ICameraVideoTrack,
  IMicrophoneAudioTrack,
} from 'agora-rtc-sdk-ng';
import { Video, VideoOff, Mic, MicOff, PhoneOff, Phone } from 'lucide-react';
import config from '@/lib/config';

/**
 * VideoCallRoom - Agora.io Video Call Integration
 * 
 * This component provides video conferencing capabilities using Agora SDK.
 * Features:
 * - Join/Leave call
 * - Toggle video on/off
 * - Toggle audio on/off
 * - Display local and remote video streams
 */

interface VideoCallRoomProps {
  channelName?: string;
  onLeave?: () => void;
}

export default function VideoCallRoom({ 
  channelName = config.agora.defaultChannel,
  onLeave 
}: VideoCallRoomProps) {
  const [client, setClient] = useState<IAgoraRTCClient | null>(null);
  const [localVideoTrack, setLocalVideoTrack] = useState<ICameraVideoTrack | null>(null);
  const [localAudioTrack, setLocalAudioTrack] = useState<IMicrophoneAudioTrack | null>(null);
  const [remoteUsers, setRemoteUsers] = useState<IAgoraRTCRemoteUser[]>([]);
  
  const [isJoined, setIsJoined] = useState(false);
  const [isVideoEnabled, setIsVideoEnabled] = useState(true);
  const [isAudioEnabled, setIsAudioEnabled] = useState(true);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState('');

  // Initialize Agora client
  useEffect(() => {
    const agoraClient = AgoraRTC.createClient({
      mode: 'rtc',
      codec: 'vp8',
    });

    // Set up event listeners
    agoraClient.on('user-published', async (user, mediaType) => {
      console.log('User published:', user.uid, mediaType);
      
      await agoraClient.subscribe(user, mediaType);
      console.log('Subscribed to user:', user.uid);

      if (mediaType === 'video') {
        setRemoteUsers(prevUsers => {
          const exists = prevUsers.find(u => u.uid === user.uid);
          if (exists) {
            return prevUsers.map(u => u.uid === user.uid ? user : u);
          }
          return [...prevUsers, user];
        });
      }

      if (mediaType === 'audio') {
        user.audioTrack?.play();
      }
    });

    agoraClient.on('user-unpublished', (user, mediaType) => {
      console.log('User unpublished:', user.uid, mediaType);
      
      if (mediaType === 'video') {
        setRemoteUsers(prevUsers => prevUsers.filter(u => u.uid !== user.uid));
      }
    });

    agoraClient.on('user-left', (user) => {
      console.log('User left:', user.uid);
      setRemoteUsers(prevUsers => prevUsers.filter(u => u.uid !== user.uid));
    });

    setClient(agoraClient);

    return () => {
      agoraClient.leave();
      localVideoTrack?.close();
      localAudioTrack?.close();
    };
  }, []);

  // Play remote videos when they're available
  useEffect(() => {
    remoteUsers.forEach(user => {
      if (user.videoTrack) {
        const remotePlayerContainer = document.getElementById(`remote-player-${user.uid}`);
        if (remotePlayerContainer && !remotePlayerContainer.hasChildNodes()) {
          user.videoTrack.play(`remote-player-${user.uid}`);
        }
      }
    });
  }, [remoteUsers]);

  const joinCall = async () => {
    if (!client) {
      setError('Client not initialized');
      return;
    }

    if (!config.agora.appId) {
      setError('Agora App ID not configured');
      return;
    }

    setIsLoading(true);
    setError('');

    try {
      // Generate random UID
      const uid = Math.floor(Math.random() * 100000);

      // Join channel with temporary token
      await client.join(
        config.agora.appId,
        channelName,
        config.agora.tempToken || null,
        uid
      );

      console.log('Joined channel:', channelName);

      // Create local tracks
      const [audioTrack, videoTrack] = await AgoraRTC.createMicrophoneAndCameraTracks();
      
      setLocalAudioTrack(audioTrack);
      setLocalVideoTrack(videoTrack);

      // Publish local tracks
      await client.publish([audioTrack, videoTrack]);
      console.log('Published local tracks');

      // Play local video
      videoTrack.play('local-player');

      setIsJoined(true);
      setIsLoading(false);

    } catch (err: any) {
      console.error('Failed to join call:', err);
      setError('Failed to join call: ' + err.message);
      setIsLoading(false);
    }
  };

  const leaveCall = async () => {
    if (!client) return;

    try {
      // Stop and close local tracks
      localAudioTrack?.close();
      localVideoTrack?.close();

      // Leave channel
      await client.leave();

      setLocalAudioTrack(null);
      setLocalVideoTrack(null);
      setRemoteUsers([]);
      setIsJoined(false);

      if (onLeave) {
        onLeave();
      }

    } catch (err: any) {
      console.error('Failed to leave call:', err);
      setError('Failed to leave call: ' + err.message);
    }
  };

  const toggleVideo = async () => {
    if (!localVideoTrack) return;

    if (isVideoEnabled) {
      await localVideoTrack.setEnabled(false);
      setIsVideoEnabled(false);
    } else {
      await localVideoTrack.setEnabled(true);
      setIsVideoEnabled(true);
    }
  };

  const toggleAudio = async () => {
    if (!localAudioTrack) return;

    if (isAudioEnabled) {
      await localAudioTrack.setEnabled(false);
      setIsAudioEnabled(false);
    } else {
      await localAudioTrack.setEnabled(true);
      setIsAudioEnabled(true);
    }
  };

  if (!isJoined) {
    return (
      <div className="max-w-2xl mx-auto text-center p-8">
        <div className="bg-gradient-to-br from-blue-50 to-purple-50 rounded-lg p-8 border-2 border-blue-200 shadow-lg">
          <div className="mb-6">
            <Phone className="w-20 h-20 mx-auto text-blue-600 mb-4" />
            <h2 className="text-3xl font-bold text-gray-900 mb-2">
              Video Consultation Room
            </h2>
            <p className="text-gray-600 mb-4">
              Channel: <span className="font-semibold text-blue-600">{channelName}</span>
            </p>
            <p className="text-sm text-gray-500">
              Connect with your lawyer via secure video call
            </p>
          </div>

          {error && (
            <div className="mb-4 p-3 bg-red-50 border border-red-200 rounded-lg">
              <p className="text-sm text-red-800">{error}</p>
            </div>
          )}

          <button
            onClick={joinCall}
            disabled={isLoading}
            className={`px-8 py-4 rounded-lg font-semibold text-white transition-all duration-300 shadow-lg flex items-center gap-3 mx-auto ${
              isLoading
                ? 'bg-gray-400 cursor-not-allowed'
                : 'bg-blue-600 hover:bg-blue-700 hover:shadow-xl transform hover:scale-105'
            }`}
          >
            {isLoading ? (
              <>
                <div className="w-5 h-5 border-2 border-white border-t-transparent rounded-full animate-spin"></div>
                Connecting...
              </>
            ) : (
              <>
                <Phone className="w-5 h-5" />
                Join Call
              </>
            )}
          </button>

          <div className="mt-6 text-sm text-gray-600 space-y-2">
            <p>📹 <strong>Before joining:</strong></p>
            <ul className="text-left list-disc list-inside space-y-1">
              <li>Make sure your camera and microphone are connected</li>
              <li>Allow browser permissions for camera and microphone</li>
              <li>Use headphones for better audio quality</li>
            </ul>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="max-w-6xl mx-auto p-4">
      {/* Header */}
      <div className="bg-white rounded-lg shadow-md p-4 mb-4">
        <div className="flex items-center justify-between">
          <div>
            <h2 className="text-xl font-bold text-gray-900">Video Call Active</h2>
            <p className="text-sm text-gray-600">Channel: {channelName}</p>
          </div>
          <div className="flex items-center gap-2">
            <span className="px-3 py-1 bg-green-100 text-green-800 rounded-full text-sm font-semibold flex items-center gap-2">
              <span className="w-2 h-2 bg-green-500 rounded-full animate-pulse"></span>
              Connected
            </span>
            <span className="px-3 py-1 bg-blue-100 text-blue-800 rounded-full text-sm font-semibold">
              {remoteUsers.length + 1} {remoteUsers.length === 0 ? 'Participant' : 'Participants'}
            </span>
          </div>
        </div>
      </div>

      {/* Video Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mb-4">
        {/* Local Video */}
        <div className="relative bg-gray-900 rounded-lg overflow-hidden aspect-video shadow-lg">
          <div
            id="local-player"
            className="w-full h-full"
            style={{ minHeight: '300px' }}
          ></div>
          <div className="absolute bottom-4 left-4 bg-black bg-opacity-60 px-3 py-1 rounded-lg">
            <p className="text-white text-sm font-semibold">You</p>
          </div>
          {!isVideoEnabled && (
            <div className="absolute inset-0 flex items-center justify-center bg-gray-800">
              <VideoOff className="w-16 h-16 text-gray-400" />
            </div>
          )}
        </div>

        {/* Remote Videos */}
        {remoteUsers.map((user) => (
          <div
            key={user.uid}
            className="relative bg-gray-900 rounded-lg overflow-hidden aspect-video shadow-lg"
          >
            <div
              id={`remote-player-${user.uid}`}
              className="w-full h-full"
              style={{ minHeight: '300px' }}
            ></div>
            <div className="absolute bottom-4 left-4 bg-black bg-opacity-60 px-3 py-1 rounded-lg">
              <p className="text-white text-sm font-semibold">Participant {user.uid}</p>
            </div>
          </div>
        ))}

        {/* Waiting for others */}
        {remoteUsers.length === 0 && (
          <div className="relative bg-gray-800 rounded-lg overflow-hidden aspect-video shadow-lg flex items-center justify-center">
            <div className="text-center text-gray-400">
              <Video className="w-16 h-16 mx-auto mb-4 opacity-50" />
              <p className="text-lg font-semibold">Waiting for others to join...</p>
              <p className="text-sm mt-2">Share the channel name with participants</p>
            </div>
          </div>
        )}
      </div>

      {/* Control Panel */}
      <div className="bg-white rounded-lg shadow-md p-6">
        <div className="flex items-center justify-center gap-4">
          {/* Toggle Audio */}
          <button
            onClick={toggleAudio}
            className={`p-4 rounded-full transition-all duration-300 shadow-md ${
              isAudioEnabled
                ? 'bg-blue-600 hover:bg-blue-700 text-white'
                : 'bg-red-500 hover:bg-red-600 text-white'
            }`}
            title={isAudioEnabled ? 'Mute' : 'Unmute'}
          >
            {isAudioEnabled ? (
              <Mic className="w-6 h-6" />
            ) : (
              <MicOff className="w-6 h-6" />
            )}
          </button>

          {/* Toggle Video */}
          <button
            onClick={toggleVideo}
            className={`p-4 rounded-full transition-all duration-300 shadow-md ${
              isVideoEnabled
                ? 'bg-blue-600 hover:bg-blue-700 text-white'
                : 'bg-red-500 hover:bg-red-600 text-white'
            }`}
            title={isVideoEnabled ? 'Turn off camera' : 'Turn on camera'}
          >
            {isVideoEnabled ? (
              <Video className="w-6 h-6" />
            ) : (
              <VideoOff className="w-6 h-6" />
            )}
          </button>

          {/* Leave Call */}
          <button
            onClick={leaveCall}
            className="p-4 rounded-full bg-red-600 hover:bg-red-700 text-white transition-all duration-300 shadow-md"
            title="Leave call"
          >
            <PhoneOff className="w-6 h-6" />
          </button>
        </div>

        <div className="mt-4 text-center text-sm text-gray-600">
          <p>💡 Use the controls above to manage your audio and video settings</p>
        </div>
      </div>

      {/* Error Display */}
      {error && (
        <div className="mt-4 p-3 bg-red-50 border border-red-200 rounded-lg">
          <p className="text-sm text-red-800">{error}</p>
        </div>
      )}
    </div>
  );
}
