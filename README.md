# StateCaveSurveyMVP

## Setup

Run all commands from the repo root.

1. Create database
   1. Install MySQL with version 8.0+
   2. `./backend/utilities/db/reset_db.sh`
2. Start the S3 emulator (adobe/s3mock)
   1. Install Docker
   2. `docker compose up -d`
   3. `./backend/utilities/s3/seed_s3.sh`
3. Configure the backend
   1. `cp backend/app/.env.example backend/app/.env`
   2. Fill in `backend/app/.env` with your MySQL username and password
