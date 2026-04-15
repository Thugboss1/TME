// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter.skills;

import de.teamlapen.vampirism.api.entity.player.skills.ISkillManager;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.entity.player.skills.SkillNode;
import de.teamlapen.vampirism.api.entity.player.skills.DefaultSkill;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.player.skills.ActionSkill;
import de.teamlapen.vampirism.player.hunter.actions.HunterActions;
import net.minecraft.entity.SharedMonsterAttributes;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.config.Balance;
import net.minecraftforge.registries.IForgeRegistryEntry;
import de.teamlapen.vampirism.player.skills.VampirismSkill;
import de.teamlapen.vampirism.api.VReference;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class HunterSkills
{
    public static final ISkill double_crossbow;
    public static final ISkill weapon_table;
    public static final ISkill enhanced_crossbow;
    public static final ISkill enhanced_armor;
    public static final ISkill enhanced_weapons;
    public static final ISkill tech_weapons;
    public static final ISkill stake1;
    public static final ISkill stake2;
    public static final ISkill blood_potion_table;
    public static final ISkill blood_potion_less_bad;
    public static final ISkill blood_potion_good_or_bad;
    public static final ISkill blood_potion_identify_some;
    public static final ISkill blood_potion_category_hint;
    public static final ISkill blood_potion_less_bad_2;
    public static final ISkill blood_potion_faster_crafting;
    public static final ISkill blood_potion_portable_crafting;
    public static final ISkill blood_potion_duration;
    public static final ISkill basic_alchemy;
    public static final ISkill garlic_beacon;
    public static final ISkill holy_water_enhanced;
    public static final ISkill purified_garlic;
    public static final ISkill garlic_beacon_improved;
    public static final ISkill hunter_attack_speed;
    public static final ISkill hunter_advanced_attack_speed;
    public static final ISkill hunter_disguise;
    public static final ISkill hunter_awareness;
    
    public static void registerHunterSkills(final IForgeRegistry<ISkill> registry) {
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill(VReference.HUNTER_FACTION.getKey(), 0, 32, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("double_crossbow", 192, 32, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("weapon_table", 48, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("enhanced_crossbow", 208, 32, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("enhanced_armor", 0, 48, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("enhanced_weapons", 16, 48, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("tech_weapons", 240, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("stake1", 16, 32, false) {
            @Override
            public String getLocalizedDescription() {
                String desc = UtilLib.translateFormatted("text.vampirism.skill.stake1.desc", (int)(Balance.hps.INSTANT_KILL_SKILL_1_MAX_HEALTH_PERC * 100.0));
                if (Balance.hps.INSTANT_KILL_SKILL_1_FROM_BEHIND) {
                    desc = desc + " " + UtilLib.translate("text.vampirism.from_behind");
                }
                return desc;
            }
        });
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("stake2", 224, 32, false) {
            @Override
            public String getLocalizedDescription() {
                String desc = null;
                if (Balance.hps.INSTANT_KILL_SKILL_2_ONLY_NPC) {
                    desc = UtilLib.translateFormatted("text.vampirism.skill.stake2.desc_npc", Balance.hps.INSTANT_KILL_SKILL_2_MAX_HEALTH);
                }
                else {
                    desc = UtilLib.translateFormatted("text.vampirism.skill.stake2.desc_all", Balance.hps.INSTANT_KILL_SKILL_2_MAX_HEALTH);
                }
                return desc;
            }
        });
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_table", 64, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_less_bad", 80, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_good_or_bad", 96, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_identify_some", 112, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_category_hint", 128, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_less_bad_2", 80, 32, true) {
            @Override
            public String getLocalizedDescription() {
                return UtilLib.translate("text.vampirism.skill.blood_potion_less_bad.desc");
            }
            
            @Override
            public String getUnlocalizedName() {
                return "text.vampirism.skill.blood_potion_less_bad";
            }
        });
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_faster_crafting", 144, 32, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_portable_crafting", 176, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("blood_potion_duration", 160, 32, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("basic_alchemy", 32, 48, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("garlic_beacon", 48, 48, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("holy_water_enhanced", 80, 48, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("purified_garlic", 64, 48, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleHunterSkill("garlic_beacon_improved", 96, 48, true));
        final DefaultSkill<IHunterPlayer> attackSpeed = new VampirismSkill.SimpleHunterSkill("hunter_attack_speed", 32, 32, false);
        attackSpeed.registerAttributeModifier(SharedMonsterAttributes.field_188790_f, "8dd2f8cc-6ae1-4db1-9e14-96b4c74d7bf2", Balance.hps.SMALL_ATTACK_SPEED_MODIFIER, 2);
        registry.register((IForgeRegistryEntry)attackSpeed);
        registry.register((IForgeRegistryEntry)new ActionSkill<IHunterPlayer>("hunter_disguise", HunterActions.disguise_hunter) {
            @Override
            public String getLocalizedDescription() {
                return UtilLib.translate("text.vampirism.skill.disguise_hunter.desc");
            }
        });
        registry.register((IForgeRegistryEntry)new ActionSkill(new ResourceLocation("vampirism", "hunter_awareness"), HunterActions.awareness_hunter));
        final DefaultSkill<IHunterPlayer> advancedAttackSpeed = new VampirismSkill.SimpleHunterSkill("hunter_advanced_attack_speed", 32, 32, false);
        advancedAttackSpeed.registerAttributeModifier(SharedMonsterAttributes.field_188790_f, "d9311f44-a4ba-4ef4-83f2-9274ae1a827e", Balance.hps.MAJOR_ATTACK_SPEED_MODIFIER, 2);
        registry.register((IForgeRegistryEntry)advancedAttackSpeed);
    }
    
    public static void buildSkillTree(final SkillNode root) {
        final ISkillManager skillManager = VampirismAPI.skillManager();
        final SkillNode skill2 = skillManager.createSkillNode(root, HunterSkills.stake1);
        final SkillNode skill3 = skillManager.createSkillNode(skill2, HunterSkills.hunter_attack_speed);
        final SkillNode skill4 = skillManager.createSkillNode(skill3, HunterSkills.hunter_disguise);
        registerAlchemy(skillManager, skill4);
        registerBloodAlchemy(skillManager, skill4);
        registerWeaponSkills(skillManager, skill4);
    }
    
    private static void registerWeaponSkills(final ISkillManager skillManager, final SkillNode root) {
        final SkillNode skill5 = skillManager.createSkillNode(root, HunterSkills.weapon_table);
        final SkillNode skill6 = skillManager.createSkillNode(skill5, HunterSkills.hunter_advanced_attack_speed, HunterSkills.double_crossbow);
        final SkillNode skill7 = skillManager.createSkillNode(skill6, HunterSkills.enhanced_weapons, HunterSkills.enhanced_crossbow);
        final SkillNode skill8 = skillManager.createSkillNode(skill7, HunterSkills.enhanced_armor);
        final SkillNode skill9 = skillManager.createSkillNode(skill8, HunterSkills.tech_weapons);
        final SkillNode skill10 = skillManager.createSkillNode(skill9, HunterSkills.stake2);
    }
    
    private static void registerAlchemy(final ISkillManager skillManager, final SkillNode root) {
        final SkillNode skill5 = skillManager.createSkillNode(root, HunterSkills.basic_alchemy);
        final SkillNode skill6 = skillManager.createSkillNode(skill5, HunterSkills.garlic_beacon);
        final SkillNode skill7 = skillManager.createSkillNode(skill6, HunterSkills.purified_garlic, HunterSkills.holy_water_enhanced);
        final SkillNode skill8 = skillManager.createSkillNode(skill7, HunterSkills.garlic_beacon_improved);
        final SkillNode skill9 = skillManager.createSkillNode(skill8, HunterSkills.hunter_awareness);
    }
    
    private static void registerBloodAlchemy(final ISkillManager skillManager, final SkillNode root) {
        final SkillNode skill5 = skillManager.createSkillNode(root, HunterSkills.blood_potion_table);
        final SkillNode skill6 = skillManager.createSkillNode(skill5, HunterSkills.blood_potion_less_bad, HunterSkills.blood_potion_good_or_bad);
        final SkillNode skill7 = skillManager.createSkillNode(skill6, HunterSkills.blood_potion_faster_crafting, HunterSkills.blood_potion_category_hint);
        final SkillNode skill8 = skillManager.createSkillNode(skill7, HunterSkills.blood_potion_duration);
        final SkillNode skill9 = skillManager.createSkillNode(skill8, HunterSkills.blood_potion_portable_crafting);
        final SkillNode skill10 = skillManager.createSkillNode(skill9, HunterSkills.blood_potion_less_bad_2, HunterSkills.blood_potion_identify_some);
    }
    
    static {
        double_crossbow = UtilLib.getNull();
        weapon_table = UtilLib.getNull();
        enhanced_crossbow = UtilLib.getNull();
        enhanced_armor = UtilLib.getNull();
        enhanced_weapons = UtilLib.getNull();
        tech_weapons = UtilLib.getNull();
        stake1 = UtilLib.getNull();
        stake2 = UtilLib.getNull();
        blood_potion_table = UtilLib.getNull();
        blood_potion_less_bad = UtilLib.getNull();
        blood_potion_good_or_bad = UtilLib.getNull();
        blood_potion_identify_some = UtilLib.getNull();
        blood_potion_category_hint = UtilLib.getNull();
        blood_potion_less_bad_2 = UtilLib.getNull();
        blood_potion_faster_crafting = UtilLib.getNull();
        blood_potion_portable_crafting = UtilLib.getNull();
        blood_potion_duration = UtilLib.getNull();
        basic_alchemy = UtilLib.getNull();
        garlic_beacon = UtilLib.getNull();
        holy_water_enhanced = UtilLib.getNull();
        purified_garlic = UtilLib.getNull();
        garlic_beacon_improved = UtilLib.getNull();
        hunter_attack_speed = UtilLib.getNull();
        hunter_advanced_attack_speed = UtilLib.getNull();
        hunter_disguise = UtilLib.getNull();
        hunter_awareness = UtilLib.getNull();
    }
}
