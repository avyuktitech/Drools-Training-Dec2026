# Drools-Training-Dec2026

**Enterprise Business Rules Management with Java & Drools**

Welcome to the **Drools Training – December 2026** repository

This repository contains structured training materials, Java source code, Drools rule files, practical demonstrations, hands-on exercises, test cases, performance benchmarks, regression testing examples and real-world business rule implementation scenarios.

The objective is to help participants understand, develop, test, optimise and deploy business rule-driven applications using the Drools Rule Engine.

---

## 1. Training Overview

| Particulars | Details |
|---|---|
| Training | Drools – Business Rules Management System |
| Repository | Drools-Training-Dec2026 |
| Technology | Java 17, Drools, Maven |
| Development Environment | VS Code / IntelliJ IDEA |
| Build Tool | Apache Maven |
| Testing Framework | JUnit |
| Version Control | Git & GitHub |
| Training Period | December 2026 |
| Learning Approach | Concepts + Demonstrations + Hands-on Labs + Projects |

---

## 2. Session Plan at a Glance – DAY1 to DAY10

The Drools training programme is structured into 10 sessions, with each session covering 4 hours of theory, demonstrations and hands-on practical exercises.

| Session | Repository Folder | Focus Area | Total Duration |
|---|---|---|---|
| Session 1 | DAY1 | Drools Fundamentals | 4 Hours |
| Session 2 | DAY2 | Working Memory, Priorities and Agenda Control | 4 Hours |
| Session 3 | DAY3 | Pattern Matching, Truth Maintenance and Execution Order | 4 Hours |
| Session 4 | DAY4 | Decision Tables, Functions, Queries and Modularization | 4 Hours |
| Session 5 | DAY5 | DMN, Complex Conditions and Advanced Rules Project | 4 Hours |
| Session 6 | DAY6 | Unit Testing and Debugging | 4 Hours |
| Session 7 | DAY7 | Regression, Coverage and Performance Tuning | 4 Hours |
| Session 8 | DAY8 | Sessions, Spring Boot Integration and Deployment | 4 Hours |
| Session 9 | DAY9 | Production Readiness and Capstone Kick-off | 4 Hours |
| Session 10 | DAY10 | Capstone Completion, Presentations and Assessment | 4 Hours |

**Total Training Duration: 40 Hours (10 Sessions × 4 Hours)**

### Daily Training Structure

Each session follows a combination of:

- **Theory:** Understand Drools concepts, architecture and implementation approaches.
- **Demonstration:** Instructor-led practical demonstrations with Java and Drools.
- **Hands-on Lab:** Participants implement, execute and validate business rules.

### Session-wise Learning Progression

| Session | Expected Learning Outcome |
|---|---|
| DAY1 | Understand Drools fundamentals, architecture, facts, DRL and KIE components. |
| DAY2 | Manage working memory, rule priorities, agenda groups and execution control. |
| DAY3 | Understand pattern matching, truth maintenance and rule execution behaviour. |
| DAY4 | Implement decision tables, functions, queries and modular rule development. |
| DAY5 | Work with DMN, complex conditions and advanced business rule projects. |
| DAY6 | Develop unit tests, debug rules and validate rule execution. |
| DAY7 | Implement regression testing, coverage analysis and performance tuning. |
| DAY8 | Integrate Drools sessions with Spring Boot and understand deployment approaches. |
| DAY9 | Apply production-readiness practices and initiate the capstone project. |
| DAY10 | Complete the capstone, present solutions and participate in the final assessment. |

### Repository Folder Mapping

```text
Drools-Training-Dec2026/
│
├── DAY1/   # Session 1  - Drools Fundamentals
├── DAY2/   # Session 2  - Working Memory & Agenda Control
├── DAY3/   # Session 3  - Pattern Matching & Truth Maintenance
├── DAY4/   # Session 4  - Decision Tables & Modularization
├── DAY5/   # Session 5  - DMN & Advanced Rules
├── DAY6/   # Session 6  - Unit Testing & Debugging
├── DAY7/   # Session 7  - Regression & Performance
├── DAY8/   # Session 8  - Spring Boot & Deployment
├── DAY9/   # Session 9  - Production Readiness
└── DAY10/  # Session 10 - Capstone & Assessment
```

**Training Approach:** Learn → Demonstrate → Implement → Test → Optimise → Deploy.

---

## 3. Drools Architecture – Block Diagram

The following diagram illustrates how a Java application communicates with the Drools Rule Engine to execute business rules.

```mermaid
flowchart TB
    A["Java Application<br/>Business Data"] --> B["Fact Objects<br/>Customer / Order / Loan"]
    B --> C["Drools Rule Engine"]

    D["DRL Rule Files<br/>.drl"] --> E["KIE Services"]
    E --> F["KIE Container"]
    F --> C

    C --> G["Working Memory"]
    G --> H["Agenda / Rule Matching"]
    H --> I["Rule Execution"]

    I --> J["Business Actions<br/>Calculate / Validate / Approve"]
    J --> K["Updated Facts / Results"]
    K --> L["Java Application Output"]

    M["Decision Tables<br/>Excel"] --> E
    N["DMN Models"] --> E

    O["JUnit Tests / Regression Tests"] -.-> C
    P["Audit / Coverage / Performance"] -.-> C
```

