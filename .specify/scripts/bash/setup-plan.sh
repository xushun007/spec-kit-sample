#!/bin/bash

# Setup implementation planning workflow
# Usage: ./setup-plan.sh [--json]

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

# Find spec file
FEATURE_SPEC="$FEATURE_DIR/spec.md"
if [ ! -f "$FEATURE_SPEC" ]; then
  echo "Error: Spec file not found: $FEATURE_SPEC"
  exit 1
fi

# Copy plan template
IMPL_PLAN="$FEATURE_DIR/plan.md"
cp "$REPO_ROOT/.specify/templates/plan-template.md" "$IMPL_PLAN"

# Get all specs
SPECS_DIR="$FEATURE_DIR"

# Output result
if [ "$JSON_OUTPUT" = true ]; then
  echo "{\"FEATURE_SPEC\":\"$FEATURE_SPEC\",\"IMPL_PLAN\":\"$IMPL_PLAN\",\"SPECS_DIR\":\"$SPECS_DIR\",\"BRANCH\":\"$BRANCH\"}"
else
  echo "Feature spec: $FEATURE_SPEC"
  echo "Implementation plan: $IMPL_PLAN"
  echo "Specs directory: $SPECS_DIR"
  echo "Branch: $BRANCH"
fi
