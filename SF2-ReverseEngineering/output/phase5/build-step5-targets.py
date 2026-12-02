import csv
import json
from pathlib import Path

out = Path("/root/SF2-ReverseEngineering/output/phase5")

sources = [
    ("named_handlers.tsv", 0, "named_handler"),
    ("action_enum.tsv", 1, "action_enum"),
    ("rule_enum.tsv", 2, "rule_enum"),
]

methods = {}
for filename, priority, category in sources:
    path = out / filename

    with path.open(encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            rva = int(row["RVA"], 0)
            name = row["Name"]

            key = (rva, name)

            item = {
                "RVA": hex(rva),
                "Name": name,
                "Signature": row["Signature"],
                "Category": category,
                "Priority": priority
            }

            if key not in methods or priority < methods[key]["Priority"]:
                methods[key] = item

selected = sorted(
    methods.values(),
    key=lambda x: (x["Priority"], int(x["RVA"], 0))
)

MAX_TARGETS = 60
selected = selected[:MAX_TARGETS]

target = out / "step5-targets.json"

with target.open("w", encoding="utf-8") as f:
    json.dump(selected, f, indent=2)

print("Selected methods:", len(selected))
print("Maximum:", MAX_TARGETS)
print("Manifest:", target)

for item in selected:
    print(
        item["RVA"],
        item["Category"],
        item["Name"]
    )