### Drools Execution Flow

1. Java application creates business objects (Facts).
2. Drools loads rules from DRL files or other supported rule sources.
3. KIE Services and KIE Container manage rule resources and execution.
4. Facts are inserted into a KieSession.
5. The Rule Engine evaluates conditions and manages the agenda.
6. Matching rules are executed.
7. Business objects are updated based on rule actions.
8. Java application retrieves and processes the results.

## 4. Drools Rule Processing – Wiring Diagram

```mermaid
flowchart LR
    A["Input Data"] --> B["Java POJO / Facts"]
    B --> C["KieSession"]
    D["DRL Rules"] --> E["KieBase"]
    E --> C

    C --> F["fireAllRules()"]
    F --> G["Rule Matching"]
    G --> H["Rule Execution"]
    H --> I["Updated Business Objects"]
    I --> J["Application Output"]

    C -.-> K["Agenda Listener"]
    C -.-> L["Audit Trail"]
    C -.-> M["Rule Execution Metrics"]
```

## 5. Training Modules – Day-wise Navigation

The repository is organised into daily training folders.

| Folder | Focus Area | Learning Activities |
|---|---|---|
| DAY-1 | Initial Training Materials | Foundation materials and introductory exercises |
| DAY-2 | Initial Training Materials | Supporting training resources |
| DAY1 | Drools Fundamentals | Java integration, facts, rules and KIE concepts |
| DAY2 | Rule Engine Concepts | Rule execution, sessions and agenda management |
| DAY3 | Advanced Rule Development | Rule conditions, operators and execution patterns |
| DAY4 | Advanced Drools Features | Decision tables, functions, queries, globals and inheritance |
| DAY5 | Rule Engine Implementation | Practical rule development and business scenarios |
| DAY6 | Rule Testing | Unit testing, test support and rule validation |
| DAY7 | Regression, Coverage & Performance | Golden datasets, outcome comparison, coverage and performance benchmarking |
| DAY8 | Advanced Training Materials | Additional Drools demonstrations and exercises |
| DAY9 | Training Materials | Refer to the DAY9 folder |
| DAY10 | Training Materials | Refer to the DAY10 folder |

**Note:** DAY-1 and DAY-2 are retained as separate folders because they are part of the initial repository release. DAY1 and DAY2 onwards contain the corresponding practical training code where available.

## 6. Key Concepts Covered

### Drools Fundamentals

- Introduction to Business Rules Management Systems (BRMS).
- Drools architecture and rule engine.
- KIE Services, KIE Container and KIE Base.
- KieSession and StatelessKieSession.
- Facts, POJOs and working memory.
- DRL (Drools Rule Language).
- Rule conditions and consequences.

### Rule Execution & Agenda Management

- Salience and rule priority.
- Agenda groups and activation groups.
- Focus and rule execution order.
- No-loop and lock-on-active.
- Stateful and stateless sessions.
- Rule execution listeners.

### Advanced Rule Development

- Decision Tables using Excel.
- Multiple decision table worksheets.
- DRL functions.
- Drools queries.
- Globals and external service integration.
- Rule inheritance using `extends`.
- Collection operations and conditional patterns.

### Testing & Quality Assurance

- JUnit-based rule testing.
- In-memory rule compilation using KieHelper.
- RuleTestSupport.
- FiredRuleTracker.
- AuditTrail.
- Golden dataset testing.
- Regression testing after rule changes.
- Before-and-after outcome comparison.

### Coverage & Performance Engineering

- Rule execution coverage.
- Outcome matrix generation.
- Business scenario coverage.
- Performance benchmarking.
- Rule build-time measurement.
- Average execution-time measurement.
- Rule firing statistics.
- Maven-based test execution.
- GitHub Actions CI integration.

## 7. Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Application development |
| Drools | Business Rules Engine |
| Maven | Dependency management and build |
| KIE API | Rule engine integration |
| DRL | Business rule definition |
| Excel Decision Tables | Spreadsheet-based rule authoring |
| DMN | Decision modelling |
| JUnit 5 | Unit testing |
| KieHelper | In-memory rule compilation |
| Git | Version control |
| GitHub | Source code collaboration |
| GitHub Actions | Continuous Integration |

## 8. Repository Structure

```text
Drools-Training-Dec2026/
│
├── README.md
├── .gitignore
│
├── DAY-1/
├── DAY-2/
│
├── DAY1/
│   └── Drools fundamentals and practical code
│
├── DAY2/
│   └── Rule engine concepts and examples
│
├── DAY3/
│   └── Advanced rule development
│
├── DAY4/
│   └── Decision tables, queries and advanced features
│
├── DAY5/
│   └── Business rule implementation
│
├── DAY6/
│   └── Rule testing and validation
│
├── DAY7/
│   └── drools-day7/
│       ├── .github/
│       │   └── workflows/
│       │       └── rules-regression.yml
│       ├── data/
│       │   └── golden/
│       ├── rules/
│       ├── src/
│       │   ├── main/
│       │   └── test/
│       ├── target/
│       └── pom.xml
│
├── DAY8/
│   └── Advanced Drools training materials
│
├── DAY9/
│   └── Training materials
│
└── DAY10/
    └── Training materials
```

