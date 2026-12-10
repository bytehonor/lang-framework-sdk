#!/usr/bin/env bash
#
# 命名规范检查（规则见 NAMING.md）
#
# 用法：bin/naming-check.sh
# 默认检查本仓 + 同级目录下的 jdbc-repository-sdk / server-framework-sdk。
#
# 退出码：0 通过（可含告警）；1 存在必须修复的违规。
#
set -uo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

REPOS=(
  "$ROOT"
  "$ROOT/../jdbc-repository-sdk"
  "$ROOT/../server-framework-sdk"
)

FAILED=0
WARNED=0

section() {
  printf '\n== %s\n' "$1"
}

fail() {
  printf 'FAIL  %s\n' "$1"
  FAILED=1
}

warn() {
  printf 'WARN  %s\n' "$1"
  WARNED=1
}

# 在三个仓的 src 下检索，跳过不存在目录
scan() {
  local pattern="$1"
  local dir
  for dir in "${REPOS[@]}"; do
    [ -d "$dir/src" ] || continue
    grep -rn --include=*.java "$pattern" "$dir/src" 2>/dev/null
  done
}

section "R1 列名不得叫 underline"
HITS="$(scan 'getUnderline()')"
if [ -n "$HITS" ]; then
  echo "$HITS"
  fail "存在 getUnderline()，列名访问器应统一为 getColumn()"
else
  echo "OK"
fi

section "R2 列名不得叫 key（仅查 meta/model/query/request 包）"
# 只在这些包内检查：JSON 节点、Map.Entry、Spring KeyHolder 的 getKey 均为合法用法
HITS="$(scan '\.getKey()' | grep -E '/(meta|model|query|request)/' | grep -v -E 'Entry|holder|entry|item')"
if [ -n "$HITS" ]; then
  echo "$HITS"
  fail "存在 getKey() 用于列名，应改为 getColumn()"
else
  echo "OK"
fi

section "R3 type 不得承载类型名"
HITS="$(scan 'private String type;\|public String getType()')"
if [ -n "$HITS" ]; then
  echo "$HITS"
  fail "存在 String type / getType()，应改为 ValueKind"
else
  echo "OK"
fi

section "R4 拼写统一 Converter"
HITS=""
for dir in "${REPOS[@]}"; do
  [ -d "$dir/src" ] || continue
  FOUND="$(grep -rln --include=*.java 'Convertor' "$dir/src" 2>/dev/null)"
  [ -n "$FOUND" ] && HITS="${HITS}${FOUND}"$'\n'
done
if [ -n "$HITS" ]; then
  echo "$HITS"
  fail "存在 Convertor 拼写，应统一为 Converter"
else
  echo "OK"
fi

section "R5 布尔访问器统一过去分词"
HITS="$(scan 'public boolean \(isFiltered\|isOrdered\|isCounted\|canFilter\|canOrder\)()')"
if [ -n "$HITS" ]; then
  echo "$HITS"
  fail "存在 isFiltered/isOrdered/isCounted/canFilter/canOrder，应统一为 filtered()/ordered()/counted()"
else
  echo "OK"
fi

printf '\n== 结果\n'
if [ "$FAILED" -ne 0 ]; then
  echo "存在必须修复的命名违规"
  exit 1
fi
if [ "$WARNED" -ne 0 ]; then
  echo "通过（存在待修告警）"
  exit 0
fi
echo "全部通过"
exit 0
