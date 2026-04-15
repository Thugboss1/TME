// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.materials;

import slimeknights.tconstruct.library.materials.FletchingMaterialStats;
import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import com.blamejared.compat.tconstruct.actions.SetModifierAction;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import com.blamejared.compat.tconstruct.actions.SetHarvestLevelAction;
import com.blamejared.compat.tconstruct.actions.SetAttackAction;
import com.blamejared.compat.tconstruct.actions.SetMiningSpeedAction;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import com.blamejared.compat.tconstruct.actions.SetDurabilityAction;
import slimeknights.tconstruct.library.materials.Material;

public class TICMaterial implements ITICMaterial
{
    private final Material material;
    
    public TICMaterial(final Material material) {
        this.material = material;
    }
    
    @Override
    public String getName() {
        return this.material.getIdentifier();
    }
    
    @Override
    public boolean matches(final ITICMaterial var1) {
        return var1.getName().equals(this.getName());
    }
    
    @Override
    public Object getInternal() {
        return this.material;
    }
    
    @Override
    public ITICMaterialDefinition getDefinition() {
        return new TICMaterialDefinition(this.material);
    }
    
    @Override
    public void setDurabilityHead(final int durability) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, "head", durability));
    }
    
    @Override
    public int getDurabilityHead() {
        return ((HeadMaterialStats)this.material.getStats("head")).durability;
    }
    
    @Override
    public void setMiningSpeedHead(final float miningSpeed) {
        CraftTweakerAPI.apply((IAction)new SetMiningSpeedAction(this, "head", miningSpeed));
    }
    
    @Override
    public float getMiningSpeedHead() {
        return ((HeadMaterialStats)this.material.getStats("head")).miningspeed;
    }
    
    @Override
    public void setAttackHead(final float attack) {
        CraftTweakerAPI.apply((IAction)new SetAttackAction(this, "head", attack));
    }
    
    @Override
    public float getAttackHead() {
        return ((HeadMaterialStats)this.material.getStats("head")).attack;
    }
    
    @Override
    public void setHarvestLevelHead(final int level) {
        CraftTweakerAPI.apply((IAction)new SetHarvestLevelAction(this, "head", level));
    }
    
    @Override
    public int getHarvestLevelHead() {
        return ((HeadMaterialStats)this.material.getStats("head")).harvestLevel;
    }
    
    @Override
    public void setDurabilityHandle(final int durability) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, "handle", durability));
    }
    
    @Override
    public int getDurabilityHandle() {
        return ((HandleMaterialStats)this.material.getStats("handle")).durability;
    }
    
    @Override
    public void setModifierHandle(final float modifier) {
        CraftTweakerAPI.apply((IAction)new SetModifierAction(this, "handle", modifier));
    }
    
    @Override
    public float getModifierHandle() {
        return ((HandleMaterialStats)this.material.getStats("handle")).modifier;
    }
    
    @Override
    public void setDurabilityExtra(final int durability) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, "extra", durability));
    }
    
    @Override
    public int getDurabilityExtra() {
        return ((ExtraMaterialStats)this.material.getStats("extra")).extraDurability;
    }
    
    @Override
    public void setArrowModifier(final float modifier) {
        CraftTweakerAPI.apply((IAction)new SetModifierAction(this, "shaft", modifier));
    }
    
    @Override
    public float getArrowModifier() {
        return ((ArrowShaftMaterialStats)this.material.getStats("shaft")).modifier;
    }
    
    @Override
    public void setArrowBonusAmmo(final int bonusAmmo) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, "shaft", bonusAmmo));
    }
    
    @Override
    public int getArrowBonusAmmo() {
        return ((ArrowShaftMaterialStats)this.material.getStats("shaft")).bonusAmmo;
    }
    
    @Override
    public void setFletchingModifier(final float modifier) {
        CraftTweakerAPI.apply((IAction)new SetModifierAction(this, "fletching", modifier));
    }
    
    @Override
    public float getFletchingModifier() {
        return ((FletchingMaterialStats)this.material.getStats("fletching")).modifier;
    }
    
    @Override
    public void setFletchingAccuracy(final float accuracy) {
        CraftTweakerAPI.apply((IAction)new SetAttackAction(this, "fletching", accuracy));
    }
    
    @Override
    public float getFletchingAccuracy() {
        return ((FletchingMaterialStats)this.material.getStats("fletching")).accuracy;
    }
}
