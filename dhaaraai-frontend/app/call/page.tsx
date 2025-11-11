'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import VideoCallRoom from '@/components/VideoCallRoom';
import config from '@/lib/config';

/**
 * Video Call Page
 * 
 * Dedicated page for Agora video calls
 * Users can join a video consultation room
 */

export default function CallPage() {
  const router = useRouter();
  const [channelName, setChannelName] = useState(config.agora.defaultChannel);
  const [customChannel, setCustomChannel] = useState('');
  const [showCustomInput, setShowCustomInput] = useState(false);

  const handleLeave = () => {
    router.push('/dashboard');
  };

  const handleJoinCustomChannel = () => {
    if (customChannel.trim()) {
      setChannelName(customChannel.trim());
      setShowCustomInput(false);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 via-purple-50 to-pink-50 py-8">
      <div className="container mx-auto px-4">
        {/* Header */}
        <div className="mb-8 text-center">
          <h1 className="text-4xl font-bold text-gray-900 mb-2">
            📹 Video Consultation
          </h1>
          <p className="text-gray-600">
            Secure video calls powered by Agora.io
          </p>
        </div>

        {/* Channel Selector */}
        {showCustomInput && (
          <div className="max-w-2xl mx-auto mb-6 p-6 bg-white rounded-lg shadow-md">
            <h3 className="text-lg font-bold text-gray-900 mb-4">Join Custom Channel</h3>
            <div className="flex gap-3">
              <input
                type="text"
                value={customChannel}
                onChange={(e) => setCustomChannel(e.target.value)}
                placeholder="Enter channel name"
                className="flex-1 px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                onKeyPress={(e) => e.key === 'Enter' && handleJoinCustomChannel()}
              />
              <button
                onClick={handleJoinCustomChannel}
                className="px-6 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition font-semibold"
              >
                Join
              </button>
              <button
                onClick={() => {
                  setShowCustomInput(false);
                  setCustomChannel('');
                }}
                className="px-6 py-2 bg-gray-200 text-gray-700 rounded-lg hover:bg-gray-300 transition font-semibold"
              >
                Cancel
              </button>
            </div>
          </div>
        )}

        {/* Video Call Component */}
        <VideoCallRoom 
          channelName={channelName}
          onLeave={handleLeave}
        />

        {/* Additional Options */}
        <div className="max-w-2xl mx-auto mt-6 text-center">
          {!showCustomInput && (
            <button
              onClick={() => setShowCustomInput(true)}
              className="px-6 py-2 bg-white text-blue-600 border-2 border-blue-600 rounded-lg hover:bg-blue-50 transition font-semibold"
            >
              Join Different Channel
            </button>
          )}
        </div>

        {/* Info Panel */}
        <div className="max-w-2xl mx-auto mt-8 p-6 bg-white rounded-lg shadow-md">
          <h3 className="text-lg font-bold text-gray-900 mb-4">📝 How Video Calls Work</h3>
          <div className="space-y-3 text-sm text-gray-700">
            <div className="flex items-start gap-3">
              <span className="text-2xl">1️⃣</span>
              <div>
                <p className="font-semibold">Join the Call</p>
                <p className="text-gray-600">Click "Join Call" to enter the consultation room</p>
              </div>
            </div>
            <div className="flex items-start gap-3">
              <span className="text-2xl">2️⃣</span>
              <div>
                <p className="font-semibold">Control Your Media</p>
                <p className="text-gray-600">Toggle your camera and microphone using the controls</p>
              </div>
            </div>
            <div className="flex items-start gap-3">
              <span className="text-2xl">3️⃣</span>
              <div>
                <p className="font-semibold">Wait for Participants</p>
                <p className="text-gray-600">Share the channel name with your lawyer or clients</p>
              </div>
            </div>
            <div className="flex items-start gap-3">
              <span className="text-2xl">4️⃣</span>
              <div>
                <p className="font-semibold">End the Call</p>
                <p className="text-gray-600">Click the red phone icon to leave the consultation</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

