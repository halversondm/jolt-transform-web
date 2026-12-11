#!/bin/sh
# Seeds the secret read by SecretsManagerConfiguration (prod/googleai).
awslocal secretsmanager create-secret \
  --name prod/googleai \
  --secret-string "{\"GOOGLE_API_KEY\":\"${GOOGLE_API_KEY:-local-dummy-key}\"}"
