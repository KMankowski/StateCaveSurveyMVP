# StateCaveSurveyMVP

## Setup

1. Create database
   1. Install MySQL with version 8.0+
   2. `cd ./backend/utilities/db/`
   3. `./reset_db.sh`
2. Start the S3 emulator (adobe/s3mock)
   1. Install Docker
   2. From the repo root, `docker compose up -d`
   3. `./backend/utilities/s3/seed_s3.sh`
