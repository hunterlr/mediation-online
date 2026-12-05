# Mediation Online · 在线调解

**English** | [中文](#中文)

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

---

## 中文

人民调解委员会的案件管理：受理、当事人、案号、听证，以及一个案子必然产生的六份文书——由模板
生成，而不是重新打字。Spring Boot + MyBatis + Vue 2，基于 RuoYi-Vue 脚手架。

**为什么做这个**：调解案子单看都不大，叠起来全是纸。每个案子最后都是同一套文书：申请书、受理
登记表、调查笔录、调解笔录、协议书、回访记录。每一份都要重复当事人的姓名、身份证号、住址和
案号。实际做法是照着手工档案重新敲一遍，案号靠人手编——错误就出在这。

这个平台一个案子只录一次，六份文书都从这份记录渲染；案号由系统分配。

| 模块 | 行为 |
|---|---|
| 案件受理 | 案件类型、来源、承办委员会、当事人（申请人/被申请人，自然人/法人） |
| 案号 | 按可配置规则分配，例如 `示例×人调（2026）01号` |
| 当事人 | 自然人/法人，含证件号、住址、联系方式、代理人 |
| 文书 | 六份模板渲染成 Word：调解申请书、民间纠纷受理登记表、调查笔录、调解笔录、人民调解协议书、回访记录 |
| 签名 | 采集签名图片并附加到生成的协议书上 |
| 案件工作台 | 一个案子一屏：文书、证据材料、时间线 |
| 模板 | 模板是可编辑的记录而不是磁盘文件，委员会改措辞不用发版 |
| 回访 | 协议签订后的回访记录，关联回案件 |

**关于本仓库**：基于 RuoYi-Vue 3.8.5（MIT），脚手架部分（认证、菜单、字典、代码生成）是上游
工作；`ruoyi-biz/` 和文书模板是本项目写的。机构名已替换成 `示例市`，不含任何案件数据、身份证
号或联系方式；原来的远程 MySQL/Redis 明文口令也已清除，配置里只留本机占位。`target/`、
`ruoyi-ui/dist/` 不纳入版本库。
