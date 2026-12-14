# Day 01 - Development Environment Setup

**Date:** 14 December 2026  
**Goal:** Prepare a working environment for Java development and create the learning repository.

## Development tools and current status

| Component | Current information | Status / next verification |
|---|---|---|
| Operating system | Windows 11 | Available |
| Code editor | Visual Studio Code selected as primary editor | Confirm Java Extension Pack and runtime detection |
| Java | Earlier terminal screenshot showed Java 23.0.2 | Verify `java -version` and `javac -version`; align with JDK 25 LTS used by the roadmap |
| Git | Earlier terminal screenshot showed Git 2.56.0 | Verify `git --version` and global identity |
| MySQL Server | MySQL80 Windows service running; Workbench connected to Server 8.0.46 | Working connection confirmed; CLI PATH can be configured separately |
| GitHub | Account available | Create `java-learning-journal` and push this README |

## Verification commands

Run these in a new Command Prompt after the relevant tools are configured:

```cmd
java -version
javac -version
git --version
mysql --version
```

`mysql --version` is a command-line check. MySQL Workbench can connect successfully even when the `mysql` command is not yet available on PATH.

## Git identity

Use the name and verified email associated with the GitHub account:

```cmd
git config --global user.name "Avnish Shukla"
git config --global user.email "engineermundaa05@gmail.com"
git config --global --list
```

## Day 01 completion criteria

- [ ] JDK 25 LTS verified and selected for the learning workspace.
- [ ] VS Code installed and Java Extension Pack configured.
- [ ] Git version and identity verified.
- [ ] MySQL Server connection verified in Workbench.
- [ ] Public GitHub repository `java-learning-journal` created.
- [ ] This README and setup log pushed to GitHub.

## Notes

- Do not publish passwords, access tokens, API keys, identity documents or employer-confidential information.
- Do not claim a tool version is installed until its command or application confirms it.
- Day 01 is a setup day. The first five Java programs belong to Day 02 in the career playbook.
