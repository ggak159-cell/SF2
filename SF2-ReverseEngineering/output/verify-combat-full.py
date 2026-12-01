# Ghidra Jython script
targets = [
    ("CreateCritical", 0x332ce98, "Nekki.SF2.GUI.Fight.ComboModel$$CreateCritical"),
    ("CreateHeadStrike", 0x332cc5c, "Nekki.SF2.GUI.Fight.ComboModel$$CreateHeadStrike"),
    ("CreateFirstStrike", 0x332ced0, "Nekki.SF2.GUI.Fight.ComboModel$$CreateFirstStrike"),
    ("CreateShock", 0x332ce60, "Nekki.SF2.GUI.Fight.ComboModel$$CreateShock")
]

fm = currentProgram.getFunctionManager()
st = currentProgram.getSymbolTable()
base = currentProgram.getImageBase()

print("=== COMBAT FUNCTION VERIFICATION (FULL SYMBOL & ADDRESS) ===")

for short_name, offset, full_name in targets:
    print("\nTARGET: " + short_name)
    addr = base.add(offset)
    func = fm.getFunctionAt(addr)
    syms_at_addr = st.getSymbols(addr)
    sym_names = [s.getName() for s in syms_at_addr]
    
    print("Expected Address: " + str(addr))
    print("Symbols at Address: " + str(sym_names))
    print("Function at Address: " + str(func))
    if func is not None:
        print("Function Name: " + func.getName())
        print("Function Signature: " + str(func.getSignature()))
