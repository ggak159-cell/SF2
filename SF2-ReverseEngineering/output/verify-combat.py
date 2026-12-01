# Ghidra Jython script
targets = [
    "CreateCritical",
    "CreateHeadStrike",
    "CreateFirstStrike",
    "CreateShock"
]

fm = currentProgram.getFunctionManager()
st = currentProgram.getSymbolTable()

print("=== COMBAT FUNCTION VERIFICATION ===")

for target in targets:
    print("\nTARGET:", target)
    symbols = st.getSymbols(target)

    found = False
    for symbol in symbols:
        found = True
        address = symbol.getAddress()
        function = fm.getFunctionAt(address)

        print("Address:", address)
        print("Symbol:", symbol.getName())
        print("Function:", function)

    if not found:
        print("No exact symbol found")
