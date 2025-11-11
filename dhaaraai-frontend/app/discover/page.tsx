'use client'

import { useState, useEffect } from 'react'
import { lawyersAPI } from '@/lib/api-service'

interface Lawyer {
  id: number
  fullName: string
  email: string
  phone: string
  bio: string
  specializations: string[]
  experienceYears: number
  ratingAvg: number
  totalReviews: number
  isVerified: boolean
  city: string
  state: string
}

export default function DiscoverPage() {
  const [lawyers, setLawyers] = useState<Lawyer[]>([])
  const [loading, setLoading] = useState(true)
  const [searchSpecialization, setSearchSpecialization] = useState('')

  useEffect(() => {
    fetchLawyers()
  }, [])

  const fetchLawyers = async (specialization?: string) => {
    setLoading(true)
    try {
      const response = await lawyersAPI.search(specialization)
      setLawyers(response.data)
    } catch (err) {
      console.error('Failed to fetch lawyers:', err)
    } finally {
      setLoading(false)
    }
  }

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault()
    fetchLawyers(searchSpecialization || undefined)
  }

  const handleClearFilter = () => {
    setSearchSpecialization('')
    fetchLawyers()
  }

  return (
    <div className="min-h-screen bg-gradient-to-br from-primary-50 to-white py-8">
      <div className="container mx-auto px-4">
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-gray-900 mb-4">
            Discover Lawyers
          </h1>
          <p className="text-xl text-gray-600">
            Find verified legal professionals for your needs
          </p>
        </div>

        <div className="bg-white rounded-lg shadow-md p-6 mb-8">
          <form onSubmit={handleSearch} className="flex gap-4">
            <input
              type="text"
              placeholder="Search by specialization (e.g., Criminal Law, Property Law)"
              className="flex-1 px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-transparent"
              value={searchSpecialization}
              onChange={(e) => setSearchSpecialization(e.target.value)}
            />
            <button
              type="submit"
              className="px-6 py-3 bg-primary-600 text-white rounded-lg hover:bg-primary-700 transition"
            >
              Search
            </button>
            {searchSpecialization && (
              <button
                type="button"
                onClick={handleClearFilter}
                className="px-6 py-3 border border-gray-300 text-gray-700 rounded-lg hover:bg-gray-50 transition"
              >
                Clear
              </button>
            )}
          </form>
        </div>

        {loading ? (
          <div className="text-center py-12">
            <div className="text-xl text-gray-600">Loading lawyers...</div>
          </div>
        ) : lawyers.length === 0 ? (
          <div className="bg-white rounded-lg shadow-md p-12 text-center">
            <div className="text-gray-400 text-6xl mb-4">👨‍⚖️</div>
            <h3 className="text-2xl font-semibold text-gray-900 mb-2">
              No Lawyers Found
            </h3>
            <p className="text-gray-600">
              Try adjusting your search criteria or clear filters to see all lawyers
            </p>
          </div>
        ) : (
          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
            {lawyers.map((lawyer) => (
              <div
                key={lawyer.id}
                className="bg-white rounded-lg shadow-md p-6 hover:shadow-xl transition"
              >
                <div className="flex items-start justify-between mb-4">
                  <div>
                    <h3 className="text-xl font-semibold text-gray-900 mb-1">
                      {lawyer.fullName}
                    </h3>
                    {lawyer.isVerified && (
                      <span className="inline-flex items-center px-2 py-1 bg-green-100 text-green-700 text-xs rounded-full">
                        ✓ Verified
                      </span>
                    )}
                  </div>
                  <div className="text-right">
                    <div className="flex items-center gap-1 text-yellow-500">
                      ★ <span className="text-gray-900 font-semibold">{lawyer.ratingAvg.toFixed(1)}</span>
                    </div>
                    <div className="text-xs text-gray-500">
                      {lawyer.totalReviews} reviews
                    </div>
                  </div>
                </div>

                <div className="mb-4">
                  <p className="text-sm text-gray-600 mb-2">
                    📍 {lawyer.city}, {lawyer.state}
                  </p>
                  <p className="text-sm text-gray-600 mb-2">
                    💼 {lawyer.experienceYears} years of experience
                  </p>
                </div>

                <div className="mb-4">
                  <p className="text-sm text-gray-700 line-clamp-3">
                    {lawyer.bio || 'No bio available'}
                  </p>
                </div>

                <div className="mb-4">
                  <div className="text-sm font-medium text-gray-700 mb-2">
                    Specializations:
                  </div>
                  <div className="flex flex-wrap gap-2">
                    {lawyer.specializations.map((spec) => (
                      <span
                        key={spec}
                        className="px-2 py-1 bg-primary-100 text-primary-700 text-xs rounded-full"
                      >
                        {spec}
                      </span>
                    ))}
                  </div>
                </div>

                <div className="border-t pt-4">
                  <div className="text-sm text-gray-600 mb-2">
                    📧 {lawyer.email}
                  </div>
                  <div className="text-sm text-gray-600">
                    📞 {lawyer.phone}
                  </div>
                </div>

                <button className="mt-4 w-full px-4 py-2 bg-primary-600 text-white rounded-lg hover:bg-primary-700 transition">
                  Contact Lawyer
                </button>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}

