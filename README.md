# Mediation Online · 在线调解

> Case management for a people's mediation committee: intake, parties, hearings, and the six
> documents a mediation case produces — generated from Word templates instead of retyped.
> Spring Boot + MyBatis + Vue 2, built on the RuoYi-Vue scaffold.

## Why it exists

A mediation committee handles cases that are small individually and heavy in paperwork
collectively. Every case ends with the same set of documents: an application, a registration
form, an investigation record, a mediation record, a signed agreement, and a follow-up visit
record. Each one repeats the parties' names, ID numbers, addresses and the case number.

In practice those documents were retyped from a paper file, and the case number was assigned by
hand — which is where the errors came from. This platform keeps one case record and renders all
six documents from it, so the parties' details are entered once and the case number is allocated
by the system.

## What it does

| Area | Behaviour |
|---|---|
| Case intake | Register a case with type, source, committee, and the parties involved (applicant / respondent, natural person or organisation) |
| Case number | Allocated from a configurable rule, e.g. `示例×人调（2026）01号` |
| Parties | Natural persons and legal persons, with ID number, address, contact and agent |
| Documents | Six templates rendered as Word files: 调解申请书, 民间纠纷受理登记表, 调查笔录, 调解笔录, 人民调解协议书, 回访记录 |
| Signatures | Capture signature images and attach them to the generated agreement |
| Case workspace | One screen per case: documents, uploaded evidence, and the case timeline together |
| Templates | Document templates are editable records, not files on disk, so a committee can adjust wording without a deploy |
| Follow-up | Visit records after the agreement, linked back to the case |

## Structure

```
ruoyi-admin/    web layer: controllers, security config, and the six .ftl document templates
ruoyi-biz/      the mediation domain — this is the part that is not RuoYi
                  BizCase, BizCaseno, BizParter          case, number, parties
                  BizDoc*                                the six documents, one class each
                  BizTemplate, BizFiles                  templates and uploaded evidence
ruoyi-ui/       Vue 2 + Element UI admin (case list, case editor, document editor, workspace)
ruoyi-common/   shared utilities from the RuoYi scaffold
ruoyi-framework/ security, datasource, interceptors from the RuoYi scaffold
ruoyi-system/   users, roles, menus, dictionaries from the RuoYi scaffold
```

The document templates are Word XML with FreeMarker-style placeholders — the generated file opens
in Word without a conversion step, which is what the committee actually needed.

## Running it

```bash
# backend (MySQL 8 + Redis required)
mysql -u root -p -e "CREATE DATABASE mediateonline DEFAULT CHARSET utf8mb4"
# import your schema, then:
mvn clean package -DskipTests
java -jar ruoyi-admin/target/ruoyi-admin.jar

# frontend
cd ruoyi-ui && npm install && npm run dev
```

Database and Redis connection settings live in
`ruoyi-admin/src/main/resources/application-druid.yml` and `application.yml`. Both ship with
empty credentials — fill them in locally, and do not commit them back.

## Notes on this repository

- **Built on RuoYi-Vue 3.8.5** (MIT). The scaffold — auth, menus, dictionaries, code generator —
  is upstream work; `ruoyi-biz/` and the document templates are the project-specific part.
- **Client identity removed.** The committee name in templates and demo strings is replaced with
  `示例市 / 示例×人调`. No case data, ID numbers or contact details are included.
- **Credentials removed.** The original configuration pointed at a remote MySQL and Redis with
  plaintext passwords; this copy has loopback placeholders and no passwords.
- **No build output.** `target/` and `ruoyi-ui/dist/` are excluded.