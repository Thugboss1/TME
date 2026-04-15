// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.registry;

import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierSigil;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierAOD;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierShadowTool;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierQuickDraw;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierBeneficialPotion;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierXP;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierSmelting;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierSilky;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierLooting;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierFortunate;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierVampiric;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierSharpness;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierFlame;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierCritStriker;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierBloodlust;
import arcaratus.bloodarsenal.modifier.ModifierHandler;
import arcaratus.bloodarsenal.modifier.ModifierTracker;
import arcaratus.bloodarsenal.modifier.modifiers.ModifierBadPotion;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModModifiers
{
    public static Modifier MODIFIER_BAD_POTION;
    public static Modifier MODIFIER_BLOODLUST;
    public static Modifier MODIFIER_CRIT_STRIKER;
    public static Modifier MODIFIER_FLAME;
    public static Modifier MODIFIER_SHARPNESS;
    public static Modifier MODIFIER_VAMPIRIC;
    public static Modifier MODIFIER_FORTUNATE;
    public static Modifier MODIFIER_LOOTING;
    public static Modifier MODIFIER_SILKY;
    public static Modifier MODIFIER_SMELTING;
    public static Modifier MODIFIER_XPERIENCED;
    public static Modifier MODIFIER_BENEFICIAL_POTION;
    public static Modifier MODIFIER_QUICK_DRAW;
    public static Modifier MODIFIER_SHADOW_TOOL;
    public static Modifier MODIFIER_AOD;
    public static Modifier MODIFIER_SIGIL;
    
    public static void init() {
        final int[] empty = new int[0];
        ModModifiers.MODIFIER_BAD_POTION = ModifierHandler.registerModifier(new ModifierBadPotion(), new ModifierTracker("bad_potion", Constants.Modifiers.BAD_POTION_COUNTER));
        ModModifiers.MODIFIER_BLOODLUST = ModifierHandler.registerModifier(new ModifierBloodlust(), new ModifierTracker("bloodlust", Constants.Modifiers.BLOODLUST_COUNTER));
        ModModifiers.MODIFIER_CRIT_STRIKER = ModifierHandler.registerModifier(new ModifierCritStriker(), new ModifierTracker("crit_striker", Constants.Modifiers.CRIT_STRIKER_COUNTER));
        ModModifiers.MODIFIER_FLAME = ModifierHandler.registerModifier(new ModifierFlame(), new ModifierTracker("flame", Constants.Modifiers.FLAME_COUNTER));
        ModModifiers.MODIFIER_SHARPNESS = ModifierHandler.registerModifier(new ModifierSharpness(), new ModifierTracker("sharpness", Constants.Modifiers.SHARPNESS_COUNTER));
        ModModifiers.MODIFIER_VAMPIRIC = ModifierHandler.registerModifier(new ModifierVampiric(), new ModifierTracker("vampiric", Constants.Modifiers.VAMPIRIC_COUNTER));
        ModModifiers.MODIFIER_FORTUNATE = ModifierHandler.registerModifier(new ModifierFortunate(), new ModifierTracker("fortunate", Constants.Modifiers.FORTUNATE_COUNTER));
        ModModifiers.MODIFIER_LOOTING = ModifierHandler.registerModifier(new ModifierLooting(), new ModifierTracker("looting", Constants.Modifiers.LOOTING_COUNTER));
        ModModifiers.MODIFIER_SILKY = ModifierHandler.registerModifier(new ModifierSilky(), new ModifierTracker("silky", empty));
        ModModifiers.MODIFIER_SMELTING = ModifierHandler.registerModifier(new ModifierSmelting(), new ModifierTracker("smelting", Constants.Modifiers.SMELTING_COUNTER));
        ModModifiers.MODIFIER_XPERIENCED = ModifierHandler.registerModifier(new ModifierXP(), new ModifierTracker("xperienced", Constants.Modifiers.XPERIENCED_COUNTER));
        ModModifiers.MODIFIER_BENEFICIAL_POTION = ModifierHandler.registerModifier(new ModifierBeneficialPotion(), new ModifierTracker("beneficial_potion", Constants.Modifiers.BENEFICIAL_POTION_COUNTER));
        ModModifiers.MODIFIER_QUICK_DRAW = ModifierHandler.registerModifier(new ModifierQuickDraw(), new ModifierTracker("quick_draw", Constants.Modifiers.QUICK_DRAW_COUNTER));
        ModModifiers.MODIFIER_SHADOW_TOOL = ModifierHandler.registerModifier(new ModifierShadowTool(), new ModifierTracker("shadow_tool", Constants.Modifiers.SHADOW_TOOL_COUNTER));
        ModModifiers.MODIFIER_AOD = ModifierHandler.registerModifier(new ModifierAOD(), new ModifierTracker("aod", Constants.Modifiers.AOD_COUNTER));
        ModModifiers.MODIFIER_SIGIL = ModifierHandler.registerModifier(new ModifierSigil(), new ModifierTracker("sigil", empty));
        ModifierHandler.registerIncompatibleModifiers(EnumModifierType.HEAD, ModModifiers.MODIFIER_FLAME, ModModifiers.MODIFIER_BAD_POTION);
        ModifierHandler.registerIncompatibleModifiers(EnumModifierType.HEAD, ModModifiers.MODIFIER_SHARPNESS, ModModifiers.MODIFIER_BLOODLUST);
        ModifierHandler.registerIncompatibleModifiers(EnumModifierType.CORE, ModModifiers.MODIFIER_SILKY, ModModifiers.MODIFIER_SMELTING);
        ModifierHandler.registerIncompatibleModifiers(EnumModifierType.CORE, ModModifiers.MODIFIER_SILKY, ModModifiers.MODIFIER_FORTUNATE);
        ModifierHandler.registerIncompatibleModifiers(EnumModifierType.HANDLE, new Modifier[0]);
        ModifierHandler.registerIncompatibleModifiers(EnumModifierType.ABILITY, new Modifier[0]);
    }
}
