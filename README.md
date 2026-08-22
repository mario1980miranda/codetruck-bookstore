# Decode Code-Truck Bookstore 2026

## Java configuration with sdkman

```bash
sdk env init
```

## Postgres configuration at Neon platform
```text
https://neon.com/
```

### Create your Neon API Key
Guides :
```text
https://neon.com/docs/guides/java

https://neon.com/docs/ai/connect-mcp-clients-to-neon#claude-code
```

## Claude code installation

```bash
curl -fsSL https://claude.ai/install.sh | bash
```

## Connect with (Pro/Max/Team)

```bash
claude
```

## How Claude Code configuration works in this project

```bash
cd ~/mon-projet
claude
```

## The CLAUDE.md file
It is memory of the project

```markdown
# CLAUDE.md
Projet Spring Boot + Java 25.
- Build: ./mvnw clean install
- Tests: ./mvnw test
- Suivre les conventions du package com.decoder.bookstore
- Toujours écrire des tests unitaires pour les nouveaux services
```

## Skills (.claude/skills/)
It describes the reusable competences for recurrency tasks.

For example :
```bash
mkdir -p .claude/skills/api-conventions
```
with a `SKILL.md` we describe when use it and how to do so.

## Hooks (.claude/hooks/)
Here are the scripts that triggers at the moment exact (before/after an edit, when a session starts, etc.)

## settings.json
Projects general configuration description :
* permissions
* default model


