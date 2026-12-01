# Ghidra Jython script
from ghidra.app.cmd.disassemble import DisassembleCommand

targets = [
    "CreateHeadStrike",
    "CreateShock",
    "CreateCritical",
    "CreateFirstStrike",
    "CreateHotGroundTimer"
]

fm = currentProgram.getFunctionManager()
st = currentProgram.getSymbolTable()
listing = currentProgram.getListing()
refs = currentProgram.getReferenceManager()

print("=== PROGRAM ADDRESS INFORMATION ===")
print("Image Base:", currentProgram.getImageBase())

all_symbols = st.getAllSymbols(True)

for target in targets:
    print("\n\n========================================")
    print("TARGET:", target)

    matches = []
    all_symbols = st.getAllSymbols(True)

    while all_symbols.hasNext():
        symbol = all_symbols.next()
        if symbol.getName().endswith("$$" + target):
            matches.append(symbol)

    if not matches:
        print("SYMBOL NOT FOUND")
        continue

    for symbol in matches:
        addr = symbol.getAddress()
        print("\nSymbol:", symbol.getName())
        print("Address:", addr)
        print("Offset from image base:",
              currentProgram.getImageBase().subtract(addr) * -1)

        function = fm.getFunctionAt(addr)

        if function is None:
            print("Function not defined; attempting disassembly")
            cmd = DisassembleCommand(addr, None, True)
            result = cmd.applyTo(currentProgram, monitor)
            print("Disassembly result:", result)
            function = fm.getFunctionAt(addr)

        if function is None:
            print("FUNCTION NOT AVAILABLE")
            continue

        print("Function:", function.getName())
        print("Body:", function.getBody())

        instructions = listing.getInstructions(function.getBody(), True)
        count = 0

        while instructions.hasNext() and count < 60:
            ins = instructions.next()
            print(ins.getAddress(), ins)
            count += 1

        print("Instructions printed:", count)

        print("--- REFERENCES TO METHOD ENTRY ---")
        references = refs.getReferencesTo(addr)
        ref_count = 0

        for ref in references:
            print(ref.getFromAddress(), "->", ref.getToAddress(),
                  "Type:", ref.getReferenceType())
            ref_count += 1

        print("Reference count:", ref_count)

print("\n=== END ===")
