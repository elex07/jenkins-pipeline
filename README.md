# Jenkins Pipeline & CI/CD Reference Examples

Declarative pipelines, scripted pipelines, and Groovy shared-library patterns covering build, test, artifact handling, credentials, triggers, containers, Kubernetes/OpenShift deployments, and release workflows.

## Repository Structure

- `pipelines/` — Core pipeline structure, agents, stages, conditional execution, and `when` directives
- `credentials/` — Credential bindings (`usernamePassword`, `string`, SSH keys, secret files)
- `notifications/` and `artifacts/` — Post-build actions, alerts, archiving, JUnit reports, and stashing
- `triggers/`, `timeouts/`, `options/`, `environment/`, and `parameters/` — Cron/SCM triggers, timeouts, concurrency/locks, tool setup, and build parameters
- `java/`, `nodejs/`, `python/`, `containers/`, `kubernetes/`, `openshift/`, `terraform/`, and `ansible/` — Language build pipelines and deployment patterns
- `shared-libs/`, `scm/`, `testing/`, `releases/`, `security/`, `cleanup/`, `matrix/`, `error-handling/`, `database/`, `aws/`, `linux/`, `webhooks/`, and `observability/` — Modular CI/CD recipes and operational patterns

## Usage

1. Review the pipeline script for agent labels, tool names, credential IDs, and environment variables before running in Jenkins.
2. Point a Jenkins Pipeline job or Multibranch Pipeline to the target script in this repository.
3. Test in a non-production Jenkins environment or sandbox first and adjust timeouts, branches, and deployment targets to fit your setup.

## Notes

- Placeholder names (such as credential IDs, agent labels, container registries, and cluster endpoints) should be replaced with values configured in your Jenkins controller.
