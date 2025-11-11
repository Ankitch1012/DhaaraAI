'use client';

import React, { use, useState } from 'react';
import { useRouter } from 'next/navigation';
import VideoCallRoom from '@/components/VideoCallRoom';

/**
 * Video Call Page for Case Consultations
 * Route: /case/[caseId]/call
 */

export default function CallPage({ params }: { params: Promise<{ caseId: string }> }) {
  const resolvedParams = use(params);
  const router = useRouter();
  const [error, setError] = useState<string | null>(null);
  const caseId = parseInt(resolvedParams.caseId);

  const handleCallEnd = () => {
    router.push(`/dashboard`);
  };

  const handleError = (errorMessage: string) => {
    setError(errorMessage);
  };

  return (
    <div className="min-h-screen bg-gray-100">
      {/* Header */}
      <div className="bg-white shadow-sm">
        <div className="max-w-7xl mx-auto px-4 py-4">
          <div className="flex items-center justify-between">
            <div>
              <h1 className="text-2xl font-bold text-gray-900">
                🎥 Video Consultation
              </h1>
              <p className="text-sm text-gray-600 mt-1">
                Case ID: {caseId}
              </p>
            </div>
            <button
              onClick={() => router.push('/dashboard')}
              className="px-4 py-2 text-gray-600 hover:text-gray-900 font-medium"
            >
              ← Back to Dashboard
            </button>
          </div>
        </div>
      </div>

      {/* Call Container */}
      <div className="max-w-7xl mx-auto px-4 py-8">
        {error && (
          <div className="mb-6 p-4 bg-red-50 border border-red-200 rounded-lg">
            <p className="text-red-800">
              <strong>Error:</strong> {error}
            </p>
            <button
              onClick={() => router.push('/dashboard')}
              className="mt-2 text-sm text-red-600 hover:text-red-800 underline"
            >
              Return to Dashboard
            </button>
          </div>
        )}

        <VideoCallRoom
          caseId={caseId}
          onCallEnd={handleCallEnd}
          onError={handleError}
        />

        {/* Call Instructions */}
        <div className="mt-6 bg-white rounded-lg shadow p-6">
          <h3 className="font-bold text-gray-900 mb-3">📋 Call Instructions</h3>
          <ul className="space-y-2 text-sm text-gray-600">
            <li>✓ Ensure your camera and microphone are allowed in browser settings</li>
            <li>✓ Use headphones for better audio quality</li>
            <li>✓ Make sure you have a stable internet connection</li>
            <li>✓ The call will automatically connect when another party joins</li>
            <li>✓ Click the red phone icon to end the call when finished</li>
          </ul>
        </div>
      </div>
    </div>
  );
}

