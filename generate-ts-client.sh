#!/usr/bin/env bash
# Generates a TypeScript fetch client from the running API's OpenAPI spec.
# Usage: ./generate-ts-client.sh [output-dir]
#
# Prerequisites:
#   - The Spring Boot app must be running (./mvnw spring-boot:run)
#   - npx must be available (comes with Node.js)

set -euo pipefail

API_DOCS_URL="${API_DOCS_URL:-http://localhost:8080/api-docs}"
OUTPUT_DIR="${1:-./frontend/api}"

echo "Fetching OpenAPI spec from $API_DOCS_URL ..."
npx @openapitools/openapi-generator-cli generate \
  -i "$API_DOCS_URL" \
  -g typescript-fetch \
  -o "$OUTPUT_DIR" \
  --additional-properties=typescriptThreePlus=true

echo "TypeScript client generated in $OUTPUT_DIR"
