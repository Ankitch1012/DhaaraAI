'use client';

import React from 'react';
import { Star, Award, Check, ExternalLink } from 'lucide-react';

/**
 * AIMatchResults - Display AI Lawyer Matching Results
 * 
 * Shows the top 3 lawyer matches with:
 * - Match score visualization
 * - AI explanation
 * - Lawyer details
 * - Contact actions
 */

interface MatchedLawyer {
  lawyerId: number;
  lawyerName: string;
  email: string;
  phone: string;
  matchScore: number;
  matchExplanation: string;
  experienceYears: number;
  specializations: string[];
}

interface AIMatchResultsProps {
  identifiedDomain: string;
  keyEntities: string;
  topMatches: MatchedLawyer[];
  onSelectLawyer?: (lawyerId: number) => void;
  loading?: boolean;
}

export default function AIMatchResults({ 
  identifiedDomain, 
  keyEntities, 
  topMatches,
  onSelectLawyer,
  loading = false
}: AIMatchResultsProps) {
  
  const getScoreColor = (score: number) => {
    if (score >= 0.8) return 'text-green-600 bg-green-50 border-green-200';
    if (score >= 0.6) return 'text-blue-600 bg-blue-50 border-blue-200';
    return 'text-yellow-600 bg-yellow-50 border-yellow-200';
  };

  const getScoreLabel = (score: number) => {
    if (score >= 0.8) return 'Excellent Match';
    if (score >= 0.6) return 'Good Match';
    return 'Moderate Match';
  };

  return (
    <div className="space-y-6">
      {/* AI Analysis Summary */}
      <div className="bg-gradient-to-r from-blue-50 to-purple-50 border border-blue-200 rounded-lg p-6">
        <div className="flex items-start gap-3">
          <div className="p-2 bg-blue-100 rounded-lg">
            <Award className="w-6 h-6 text-blue-600" />
          </div>
          <div className="flex-1">
            <h3 className="text-lg font-bold text-gray-900 mb-2">
              🤖 AI Analysis Complete
            </h3>
            <div className="space-y-2 text-sm">
              <div>
                <span className="font-semibold text-gray-700">Identified Legal Domain:</span>
                <span className="ml-2 px-3 py-1 bg-white rounded-full text-blue-700 font-medium">
                  {identifiedDomain}
                </span>
              </div>
              <div>
                <span className="font-semibold text-gray-700">Key Entities:</span>
                <span className="ml-2 text-gray-600">{keyEntities}</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Top Matches */}
      <div>
        <h3 className="text-xl font-bold text-gray-900 mb-4">
          🎯 Top {topMatches.length} Recommended Lawyers
        </h3>
        
        <div className="space-y-4">
          {topMatches.map((lawyer, index) => (
            <div 
              key={lawyer.lawyerId}
              className="bg-white border-2 border-gray-200 rounded-lg p-6 hover:shadow-lg transition-all hover:border-blue-300"
            >
              {/* Rank Badge */}
              {index === 0 && (
                <div className="absolute -mt-10 -ml-3">
                  <div className="bg-yellow-400 text-yellow-900 font-bold rounded-full w-12 h-12 flex items-center justify-center shadow-lg border-2 border-white">
                    #1
                  </div>
                </div>
              )}

              <div className="flex items-start justify-between">
                <div className="flex-1">
                  {/* Lawyer Name & Rank */}
                  <div className="flex items-center gap-3 mb-2">
                    {index > 0 && (
                      <span className="text-2xl font-bold text-gray-400">#{index + 1}</span>
                    )}
                    <h4 className="text-xl font-bold text-gray-900">{lawyer.lawyerName}</h4>
                  </div>

                  {/* Match Score */}
                  <div className="flex items-center gap-2 mb-3">
                    <div className={`px-3 py-1 rounded-full border ${getScoreColor(lawyer.matchScore)}`}>
                      <span className="font-bold">{Math.round(lawyer.matchScore * 100)}% Match</span>
                    </div>
                    <span className="text-sm text-gray-600">
                      {getScoreLabel(lawyer.matchScore)}
                    </span>
                  </div>

                  {/* AI Explanation */}
                  <div className="bg-blue-50 border border-blue-100 rounded-lg p-3 mb-4">
                    <p className="text-sm text-gray-700">
                      <span className="font-semibold text-blue-700">AI Insight:</span> {lawyer.matchExplanation}
                    </p>
                  </div>

                  {/* Lawyer Details */}
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-3 text-sm">
                    <div>
                      <span className="text-gray-600">📧 Email:</span>
                      <span className="ml-2 text-gray-900">{lawyer.email}</span>
                    </div>
                    <div>
                      <span className="text-gray-600">📞 Phone:</span>
                      <span className="ml-2 text-gray-900">{lawyer.phone}</span>
                    </div>
                    <div>
                      <span className="text-gray-600">💼 Experience:</span>
                      <span className="ml-2 font-semibold text-gray-900">{lawyer.experienceYears} years</span>
                    </div>
                  </div>

                  {/* Specializations */}
                  <div className="flex flex-wrap gap-2 mt-3">
                    {lawyer.specializations.map((spec) => (
                      <span 
                        key={spec}
                        className="px-2 py-1 bg-gray-100 text-gray-700 rounded text-xs flex items-center gap-1"
                      >
                        <Check className="w-3 h-3" />
                        {spec}
                      </span>
                    ))}
                  </div>
                </div>
              </div>

              {/* Actions */}
              <div className="flex gap-3 mt-4 pt-4 border-t border-gray-200">
                <button
                  onClick={() => onSelectLawyer?.(lawyer.lawyerId)}
                  disabled={loading}
                  className={`flex-1 px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-all font-semibold flex items-center justify-center gap-2 ${
                    loading ? 'opacity-50 cursor-not-allowed' : ''
                  }`}
                >
                  {loading ? (
                    <>
                      <div className="w-4 h-4 border-2 border-white border-t-transparent rounded-full animate-spin"></div>
                      Assigning...
                    </>
                  ) : (
                    <>
                      Select This Lawyer
                      <ExternalLink className="w-4 h-4" />
                    </>
                  )}
                </button>
                <button 
                  className="px-4 py-2 border-2 border-gray-300 text-gray-700 rounded-lg hover:bg-gray-50 transition-all font-semibold"
                  disabled={loading}
                >
                  View Profile
                </button>
              </div>
            </div>
          ))}
        </div>
      </div>

      {/* Info Footer */}
      <div className="bg-gray-50 border border-gray-200 rounded-lg p-4 text-center">
        <p className="text-sm text-gray-600">
          💡 <strong>AI-Powered Matching:</strong> These recommendations are based on advanced analysis of your case description,
          lawyer specializations, experience, and success rates.
        </p>
      </div>
    </div>
  );
}

