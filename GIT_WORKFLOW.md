# GIT_WORKFLOW.md - TouchPower

## 1. Purpose

This document defines the Git and GitHub workflow for the TouchPower project.

All AI coding agents and contributors must follow these conventions when creating commits, branches, and pull requests.

The goals are:

- Consistent commit history.
- Clear change descriptions.
- Easier code reviews.
- Better project maintenance.
- Traceable development progress.
- Logical and organized commit history.

## 2. Commit Message Convention

Follow the Conventional Commits specification.

### Format

`<type>(<scope>): <description>`

The scope is optional.

Examples:

- `feat: add main dashboard`
- `feat(tile): implement quick settings tile`
- `feat(accessibility): add power menu action`
- `fix: handle unavailable accessibility service`
- `fix(ui): correct dashboard spacing`
- `docs: update project documentation`
- `refactor: simplify service communication`
- `test: add accessibility service tests`
- `build: update Android Gradle Plugin`
- `chore: initialize project structure`

## 3. Allowed Commit Types

| Type | Purpose |
|---|---|
| `feat` | Introduce a new feature |
| `fix` | Fix a bug |
| `docs` | Documentation changes |
| `style` | Code formatting without behavior changes |
| `refactor` | Code restructuring without behavior changes |
| `perf` | Performance improvements |
| `test` | Add or update tests |
| `build` | Build system or dependency changes |
| `ci` | CI/CD configuration changes |
| `chore` | Maintenance and project configuration |

Use the most appropriate type for each change.

Do not use `feat` for documentation-only changes or `fix` for changes that do not correct a bug.

## 4. Commit Message Rules

- Use lowercase for the type and scope.
- Write the description in the imperative mood.
- Keep the description concise and meaningful.
- Do not end the subject with a period.
- Prefer a subject shorter than 72 characters.
- Avoid vague messages such as `update`, `changes`, or `fix stuff`.
- Describe what the commit actually changes.
- Keep one logical change per commit.
- Do not combine unrelated changes into a single commit.

### Good Examples

- `feat: add accessibility service status`
- `feat(tile): add quick settings tile`
- `fix: prevent duplicate power menu requests`
- `docs: add installation instructions`
- `refactor(ui): simplify dashboard components`

### Bad Examples

- `update`
- `fix bug`
- `changes`
- `final update`
- `my first commit`
- `Update MainActivity`
- `added some stuff`

## 5. Atomic Commits and Change Grouping

Follow the Atomic Commit principle.

Each commit must represent one independent, meaningful, and logically related change.

Do not put all project changes into one large commit simply because they were implemented during the same coding session.

### Change Grouping Rules

- Group related file changes into the same commit.
- Separate unrelated changes into different commits.
- Do not put all modified files into one commit by default.
- Separate documentation changes from application code when they represent an independent change.
- Separate build configuration changes from feature implementation when they represent an independent change.
- Keep bug fixes separate from unrelated feature development.
- A single feature may require multiple commits if it contains distinct implementation stages.
- Do not create unnecessary commits for trivial changes that belong to the same logical task.
- Do not split tightly coupled changes if doing so would create incomplete or broken intermediate commits.

### Example: Multiple Changes

Suppose a development task includes:

- Creating the main dashboard.
- Adding Accessibility Service status detection.
- Updating the application theme.
- Updating README documentation.
- Modifying Gradle dependencies.

Organize the changes into logical commits:

| Commit | Description |
|---|---|
| 1 | `feat(ui): add main dashboard layout` |
| 2 | `feat(accessibility): add service status detection` |
| 3 | `style(ui): update application theme` |
| 4 | `docs: update project documentation` |
| 5 | `build: update required dependencies` |

Only create commits for changes that actually exist.

The number of commits must reflect the actual logical groups, not an arbitrary target.

### Commit Preparation Workflow

Before creating commits:

1. Review all modified files using `git status`.
2. Inspect the changes using `git diff`.
3. Identify logically related changes.
4. Group files according to their purpose.
5. Stage only files belonging to the intended commit.
6. Review staged changes using `git diff --cached`.
7. Create a descriptive Conventional Commit.
8. Repeat the process for the remaining change groups.

### Staging Rules

- Prefer staging specific files instead of automatically staging everything.
- Use `git add .` only when all remaining changes have been reviewed and intentionally belong to the same commit.
- Never stage unrelated changes merely for convenience.
- Preserve user changes outside the requested task.
- Do not modify or discard existing staged changes without permission.

### Commit Quality Requirements

Every commit must:

- Have one clear purpose.
- Contain logically related changes.
- Be understandable without relying on unrelated commits.
- Use an appropriate Conventional Commit type and optional scope.
- Avoid unrelated formatting or cleanup changes.
- Keep the project in a reasonably consistent state.

### Agent Responsibility

Before creating commits, provide a short summary of the proposed commit groups and their intended commit messages.

Do not automatically commit or push. Obtain explicit user authorization before performing Git operations.

## 6. Branch Naming Convention

Use the following format:

`<type>/<short-description>`

### Allowed Branch Prefixes

| Prefix | Purpose |
|---|---|
| `feature/` | New features |
| `fix/` | Bug fixes |
| `docs/` | Documentation |
| `refactor/` | Code restructuring |
| `test/` | Testing changes |
| `chore/` | Maintenance tasks |
| `ci/` | CI/CD configuration |

### Examples

