HostelManagement — Quick build & run

This README contains fast commands to build and run the application locally.

Prerequisites:
- Java 17+ (JDK). On macOS you can install via Homebrew:
  brew install openjdk@17

Quick build & run (from project root):

```bash
# make helper executable once
chmod +x ./build-and-run.sh

# build and run (skips tests)
./build-and-run.sh
```

If you prefer Maven directly:

```bash
./mvnw -DskipTests package
./mvnw spring-boot:run
```

Notes:
- The application uses Spring Security: login at /login to access /admin pages.
- If you edited code, make sure to rebuild so the running server picks up changes.
- If you still encounter the FK deletion error, run the diagnostic SQL in the project README or contact me with the outputs.
