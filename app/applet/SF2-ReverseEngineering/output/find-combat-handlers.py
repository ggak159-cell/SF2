import json

path = "/app/applet/SF2-ReverseEngineering/output/il2cpp-dump/script.json"

with open(path, encoding="utf-8") as f:
    data = json.load(f)

methods = data.get("ScriptMethod", [])

types = [
    "NGOAAMJBCGI",
    "AJEILKOPHHM",
    "ECENNHNBAME"
]

keywords = [
    "damage", "health", "strike", "hit",
    "attack", "defense", "fight", "battle",
    "action", "apply", "process", "execute"
]

results = []

for m in methods:
    name = m.get("Name", "")
    sig = m.get("Signature", "")

    type_match = any(t in sig for t in types)
    name_match = any(k in name.lower() for k in keywords)

    if type_match or name_match:
        if "Nekki.SF2.GUI" in name:
            continue

        results.append(m)

results.sort(key=lambda x: x.get("Address", 0))

out = "/app/applet/SF2-ReverseEngineering/output/combat-handler-candidates.txt"

with open(out, "w", encoding="utf-8") as f:
    for m in results:
        f.write(
            f'{m.get("Address", 0):#010x} | '
            f'{m.get("Name", "")}\n'
            f'    {m.get("Signature", "")}\n\n'
        )

print("Total methods:", len(methods))
print("Handler candidates:", len(results))
print("Output:", out)

for m in results[:80]:
    print(hex(m.get("Address", 0)), m.get("Name", ""))
