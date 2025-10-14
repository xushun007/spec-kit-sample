#!/bin/bash

# Check prerequisites for task generation
# Usage: ./check-prerequisites.sh [--json]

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
      shift
      ;;
  esac
done

# Get current branch
cd "$REPO_ROOT"
BRANCH=$(git branch --show-current)

if [[ ! "$BRANCH" =~ ^feature/ ]]; then
  echo "Error: Must be on a feature branch"
  exit 1
fi

# Locate feature directory
FEATURE_DIR="$REPO_ROOT/.specify/features/$BRANCH"
if [ ! -d "$FEATURE_DIR" ]; then
  echo "Error: Feature directory not found: $FEATURE_DIR"
  exit 1
fi

# Check for required documents
REQUIRED_DOCS=("spec.md" "plan.md")
AVAILABLE_DOCS=()

for doc in "${REQUIRED_DOCS[@]}"; do
  if [ -f "$FEATURE_DIR/$doc" ]; then
    AVAILABLE_DOCS+=("$doc")
  else
    echo "Error: Required document missing: $doc"
    exit 1
  fi
done

# Check for optional documents
OPTIONAL_DOCS=("data-model.md" "research.md" "quickstart.md")
for doc in "${OPTIONAL_DOCS[@]}"; do
  if [ -f "$FEATURE_DIR/$doc" ]; then
    AVAILABLE_DOCS+=("$doc")
  fi
done

# Check contracts directory
if [ -d "$FEATURE_DIR/contracts" ] && [ "$(ls -A $FEATURE_DIR/contracts)" ]; then
  AVAILABLE_DOCS+=("contracts/")
fi

# Output result
if [ "$JSON_OUTPUT" = true ]; then
  DOCS_JSON=$(printf '%s\n' "${AVAILABLE_DOCS[@]}" | jq -R . | jq -s .)
  echo "{\"FEATURE_DIR\":\"$FEATURE_DIR\",\"AVAILABLE_DOCS\":$DOCS_JSON}"
else
  echo "Feature directory: $FEATURE_DIR"
  echo "Available documents:"
  printf '  - %s\n' "${AVAILABLE_DOCS[@]}"
fi
