namespace SF2Reconstruction.Combat
{
    // Values recovered from managed metadata.
    public enum CombatAction
    {
        ModifyHealthChange = 13,
        LifeSteal = 15,
        ChangeAddDamageValue = 23
    }

    public enum FightEvent
    {
        HitPreCritical = 5,
        HitPostCritical = 6,
        PostHit = 7
    }

    public sealed class DamageContext
    {
        // Provisional fields.
        // Confirm actual field names and numeric types from native evidence.

        public float BaseDamage { get; set; }

        public float AdditiveDamage { get; set; }

        public float DamageFactor { get; set; }

        public bool IsCritical { get; set; }
    }

    public sealed class DamageResult
    {
        public float CalculatedDamage { get; set; }

        public float AppliedHealthChange { get; set; }

        public float LifeStealAmount { get; set; }
    }
}
