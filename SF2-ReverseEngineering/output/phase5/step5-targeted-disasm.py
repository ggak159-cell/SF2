# Ghidra Jython script

import json

from ghidra.app.cmd.disassemble import DisassembleCommand

args = getScriptArgs()

if len(args) < 1:
    raise Exception("Missing targets JSON")

with open(args[0], "r") as f:
    targets = json.load(f)

fm = currentProgram.getFunctionManager()
listing = currentProgram.getListing()
refs = currentProgram.getReferenceManager()
symbols = currentProgram.getSymbolTable()

base = currentProgram.getImageBase()

print("=== STEP 5 COMBAT DISASSEMBLY ===")
print("Image Base:", base)
print("Target count:", len(targets))

for target in targets:

    rva = int(target["RVA"], 0)
    name = target["Name"]

    addr = base.add(rva)

    print("\n================================")
    print("TARGET:", name)
    print("RVA:", hex(rva))
    print("GHIDRA ADDRESS:", addr)
    print("CATEGORY:", target["Category"])

    function = fm.getFunctionAt(addr)

    if function is None:
        cmd = DisassembleCommand(addr, None, True)
        success = cmd.applyTo(currentProgram, monitor)

        print("Disassembly result:", success)
        function = fm.getFunctionAt(addr)

    if function is None:
        print("FUNCTION NOT DEFINED")
        continue

    print("FUNCTION:", function.getName())
    print("BODY:", function.getBody())

    iterator = listing.getInstructions(
        function.getBody(), True
    )

    instruction_count = 0
    outgoing_calls = set()

    while iterator.hasNext() and instruction_count < 45:

        instruction = iterator.next()

        print(
            "INS:",
            instruction.getAddress(),
            instruction
        )

        for ref in refs.getReferencesFrom(
            instruction.getAddress()
        ):
            if ref.getReferenceType().isCall():

                destination = ref.getToAddress()
                symbol = symbols.getPrimarySymbol(destination)

                symbol_name = (
                    symbol.getName() if symbol is not None
                    else "UNKNOWN"
                )

                outgoing_calls.add(
                    (str(destination), symbol_name)
                )

        instruction_count += 1

    print("INSTRUCTION COUNT:", instruction_count)

    print("--- OUTGOING CALLS ---")

    for destination, symbol_name in sorted(outgoing_calls):
        print("CALL:", destination, symbol_name)

    print("OUTGOING CALL COUNT:", len(outgoing_calls))

    print("--- AVAILABLE INCOMING REFERENCES ---")

    incoming = refs.getReferencesTo(addr)
    incoming_count = 0

    for ref in incoming:
        print(
            "INCOMING:",
            ref.getFromAddress(),
            "->",
            ref.getToAddress(),
            ref.getReferenceType()
        )
        incoming_count += 1

    print("INCOMING COUNT:", incoming_count)

print("\n=== STEP 5 COMPLETE ===")
