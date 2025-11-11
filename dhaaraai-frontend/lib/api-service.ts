import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Request interceptor to add JWT token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// Response interceptor to handle errors
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      // Clear token and redirect to login
      localStorage.removeItem('token')
      localStorage.removeItem('user')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

// Auth API
export const authAPI = {
  register: (data: any) => api.post('/auth/register', data),
  login: (data: any) => api.post('/auth/login', data),
}

// Cases API
export const casesAPI = {
  create: (data: any) => api.post('/cases', data),
  getMyCases: () => api.get('/cases/my'),
  getOpenCases: () => api.get('/cases/open'),
  assignLawyer: (caseId: number, lawyerId: number) => 
    api.put(`/cases/${caseId}/assign-lawyer`, { lawyerId }),
}

// Lawyers API
export const lawyersAPI = {
  search: (specialization?: string) => {
    const params = specialization ? { specialization } : {}
    return api.get('/lawyers', { params })
  },
  getById: (id: number) => api.get(`/lawyers/${id}`),
}

// AI API
export const aiAPI = {
  matchLawyers: (caseId: number) => api.post(`/ai/match-lawyers?caseId=${caseId}`),
}

// Agora API
export const agoraAPI = {
  generateToken: (caseId: number, role: string = 'publisher') => 
    api.post('/agora/token', { caseId, role }),
}

// Documents API
export const documentsAPI = {
  generate: (data: any) => api.post('/documents/generate', data),
  getMyDocuments: () => api.get('/documents/my'),
  download: (id: number) => `${API_BASE_URL}/documents/download/${id}`,
}

export default api
export const apiClient = api

