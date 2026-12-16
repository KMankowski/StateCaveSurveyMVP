#!/bin/bash
set -e
cd "$(dirname "$0")"

if ! curl -s -o /dev/null http://localhost:9090; then
  echo "Nothing is listening on port 9090. From the repo root, run: docker compose up -d" >&2
  exit 1
fi

cd ./photos
for photo in *; do
  # Without a Content-Type, browsers download the photo instead of showing it
  content_type=$(file --mime-type -b "$photo")
  curl -sf -X PUT -H "Content-Type: $content_type" --upload-file "$photo" \
    "http://localhost:9090/cave-photos/$photo"
  echo "Uploaded $photo"
done
