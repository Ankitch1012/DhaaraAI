'use client';

import React, { useState } from 'react';
import { FileText, Download, Loader2, CheckCircle } from 'lucide-react';
import apiClient from '@/lib/api-service';
import config from '@/lib/config';

/**
 * DocumentGenerator - AI Document Generation Component
 * 
 * Generates legal documents:
 * - NDA (Non-Disclosure Agreement)
 * - Rental Agreement
 * - Power of Attorney
 * - Custom templates (Phase 2)
 */

interface DocumentGeneratorProps {
  caseId?: number;
  onDocumentGenerated?: (documentId: number) => void;
}

export default function DocumentGenerator({ caseId, onDocumentGenerated }: DocumentGeneratorProps) {
  const [selectedType, setSelectedType] = useState('');
  const [isGenerating, setIsGenerating] = useState(false);
  const [generatedDoc, setGeneratedDoc] = useState<any>(null);
  const [formData, setFormData] = useState<any>({});

  const documentTypes = [
    {
      id: 'NDA',
      name: 'Non-Disclosure Agreement (NDA)',
      description: 'Protect confidential information between parties',
      icon: '🔒',
      fields: [
        { name: 'partyBName', label: 'Other Party Name', type: 'text', required: true },
        { name: 'effectiveDate', label: 'Effective Date', type: 'date', required: false },
      ]
    },
    {
      id: 'RENTAL_AGREEMENT',
      name: 'Rental Agreement',
      description: 'Standard residential rental contract',
      icon: '🏠',
      fields: [
        { name: 'tenantName', label: 'Tenant Name', type: 'text', required: true },
        { name: 'propertyAddress', label: 'Property Address', type: 'text', required: true },
        { name: 'monthlyRent', label: 'Monthly Rent (₹)', type: 'number', required: true },
        { name: 'duration', label: 'Duration (months)', type: 'number', required: false },
      ]
    },
    {
      id: 'POWER_OF_ATTORNEY',
      name: 'Power of Attorney',
      description: 'Grant legal authority to another person',
      icon: '⚖️',
      fields: [
        { name: 'attorneyName', label: 'Attorney-in-Fact Name', type: 'text', required: true },
        { name: 'address', label: 'Your Address', type: 'text', required: true },
        { name: 'purpose', label: 'Purpose', type: 'textarea', required: false },
      ]
    },
  ];

  const handleGenerate = async () => {
    if (!selectedType) {
      alert('Please select a document type');
      return;
    }

    setIsGenerating(true);
    setGeneratedDoc(null);

    try {
      const response = await apiClient.post('/documents/generate', {
        documentType: selectedType,
        caseId: caseId || null,
        userDetails: formData,
      });

      setGeneratedDoc(response.data);
      onDocumentGenerated?.(response.data.id);

      // Reset form
      setFormData({});
      
    } catch (error: any) {
      console.error('❌ Error generating document:', error);
      alert(error.response?.data?.message || 'Failed to generate document');
    } finally {
      setIsGenerating(false);
    }
  };

  const handleDownload = () => {
    if (generatedDoc?.fileUrl) {
      window.open(generatedDoc.fileUrl, '_blank');
    }
  };

  if (!config.features.documentGeneration) {
    return (
      <div className="text-center p-6 bg-gray-100 rounded-lg">
        <p className="text-gray-600">📄 Document generation is currently disabled</p>
      </div>
    );
  }

  const selectedDocType = documentTypes.find(d => d.id === selectedType);

  return (
    <div className="space-y-6">
      <div className="bg-gradient-to-r from-purple-50 to-blue-50 border border-purple-200 rounded-lg p-6">
        <h3 className="text-xl font-bold text-gray-900 mb-2 flex items-center gap-2">
          <FileText className="w-6 h-6 text-purple-600" />
          AI-Powered Document Generation
        </h3>
        <p className="text-sm text-gray-600">
          Generate professional legal documents instantly with AI assistance
        </p>
      </div>

      {/* Document Type Selection */}
      {!selectedType && (
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
          {documentTypes.map((docType) => (
            <button
              key={docType.id}
              onClick={() => setSelectedType(docType.id)}
              className="p-6 border-2 border-gray-200 rounded-lg hover:border-purple-400 hover:shadow-lg transition-all text-left group"
            >
              <div className="text-4xl mb-3">{docType.icon}</div>
              <h4 className="font-bold text-gray-900 mb-2 group-hover:text-purple-600">
                {docType.name}
              </h4>
              <p className="text-sm text-gray-600">{docType.description}</p>
            </button>
          ))}
        </div>
      )}

      {/* Document Form */}
      {selectedType && !generatedDoc && (
        <div className="bg-white border-2 border-gray-200 rounded-lg p-6">
          <div className="flex items-center justify-between mb-6">
            <div>
              <h4 className="text-lg font-bold text-gray-900">
                {selectedDocType?.icon} {selectedDocType?.name}
              </h4>
              <p className="text-sm text-gray-600">{selectedDocType?.description}</p>
            </div>
            <button
              onClick={() => {
                setSelectedType('');
                setFormData({});
              }}
              className="text-sm text-gray-600 hover:text-gray-900"
            >
              ← Change Type
            </button>
          </div>

          <div className="space-y-4">
            {selectedDocType?.fields.map((field) => (
              <div key={field.name}>
                <label className="block text-sm font-semibold text-gray-700 mb-2">
                  {field.label}
                  {field.required && <span className="text-red-500 ml-1">*</span>}
                </label>
                {field.type === 'textarea' ? (
                  <textarea
                    value={formData[field.name] || ''}
                    onChange={(e) => setFormData({ ...formData, [field.name]: e.target.value })}
                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500 focus:border-transparent"
                    rows={3}
                    required={field.required}
                  />
                ) : (
                  <input
                    type={field.type}
                    value={formData[field.name] || ''}
                    onChange={(e) => setFormData({ ...formData, [field.name]: e.target.value })}
                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500 focus:border-transparent"
                    required={field.required}
                  />
                )}
              </div>
            ))}
          </div>

          <button
            onClick={handleGenerate}
            disabled={isGenerating}
            className="w-full mt-6 px-6 py-3 bg-purple-600 text-white rounded-lg hover:bg-purple-700 disabled:opacity-50 disabled:cursor-not-allowed transition-all font-semibold flex items-center justify-center gap-2"
          >
            {isGenerating ? (
              <>
                <Loader2 className="w-5 h-5 animate-spin" />
                Generating Document...
              </>
            ) : (
              <>
                <FileText className="w-5 h-5" />
                Generate Document
              </>
            )}
          </button>
        </div>
      )}

      {/* Generated Document Success */}
      {generatedDoc && (
        <div className="bg-green-50 border-2 border-green-200 rounded-lg p-6">
          <div className="flex items-start gap-4">
            <CheckCircle className="w-12 h-12 text-green-600 flex-shrink-0" />
            <div className="flex-1">
              <h4 className="text-lg font-bold text-green-900 mb-2">
                ✅ Document Generated Successfully!
              </h4>
              <p className="text-sm text-green-700 mb-4">
                Your <strong>{generatedDoc.documentType}</strong> has been generated and is ready to download.
              </p>
              <div className="flex gap-3">
                <button
                  onClick={handleDownload}
                  className="px-6 py-2 bg-green-600 text-white rounded-lg hover:bg-green-700 transition-all font-semibold flex items-center gap-2"
                >
                  <Download className="w-4 h-4" />
                  Download PDF
                </button>
                <button
                  onClick={() => {
                    setGeneratedDoc(null);
                    setSelectedType('');
                    setFormData({});
                  }}
                  className="px-6 py-2 border-2 border-green-600 text-green-700 rounded-lg hover:bg-green-50 transition-all font-semibold"
                >
                  Generate Another
                </button>
              </div>
            </div>
          </div>
        </div>
      )}

      {/* Info Footer */}
      <div className="bg-yellow-50 border border-yellow-200 rounded-lg p-4">
        <p className="text-sm text-yellow-800">
          ⚠️ <strong>Important:</strong> AI-generated documents are templates. Please review with a legal professional before signing.
        </p>
      </div>
    </div>
  );
}

