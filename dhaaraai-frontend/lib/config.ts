/**
 * Dhaara AI - Configuration File
 * 
 * Centralized configuration for all integrations:
 * - Vapi AI Voice Assistant
 * - Agora.io Video Calls
 * - AI Matching
 * - Document Generation
 */

const config = {
  // API Base URL
  apiUrl: process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api',

  // Agora.io Configuration
  agora: {
    appId: process.env.NEXT_PUBLIC_AGORA_APP_ID || 'be2644790ccf40e2bbbb49ce26acda03',
    // Temporary token for testing - in production, get from backend
    tempToken: '007eJxTYPh0O6vNats8l+tp/q9YHjdvCuE/F3Fp9wkHpRmaPZGG15MUGJJSjcxMTMwtDZKT00wMUo2SgMDEMhkompickmhgfE9COLMhkJHhw5bLLIwMrAyMDEwMID4DAwDzIh+P',
    defaultChannel: 'testRoom',
  },

  // Vapi AI Configuration
  vapi: {
    publicKey: process.env.NEXT_PUBLIC_VAPI_PUBLIC_KEY || 'bee3cb83-54d0-4148-9940-f08258a39dcd',
    // Assistant ID - will be set when creating assistant in Vapi dashboard
    assistantId: process.env.NEXT_PUBLIC_VAPI_ASSISTANT_ID || '',
  },

  // Feature Flags
  features: {
    voiceAI: process.env.NEXT_PUBLIC_ENABLE_VOICE_AI === 'true' || true,
    videoCalls: process.env.NEXT_PUBLIC_ENABLE_VIDEO_CALLS === 'true' || true,
    aiMatching: process.env.NEXT_PUBLIC_ENABLE_AI_MATCHING === 'true' || true,
    documentGeneration: process.env.NEXT_PUBLIC_ENABLE_DOCUMENT_GENERATION === 'true' || true,
  },
};

export default config;
