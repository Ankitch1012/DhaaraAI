'use client';

import React, { useEffect, useState, useRef } from 'react';
import { Mic, MicOff, Volume2 } from 'lucide-react';

/**
 * VoiceAssistant - Browser-based Speech Recognition
 * 
 * Uses Web Speech API (built into modern browsers)
 * No external API keys needed - works immediately!
 */

interface VoiceAssistantProps {
  onTranscriptComplete?: (transcript: string) => void;
  className?: string;
}

export default function VoiceAssistant({ 
  onTranscriptComplete,
  className = '' 
}: VoiceAssistantProps) {
  const [isListening, setIsListening] = useState(false);
  const [transcript, setTranscript] = useState('');
  const [interimTranscript, setInterimTranscript] = useState('');
  const [error, setError] = useState('');
  const [isSpeaking, setIsSpeaking] = useState(false);
  const [conversationLog, setConversationLog] = useState<Array<{role: string, text: string}>>([]);
  
  const recognitionRef = useRef<any>(null);
  const synthRef = useRef<SpeechSynthesis | null>(null);

  useEffect(() => {
    // Check if browser supports Speech Recognition
    const SpeechRecognition = (window as any).SpeechRecognition || (window as any).webkitSpeechRecognition;
    
    if (!SpeechRecognition) {
      setError('Speech recognition not supported in this browser. Please use Chrome, Edge, or Safari.');
      return;
    }

    // Initialize Speech Recognition
    const recognition = new SpeechRecognition();
    recognition.continuous = true;
    recognition.interimResults = true;
    recognition.lang = 'en-US';

    recognition.onresult = (event: any) => {
      let interimText = '';
      let finalText = '';

      for (let i = event.resultIndex; i < event.results.length; i++) {
        const transcript = event.results[i][0].transcript;
        if (event.results[i].isFinal) {
          finalText += transcript + ' ';
        } else {
          interimText += transcript;
        }
      }

      if (finalText) {
        setTranscript(prev => prev + finalText);
        setInterimTranscript('');
        
        // AI Response after user speaks
        setTimeout(() => {
          handleAIResponse(finalText.trim());
        }, 500);
      } else {
        setInterimTranscript(interimText);
      }
    };

    recognition.onerror = (event: any) => {
      console.error('Speech recognition error:', event.error);
      if (event.error === 'no-speech') {
        setError('No speech detected. Please try again.');
      } else if (event.error === 'not-allowed') {
        setError('Microphone access denied. Please allow microphone permissions.');
      } else {
        setError(`Error: ${event.error}`);
      }
      setIsListening(false);
    };

    recognition.onend = () => {
      if (isListening) {
        // Restart if we're still supposed to be listening
        try {
          recognition.start();
        } catch (e) {
          console.log('Recognition restart failed:', e);
        }
      }
    };

    recognitionRef.current = recognition;
    synthRef.current = window.speechSynthesis;

    return () => {
      if (recognitionRef.current) {
        recognitionRef.current.stop();
      }
      if (synthRef.current) {
        synthRef.current.cancel();
      }
    };
  }, [isListening]);

  const handleAIResponse = (userText: string) => {
    // Add user message to log
    setConversationLog(prev => [...prev, { role: 'user', text: userText }]);

    // Simple AI responses based on keywords
    let aiResponse = '';
    const lowerText = userText.toLowerCase();

    if (lowerText.includes('hello') || lowerText.includes('hi')) {
      aiResponse = "Hello! I'm your legal assistant. Please describe your legal case, and I'll help you create it in our system.";
    } else if (lowerText.includes('property') || lowerText.includes('landlord') || lowerText.includes('rent')) {
      aiResponse = "I understand you have a property-related issue. Can you please tell me more details? Such as the location, the parties involved, and what specifically happened?";
    } else if (lowerText.includes('divorce') || lowerText.includes('marriage') || lowerText.includes('family')) {
      aiResponse = "I see this is a family law matter. To help you better, could you tell me: When did this issue start? Are there children involved? What outcome are you seeking?";
    } else if (lowerText.includes('accident') || lowerText.includes('injury') || lowerText.includes('car')) {
      aiResponse = "This sounds like a personal injury case. Important details I need: When did the accident occur? Were there any witnesses? Have you filed a police report?";
    } else if (lowerText.includes('contract') || lowerText.includes('agreement') || lowerText.includes('business')) {
      aiResponse = "This appears to be a contract or business law issue. Can you tell me: What type of contract is involved? When was it signed? What went wrong?";
    } else if (lowerText.includes('thank') || lowerText.includes('thanks')) {
      aiResponse = "You're welcome! Is there anything else about your case you'd like to add?";
    } else if (lowerText.includes('done') || lowerText.includes('finished') || lowerText.includes('complete')) {
      aiResponse = "Great! I've recorded all your case details. Click the microphone again to save and create your case. Our system will then find the best lawyers for you.";
    } else if (transcript.split(' ').length > 10) {
      aiResponse = "Thank you for providing those details. I've noted everything down. Would you like to add any other important information about your case?";
    } else {
      aiResponse = "I'm listening. Please continue describing your case. Include details like dates, locations, people involved, and what you need help with.";
    }

    // Add AI response to log
    setConversationLog(prev => [...prev, { role: 'assistant', text: aiResponse }]);

    // Speak the response
    speakText(aiResponse);
  };

  const speakText = (text: string) => {
    if (!synthRef.current) return;

    // Cancel any ongoing speech
    synthRef.current.cancel();

    const utterance = new SpeechSynthesisUtterance(text);
    utterance.lang = 'en-US';
    utterance.rate = 1.0;
    utterance.pitch = 1.0;
    utterance.volume = 1.0;

    utterance.onstart = () => setIsSpeaking(true);
    utterance.onend = () => setIsSpeaking(false);
    utterance.onerror = () => setIsSpeaking(false);

    setIsSpeaking(true);
    synthRef.current.speak(utterance);
  };

  const startListening = async () => {
    if (!recognitionRef.current) {
      setError('Speech recognition not available');
      return;
    }

    setError('');
    setIsListening(true);
    
    // Initial greeting
    if (conversationLog.length === 0) {
      const greeting = "Hello! I'm your AI legal assistant. Please describe your legal case in detail. I'll ask questions to help create your case.";
      setConversationLog([{ role: 'assistant', text: greeting }]);
      speakText(greeting);
    }

    try {
      recognitionRef.current.start();
    } catch (e) {
      console.error('Failed to start recognition:', e);
      setError('Failed to start microphone. Please check permissions.');
      setIsListening(false);
    }
  };

  const stopListening = () => {
    if (recognitionRef.current) {
      recognitionRef.current.stop();
    }
    if (synthRef.current) {
      synthRef.current.cancel();
    }
    setIsListening(false);
    setIsSpeaking(false);

    // Callback with final transcript
    if (onTranscriptComplete && transcript) {
      onTranscriptComplete(transcript);
    }
  };

  return (
    <div className={`text-center ${className}`}>
      {/* Microphone Button */}
      <div className="flex justify-center mb-6">
        <button
          onClick={isListening ? stopListening : startListening}
          disabled={!!error && error.includes('not supported')}
          className={`relative w-32 h-32 rounded-full flex items-center justify-center transition-all duration-300 shadow-lg ${
            isListening
              ? 'bg-red-500 hover:bg-red-600 animate-pulse'
              : error && error.includes('not supported')
              ? 'bg-gray-400 cursor-not-allowed'
              : 'bg-blue-600 hover:bg-blue-700 transform hover:scale-105'
          }`}
        >
          {isListening ? (
            <MicOff className="w-16 h-16 text-white" />
          ) : (
            <Mic className="w-16 h-16 text-white" />
          )}
          
          {/* Speaking Indicator */}
          {isSpeaking && (
            <div className="absolute -bottom-2 -right-2 bg-green-500 rounded-full p-2 animate-bounce">
              <Volume2 className="w-6 h-6 text-white" />
            </div>
          )}
        </button>
      </div>

      {/* Status Text */}
      <div className="mb-6">
        <p className="text-xl font-semibold text-gray-900">
          {isSpeaking
            ? '🔊 AI is speaking...'
            : isListening
            ? '🎤 Listening... Speak now!'
            : '🎙️ Click microphone to start'}
        </p>
        {isListening && (
          <p className="text-sm text-gray-600 mt-2">
            Describe your legal case in detail
          </p>
        )}
      </div>

      {/* Live Transcript */}
      {(transcript || interimTranscript) && (
        <div className="mb-6 p-6 bg-white border-2 border-blue-200 rounded-lg text-left max-h-64 overflow-y-auto">
          <div className="flex items-center gap-2 mb-3">
            <div className="w-3 h-3 bg-red-500 rounded-full animate-pulse"></div>
            <p className="text-sm font-semibold text-gray-700">Live Transcript:</p>
          </div>
          <div className="text-gray-900 space-y-2">
            <p>{transcript}</p>
            {interimTranscript && (
              <p className="text-gray-500 italic">{interimTranscript}</p>
            )}
          </div>
        </div>
      )}

      {/* Conversation Log */}
      {conversationLog.length > 0 && (
        <div className="mb-6 p-6 bg-gray-50 border border-gray-200 rounded-lg text-left max-h-96 overflow-y-auto">
          <p className="text-sm font-semibold text-gray-700 mb-4">💬 Conversation:</p>
          <div className="space-y-4">
            {conversationLog.map((msg, idx) => (
              <div
                key={idx}
                className={`p-3 rounded-lg ${
                  msg.role === 'user'
                    ? 'bg-blue-100 border-l-4 border-blue-500'
                    : 'bg-green-100 border-l-4 border-green-500'
                }`}
              >
                <p className="text-xs font-semibold text-gray-600 mb-1">
                  {msg.role === 'user' ? '👤 You' : '🤖 AI Assistant'}
                </p>
                <p className="text-sm text-gray-900">{msg.text}</p>
              </div>
            ))}
          </div>
        </div>
      )}

      {/* Error Display */}
      {error && (
        <div className="mb-6 p-4 bg-red-50 border border-red-200 rounded-lg">
          <p className="text-sm text-red-800">{error}</p>
          {error.includes('permissions') && (
            <p className="text-xs text-red-600 mt-2">
              Click the lock icon in your browser's address bar and allow microphone access
            </p>
          )}
        </div>
      )}

      {/* Instructions */}
      <div className="text-sm text-gray-600 space-y-3 bg-blue-50 p-4 rounded-lg">
        <p className="font-semibold text-blue-900">💡 How it works:</p>
        <ul className="text-left list-disc list-inside space-y-1">
          <li>Click the microphone to start the AI assistant</li>
          <li>Speak clearly and describe your legal case</li>
          <li>AI will ask clarifying questions</li>
          <li>Answer the questions naturally</li>
          <li>Click again when done to save your case</li>
        </ul>
        <p className="text-xs text-gray-500 mt-3">
          ✨ Powered by Web Speech API - Works offline in Chrome, Edge & Safari
        </p>
      </div>
    </div>
  );
}

