# Contributing to QuickMark JetBrains IDEA Plugin

Contributions are welcome! This document outlines the development process for the QuickMark JetBrains IDEA Plugin.

## Development

### Building the Plugin

```bash
./gradlew buildPlugin
```

The plugin JAR will be created in `build/distributions/`.

### Running in Development Mode

```bash
./gradlew runIde
```

This will start a new IntelliJ IDEA instance with the plugin loaded.

### Testing

```bash
./gradlew test
```

## Pull Requests

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test your changes
5. Submit a pull request

