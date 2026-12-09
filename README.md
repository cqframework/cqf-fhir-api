# cqf-fhir-api

[![Release](https://img.shields.io/maven-central/v/org.cqframework/cqf-fhir-api)](https://central.sonatype.com/artifact/org.cqframework/cqf-fhir-api)
[![Build](https://github.com/cqframework/cqf-fhir-api/actions/workflows/build.yml/badge.svg)](https://github.com/cqframework/cqf-fhir-api/actions/workflows/build.yml)

Common multiplatform API for FHIR, used in [CQL](https://github.com/cqframework/clinical_quality_language) and [clinical-reasoning](https://github.com/cqframework/clinical-reasoning).

On the JVM, this API largely maps to HAPI FHIR using `actual typealias`. Non-JVM targets provide pure-Kotlin implementations.

The package layout mirrors HAPI under `org.opencds.cqf.fhir`.


## Targets

JVM (Java 17), JS (ESM, browser and Node.js), `wasmJs` (browser and Node.js).
