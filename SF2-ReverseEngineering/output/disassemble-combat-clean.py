from ghidra.app.cmd.disassemble import DisassembleCommand
from ghidra.app.cmd.function import CreateFunctionCmd

targets = [
    ("CreateHeadStrike", 0x332cc5c),
    ("CreateShock", 0x332ce60),
    ("CreateCritical", 0x332ce98),
    ("CreateFirstStrike", 0x332ced0),
    ("CreateHotGroundTimer", 0x332ce1c)
]

base = currentProgram.getImageBase()
listing = currentProgram.getListing()
fm = currentProgram.getFunctionManager()
refs = currentProgram.getReferenceManager()

print("=== DISASSEMBLY OF COMBAT STRIKE METHODS ===")

for name, offset in targets:
    addr = base.add(offset)
    print("\n" + "="*50)
    print("TARGET: " + name + " (RVA 0x" + hex(offset)[2:] + ") @ " + str(addr))
    
    # Disassemble from entry point
    cmd = DisassembleCommand(addr, None, True)
    cmd.applyTo(currentProgram, monitor)
    
    # Reconstruct function
    fm.removeFunction(addr)
    fcmd = CreateFunctionCmd(addr)
    fcmd.applyTo(currentProgram, monitor)
    
    func = fm.getFunctionAt(addr)
    if func is not None:
        print("Function: " + func.getName())
        print("Body: " + str(func.getBody()))
        print("--- INSTRUCTIONS ---")
        ins_iter = listing.getInstructions(func.getBody(), True)
        while ins_iter.hasNext():
            ins = ins_iter.next()
            print("  " + str(ins.getAddress()) + ": " + str(ins))
    
    print("--- INCOMING REFERENCES ---")
    references = refs.getReferencesTo(addr)
    ref_count = 0
    for ref in references:
        print("  " + str(ref.getFromAddress()) + " -> " + str(ref.getToAddress()) + " (" + str(ref.getReferenceType()) + ")")
        ref_count += 1
    print("Total references: " + str(ref_count))

print("\n=== COMPLETE ===")
