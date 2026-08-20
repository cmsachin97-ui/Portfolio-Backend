# Portfolio Backend — Spring Boot Contact Form API

Spring Boot REST API that handles contact form submissions from the portfolio website and sends emails via Gmail SMTP.

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/contact` | Submit contact form |

### Request Body
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "subject": "Project Inquiry",
  "message": "Hello, I'd like to discuss a project."
}
```

## Environment Variables

| Variable | Required | Description |
|----------|----------|-------------|
| `MAIL_USERNAME` | Yes | Gmail address used to send emails |
| `MAIL_PASSWORD` | Yes | Gmail App Password ([create one here](https://myaccount.google.com/apppasswords)) |
| `RECIPIENT_EMAIL` | No | Inbox for contact messages (defaults to `MAIL_USERNAME`) |
| `PORT` | No | Server port (default: 8081) |

## Run Locally

```bash
# Set environment variables
export MAIL_USERNAME=your@gmail.com
export MAIL_PASSWORD=your-app-password
export RECIPIENT_EMAIL=cmsachin97@gmail.com

# Run
mvn spring-boot:run
```

## Deploy to Render

1. Push this folder to GitHub: `cmsachin97-ui/portfolio-backend`
2. Go to [render.com](https://render.com) → **New Web Service**
3. Connect your GitHub repo
4. Set **Environment** to **Docker**
5. Add environment variables: `MAIL_USERNAME`, `MAIL_PASSWORD`, `RECIPIENT_EMAIL`
6. Deploy and copy the URL (e.g. `https://portfolio-backend-cmsachin.onrender.com`)
7. Update `API_BASE_URL` in the frontend `script.js`

## Gmail App Password Setup

1. Enable 2-Step Verification on your Google account
2. Go to [Google App Passwords](https://myaccount.google.com/apppasswords)
3. Create an app password for "Mail"
4. Use that 16-character password as `MAIL_PASSWORD`
