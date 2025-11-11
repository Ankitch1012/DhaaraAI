# NyayPath Frontend

Next.js web application for the NyayPath Legal Platform.

## Technology Stack

- Next.js 14+ (App Router)
- React 18
- TypeScript
- Tailwind CSS
- Axios

## Prerequisites

- Node.js 18+ 
- npm or yarn

## Setup

1. **Install Dependencies**
   ```bash
   npm install
   ```

2. **Configure API Endpoint**
   The frontend is configured to connect to the backend at `http://localhost:8080/api`
   If needed, update the `API_BASE_URL` in `lib/api-service.ts`

3. **Run Development Server**
   ```bash
   npm run dev
   ```

   The application will start at `http://localhost:3000`

## Project Structure

```
nyaypath-frontend/
├── app/                      # Next.js App Router pages
│   ├── dashboard/           # Protected dashboard page
│   ├── discover/            # Lawyer discovery page
│   ├── login/              # Login page
│   ├── register/           # Registration pages
│   │   ├── citizen/        # Citizen registration
│   │   └── lawyer/         # Lawyer registration
│   ├── layout.tsx          # Root layout
│   ├── page.tsx            # Home page
│   └── globals.css         # Global styles
├── components/             # React components
│   └── Navbar.tsx          # Navigation component
├── lib/                    # Utilities and services
│   ├── api-service.ts      # API client
│   └── auth-context.tsx    # Authentication context
├── next.config.js
├── tailwind.config.js
└── package.json
```

## Features

### Authentication
- User registration (Citizen/Lawyer)
- Login with JWT token
- Protected routes
- Role-based access

### Dashboard
- **Citizen View**: Create and manage cases
- **Lawyer View**: View assigned cases
- Case submission form
- Case listing with status

### Lawyer Discovery
- Browse all lawyers
- Search by specialization
- View lawyer profiles with:
  - Experience
  - Specializations
  - Ratings and reviews
  - Contact information
  - Verification status

## Pages

- `/` - Home page
- `/login` - Login page
- `/register/citizen` - Citizen registration
- `/register/lawyer` - Lawyer registration
- `/dashboard` - User dashboard (protected)
- `/discover` - Lawyer discovery

## Building for Production

```bash
npm run build
npm start
```

## Environment Variables

Create a `.env.local` file if you need to customize settings:

```env
NEXT_PUBLIC_API_URL=http://localhost:8080/api
```

## API Integration

The frontend communicates with the backend using Axios. All API calls are centralized in `lib/api-service.ts`:

- Automatic JWT token attachment
- Request/response interceptors
- Error handling
- Auto-redirect on authentication failure

## Styling

The application uses Tailwind CSS with a custom color scheme:
- Primary color: Blue (customizable in `tailwind.config.js`)
- Responsive design
- Modern UI components

