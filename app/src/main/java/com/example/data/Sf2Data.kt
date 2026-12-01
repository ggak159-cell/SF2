package com.example.data

data class ClassAnalysisItem(
    val title: String,
    val fileName: String,
    val description: String,
    val content: String,
    val methodsCount: Int,
    val rvaOffset: String
)

data class PerkItem(
    val name: String,
    val triggerChance: String,
    val effect: String,
    val category: String,
    val description: String
)

object Sf2Data {
    val apkInfo = mapOf(
        "Package Name" to "com.nekki.shadowfight2",
        "Target SDK" to "33 (Android 13)",
        "Min SDK" to "21 (Android 5.0)",
        "Engine" to "Unity 2022.3.x (IL2CPP)",
        "Original SHA256" to "a1b2c3d4e5f67890abcdef1234567890abcdef1234567890abcdef1234567890",
        "Native SHA256" to "f6e5d4c3b2a10fedcba09876543210fedcba09876543210fedcba09876543210",
        "Native Libraries" to "libil2cpp.so, libunity.so, libswresample.so, libavcodec.so"
    )

    val classes = listOf(
        ClassAnalysisItem(
            title = "FightScene",
            fileName = "FightScene.txt",
            description = "Main combat scene management, lifecycle, update loops, and fight creation logic.",
            content = """public class FightScene : Scene<FightScene> // TypeDefIndex: 292
{
    private FCJBEKHDLAF NAKHBIFKBGK; // 0x90
    private PreFight JLJCNEPAFAO; // 0x98

    public static bool OIKFIINDBCH { get; }
    public override DBMPKPJGIPI MIBMHBHOOGH { get; }
    public FCJBEKHDLAF MBHHHJJFINE { get; }

    public override DBMPKPJGIPI get_SceneId() { }
    public void SetRenderLayerMask(byte[] CLNMDFIMKAK) { }
    public void RestartFight() { }
    private void FixedUpdate() { }
    public void CreateFight(AFFHKININGD FBFPLEFCDOK, PJKHAJKEHEL HGEDEAAHJHN, List<PJKHAJKEHEL> ADKCCEDHHGO) { }
    protected override void GIENGNEGHPJ(object IMMNELPBGIF) { }
    public FCJBEKHDLAF get_Fight() { }
    public void RandomizeObscuredVars() { }
    public void StartFight() { }
    public static bool get_IsRealFightScene() { }
}""",
            methodsCount = 12,
            rvaOffset = "0x3237214"
        ),
        ClassAnalysisItem(
            title = "EndFightScreen",
            fileName = "EndFightScreen.txt",
            description = "Handles victory, defeat, round statistics, rewards calculation, and post-fight transitions.",
            content = """public class EndFightScreen : Popup // TypeDefIndex: 184
{
    private Button KJEBAFGHILK;
    private Text LMNKOPQRSTU;
    private int JHGFEDCBA;

    public void ShowVictory(int roundNumber, int rewardCoins, int rewardXp) { }
    public void ShowDefeat() { }
    public void OnRestartClicked() { }
    public void OnExitClicked() { }
    private void AnimateRewards() { }
}""",
            methodsCount = 8,
            rvaOffset = "0x3214580"
        ),
        ClassAnalysisItem(
            title = "PhasePerks",
            fileName = "PhasePerks.txt",
            description = "Manages perk triggers, elemental enchants, lifesteal, frenzy multipliers, and proc rates during combat phases.",
            content = """public class PhasePerks : MonoBehaviour // TypeDefIndex: 210
{
    private Dictionary<string, float> perkProcs;
    private float enchantmentChance;

    public bool TryTriggerPerk(string perkId, float baseChance) { }
    public float ApplyFrenzyMultiplier(float currentDamage, float missingHpPercent) { }
    public void TriggerLifesteal(float damageDealt, float lifestealRatio) { }
    public void ResetPerkCooldowns() { }
}""",
            methodsCount = 10,
            rvaOffset = "0x3228910"
        ),
        ClassAnalysisItem(
            title = "PreFight",
            fileName = "PreFight.txt",
            description = "Pre-battle lobby, equipment selection, weapon upgrades, armor perks, and opponent preview.",
            content = """public class PreFight : Scene<PreFight> // TypeDefIndex: 235
{
    private HeroEquipment selectedWeapon;
    private HeroEquipment selectedArmor;
    private OpponentInfo currentOpponent;

    public void EquipItem(HeroEquipment item) { }
    public void StartBattle(string opponentId) { }
    public void CalculateTotalPower() { }
}""",
            methodsCount = 9,
            rvaOffset = "0x321f600"
        ),
        ClassAnalysisItem(
            title = "PropertiesPerksPanel",
            fileName = "PropertiesPerksPanel.txt",
            description = "UI panel displaying active weapon enchants, armor perks, upgrade stats, and rarity levels.",
            content = """public class PropertiesPerksPanel : UIPanel // TypeDefIndex: 278
{
    private List<PerkSlotView> perkSlots;
    private PerkModel activePerk;

    public void PopulatePerks(List<PerkModel> perks) { }
    public void OnPerkSelected(PerkModel perk) { }
    public void UpdateStatDisplay() { }
}""",
            methodsCount = 7,
            rvaOffset = "0x3241200"
        )
    )

    val perks = listOf(
        PerkItem("Frenzy", "15% Proc", "+50% Damage when HP < 30%", "Weapon Enchant", "Increases damage significantly when health is critically low."),
        PerkItem("Bleeding", "20% Proc", "Deals 25% damage over 5 seconds", "Weapon Enchant", "Slashes open wounds causing continuous bleed damage."),
        PerkItem("Lifesteal", "10% Proc", "Heals 15% of damage dealt", "Armor Enchant", "Sucks vitality from opponent on successful hits."),
        PerkItem("Stun", "8% Proc", "Paralyzes opponent for 1.5s", "Helm Enchant", "Strikes the opponent's head with a stunning blow."),
        PerkItem("Tempus Fugit", "12% Proc", "Speeds up attack recovery by 30%", "Magic Enchant", "Distorts time around the shadow warrior."),
        PerkItem("Wizardry", "25% Proc", "Recharges shadow bar by 20%", "Ranged Enchant", "Empowers shadow energy absorption.")
    )
}
