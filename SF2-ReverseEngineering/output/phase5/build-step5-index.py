import json
import csv
from pathlib import Path

root = Path("/root/SF2-ReverseEngineering")
source = root / "output/il2cpp-dump/script.json"
out = root / "output/phase5"

with source.open(encoding="utf-8") as f:
    data = json.load(f)

methods = data.get("ScriptMethod", [])

special_names = [
    "GNLPNKGBAFL",
    "NHGGBEACKBD",
    "BGHFADDGPAD",
]

groups = {
    "action_enum": [],
    "rule_enum": [],
    "tutorial_action": [],
    "named_handlers": [],
    "combat_keywords": [],
}

keywords = [
    "damage", "health", "strike", "hit", "attack",
    "defense", "fight", "battle", "combat",
    "critical", "multiplier", "weapon", "armor",
]

external_prefixes = (
    "UnityEngine.",
    "Unity.",
    "System.",
    "InControl.",
    "TMPro.",
)

def get_address(value):
    if isinstance(value, str):
        return int(value, 0)
    return int(value or 0)

seen = set()

for m in methods:
    name = m.get("Name", "")
    sig = m.get("Signature", "") or ""
    low_name = name.lower()

    addr = get_address(m.get("Address", 0))
    key = (addr, name)

    if key in seen:
        continue
    seen.add(key)

    external = name.startswith(external_prefixes)

    if "NGOAAMJBCGI" in sig:
        groups["action_enum"].append(m)

    if "AJNNHGGLGIF" in sig:
        groups["rule_enum"].append(m)

    if "AJEILKOPHHM" in sig:
        groups["tutorial_action"].append(m)

    if any(token in name for token in special_names):
        groups["named_handlers"].append(m)

    if (
        not external
        and any(k in low_name for k in keywords)
    ):
        groups["combat_keywords"].append(m)


def write_group(group_name, items):
    path = out / (group_name + ".tsv")

    with path.open("w", newline="", encoding="utf-8") as f:
        writer = csv.writer(f, delimiter="\t")
        writer.writerow(["RVA", "Name", "Signature"])

        for m in sorted(
            items,
            key=lambda x: get_address(x.get("Address", 0))
        ):
            writer.writerow([
                hex(get_address(m.get("Address", 0))),
                m.get("Name", ""),
                (m.get("Signature", "") or "").replace("\n", " ")
            ])

    print(group_name, ":", len(items), "methods")
    print("  ", path)


print("Total methods:", len(methods))
print("\n=== CATEGORY COUNTS ===")

for group, items in groups.items():
    write_group(group, items)

# Core candidates: action/rule enum signatures + explicit handlers.
core = {}

for group in ("action_enum", "rule_enum", "named_handlers"):
    for m in groups[group]:
        addr = get_address(m.get("Address", 0))
        core[(addr, m.get("Name", ""))] = m

core_items = sorted(
    core.values(),
    key=lambda x: get_address(x.get("Address", 0))
)

write_group("core-action-rule-candidates", core_items)

print("\n=== FIRST 60 CORE CANDIDATES ===")

for m in core_items[:60]:
    print(
        hex(get_address(m.get("Address", 0))),
        m.get("Name", "")
    )

print("\n=== INDEX COMPLETE ===")
