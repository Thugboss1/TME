// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.actions;

import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import com.blamejared.compat.tconstruct.materials.ITICMaterial;
import crafttweaker.IAction;

public class SetDurabilityAction implements IAction
{
    private final ITICMaterial material;
    private final String stat;
    private final int newValue;
    
    public SetDurabilityAction(final ITICMaterial material, final String stat, final int newValue) {
        this.material = material;
        this.stat = stat;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final String stat, final int durability) {
        final IMaterialStats oldStat = material.getStats(stat);
        if (oldStat instanceof HeadMaterialStats) {
            final HeadMaterialStats headStat = (HeadMaterialStats)oldStat;
            final HeadMaterialStats newHead = new HeadMaterialStats(durability, headStat.miningspeed, headStat.attack, headStat.harvestLevel);
            material.addStats((IMaterialStats)newHead);
        }
        else if (oldStat instanceof HandleMaterialStats) {
            final HandleMaterialStats handleStat = (HandleMaterialStats)oldStat;
            final HandleMaterialStats newHandle = new HandleMaterialStats(handleStat.modifier, durability);
            material.addStats((IMaterialStats)newHandle);
        }
        else if (oldStat instanceof ExtraMaterialStats) {
            final ExtraMaterialStats newExtra = new ExtraMaterialStats(durability);
            material.addStats((IMaterialStats)newExtra);
        }
        else if (oldStat instanceof ArrowShaftMaterialStats) {
            final ArrowShaftMaterialStats old = (ArrowShaftMaterialStats)oldStat;
            final ArrowShaftMaterialStats newStat = new ArrowShaftMaterialStats(old.modifier, durability);
            material.addStats((IMaterialStats)newStat);
        }
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.stat, this.newValue);
    }
    
    public String describe() {
        return "Setting durability of " + this.material.getName() + " to " + this.newValue + " for " + this.stat;
    }
}
