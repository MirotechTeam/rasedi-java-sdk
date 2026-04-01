#!/bin/bash

# Configuration
VERSION="1.0.1"
ARTIFACT_ID="rasedi-java-sdk"
BUNDLE_NAME="${ARTIFACT_ID}-${VERSION}-bundle.zip"
STAGING_DIR="build/repo"

# Load credentials from gradle.properties
USERNAME=$(grep "ossrhUsername" gradle.properties | cut -d'=' -f2)
PASSWORD=$(grep "ossrhPassword" gradle.properties | cut -d'=' -f2)

if [ -z "$USERNAME" ] || [ -z "$PASSWORD" ]; then
    echo "Error: ossrhUsername or ossrhPassword not found in gradle.properties"
    exit 1
fi

# Encode credentials for Central Portal (Token format)
AUTH=$(echo -n "$USERNAME:$PASSWORD" | base64 | tr -d '\n')

echo "--- Step 1: Building and Preparing Artifacts ---"
./gradlew clean publishMavenJavaPublicationToStagingRepository

if [ $? -ne 0 ]; then
    echo "Build failed."
    exit 1
fi

echo "--- Step 2: Creating Bundle (ZIP) ---"
if [ ! -d "$STAGING_DIR" ]; then
    echo "Error: Staging directory $STAGING_DIR not found."
    exit 1
fi

# Zip the contents of the staging directory
# Note: Sonatype Central Portal expects the directory structure inside the zip
cd "$STAGING_DIR" || exit
rm -f "../../$BUNDLE_NAME"
zip -r "../../$BUNDLE_NAME" .
cd - > /dev/null

echo "Bundle created: $BUNDLE_NAME"

echo "--- Step 3: Uploading to Sonatype Central Portal ---"
# URL for Central Portal V1 API
UPLOAD_URL="https://central.sonatype.com/api/v1/publisher/upload?publishingType=AUTOMATIC"

RESPONSE=$(curl -s -w "\n%{http_code}" --request POST \
  --url "$UPLOAD_URL" \
  --header "Authorization: Bearer $AUTH" \
  --form "bundle=@$BUNDLE_NAME")

HTTP_STATUS=$(echo "$RESPONSE" | tail -n 1)
BODY=$(echo "$RESPONSE" | sed '$d')

echo "-----------------------------------------------"
echo "Response Body: $BODY"
echo "HTTP Status: $HTTP_STATUS"
echo "-----------------------------------------------"

if [ "$HTTP_STATUS" -eq 201 ] || [ "$HTTP_STATUS" -eq 200 ]; then
    echo "SUCCESS: Bundle uploaded successfully!"
    echo "Check your deployment at: https://central.sonatype.com/publishing/deployments"
else
    echo "ERROR: Upload failed with status $HTTP_STATUS"
    exit 1
fi
