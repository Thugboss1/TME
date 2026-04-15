// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.skills;

import net.minecraftforge.event.RegistryEvent;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillManager;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.entity.player.skills.SkillNode;
import de.teamlapen.vampirism.api.entity.player.skills.DefaultSkill;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.SharedMonsterAttributes;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import de.teamlapen.vampirism.player.skills.ActionSkill;
import de.teamlapen.vampirism.player.vampire.actions.VampireActions;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraftforge.registries.IForgeRegistryEntry;
import de.teamlapen.vampirism.player.skills.VampirismSkill;
import de.teamlapen.vampirism.api.VReference;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class VampireSkills
{
    public static final ISkill night_vision;
    public static final ISkill vampire_regeneration;
    public static final ISkill bat;
    public static final ISkill summon_bats;
    public static final ISkill less_sundamage;
    public static final ISkill water_resistance;
    public static final ISkill less_blood_thirst;
    public static final ISkill vampire_disguise;
    public static final ISkill vampire_invisibility;
    public static final ISkill vampire_rage;
    public static final ISkill freeze;
    public static final ISkill sunscreen;
    public static final ISkill vampire_jump;
    public static final ISkill vampire_speed;
    public static final ISkill blood_vision;
    public static final ISkill creeper_avoided;
    public static final ISkill vampire_forest_fog;
    public static final ISkill teleport;
    public static final ISkill blood_charge;
    public static final ISkill sword_finisher;
    public static final ISkill dark_blood_projectile;
    public static final ISkill half_invulnerable;
    public static final ISkill advanced_biter;
    public static final ISkill garlic_blood_vision;
    
    public static void registerVampireSkills(final IForgeRegistry<ISkill> registry) {
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill(VReference.VAMPIRE_FACTION.getKey(), 32, 0, false));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("night_vision", 48, 0, false) {
            @Override
            public String getUnlocalizedName() {
                return "text.vampirism.skill.night_vision";
            }
            
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                player.unUnlockVision(VReference.vision_nightVision);
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                player.unlockVision(VReference.vision_nightVision);
                player.activateVision(VReference.vision_nightVision);
            }
        });
        registry.register((IForgeRegistryEntry)new ActionSkill("vampire_regeneration", VampireActions.regen));
        registry.register((IForgeRegistryEntry)new ActionSkill("bat", VampireActions.bat));
        registry.register((IForgeRegistryEntry)new ActionSkill("summon_bats", VampireActions.summon_bat, true));
        final DefaultSkill<IVampirePlayer> damage = new VampirismSkill.SimpleVampireSkill("less_sundamage", 96, 0, false);
        damage.registerAttributeModifier(VReference.sunDamage, "EB47EDC1-ED4E-4CD8-BDDC-BE40956042A2", Balance.vps.SUNDAMAGE_REDUCTION1, 2);
        registry.register((IForgeRegistryEntry)damage);
        final DefaultSkill<IVampirePlayer> damage2 = new VampirismSkill.SimpleVampireSkill("water_resistance", 208, 0, true) {
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().waterResistance = false;
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().waterResistance = true;
            }
        };
        registry.register((IForgeRegistryEntry)damage2);
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("less_blood_thirst", 80, 0, true).registerAttributeModifier(VReference.bloodExhaustion, "980ad86f-fe76-433b-b26a-c4060e0e6751", Balance.vps.BLOOD_THIRST_REDUCTION1, 2));
        registry.register((IForgeRegistryEntry)new ActionSkill("vampire_disguise", VampireActions.disguise_vampire));
        registry.register((IForgeRegistryEntry)new ActionSkill("vampire_invisibility", VampireActions.vampire_invisibility));
        registry.register((IForgeRegistryEntry)new ActionSkill("vampire_rage", VampireActions.vampire_rage, true));
        final VampirismSkill.SimpleVampireSkill advanced_biter = new VampirismSkill.SimpleVampireSkill("advanced_biter", 128, 0, false) {
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().advanced_biter = false;
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().advanced_biter = true;
            }
        };
        advanced_biter.setHasDefaultDescription();
        advanced_biter.registerAttributeModifier(VReference.biteDamage, "A08CAB62-EE88-4DB9-8F62-E9EF108A4E87", Balance.vps.BITE_DAMAGE_MULT, 1);
        registry.register((IForgeRegistryEntry)advanced_biter);
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("blood_charge", 240, 0, true));
        registry.register((IForgeRegistryEntry)new ActionSkill("freeze", VampireActions.freeze, true));
        registry.register((IForgeRegistryEntry)new ActionSkill("sunscreen", VampireActions.sunscreen, true));
        final DefaultSkill<IVampirePlayer> jump = new VampirismSkill.SimpleVampireSkill("vampire_jump", 160, 0, false) {
            @Override
            public String getUnlocalizedName() {
                return "effect.jump";
            }
            
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().setJumpBoost(0);
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().setJumpBoost(Balance.vps.JUMP_BOOST + 1);
            }
        };
        registry.register((IForgeRegistryEntry)jump);
        final DefaultSkill<IVampirePlayer> speed = new VampirismSkill.SimpleVampireSkill("vampire_speed", 144, 0, false) {
            @Override
            public String getUnlocalizedName() {
                return "effect.moveSpeed";
            }
        };
        speed.registerAttributeModifier(SharedMonsterAttributes.field_111263_d, "96dc968d-818f-4271-8dbf-6b799d603ad8", Balance.vps.SPEED_BOOST, 2);
        registry.register((IForgeRegistryEntry)speed);
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("blood_vision", 176, 0, true) {
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                player.unUnlockVision(VReference.vision_bloodVision);
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                player.unlockVision(VReference.vision_bloodVision);
            }
        });
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("creeper_avoided", 192, 0, false) {
            @Override
            public String getLocalizedDescription() {
                if (Balance.vps.DISABLE_AVOIDED_BY_CREEPERS) {
                    return TextFormatting.RED + "Disabled by admin" + TextFormatting.RESET;
                }
                return super.getLocalizedDescription();
            }
            
            @Override
            public String getUnlocalizedName() {
                return "text.vampirism.skill.avoided_by_creepers";
            }
            
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().avoided_by_creepers = false;
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().avoided_by_creepers = true;
            }
        });
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("vampire_forest_fog", 224, 0, true) {
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().increasedVampireFogDistance = false;
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().increasedVampireFogDistance = true;
            }
        });
        registry.register((IForgeRegistryEntry)new ActionSkill("teleport", VampireActions.teleport));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill("sword_finisher", 0, 16, true) {
            @Override
            public String getLocalizedDescription() {
                return UtilLib.translateFormatted("text.vampirism.skill.sword_finisher.desc", (int)(Balance.vps.SWORD_FINISHER_MAX_HEALTH_PERC * 100.0));
            }
        });
        registry.register((IForgeRegistryEntry)new ActionSkill("dark_blood_projectile", VampireActions.dark_blood_projectile));
        registry.register((IForgeRegistryEntry)new ActionSkill("half_invulnerable", VampireActions.half_invulnerable, true));
        registry.register((IForgeRegistryEntry)new VampirismSkill.SimpleVampireSkill(new ResourceLocation("vampirism", "garlic_blood_vision"), 16, 16, true) {
            @Override
            protected void onDisabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().garlic_blood_vision = false;
            }
            
            @Override
            protected void onEnabled(final IVampirePlayer player) {
                ((VampirePlayer)player).getSpecialAttributes().garlic_blood_vision = true;
            }
        });
    }
    
    public static void buildSkillTree(final SkillNode root) {
        final ISkillManager skillManager = VampirismAPI.skillManager();
        final SkillNode skill2 = skillManager.createSkillNode(root, VampireSkills.night_vision);
        final SkillNode skill3 = skillManager.createSkillNode(skill2, VampireSkills.vampire_regeneration);
        final SkillNode skill4 = skillManager.createSkillNode(skill3, VampireSkills.bat);
        registerOffensiveSkills(skillManager, skill4);
        registerUtilSkills(skillManager, skill4);
        registerDefensiveSkills(skillManager, skill4);
    }
    
    private static void registerUtilSkills(final ISkillManager skillManager, final SkillNode start) {
        final SkillNode skill1 = skillManager.createSkillNode(start, VampireSkills.summon_bats);
        final SkillNode skill2 = skillManager.createSkillNode(skill1, VampireSkills.less_sundamage, VampireSkills.water_resistance);
        final SkillNode skill3 = skillManager.createSkillNode(skill2, VampireSkills.less_blood_thirst);
        final SkillNode skill4 = skillManager.createSkillNode(skill3, VampireSkills.vampire_disguise);
        final SkillNode skill5 = skillManager.createSkillNode(skill4, VampireSkills.half_invulnerable);
        final SkillNode skill6 = skillManager.createSkillNode(skill5, VampireSkills.vampire_invisibility);
    }
    
    private static void registerOffensiveSkills(final ISkillManager skillManager, final SkillNode start) {
        final SkillNode skill1 = skillManager.createSkillNode(start, VampireSkills.vampire_rage);
        final SkillNode skill2 = skillManager.createSkillNode(skill1, VampireSkills.advanced_biter);
        final SkillNode skill3 = skillManager.createSkillNode(skill2, VampireSkills.sword_finisher);
        final SkillNode skill4 = skillManager.createSkillNode(skill3, VampireSkills.dark_blood_projectile);
        final SkillNode skill5 = skillManager.createSkillNode(skill4, VampireSkills.blood_charge);
        final SkillNode skill6 = skillManager.createSkillNode(skill5, VampireSkills.freeze);
    }
    
    private static void registerDefensiveSkills(final ISkillManager skillManager, final SkillNode start) {
        final SkillNode skill1 = skillManager.createSkillNode(start, VampireSkills.sunscreen);
        final SkillNode skill2 = skillManager.createSkillNode(skill1, VampireSkills.vampire_jump, VampireSkills.vampire_speed);
        final SkillNode skill3 = skillManager.createSkillNode(skill2, VampireSkills.blood_vision);
        final SkillNode skill4 = skillManager.createSkillNode(skill3, VampireSkills.creeper_avoided);
        final SkillNode skill5 = skillManager.createSkillNode(skill4, VampireSkills.vampire_forest_fog, VampireSkills.garlic_blood_vision);
        final SkillNode skill6 = skillManager.createSkillNode(skill5, VampireSkills.teleport);
    }
    
    public static void fixMapping(final RegistryEvent.MissingMappings.Mapping<ISkill> m) {
        if (new ResourceLocation("vampirism:bite1").equals((Object)m.key) || new ResourceLocation("vampirism:bite2").equals((Object)m.key)) {
            m.ignore();
        }
    }
    
    static {
        night_vision = UtilLib.getNull();
        vampire_regeneration = UtilLib.getNull();
        bat = UtilLib.getNull();
        summon_bats = UtilLib.getNull();
        less_sundamage = UtilLib.getNull();
        water_resistance = UtilLib.getNull();
        less_blood_thirst = UtilLib.getNull();
        vampire_disguise = UtilLib.getNull();
        vampire_invisibility = UtilLib.getNull();
        vampire_rage = UtilLib.getNull();
        freeze = UtilLib.getNull();
        sunscreen = UtilLib.getNull();
        vampire_jump = UtilLib.getNull();
        vampire_speed = UtilLib.getNull();
        blood_vision = UtilLib.getNull();
        creeper_avoided = UtilLib.getNull();
        vampire_forest_fog = UtilLib.getNull();
        teleport = UtilLib.getNull();
        blood_charge = UtilLib.getNull();
        sword_finisher = UtilLib.getNull();
        dark_blood_projectile = UtilLib.getNull();
        half_invulnerable = UtilLib.getNull();
        advanced_biter = UtilLib.getNull();
        garlic_blood_vision = UtilLib.getNull();
    }
}
