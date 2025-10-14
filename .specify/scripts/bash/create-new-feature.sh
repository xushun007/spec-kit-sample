#!/bin/bash

# Create new feature branch and initialize spec file
# Usage: ./create-new-feature.sh [--json] "Feature description"

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/../../.." && pwd)"
JSON_OUTPUT=false

# Parse arguments
while [[ $# -gt 0 ]]; do
  case $1 in
    --json)
      JSON_OUTPUT=true
      shift
      ;;
    *)
      FEATURE_DESC="$1"
      shift
      ;;
  esac
done

if [ -z "$FEATURE_DESC" ]; then
  echo "Error: Feature description required"
  exit 1
fi

# Generate branch name from feature description
BRANCH_NAME=$(echo "$FEATURE_DESC" | tr '[:upper:]' '[:lower:]' | sed 's/[^a-z0-9]/-/g' | sed 's/--*/-/g' | sed 's/^-//' | sed 's/-$//' | cut -c1-50)
BRANCH_NAME="feature/$BRANCH_NAME"

# Create feature directory
FEATURE_DIR="$REPO_ROOT/.specify/features/$BRANCH_NAME"
mkdir -p "$FEATURE_DIR/checklists"
mkdir -p "$FEATURE_DIR/contracts"

# Initialize spec file
SPEC_FILE="$FEATURE_DIR/spec.md"
touch "$SPEC_FILE"

# Create or checkout branch
cd "$REPO_ROOT"
if git rev-parse --verify "$BRANCH_NAME" >/dev/null 2>&1; then
  git checkout "$BRANCH_NAME"
else
  git checkout -b "$BRANCH_NAME"
fi

# Output result
if [ "$JSON_OUTPUT" = true ]; then
  echo "{\"BRANCH_NAME\":\"$BRANCH_NAME\",\"SPEC_FILE\":\"$SPEC_FILE\",\"FEATURE_DIR\":\"$FEATURE_DIR\"}"
else
  echo "Branch: $BRANCH_NAME"
  echo "Spec file: $SPEC_FILE"
  echo "Feature directory: $FEATURE_DIR"
fi
