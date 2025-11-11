'use client'

import { useEffect, useState } from 'react'
import { useRouter } from 'next/navigation'
import { useAuth } from '@/lib/auth-context'
import { casesAPI, aiAPI, documentsAPI } from '@/lib/api-service'
import VoiceAssistant from '@/components/VoiceAssistant'
import DocumentGenerator from '@/components/DocumentGenerator'
import AIMatchResults from '@/components/AIMatchResults'
import config from '@/lib/config'

interface Case {
  id: number
  title: string
  description: string
  category: string
  status: string
  priority: string
  location: string
  citizenName: string
  lawyerName?: string
  createdAt: string
}

export default function DashboardPage() {
  const router = useRouter()
  const { user, isAuthenticated } = useAuth()
  const [cases, setCases] = useState<Case[]>([])
  const [loading, setLoading] = useState(true)
  const [showCaseForm, setShowCaseForm] = useState(false)
  const [formData, setFormData] = useState({
    title: '',
    description: '',
    category: '',
    priority: 'MEDIUM',
    location: '',
  })
  const [error, setError] = useState('')
  
  // AI Features State
  const [showVoiceIntake, setShowVoiceIntake] = useState(false)
  const [showDocumentGen, setShowDocumentGen] = useState(false)
  const [selectedCaseForAI, setSelectedCaseForAI] = useState<number | null>(null)
  const [aiMatchResults, setAiMatchResults] = useState<any>(null)
  const [loadingAI, setLoadingAI] = useState(false)

  useEffect(() => {
    if (!isAuthenticated) {
      router.push('/login')
      return
    }
    fetchCases()
  }, [isAuthenticated, router])

  const fetchCases = async () => {
    try {
      const response = await casesAPI.getMyCases()
      setCases(response.data)
    } catch (err) {
      console.error('Failed to fetch cases:', err)
    } finally {
      setLoading(false)
    }
  }

  const handleCreateCase = async (e: React.FormEvent) => {
    e.preventDefault()
    setError('')

    try {
      const response = await casesAPI.create(formData)
      const newCaseId = response.data.id
      
      setShowCaseForm(false)
      setFormData({
        title: '',
        description: '',
        category: '',
        priority: 'MEDIUM',
        location: '',
      })
      fetchCases()
      
      // Auto-trigger AI matching disabled - user can manually trigger it
      // if (config.features.aiMatching && newCaseId) {
      //   handleAIMatch(newCaseId)
      // }
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to create case')
    }
  }
  
  const handleAIMatch = async (caseId: number) => {
    setLoadingAI(true)
    setSelectedCaseForAI(caseId)
    try {
      const response = await aiAPI.matchLawyers(caseId)
      setAiMatchResults(response.data)
    } catch (err: any) {
      console.error('AI matching error:', err)
      setError(err.response?.data?.message || 'AI matching failed. Please try again.')
      setSelectedCaseForAI(null)
    } finally {
      setLoadingAI(false)
    }
  }
  
  const handleVoiceIntakeComplete = (transcript: string) => {
    console.log('Voice transcript received:', transcript)
    setShowVoiceIntake(false)
    
    // Show success message
    if (transcript && transcript.length > 20) {
      alert('✅ Voice case intake complete! Your transcript has been recorded. You can now create a case with these details.')
    }
    
    // You can auto-create a case here by parsing the transcript
    // For now, we just close the modal and user can manually create case
  }
  
  const handleJoinVideoCall = (caseId: number) => {
    router.push(`/case/${caseId}/call`)
  }

  if (loading) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-xl text-gray-600">Loading...</div>
      </div>
    )
  }

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="container mx-auto px-4">
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900 mb-2">
            {user?.role === 'CITIZEN' ? 'My Cases' : 'Assigned Cases'}
          </h1>
          <p className="text-gray-600">
            {user?.role === 'CITIZEN'
              ? 'Manage and track your legal cases'
              : 'View cases assigned to you'}
          </p>
        </div>

        {/* Global Error Display */}
        {error && (
          <div className="mb-6 p-4 bg-red-50 border border-red-200 rounded-lg flex items-center justify-between">
            <p className="text-red-800">{error}</p>
            <button 
              onClick={() => setError('')}
              className="text-red-600 hover:text-red-800 font-bold"
            >
              ✕
            </button>
          </div>
        )}

        {/* AI Features - Prominent Section */}
        <div className="mb-8 grid grid-cols-1 md:grid-cols-2 gap-6">
          {/* Voice AI Assistant Card */}
          {config.features.voiceAI && (
            <div className="bg-gradient-to-br from-purple-500 to-purple-700 rounded-lg shadow-lg p-6 text-white transform transition hover:scale-105">
              <div className="flex items-center justify-between mb-4">
                <div>
                  <h3 className="text-2xl font-bold mb-2">🎙️ AI Voice Assistant</h3>
                  <p className="text-purple-100 text-sm">
                    Describe your case using voice - AI will help you create it
                  </p>
                </div>
              </div>
              <button
                onClick={() => setShowVoiceIntake(!showVoiceIntake)}
                className="w-full px-6 py-3 bg-white text-purple-700 rounded-lg hover:bg-purple-50 transition font-bold shadow-md"
              >
                {showVoiceIntake ? 'Close Voice Assistant' : 'Start Voice Assistant'}
              </button>
              <div className="mt-3 text-xs text-purple-100">
                ✨ Powered by Vapi AI - Natural voice conversations
              </div>
            </div>
          )}

          {/* Video Consultation Card */}
          {config.features.videoCalls && (
            <div className="bg-gradient-to-br from-blue-500 to-blue-700 rounded-lg shadow-lg p-6 text-white transform transition hover:scale-105">
              <div className="flex items-center justify-between mb-4">
                <div>
                  <h3 className="text-2xl font-bold mb-2">📹 Video Consultation</h3>
                  <p className="text-blue-100 text-sm">
                    Join secure video calls with your lawyer or clients
                  </p>
                </div>
              </div>
              <button
                onClick={() => router.push('/call')}
                className="w-full px-6 py-3 bg-white text-blue-700 rounded-lg hover:bg-blue-50 transition font-bold shadow-md"
              >
                Join Video Call
              </button>
              <div className="mt-3 text-xs text-blue-100">
                🔒 Powered by Agora.io - HD video & audio quality
              </div>
            </div>
          )}
        </div>

        {/* Voice AI Intake Modal */}
        {showVoiceIntake && (
          <div className="mb-8 bg-white rounded-lg shadow-xl p-8 border-2 border-purple-200">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-2xl font-bold text-gray-900">🎙️ AI Voice Case Intake</h2>
              <button
                onClick={() => setShowVoiceIntake(false)}
                className="text-gray-600 hover:text-gray-900 font-bold text-2xl"
              >
                ✕
              </button>
            </div>
            <VoiceAssistant 
              onTranscriptComplete={handleVoiceIntakeComplete}
              className="mx-auto"
            />
            <p className="text-center text-sm text-gray-600 mt-6 p-4 bg-purple-50 rounded-lg">
              💡 <strong>How it works:</strong> Click the microphone and describe your legal case in detail. 
              The AI assistant will ask clarifying questions and help create your case automatically.
            </p>
          </div>
        )}

        {user?.role === 'CITIZEN' && (
          <div className="mb-8">
            <div className="flex gap-4 mb-6">
              {!showCaseForm && (
                <button
                  onClick={() => setShowCaseForm(true)}
                  className="px-6 py-3 bg-primary-600 text-white rounded-lg hover:bg-primary-700 transition font-semibold"
                >
                  + Create New Case
                </button>
              )}
              {config.features.documentGeneration && (
                <button
                  onClick={() => setShowDocumentGen(!showDocumentGen)}
                  className="px-6 py-3 bg-green-600 text-white rounded-lg hover:bg-green-700 transition font-semibold"
                >
                  📄 Generate Document
                </button>
              )}
            </div>

            {/* Document Generator */}
            {showDocumentGen && (
              <div className="bg-white rounded-lg shadow-md p-6 mb-6">
                <DocumentGenerator />
              </div>
            )}

            {!showCaseForm ? null : (
              <div className="bg-white rounded-lg shadow-md p-6">
                <h2 className="text-xl font-semibold mb-4">Create New Case</h2>
                
                {error && (
                  <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
                    {error}
                  </div>
                )}

                <form onSubmit={handleCreateCase} className="space-y-4">
                  <div>
                    <label className="block text-sm font-medium text-gray-700 mb-2">
                      Title
                    </label>
                    <input
                      type="text"
                      required
                      className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500"
                      value={formData.title}
                      onChange={(e) => setFormData({ ...formData, title: e.target.value })}
                    />
                  </div>

                  <div>
                    <label className="block text-sm font-medium text-gray-700 mb-2">
                      Category
                    </label>
                    <input
                      type="text"
                      required
                      placeholder="e.g., Criminal Law, Property Law, Family Law"
                      className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500"
                      value={formData.category}
                      onChange={(e) => setFormData({ ...formData, category: e.target.value })}
                    />
                  </div>

                  <div>
                    <label className="block text-sm font-medium text-gray-700 mb-2">
                      Description
                    </label>
                    <textarea
                      required
                      rows={4}
                      className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500"
                      value={formData.description}
                      onChange={(e) => setFormData({ ...formData, description: e.target.value })}
                    />
                  </div>

                  <div className="grid md:grid-cols-2 gap-4">
                    <div>
                      <label className="block text-sm font-medium text-gray-700 mb-2">
                        Priority
                      </label>
                      <select
                        className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500"
                        value={formData.priority}
                        onChange={(e) => setFormData({ ...formData, priority: e.target.value })}
                      >
                        <option value="LOW">Low</option>
                        <option value="MEDIUM">Medium</option>
                        <option value="HIGH">High</option>
                        <option value="URGENT">Urgent</option>
                      </select>
                    </div>

                    <div>
                      <label className="block text-sm font-medium text-gray-700 mb-2">
                        Location
                      </label>
                      <input
                        type="text"
                        className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500"
                        value={formData.location}
                        onChange={(e) => setFormData({ ...formData, location: e.target.value })}
                      />
                    </div>
                  </div>

                  <div className="flex gap-4">
                    <button
                      type="submit"
                      className="px-6 py-2 bg-primary-600 text-white rounded-lg hover:bg-primary-700 transition"
                    >
                      Submit Case
                    </button>
                    <button
                      type="button"
                      onClick={() => setShowCaseForm(false)}
                      className="px-6 py-2 border border-gray-300 text-gray-700 rounded-lg hover:bg-gray-50 transition"
                    >
                      Cancel
                    </button>
                  </div>
                </form>
              </div>
            )}
          </div>
        )}

        <div className="grid gap-6">
          {cases.length === 0 ? (
            <div className="bg-white rounded-lg shadow-md p-8 text-center">
              <div className="text-gray-400 text-5xl mb-4">📋</div>
              <h3 className="text-xl font-semibold text-gray-900 mb-2">No Cases Found</h3>
              <p className="text-gray-600">
                {user?.role === 'CITIZEN'
                  ? 'Create your first case to get started'
                  : 'No cases have been assigned to you yet'}
              </p>
            </div>
          ) : (
            cases.map((caseItem) => (
              <div key={caseItem.id} className="bg-white rounded-lg shadow-md p-6">
                <div className="flex justify-between items-start mb-4">
                  <div>
                    <h3 className="text-xl font-semibold text-gray-900 mb-2">
                      {caseItem.title}
                    </h3>
                    <div className="flex gap-2 mb-2">
                      <span className="px-3 py-1 bg-primary-100 text-primary-700 rounded-full text-sm">
                        {caseItem.category}
                      </span>
                      <span className="px-3 py-1 bg-blue-100 text-blue-700 rounded-full text-sm">
                        {caseItem.status}
                      </span>
                      <span className={`px-3 py-1 rounded-full text-sm ${
                        caseItem.priority === 'URGENT' ? 'bg-red-100 text-red-700' :
                        caseItem.priority === 'HIGH' ? 'bg-orange-100 text-orange-700' :
                        caseItem.priority === 'MEDIUM' ? 'bg-yellow-100 text-yellow-700' :
                        'bg-green-100 text-green-700'
                      }`}>
                        {caseItem.priority}
                      </span>
                    </div>
                  </div>
                  <div className="text-right text-sm text-gray-500">
                    {new Date(caseItem.createdAt).toLocaleDateString()}
                  </div>
                </div>

                <p className="text-gray-700 mb-4">{caseItem.description}</p>

                <div className="border-t pt-4 grid md:grid-cols-2 gap-4 text-sm">
                  {user?.role === 'LAWYER' && (
                    <div>
                      <span className="text-gray-600">Citizen:</span>{' '}
                      <span className="font-medium">{caseItem.citizenName}</span>
                    </div>
                  )}
                  {caseItem.lawyerName && (
                    <div>
                      <span className="text-gray-600">Lawyer:</span>{' '}
                      <span className="font-medium">{caseItem.lawyerName}</span>
                    </div>
                  )}
                  {caseItem.location && (
                    <div>
                      <span className="text-gray-600">Location:</span>{' '}
                      <span className="font-medium">{caseItem.location}</span>
                    </div>
                  )}
                </div>

                {/* AI Action Buttons */}
                {user?.role === 'CITIZEN' && (
                  <div className="border-t mt-4 pt-4 flex flex-wrap gap-3">
                    {config.features.aiMatching && (
                      <button
                        onClick={() => handleAIMatch(caseItem.id)}
                        disabled={loadingAI && selectedCaseForAI === caseItem.id}
                        className="px-4 py-2 bg-gradient-to-r from-blue-500 to-purple-600 text-white rounded-lg hover:from-blue-600 hover:to-purple-700 transition font-semibold text-sm disabled:opacity-50"
                      >
                        {loadingAI && selectedCaseForAI === caseItem.id ? 'Matching...' : '🤖 Find AI Matches'}
                      </button>
                    )}
                    {config.features.videoCalls && (
                      <button
                        onClick={() => handleJoinVideoCall(caseItem.id)}
                        className="px-4 py-2 bg-green-600 text-white rounded-lg hover:bg-green-700 transition font-semibold text-sm"
                      >
                        🎥 Video Consultation
                      </button>
                    )}
                    <button
                      onClick={() => {
                        setShowDocumentGen(true);
                        window.scrollTo({ top: 0, behavior: 'smooth' });
                      }}
                      className="px-4 py-2 bg-purple-600 text-white rounded-lg hover:bg-purple-700 transition font-semibold text-sm"
                    >
                      📄 Generate Doc
                    </button>
                  </div>
                )}
              </div>
            ))
          )}
        </div>

        {/* AI Match Results */}
        {aiMatchResults && selectedCaseForAI && (
          <div className="mt-8 bg-white rounded-lg shadow-lg p-6">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-2xl font-bold text-gray-900">
                🤖 AI Matching Results - Case #{selectedCaseForAI}
              </h2>
              <button
                onClick={() => {
                  setAiMatchResults(null);
                  setSelectedCaseForAI(null);
                }}
                className="text-gray-600 hover:text-gray-900"
              >
                ✕ Close
              </button>
            </div>
            <AIMatchResults
              identifiedDomain={aiMatchResults.identifiedDomain}
              keyEntities={aiMatchResults.keyEntities}
              topMatches={aiMatchResults.topMatches}
              loading={loadingAI}
              onSelectLawyer={async (lawyerId) => {
                if (!selectedCaseForAI) return;
                
                try {
                  setLoadingAI(true);
                  await casesAPI.assignLawyer(selectedCaseForAI, lawyerId);
                  
                  // Success - refresh cases and close AI results
                  await fetchCases();
                  setAiMatchResults(null);
                  setSelectedCaseForAI(null);
                  setError('');
                  
                  // Show success message
                  alert('✅ Lawyer successfully assigned to your case!');
                } catch (err: any) {
                  console.error('Failed to assign lawyer:', err);
                  setError(err.response?.data?.message || 'Failed to assign lawyer. Please try again.');
                } finally {
                  setLoadingAI(false);
                }
              }}
            />
          </div>
        )}
      </div>
    </div>
  )
}

