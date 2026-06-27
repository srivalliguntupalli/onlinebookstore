# Frontend Deployment

Build:

```bash
cd frontend
npm install
npm run build
```

Deploy the generated `dist/` folder to a static host such as Netlify, Vercel, S3, or Nginx.

Set:

```text
VITE_API_BASE_URL=https://your-backend-domain/api/v1
```
