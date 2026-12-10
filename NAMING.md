# 命名规范 v1

本规范约束三个框架仓：`lang-framework-sdk`、`jdbc-repository-sdk`、`server-framework-sdk`。

目标不是"名字好看"，而是**可检查**：每条规则都能用一条命令验收，提交前跑 `bin/naming-check.sh` 即可。

---

## 一、四条术语轴（一个概念一个词）

| 概念 | 唯一词 | 禁用 | 说明 |
|---|---|---|---|
| 数据库列名（下划线形式） | `column` | `key` / `underline` / `field` | 查询链唯一用词，从 HTTP 参数到 SQL 文本全程一致 |
| Java 属性名（驼峰形式） | `camel` | `field` / `name` / `property` | `camelToUnderline` 已用此词，继续沿用 |
| 实体成员（反射 / 元数据） | `field` | — | **仅作类型名**（`MetaField` / `MetaTableField` / `ModelField` / `FieldAccessor`）；这些类的访问器**不得返回列名** |
| Map / JSON / HTTP 参数键 / 枚举字面名 | `key` | — | 通用语义，**禁止表示列名** |

### `key` 的合法白名单

以下位置的 `key` 不是列名，**不得改名为 column**：

- `Map.put(key, value)` / `Map.Entry.getKey()`
- `RequestParamMap` / `MapCreator` 的 `put(String key, …)`
- `JacksonKit` 的 JSON 节点字段名
- Redis 锁 key（`SpringPlanLocker` / `SpringWorkLocker`）
- `RequestParser.optional(request, String key, …)` 等**HTTP 参数名**
- `ValueOperator` 构造参数（枚举字面名，后续统一为 `code`）

### 为什么这条重要

`RequestParser.optional(request, "key")` 里的 `key` 是 HTTP 参数名，`ModelGetter` 里的 `key` 实际装的是 camel——**两个都叫 key、却是两个不同概念**。这类歧义是"一个概念一个词"要消除的核心问题。

---

## 二、五条可检查规则

### R1 · 列名只叫 column

```bash
grep -rn "getUnderline()" --include=*.java <repos>
grep -rn "\.getKey()" --include=*.java <repos> | grep -v "Entry\|holder\|entry\|item"
```

允许为空。`MetaField` / `MetaTableField` / `ModelField` / `RequestFieldPair` 的列名访问器一律 `getColumn()`。

### R2 · `field` 类不返回列名

`MetaField` / `MetaTableField` / `ModelField` 中不得出现 `getKey()` / `getUnderline()`。

### R3 · `type` 不承载类型名

```bash
grep -rn "String type$\|public String getType()" --include=*.java <repos>
```

`type` 只留给 `Class<?>`；类型标识用 `ValueKind`，字段名 / 访问器用 `kind` / `getKind()`。

### R4 · 类后缀按角色固定

| 后缀 | 含义 | 已有范例 |
|---|---|---|
| `*Set` | 集合容器 | `QueryFilterSet` / `QueryOrderSet` |
| `Column*` | 单项（列 + 操作符/方向） | `QueryFilter` / `QueryOrder` |
| `*Clause` | SQL 片段 | `WhereClause` / `OrderClause` / `LimitClause` |
| `*Converter` | 跨模型转换 | `SqlConverter` |
| `*Binder` | 参数绑定 | `ParameterBinder` |
| `*Reader` | 结果读取 | `ResultSetReader` |
| `*Kit` | 无状态工具 | `StringKit` / `LongKit` |
| `*Parser` | 文本 → 结构 | `RequestParser` |

拼写统一用 `Converter`（不用 `Convertor`）。

### R5 · 布尔状态统一过去分词

不要用 `isXxx` / `canXxx` 两套前缀表达"有没有"，统一成过去分词，与 `limit()` / `offset()` 这类 getter 同形：

| 语义 | 形式 | 范例 |
|---|---|---|
| 是否已有内容 / 是否开启 | `xxxed()` | `filtered()` / `ordered()` / `counted()` |
| 对象自身的布尔属性 | `isXxx()` | `isHeavy()` |
| 动作 | 动词 | `counted(boolean)` / `setHeavy(boolean)` |

`counted()` 与 `counted(boolean)` 构成重载，与 `limit()` / `limit(int)` 的写法一致。

### R6 · `Request*` 前缀用单数角色名

`web.request` 下的类一律单数，表示「负责某一环」的角色，不是数据容器：

| 类 | 角色 |
|---|---|
| `RequestGetter` | 取参数 |
| `RequestPager` | 解析分页 |
| `RequestFilter` | 装配过滤 |
| `RequestOrder` | 装配排序 |
| `RequestParser` | 编排 |

集合语义由**方法名**表达（`filters()` 返回列表、`filter()` 返回单项），不靠类名复数。这样避免与 `QueryFilterSet` 这类真正的容器混淆。

```bash
grep -rn "public boolean \(isFiltered\|isOrdered\|isCounted\|canFilter\|canOrder\)()" --include=*.java <repos>
```

---

## 三、包内一致性

`query` 包内所有类统一 `Query*` 前缀，包名与类名前缀一致：

```text
com.bytehonor.sdk.framework.lang.query
  QueryCondition   条件根
  QueryFilter      过滤项
  QueryOrder       排序项
  QueryFilterSet   过滤集合
  QueryOrderSet    排序集合
  QueryPager       分页
```

