using System;

namespace SF2Reconstruction.Combat
{
    public sealed class DamageCalculator
    {
        public DamageResult Calculate(DamageContext context)
        {
            if (context == null)
                throw new ArgumentNullException(nameof(context));

            // TODO 1: Recover base damage calculation.
            // TODO 2: Recover additive damage modifier behavior.
            // TODO 3: Recover RuleDamageFactor behavior.
            // TODO 4: Recover critical-hit calculation and order.
            // TODO 5: Recover rounding and clamping behavior.
            // TODO 6: Recover health mutation behavior.
            // TODO 7: Recover life-steal behavior.

            // Do not insert guessed formulas here.
            throw new NotImplementedException(
                "Damage formula has not yet been reconstructed."
            );
        }
    }
}
