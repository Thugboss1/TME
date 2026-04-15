// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.materials;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("modtweaker.tconstruct.ITICMaterial")
@ZenRegister
public interface ITICMaterial
{
    @ZenGetter
    String getName();
    
    @ZenMethod
    boolean matches(final ITICMaterial p0);
    
    Object getInternal();
    
    @ZenGetter("definition")
    ITICMaterialDefinition getDefinition();
    
    @ZenSetter("durabilityHead")
    void setDurabilityHead(final int p0);
    
    @ZenGetter("durabilityHead")
    int getDurabilityHead();
    
    @ZenSetter("miningSpeedHead")
    void setMiningSpeedHead(final float p0);
    
    @ZenGetter("miningSpeedHead")
    float getMiningSpeedHead();
    
    @ZenSetter("attackHead")
    void setAttackHead(final float p0);
    
    @ZenGetter("attackHead")
    float getAttackHead();
    
    @ZenSetter("harvestLevelHead")
    void setHarvestLevelHead(final int p0);
    
    @ZenGetter("harvestLevelHead")
    int getHarvestLevelHead();
    
    @ZenSetter("durabilityHandle")
    void setDurabilityHandle(final int p0);
    
    @ZenGetter("durabilityHandle")
    int getDurabilityHandle();
    
    @ZenSetter("modifierHandle")
    void setModifierHandle(final float p0);
    
    @ZenGetter("modifierHandle")
    float getModifierHandle();
    
    @ZenSetter("durabilityExtra")
    void setDurabilityExtra(final int p0);
    
    @ZenGetter("durabilityExtra")
    int getDurabilityExtra();
    
    @ZenSetter("arrowModifier")
    void setArrowModifier(final float p0);
    
    @ZenGetter("arrowModifier")
    float getArrowModifier();
    
    @ZenSetter("arrowBonusAmmo")
    void setArrowBonusAmmo(final int p0);
    
    @ZenGetter("arrowBonusAmmo")
    int getArrowBonusAmmo();
    
    @ZenSetter("fletchingModifier")
    void setFletchingModifier(final float p0);
    
    @ZenGetter("fletchingModifier")
    float getFletchingModifier();
    
    @ZenSetter("fletchingAccuracy")
    void setFletchingAccuracy(final float p0);
    
    @ZenGetter("fletchingAccuracy")
    float getFletchingAccuracy();
}
