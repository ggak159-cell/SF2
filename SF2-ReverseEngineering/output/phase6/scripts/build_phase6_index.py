import json
import os
import re

ROOT = "/root/SF2-ReverseEngineering"
DUMP = ROOT + "/output/il2cpp-dump"
OUT = ROOT + "/output/phase6/reports"

os.makedirs(OUT, exist_ok=True)

keywords = re.compile(
    r"damage|health|critical|crit|hit|attack|modifier|"
    r"fight|rule|perk|combo|enchant|life.?steal|"
    r"impulse|cooldown|regeneration|combat",
    re.I
)

path = DUMP + "/script.json"

with open(path, "r") as f:
    data = json.load(f)

methods = data.get("ScriptMethod", [])

print("ScriptMethod count:", len(methods))

with open(OUT + "/damage-method-candidates.jsonl", "w") as jf, \
     open(OUT + "/damage-method-candidates.tsv", "w") as tf:

    tf.write("Address\tName\tSignature\tType\n")

    count = 0

    for method in methods:
        name = str(method.get("Name", ""))
        signature = str(method.get("Signature", ""))
        address = str(method.get("Address", ""))
        mtype = str(method.get("Type", ""))

        searchable = name + " " + signature

        if keywords.search(searchable):
            jf.write(json.dumps(method) + "\n")
            tf.write(
                address + "\t" +
                name.replace("\t", " ") + "\t" +
                signature.replace("\t", " ") + "\t" +
                mtype + "\n"
            )
            count += 1

print("Candidates:", count)
print("Output:", OUT)
