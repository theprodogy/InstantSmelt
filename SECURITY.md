# Security Policy

## Supported versions

Only the latest release gets fixes.

| Plugin version | Supported |
|---|---|
| 1.1.x | Yes |
| 1.0.x | No |

## Reporting a vulnerability

Please don't report security problems in public issues.

Report them privately through GitHub: open the repository's [Security tab](https://github.com/theprodogy/InstantSmelt/security) and click **Report a vulnerability**. Include:

- the affected plugin jar and server version
- what the problem is and what an attacker could do with it
- steps to reproduce

You'll get a reply within 7 days. Once the problem is confirmed, a fix ships in a new release, and you're credited in the release notes unless you'd rather not be.

## Scope

This is a server plugin with no network code and no player data. It changes furnace cook time and fuel burn time, and reads and writes its own `config.yml` and `messages.yml`. Problems in the server software or other plugins should go to those projects.
