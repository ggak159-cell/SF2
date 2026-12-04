import json
import re

src = "/root/SF2-ReverseEngineering/output/phase6/reports/damage-method-candidates.jsonl"
dst = "/root/SF2-ReverseEngineering/output/phase6/reports/phase6-targets.tsv"

weights = {
    "damage": 10,
    "critical": 9,
    "crit": 8,
    "health": 8,
    "hit": 7,
    "life": 6,
    "modifier": 6,
    "attack": 5,
    "fight": 4,
    "perk": 3,
    "combo": 3,
    "rule": 3,
    "enchant": 3,
    "impulse": 3,
    "cooldown": 2
}

items = []

with open(src) as f:
    for line in f:
        m = json.loads(line)
        name = str(m.get("Name", ""))
        sig = str(m.get("Signature", ""))
        address = m.get("Address")

        if address is None:
            continue

        text = (name + " " + sig).lower()
        score = sum(w for k, w in weights.items() if k in text)

        if score:
            items.append((score, str(address), name, sig))

items.sort(key=lambda x: (-x[0], x[2]))

with open(dst, "w") as f:
    f.write("Address\tName\tSignature\tScore\n")
    for score, address, name, sig in items[:150]:
        f.write(
            address + "\t" +
            name.replace("\t", " ") + "\t" +
            sig.replace("\t", " ") + "\t" +
            str(score) + "\n"
        )

print("Selected:", min(150, len(items)))
print("Saved:", dst)
