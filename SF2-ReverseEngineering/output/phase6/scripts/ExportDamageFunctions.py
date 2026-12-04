# Ghidra Jython script

from ghidra.app.decompiler import DecompInterface
from ghidra.util.task import ConsoleTaskMonitor

args = getScriptArgs()

if len(args) < 2:
    printerr("Usage: ExportDamageFunctions.py targets.tsv output_dir")
    exit()

target_file = args[0]
output_dir = args[1]

import os
if not os.path.isdir(output_dir):
    os.makedirs(output_dir)

decomp = DecompInterface()
decomp.openProgram(currentProgram)

monitor = ConsoleTaskMonitor()
listing = currentProgram.getListing()

out = open(os.path.join(output_dir, "phase6-native-analysis.txt"), "w")
missing = open(os.path.join(output_dir, "unresolved-addresses.txt"), "w")

seen = set()

def export_function(func, label):
    if func is None:
        return

    entry = func.getEntryPoint()
    key = str(entry)

    if key in seen:
        return

    seen.add(key)

    out.write("\n\n" + "=" * 90 + "\n")
    out.write(label + "\n")
    out.write("FUNCTION: " + func.getName() + "\n")
    out.write("ENTRY: " + key + "\n")
    out.write("SIGNATURE: " + str(func.getSignature()) + "\n")
    out.write("=" * 90 + "\n")

    instructions = listing.getInstructions(func.getBody(), True)

    for ins in instructions:
        out.write(
            str(ins.getAddress()) + "  " +
            str(ins.getMnemonicString()) + "  " +
            str(ins) + "\n"
        )

    result = decomp.decompileFunction(func, 90, monitor)

    out.write("\n--- DECOMPILER OUTPUT ---\n")

    if result.decompileCompleted():
        out.write(str(result.getDecompiledFunction().getC()))
    else:
        out.write("DECOMPILATION FAILED: " + str(result.getErrorMessage()))

    out.write("\n")

# Read metadata targets
with open(target_file, "r") as f:
    lines = f.readlines()

for line in lines[1:]:
    parts = line.rstrip("\n").split("\t")

    if len(parts) < 2:
        continue

    raw_address = parts[0]
    name = parts[1]

    try:
        numeric_address = long(raw_address, 0)
        addr = toAddr(numeric_address)
    except:
        missing.write(raw_address + "\t" + name + "\tINVALID ADDRESS\n")
        continue

    func = getFunctionAt(addr)

    if func is None:
        func = getFunctionContaining(addr)

    if func is None:
        missing.write(
            raw_address + "\t" + name +
            "\tNO FUNCTION AT METADATA ADDRESS: " + str(addr) + "\n"
        )
        continue

    export_function(func, "METADATA TARGET: " + name)

    # Export direct callers of this function
    refs = getReferencesTo(func.getEntryPoint())

    for ref in refs:
        if not ref.getReferenceType().isCall():
            continue

        caller = getFunctionContaining(ref.getFromAddress())

        if caller is not None:
            export_function(caller, "DIRECT CALLER OF: " + name)

out.close()
missing.close()
decomp.dispose()

print("Exported functions:", len(seen))
print("Output:", output_dir)
