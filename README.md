<p align="center">
  <img src="assets/proStudio.png" style="width: 30%;" />
</p>

# proStudio

proStudio is an Android app builder project.

## Building the App
To build the app, you must use Gradle. It's highly recommended to use Android Studio for the best experience.

### Source Code Map

| Class           | Role                                        |
| --------------- | ------------------------------------------- |
| `a.a.a.ProjectBuilder`      | Helper for compiling an entire project       |
| `a.a.a.Ix`      | Responsible for generating AndroidManifest.xml |
| `a.a.a.Jx`      | Generates source code of activities          |
| `a.a.a.Lx`      | Generates source code of components, such as listeners, etc. |
| `a.a.a.Ox`      | Responsible for generating XML files of layouts |
| `a.a.a.qq`      | Registry of built-in libraries' dependencies |
| `a.a.a.tq`      | Responsible for the compiling dialog's quizzes |
| `a.a.a.yq`      | Organizes projects' file paths    |

> [!TIP]
> You can also check the `mod` package, which contains additional changes.

## Contributing

1. Fork this repository.
2. Make changes in your forked repository.
3. Test out those changes.
4. Create a pull request in this repository.

### Commit Message

When you make changes to one or more files, commit with a message following [Conventional Commits](https://www.conventionalcommits.org/):

- Use lowercase commit types with an optional scope: `<type>(<scope>): <subject>` or `<type>: <subject>`
- Keep the commit message short, imperative, and descriptive.
- Do not use emojis in commit messages.

Examples:
- `feat(editor): speed up compiling with new technique`
- `fix(runtime): fix crash during launch on certain devices`
- `build(deps): bump androidx core dependencies`

> [!IMPORTANT]
> If you want to add new features that don't require editing other packages other than `pro.studio`, make your changes in `pro.studio` package, and respect the directories and files structure and names.

## License

This project is provided as-is. Use it at your own discretion.
