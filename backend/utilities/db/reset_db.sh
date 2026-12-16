#!/bin/bash
set -e
cd "$(dirname "$0")"

mysql -u root -p <<EOF
DROP DATABASE IF EXISTS state_cave_survey;
SOURCE schema.sql;
SOURCE seed.sql;
EOF

echo "Database reset successfully."