*Note: This is a high-level representation of the repository. Individual folders may contain additional projects, Java packages, rules, test cases and supporting files.*

## 9. Development Environment Setup

### Prerequisites

Install the following tools before starting the hands-on exercises:

| Software | Requirement |
|---|---|
| Java JDK | JDK 17 |
| Apache Maven | Maven 3.x |
| Visual Studio Code | Latest stable version |
| Java Extension Pack | Recommended for VS Code |
| Git | Latest stable version |
| GitHub Account | Required for repository access |

### Verify Java Installation

```powershell
java -version
javac -version
```

### Verify Maven Installation

```powershell
mvn -version
```

### Verify Git Installation

```powershell
git --version
```

## 10. Clone the Repository

Participants can download the complete training repository using Git.

```powershell
git clone https://github.com/avyuktitech/Drools-Training-Dec2026.git

cd Drools-Training-Dec2026

code .
```

This downloads the repository and opens it in Visual Studio Code.

## 11. Execute Drools Projects Using Maven

Each practical project may have its own `pom.xml`.

Navigate to the respective project directory before running Maven commands.

### Example – DAY7

```powershell
cd DAY7/drools-day7
```

Compile the project:

```powershell
mvn clean compile
```

Run Maven tests:

```powershell
mvn test
```

Run the CoverageDemo:

```powershell
mvn -q compile exec:java "-Dexec.mainClass=com.training.drools.coverage.CoverageDemo" "-Dexec.args=rules/loan-v1.drl data/golden/loan-golden.csv"
```

Run the OutcomeMatrix demonstration:

```powershell
mvn -q compile exec:java "-Dexec.mainClass=com.training.drools.coverage.OutcomeMatrix" "-Dexec.args=rules/loan-v1.drl data/business/business-matrix.csv"
```

**Important:** Run the commands from the project directory containing the relevant `pom.xml`. The main class and input file paths must match the files available in that project.

## 12. Testing & Continuous Integration

The repository includes testing and regression automation examples.

### Testing Workflow

```mermaid
flowchart TD
    A["Developer Changes DRL Rules"] --> B["Commit / Push to GitHub"]
    B --> C["Pull Request"]
    C --> D["GitHub Actions"]
    D --> E["Maven Compile"]
    E --> F["JUnit Tests"]
    F --> G["Regression Tests"]
    G --> H["Compare Golden Outcomes"]
    H --> I{"All Tests Passed?"}
    I -->|Yes| J["Approve / Merge"]
    I -->|No| K["Investigate Rule Changes"]
    K --> A
```

### Quality Checks

- Java compilation.
- DRL rule compilation.
- JUnit execution.
- Rule firing validation.
- Golden dataset comparison.
- Regression testing.
- Rule coverage analysis.
- Performance benchmarking.

## 13. Working with the Repository

### Trainer – Upload New Training Materials

After making changes to the local repository:

```powershell
git status

git add .

git commit -m "Add new Drools training materials"

git push
```

### Participants – Download Latest Updates

Participants can retrieve the latest trainer updates using:

```powershell
git pull
```

Run this command from inside the cloned repository.

### Recommended Workflow

1. Clone the repository before training.
2. Open the relevant DAY folder.
3. Follow the demonstrations and hands-on exercises.
4. Execute Java and Maven commands.
5. Review the DRL files and understand rule execution.
6. Execute the unit and regression tests.
7. Pull the latest updates regularly.

## 14. Learning Outcomes

By completing this training, participants will be able to:

1. Understand Drools architecture and BRMS concepts.
2. Develop business rules using DRL.
3. Integrate Drools with Java applications.
4. Manage KieSession and KieBase.
5. Implement rule execution priorities and agenda management.
6. Develop decision tables and advanced rule patterns.
7. Implement queries, functions, globals and rule inheritance.
8. Write automated unit tests using JUnit.
9. Implement regression testing using golden datasets.
10. Measure rule execution coverage.
11. Benchmark and optimise rule performance.
12. Integrate rule testing into GitHub Actions CI workflows.

## 15. Important Repository Guidelines

- Maintain the existing DAY folder structure.
- Use meaningful Java class and rule filenames.
- Include relevant test cases for new rule implementations.
- Do not commit generated `target/` folders.
- Do not upload passwords, access tokens or confidential configuration files.
- Keep project-specific Maven dependencies inside the relevant `pom.xml`.
- Test changes locally before pushing to GitHub.

## About AVYUKTI TECH

We focus on technology training, IT consulting, application development, cloud solutions and enterprise technology enablement.

Our training approach combines conceptual understanding, practical demonstrations, hands-on implementation and industry-oriented use cases.

**Happy Learning & Happy Building!**

---

**© AVYUKTI TECH | Drools Training – December 2026**

**Invent the Future.**
