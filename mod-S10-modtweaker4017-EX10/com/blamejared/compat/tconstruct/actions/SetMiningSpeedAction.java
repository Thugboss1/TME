// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.actions;

import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import com.blamejared.compat.tconstruct.materials.ITICMaterial;
import crafttweaker.IAction;

public class SetMiningSpeedAction implements IAction
{
    private final ITICMaterial material;
    private final String stat;
    private final float newValue;
    
    public SetMiningSpeedAction(final ITICMaterial material, final String stat, final float newValue) {
        this.material = material;
        this.stat = stat;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final String stat, final float miningSpeed) {
        final IMaterialStats oldStat = material.getStats(stat);
        if (oldStat instanceof HeadMaterialStats) {
            final HeadMaterialStats headStat = (HeadMaterialStats)oldStat;
            final HeadMaterialStats newHead = new HeadMaterialStats(headStat.durability, miningSpeed, headStat.attack, headStat.harvestLevel);
            material.addStats((IMaterialStats)newHead);
        }
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.stat, this.newValue);
    }
    
    public String describe() {
        return "Setting MiningSpeed of " + this.material.getName() + " to " + this.newValue + " for " + this.stat;
    }
}
