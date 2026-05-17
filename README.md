# Maven Project Intelligence Plugin

> Internal codename: CRIS-MPIP

## Overview

Maven Project Intelligence Plugin is a deterministic Maven plugin for collecting project insights and generating practical outputs for engineering workflows.

## What It Does

- Scans Maven project metadata
- Produces AI-ready context packs
- Evaluates release readiness using deterministic rules
- Creates consolidated markdown and JSON reports
- Suggests actionable fixes for readiness issues

## Goals

- Deterministic first
- AI-ready but not AI-dependent
- Offline by default
- Suitable for Maven project analysis, context generation, and release readiness checks

## Installation

```bash
mvn install
```

Or run directly by coordinates:

```bash
mvn io.github.crismag:maven-project-intelligence-plugin:0.1.0-SNAPSHOT:scan
```

## Usage

```bash
mvn project-intelligence:scan
mvn project-intelligence:context
mvn project-intelligence:release-check
mvn project-intelligence:report
mvn project-intelligence:doctor
```

## Generated Output

By default outputs are written under:

```text
target/project-intelligence
```

## Maven Goals

- `scan` - collect deterministic project metadata
- `context` - generate developer/AI context files
- `release-check` - evaluate release readiness
- `report` - generate combined engineering report
- `doctor` - generate actionable fix suggestions

## Design Principles

- deterministic first
- no network calls
- modular and testable services
- simple markdown and JSON outputs

## Roadmap

Phase 0/1 foundation includes scanning, context generation, release checks, reporting, and doctor suggestions. Future phases may expand integration and analysis depth while preserving deterministic behavior.

## License

Licensed under Apache License 2.0 (`SPDX: Apache-2.0`).