- `feature/main-dashboard`
- `feature/accessibility-service`
- `feature/quick-settings-tile`
- `fix/service-state-check`
- `docs/update-readme`
- `refactor/dashboard-ui`
- `test/accessibility-service`
- `chore/project-setup`

### Branch Naming Rules

- Use lowercase letters.
- Separate words with hyphens.
- Keep branch names short and descriptive.
- Avoid spaces and special characters.
- Do not use vague names such as `test`, `new`, or `update`.

## 7. Main Branch Rules

The `main` branch represents the stable project state.

- Do not commit unfinished experimental features directly to `main`.
- Use a separate branch for significant features and bug fixes.
- Keep `main` buildable whenever practical.
- Review changes before merging.
- Never force-push to `main` without explicit user approval.
- Never overwrite existing remote history without explicit approval.

## 8. Recommended Git Workflow

For a new feature or change:

1. Inspect the current branch and working tree.
2. Check the remote configuration.
3. Switch to the main branch when appropriate.
4. Pull the latest changes.
5. Create a dedicated branch.
6. Implement the requested changes.
7. Run relevant builds and tests.
8. Review all modified files.
9. Group changes into logical commits.
10. Stage and review each commit group separately.
11. Commit using Conventional Commits.
12. Push the branch to GitHub.
13. Create a pull request when appropriate.
14. Merge after review and verification.

### Example Commands

```bash
git status
git branch --show-current
git remote -v

git switch main
git pull origin main

git switch -c feature/main-dashboard

git status
git diff

git add app/src/main/java/id/zheandrizky/touchpower/MainActivity.kt
git diff --cached
git commit -m "feat(ui): add main dashboard"

git add app/src/main/res/values/
git diff --cached
git commit -m "style(ui): update application theme"

git push -u origin feature/main-dashboard
```

The commands above are illustrative. Adjust the staged paths and commit groups to match the actual changes.

Do not blindly execute this sequence if the repository state is unknown.

Important:

- Do not switch branches when doing so would overwrite or endanger uncommitted user changes.
- Do not pull or merge remote changes without checking the current repository state.
- Do not assume the remote is named `origin`.
- Do not push directly to `main` unless explicitly authorized.
- Do not use `git add .` as the default staging strategy.

## 9. Pull Request Convention

Use the Conventional Commits format for pull request titles.

Examples:

- `feat: add main dashboard`
- `feat(tile): implement quick settings tile`
- `fix: handle accessibility service disconnection`
- `docs: improve installation documentation`

Every pull request should include:

- A clear description of the changes.
- The reason for the changes.
- Relevant testing results.
- Screenshots when UI changes are involved.
- Known limitations or unresolved issues.

Do not claim tests passed unless they were actually executed.

### Pull Request Organization

- Keep pull requests focused on one feature, bug fix, or logical task.
- Avoid combining unrelated features into one pull request.
- Include multiple commits when they represent distinct logical changes within the same task.
- Ensure the pull request can be reviewed without unnecessary unrelated modifications.
- Do not merge without explicit user authorization.

## 10. Git Repository Hygiene

Never commit:

- API keys or access tokens.
- Passwords or credentials.
- Private signing keys.
- Keystore files.
- Local machine configuration.
- `local.properties`.
- Generated build directories.
- Temporary files.
- IDE-specific personal settings unless explicitly required.

Keep the following Android project files tracked:

- `gradlew`
- `gradlew.bat`
- `gradle/wrapper/gradle-wrapper.jar`
- `gradle/wrapper/gradle-wrapper.properties`

Do not commit generated APK or AAB files unless explicitly required for a release.

Always review `.gitignore` before the first commit.

Never remove or modify existing repository files solely to make a commit cleaner without understanding their purpose.

## 11. Versioning Convention

When preparing releases, use Semantic Versioning:

`MAJOR.MINOR.PATCH`

- MAJOR: Incompatible changes.
- MINOR: New backward-compatible features.
- PATCH: Backward-compatible bug fixes.

Examples:

- `1.0.0`
- `1.1.0`
- `1.1.1`

Do not increase the application version automatically for every commit.

## 12. Agent Responsibilities

### Before Git Operations

1. Inspect the current branch.
2. Inspect the working tree.
3. Review staged and unstaged changes.
4. Check the remote configuration when necessary.
5. Ensure no secrets or generated files are included.
6. Identify existing user changes that must be preserved.

### Before Committing

1. Review the final diff.
2. Identify logical change groups.
3. Ensure each commit represents one meaningful change.
4. Ensure the commit type matches the changes.
5. Generate meaningful Conventional Commit messages.
6. Stage only the intended files.
7. Review staged changes using `git diff --cached`.
8. Do not include unrelated modifications.

### Before Pushing

1. Confirm the intended remote and branch.
2. Check whether the remote branch already exists.
3. Verify the commits intended for pushing.
4. Avoid force-pushing unless explicitly approved.
5. Never push secrets or private configuration.
6. Confirm that the user has authorized the push.

### Permission Rules

AI agents must not perform the following actions without explicit user authorization:

- Create commits.
- Push to GitHub.
- Merge branches or pull requests.
- Reset commits or branches.
- Delete branches.
- Force-push.
- Rewrite Git history.
- Discard user changes.

Agents may inspect Git status, branches, diffs, and remote configuration to prepare a report.

Agents should propose commit groups and commit messages before asking for authorization to execute Git operations.

## 13. Reference

Conventional Commits:

https://www.conventionalcommits.org/en/v1.0.0/

Git Documentation:

https://git-scm.com/doc

GitHub Documentation:

https://docs.github.com/en