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

for name, offset in targets:
    addr = base.add(offset)
    print("\n========================================")
    print("TARGET: " + name + " @ " + str(addr))
    
    # 1. Disassemble from entry point
    cmd = DisassembleCommand(addr, None, True)
    cmd.applyTo(currentProgram, monitor)
    
    # 2. Re-create / recreate function to update its body
    fm.removeFunction(addr)
    fcmd = CreateFunctionCmd(addr)
    fcmd.applyTo(currentProgram, monitor)
    
    func = fm.getFunctionAt(addr)
    if func is not None:
        print("Function: " + func.getName())
        print("Body: " + str(func.getBody()))
        
        ins_iter = listing.getInstructions(func.getBody(), True)
        count = 0
        while ins_iter.hasNext() and count < 30:
            ins = ins_iter.next()
            print(str(ins.getAddress()) + ": " + str(ins))
            count += 1
        print("Total instructions: " + str(count))
    else:
        # Just print instructions starting at addr
        ins = listing.getInstructionAt(addr)
        print("Instruction at addr: " + str(ins))
