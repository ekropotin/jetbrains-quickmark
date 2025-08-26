# QuickMark JetBrains IDEA Plugin

A JetBrains IDEA plugin that integrates [QuickMark](https://github.com/ekropotin/quickmark) Markdown linter through Language Server Protocol (LSP).

## Features

- **Real-time Markdown linting** with fast Rust-powered performance
- **50+ configurable rules** covering CommonMark and GitHub Flavored Markdown
- **Hierarchical configuration** support with `quickmark.toml` files
- **LSP integration** for seamless IDE experience
- **Multi-file support** with intelligent file discovery

## Installation

Install from Jetbrains Marketplace (TBD: provide link)

**Note**: This plugin requires IntelliJ IDEA Ultimate Edition 2024.3.1+ for proper LSP textDocument/didSave support. Community Edition is not supported at this time.

## Configuration

The plugin automatically detects `quickmark.toml` configuration files in your project hierarchy. For more information about configuration, see the [QuickMark documentation](https://github.com/ekropotin/quickmark#configuration).

## Plugin Settings

The plugin comes with bundled `quickmark-server`.

If you prefer to use `quickmark-server` from a custom location, you can configure the path in the plugin settings.

## Supported File Types

- `.md`
- `.markdown`
- `.mdown`
- `.mkd`
- `.mkdn`

## Contributing

Contributions are welcome! Please feel free to submit issues or pull requests. See [CONTRIBUTING.md](CONTRIBUTING.md) for development instructions.

## Reporting Issues

If you encounter any bugs or have feature requests, please file an issue on the [GitHub repository](https://github.com/ekropotin/jetbrains-quickmark/issues) with a detailed description of the problem or suggestion.

## License

This plugin is licensed under the MIT License. See [LICENSE](LICENSE) for details.