新增类若不属于该前缀族，应另起包，而不是破坏这条一致性。

### 常量按层归位

| 常量 | 归属 | 理由 |
|---|---|---|
| 分页数值（`LIMIT_DEF` / `LIMIT_NON` / `LIMIT_MAX` / `LIMIT_MAX_TOP` / `OFFSET_DEF` / `PAGE_DEF`） | `PageLimits` | 持久化内核需要，与 HTTP 无关 |
| HTTP 参数名与参数值（`limit` / `offset` / `count` / `page` / `sort` / `asc` / `desc`） | `HttpConstants` | 接入层的词汇，只在 server 层使用 |

`QueryPager` / `LimitClause` 只依赖 `PageLimits`，不依赖 `HttpConstants`——改一个 URL 参数名不应波及 SQL 渲染层。

---

## 四、待修清单

### A 批 · 列名归位（纯改名，第二轮执行）

| 条目 | 内容 | 位置 |
|---|---|---|
| A1 | `MetaField.getUnderline()` → `getColumn()` | lang `MetaField` |
| A2 | `MetaTableField.getUnderline()` → `getColumn()` | jdbc `MetaTableField` |
| A3 | `ModelField.getKey()` / 构造参数 `key` → `column` | jdbc `ModelField` |
| A4 | `QueryCondition.key(getter)` → `columnOf(getter)` | lang `QueryCondition` |
| A5 | `RequestFieldPair.getKey()` / `make(String key,…)` → `column` | server `RequestFieldPair` |
| A6 | `RequestParser` 内 `underline` 局部变量 → `column` | server `RequestParser` |
| A7 | `ModelGetter` 内 `String key`（实为 camel）→ `camel` | jdbc `ModelGetter` |
| A8 | `filter(QueryFilter column)` / `order(QueryOrder column)` 参数名 | lang `QueryCondition` |
| A9 | `MetaModel.hasCamel/hasUnderline/contains/getIfPresent` 参数名 | lang `MetaModel` |

### B 批 · 类型归位（已于 0.8.2 完成）

| 条目 | 内容 | 状态 |
|---|---|---|
| B1 | `MetaField` / `MetaTableField` / `FieldAccessor` 直接持 `ValueKind` | 完成 |
| B2 | `ValueKind.key()` / `ValueOperator.key()/keyOf()` → `code()/codeOf()` | 完成 |
| B3 | `MetaModel` / `MetaTable` / `MetaTableLeftJoin` 的 `underlines` → `columns` | 完成 |

> B1 带来一条新约束：**实体字段类型必须落在 `ValueKind` 的 5 种之内**，否则 `MetaParser` 解析即抛 `IllegalArgumentException`。
> 新增 `BigDecimal` / `Date` / `byte[]` 等字段前，必须先扩展 `ValueKind`。

### C 批 · 残留与拼写（已于 0.8.4 完成）

| 条目 | 内容 | 状态 |
|---|---|---|
| C1 | `QueryCondition.countRequired()` → `isCounted()` | 完成 |
| C2 | `ResponseConvertor` / `ErrorConvertor` → `Converter` | 完成 |
| C3 | `RequestGetter` 业务零调用 → 删除 | 完成 |
| C4 | `ValueOperator.opt()` → jdbc 侧 `OperatorSql` 映射 | 完成 |
| C5 | 删除 `ValueKind.ofName(String)`，关闭「字符串类型名 → 枚举」的后门 | 完成 |
| C6 | 删除 `RequestParser.counted(request)`（零调用，且默认值与 `pager()` 相反的第二个入口） | 完成 |

### D 批 · 结构优化（D1 已于 server 2.6.0 完成）

| 条目 | 内容 | 状态 |
|---|---|---|
| D1 | `RequestParser` 401 行 / 26 方法 → 拆 `RequestGetter` / `RequestPager` / `RequestFilter` / `RequestOrder`，门面只留 3 个方法 | 完成 |
| D2 | `ValueOperator.ASC` / `DESC` 已无引用，与 `HttpConstants.SORT_ASC` 语义重复 → 剥离排序方向 | 待办 |
| D3 | `HttpConstants.ORDER_KEY` / `ORDER_DEF` 零引用（0.8.5 已固化在 jar 内） | 待办 |

> 拆后 `web.request` 共 8 个类，按「取值 → 解析 → 装配」单向依赖：
> `RequestParser` → `RequestGetter.map()` → `RequestPager` / `RequestFilter` / `RequestOrder`。
> 其中 `RequestPager` 解析请求分页参数，`QueryPager`（lang）承载分页值，两者不可混用。

### 升级 0.8.5 时业务仓需要跟随的破坏点

| 位置 | 改法 | 数量 |
|---|---|---|
| `HttpConstants.LIMIT_MAX` | → `PageLimits.LIMIT_MAX` | 9 处 |
| `condition.countRequired()` / `isCounted()` | → `condition.counted()` | demo 1 处 |
| `condition.canFilter()` / `canOrder()` | → `filtered()` / `ordered()` | 业务侧按需 |

---

## 五、验收

```bash
bin/naming-check.sh
```

- R1–R5 任一违规 → 退出码 1（必须修）；R6 由评审把关
- A / B / C 批已完成，R1–R5 五条规则均已转为强制；R6 靠评审执行；D 批（结构拆分）不走脚本

规则能被执行，才叫标准。
