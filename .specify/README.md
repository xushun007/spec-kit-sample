# SpecKit - Specification-Driven Development System

## Overview

SpecKit is a structured workflow system for specification-driven development. It provides templates, commands, and automation to ensure consistent, high-quality feature delivery.

## Directory Structure

```
.specify/
├── memory/
│   └── constitution.md          # Project principles and standards
├── templates/
│   ├── spec-template.md         # Feature specification template
│   ├── plan-template.md         # Implementation plan template
│   └── tasks-template.md        # Task breakdown template
├── scripts/
│   └── bash/                    # Automation scripts
├── features/                    # Feature-specific artifacts (created per feature)
│   └── feature/[name]/
│       ├── spec.md              # Feature specification
│       ├── plan.md              # Implementation plan
│       ├── tasks.md             # Task breakdown
│       ├── data-model.md        # Data models (optional)
│       ├── research.md          # Research findings (optional)
│       ├── quickstart.md        # Quick start guide (optional)
│       ├── contracts/           # API contracts (optional)
│       └── checklists/          # Quality checklists
└── README.md                    # This file
```

## Workflow Commands

SpecKit provides several Cursor commands for different phases of feature development:

### 1. `/speckit.constitution` - Establish Project Principles

**Purpose**: Create or update the project constitution with core principles and standards.

**Usage**:
```
/speckit.constitution Create principles focused on [topics]
```

**Example**:
```
/speckit.constitution Create principles focused on code quality, testing standards, user experience consistency, and performance requirements
```

**Output**: 
- Updates `.specify/memory/constitution.md`
- Ensures dependent templates stay in sync

### 2. `/speckit.specify` - Create Feature Specification

**Purpose**: Transform a natural language feature description into a structured specification.

**Usage**:
```
/speckit.specify [feature description]
```

**Example**:
```
/speckit.specify Add a user authentication system with email/password login
```

**Output**:
- Creates new feature branch
- Generates `spec.md` with requirements and acceptance criteria
- Creates quality checklist in `checklists/requirements.md`

### 3. `/speckit.clarify` - Resolve Ambiguities

**Purpose**: Interactively resolve unclear requirements in the specification.

**Usage**:
```
/speckit.clarify
```

**Process**:
- Identifies `[NEEDS CLARIFICATION]` markers in spec
- Presents options with implications
- Updates spec based on your choices

### 4. `/speckit.plan` - Generate Implementation Plan

**Purpose**: Create detailed technical design and implementation strategy.

**Usage**:
```
/speckit.plan
```

**Output**:
- Generates `plan.md` with architecture and design
- Creates `data-model.md` for entities
- Generates API contracts in `contracts/`
- Produces `research.md` for technical decisions
- Validates against constitution principles

### 5. `/speckit.tasks` - Break Down into Tasks

**Purpose**: Generate actionable, ordered implementation tasks.

**Usage**:
```
/speckit.tasks
```

**Output**:
- Generates `tasks.md` with numbered, sequential tasks
- Organizes tasks by user story
- Identifies parallelization opportunities
- Creates dependency graph

### 6. `/speckit.implement` - Execute Tasks

**Purpose**: Execute implementation tasks from the task list.

**Usage**:
```
/speckit.implement        # Implement next task
/speckit.implement T005   # Implement specific task
```

### 7. `/speckit.analyze` - Code Analysis

**Purpose**: Analyze code quality, test coverage, and compliance.

**Usage**:
```
/speckit.analyze
```

**Output**:
- Code quality metrics
- Test coverage report
- Constitution compliance check
- Recommendations for improvements

## Constitution Principles

Your project currently enforces these core principles:

### 1. Code Quality Excellence
- Readability, maintainability, and robustness
- Code reviews and static analysis required
- DRY principle and single responsibility

### 2. Testing Standards & Discipline
- 90% coverage for critical logic, 70% for UI
- Test pyramid: 70% unit, 20% integration, 10% e2e
- Continuous testing in CI/CD

### 3. User Experience Consistency
- Design system compliance
- WCAG 2.1 Level AA accessibility
- Responsive design across all devices
- User-friendly error handling

### 4. Performance Requirements
- Page load <2s, API response <500ms
- Optimized assets and code splitting
- Performance monitoring and alerts

## Getting Started

### First Time Setup

1. **Establish Constitution** (if not already done):
   ```
   /speckit.constitution Create principles for [your focus areas]
   ```

2. **Create Your First Feature**:
   ```
   /speckit.specify [describe your feature]
   ```

3. **Follow the Workflow**:
   - Review and clarify spec: `/speckit.clarify`
   - Generate implementation plan: `/speckit.plan`
   - Break down into tasks: `/speckit.tasks`
   - Execute implementation: `/speckit.implement`

### Typical Feature Development Flow

```
Idea → Specification → Planning → Tasks → Implementation → Review
  ↓         ↓             ↓          ↓          ↓            ↓
  💡    /specify     /plan      /tasks   /implement    /analyze
```

## Best Practices

1. **Start with Clear Specs**: Invest time in good specifications upfront
2. **Review Constitution**: Check compliance at each phase
3. **Iterate on Clarity**: Use `/speckit.clarify` to resolve ambiguities early
4. **Test-Driven**: Generate tests before implementation where possible
5. **Incremental Delivery**: Implement user stories independently
6. **Regular Analysis**: Run `/speckit.analyze` frequently

## File Naming Conventions

- Feature branches: `feature/[descriptive-name]`
- Spec files: Always `spec.md`
- Plan files: Always `plan.md`
- Task files: Always `tasks.md`
- Contract files: `[entity-or-endpoint].yaml` or `.graphql`

## Version Control

- Each feature development happens on a dedicated branch
- Commit after each phase (spec → plan → tasks)
- Include constitution compliance notes in PR descriptions

## Troubleshooting

### Command Not Found
Ensure you're using the commands in Cursor with the `/` prefix.

### Script Permission Denied
Run: `chmod +x .specify/scripts/bash/*.sh`

### Missing Templates
Templates should exist in `.specify/templates/`. Re-run `/speckit.constitution` to regenerate.

## Customization

### Adding Custom Principles
Edit `.specify/memory/constitution.md` and increment version number.

### Modifying Templates
Update files in `.specify/templates/`. Ensure consistency with constitution.

### Creating Custom Commands
Add new command files in `.cursor/commands/speckit.[name].md`.

## Support

For issues or questions about SpecKit, refer to:
- Constitution: `.specify/memory/constitution.md`
- Command docs: `.cursor/commands/speckit.*.md`
- This README

---

**Version**: 1.0.0
**Last Updated**: 2025-10-13

