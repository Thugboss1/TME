// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.actions;

import slimeknights.tconstruct.library.materials.FletchingMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import com.blamejared.compat.tconstruct.materials.ITICMaterial;
import crafttweaker.IAction;

public class SetAttackAction implements IAction
{
    private final ITICMaterial material;
    private final String stat;
    private final float newValue;
    
    public SetAttackAction(final ITICMaterial material, final String stat, final float newValue) {
        this.material = material;
        this.stat = stat;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final String stat, final float attack) {
        final IMaterialStats oldStat = material.getStats(stat);
        if (oldStat instanceof HeadMaterialStats) {
            final HeadMaterialStats headStat = (HeadMaterialStats)oldStat;
            final HeadMaterialStats newHead = new HeadMaterialStats(headStat.durability, headStat.miningspeed, attack, headStat.harvestLevel);
            material.addStats((IMaterialStats)newHead);
        }
        else if (oldStat instanceof FletchingMaterialStats) {
            final FletchingMaterialStats fletch = (FletchingMaterialStats)oldStat;
            final FletchingMaterialStats newShaft = new FletchingMaterialStats(attack, fletch.modifier);
            material.addStats((IMaterialStats)newShaft);
        }
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.stat, this.newValue);
    }
    
    public String describe() {
        return "Setting Attack of " + this.material.getName() + " to " + this.newValue + " for " + this.stat;
    }
}
