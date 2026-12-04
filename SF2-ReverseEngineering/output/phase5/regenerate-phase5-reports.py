# Ghidra Jython 2.x script
import json
import os

from ghidra.app.cmd.disassemble import DisassembleCommand
from ghidra.app.cmd.function import CreateFunctionCmd
from ghidra.program.model.symbol import SourceType

args = getScriptArgs()
if len(args) < 2:
    raise Exception("Usage: script targets.json output_directory")

targets_path = args[0]
out_dir = args[1]

with open(targets_path, "r") as f:
    targets = json.load(f)

if not os.path.isdir(out_dir):
    os.makedirs(out_dir)

base = currentProgram.getImageBase()
fm = currentProgram.getFunctionManager()
listing = currentProgram.getListing()
refs = currentProgram.getReferenceManager()

fp_prefixes = (
    "fadd", "fsub", "fmul", "fdiv",
    "fmadd", "fmsub", "fnmadd", "fnmsub",
    "fmla", "fmls", "fmax", "fmin",
    "fcmp", "fcmpe", "fcvt", "fmov",
    "fabs", "fneg", "fsqrt", "frint",
    "scvtf", "ucvtf", "fcvtzs", "fcvtzu"
)

fp_lines = []
branch_lines = []
found = 0
missing = 0
total_instructions = 0
fp_count = 0
branch_count = 0
call_count = 0

fp_lines.append("=== PHASE 5: FLOATING-POINT OPERATIONS ===")
branch_lines.append("=== PHASE 5: BRANCH AND CALL OPERATIONS ===")

fp_lines.append("Program: " + currentProgram.getName())
branch_lines.append("Program: " + currentProgram.getName())

for target in targets:
    name = target.get("Name", "UNKNOWN")
    rva = int(target["RVA"], 0)
    addr = base.add(rva)

    function = fm.getFunctionAt(addr)

    if function is None or listing.getInstructionAt(addr) is None:
        try:
            old_name = function.getName() if function is not None else None
            if function is not None:
                fm.removeFunction(addr)
            DisassembleCommand(addr, None, True).applyTo(currentProgram, monitor)
            CreateFunctionCmd(addr).applyTo(currentProgram, monitor)
            function = fm.getFunctionAt(addr)
            if function is not None and old_name:
                function.setName(old_name, SourceType.USER_DEFINED)
        except Exception as e:
            print("Disassembly error for %s: %s" % (name, str(e)))

    if function is None and listing.getInstructionAt(addr) is None:
        missing += 1
        fp_lines.append("\nMISSING FUNCTION: %s RVA=%s" % (name, hex(rva)))
        branch_lines.append("\nMISSING FUNCTION: %s RVA=%s" % (name, hex(rva)))
        continue

    found += 1
    body = function.getBody() if function is not None else None

    fp_lines.append("\n--- TARGET: %s | RVA: %s ---" % (name, hex(rva)))
    branch_lines.append("\n--- TARGET: %s | RVA: %s ---" % (name, hex(rva)))

    iterator = listing.getInstructions(body, True) if body is not None else listing.getInstructions(addr, True)
    target_ins = 0

    while iterator.hasNext() and target_ins < 100:
        ins = iterator.next()
        if body is not None and not body.contains(ins.getAddress()):
            break
        target_ins += 1
        total_instructions += 1

        mnemonic = ins.getMnemonicString().lower()
        address = str(ins.getAddress())
        text = str(ins)

        is_fp = False
        for prefix in fp_prefixes:
            if mnemonic.startswith(prefix):
                is_fp = True
                break

        if is_fp:
            fp_count += 1
            fp_lines.append("%s  %s" % (address, text))

        flow = ins.getFlowType()

        if flow.isJump() or flow.isCall():
            branch_lines.append(
                "%s  [%s]  %s" % (address, str(flow), text)
            )

            if flow.isCall():
                call_count += 1
            else:
                branch_count += 1

    fp_lines.append("Instruction count: %d" % target_ins)
    branch_lines.append("Instruction count: %d" % target_ins)

fp_lines.append("\n=== SUMMARY ===")
fp_lines.append("Targets: %d" % len(targets))
fp_lines.append("Functions found: %d" % found)
fp_lines.append("Functions missing: %d" % missing)
fp_lines.append("Instructions scanned: %d" % total_instructions)
fp_lines.append("Floating-point instructions: %d" % fp_count)

branch_lines.append("\n=== SUMMARY ===")
branch_lines.append("Targets: %d" % len(targets))
branch_lines.append("Functions found: %d" % found)
branch_lines.append("Functions missing: %d" % missing)
branch_lines.append("Instructions scanned: %d" % total_instructions)
branch_lines.append("Branch instructions: %d" % branch_count)
branch_lines.append("Call instructions: %d" % call_count)

fp_path = os.path.join(out_dir, "floating-point-operations.txt")
branch_path = os.path.join(out_dir, "branch-and-call-operations.txt")

with open(fp_path, "w") as f:
    f.write("\n".join(fp_lines))

with open(branch_path, "w") as f:
    f.write("\n".join(branch_lines))

print("=== PHASE 5 REPORT GENERATION COMPLETE ===")
print("Targets:", len(targets))
print("Functions found:", found)
print("Functions missing:", missing)
print("Instructions scanned:", total_instructions)
print("Floating-point instructions:", fp_count)
print("Branches:", branch_count)
print("Calls:", call_count)
print("Output:", fp_path)
print("Output:", branch_path)
