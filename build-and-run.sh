#!/usr/bin/env bash
set -euo pipefail

# Quick build+run helper for the HostelManagement project
# Usage: ./build-and-run.sh

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT_DIR"

# check for java
if ! command -v java >/dev/null 2>&1; then
  echo "ERROR: Java not found in PATH. Please install Java (JDK 17+ recommended) and try again."
  echo "On macOS you can run: brew install openjdk@17 && sudo ln -sfn /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-17.jdk"
  exit 1
fi

# ensure wrapper is executable
if [ ! -x ./mvnw ]; then
  chmod +x ./mvnw || true
fi

echo "Building project (skipping tests)..."
./mvnw -DskipTests package

echo
echo "Starting application... (use Ctrl+C to stop)"
./mvnw spring-boot:run
