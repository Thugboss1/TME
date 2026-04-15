// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api;

import thecodex6824.thaumicaugmentation.api.internal.TAInternals;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionIntSet;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionFloat;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionLong;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionIntList;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionStringList;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionEnum;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionBoolean;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionDouble;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionInt;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionDoubleList;

public final class TAConfig
{
    public static ConfigOptionDoubleList gauntletVisDiscounts;
    public static ConfigOptionDoubleList gauntletCooldownModifiers;
    public static ConfigOptionInt voidseerArea;
    public static ConfigOptionDouble voidBootsLandSpeedBoost;
    public static ConfigOptionDouble voidBootsWaterSpeedBoost;
    public static ConfigOptionDouble voidBootsJumpBoost;
    public static ConfigOptionDouble voidBootsJumpFactor;
    public static ConfigOptionDouble voidBootsStepHeight;
    public static ConfigOptionDouble voidBootsSneakReduction;
    public static ConfigOptionBoolean serverMovementCalculation;
    public static ConfigOptionBoolean opWardOverride;
    public static ConfigOptionBoolean singlePlayerWardOverride;
    public static ConfigOptionBoolean disableWardFocus;
    public static ConfigOptionEnum<TileWardMode> tileWardMode;
    public static ConfigOptionBoolean reducedEffects;
    public static ConfigOptionBoolean optimizedFluxRiftRenderer;
    public static ConfigOptionBoolean enableBoosterKeybind;
    public static ConfigOptionBoolean disableShaders;
    public static ConfigOptionStringList morphicArmorExclusions;
    public static ConfigOptionBoolean disableCreativeOnlyText;
    public static ConfigOptionIntList defaultGauntletColors;
    public static ConfigOptionInt defaultVoidBootsColor;
    public static ConfigOptionInt emptinessDimID;
    public static ConfigOptionBoolean disableEmptiness;
    public static ConfigOptionDouble emptinessMoveFactor;
    public static ConfigOptionInt fractureGenChance;
    public static ConfigOptionStringList fractureDimList;
    public static ConfigOptionInt fractureLocatorUpdateInterval;
    public static ConfigOptionBoolean fracturesAlwaysTeleport;
    public static ConfigOptionBoolean disableCoremod;
    public static ConfigOptionStringList disabledTransformers;
    public static ConfigOptionBoolean gauntletCastAnimation;
    public static ConfigOptionLong terraformerImpetusCost;
    public static ConfigOptionLong shieldFocusImpetusCost;
    public static ConfigOptionBoolean allowWussRiftSeed;
    public static ConfigOptionFloat cannonBeamDamage;
    public static ConfigOptionLong cannonBeamCost;
    public static ConfigOptionDouble cannonBeamRange;
    public static ConfigOptionFloat cannonRailgunDamage;
    public static ConfigOptionLong cannonRailgunCost;
    public static ConfigOptionInt cannonRailgunCooldown;
    public static ConfigOptionDouble cannonRailgunRange;
    public static ConfigOptionFloat cannonBurstDamage;
    public static ConfigOptionLong cannonBurstCost;
    public static ConfigOptionInt cannonBurstCooldown;
    public static ConfigOptionDouble cannonBurstRange;
    public static ConfigOptionFloat primalCutterDamage;
    public static ConfigOptionStringList deniedCategories;
    public static ConfigOptionBoolean generateSpires;
    public static ConfigOptionInt spireMinDist;
    public static ConfigOptionInt spireSpacing;
    public static ConfigOptionDouble experienceModifierCap;
    public static ConfigOptionDouble experienceModifierBase;
    public static ConfigOptionDouble experienceModifierScale;
    public static ConfigOptionDouble elementalModifierPositiveFactor;
    public static ConfigOptionDouble elementalModifierNegativeFactor;
    public static ConfigOptionDouble dimensionalModifierOverworldPostiveFactor;
    public static ConfigOptionDouble dimensionalModifierOverworldNegativeFactor;
    public static ConfigOptionIntSet dimensionalModifierOverworldDims;
    public static ConfigOptionDouble dimensionalModifierNetherPostiveFactor;
    public static ConfigOptionDouble dimensionalModifierNetherNegativeFactor;
    public static ConfigOptionIntSet dimensionalModifierNetherDims;
    public static ConfigOptionDouble dimensionalModifierEndPostiveFactor;
    public static ConfigOptionDouble dimensionalModifierEndNegativeFactor;
    public static ConfigOptionIntSet dimensionalModifierEndDims;
    public static ConfigOptionDouble dimensionalModifierEmptinessPostiveFactor;
    public static ConfigOptionDouble dimensionalModifierEmptinessNegativeFactor;
    public static ConfigOptionIntSet dimensionalModifierEmptinessDims;
    public static ConfigOptionInt frenzyModifierCooldown;
    public static ConfigOptionDouble frenzyModifierScaleFactor;
    public static ConfigOptionInt frenzyModifierMaxLevel;
    public static ConfigOptionDouble impetusConductorFactor;
    
    private TAConfig() {
    }
    
    public static void addConfigListener(final Runnable listener) {
        TAInternals.addConfigListener(listener);
    }
    
    public static boolean removeConfigListener(final Runnable listener) {
        return TAInternals.removeConfigListener(listener);
    }
    
    public enum TileWardMode
    {
        NONE, 
        NOTICK, 
        ALL;
    }
}
