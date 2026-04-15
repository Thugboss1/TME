// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.actions;

import slimeknights.tconstruct.library.materials.FletchingMaterialStats;
import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import com.blamejared.compat.tconstruct.materials.ITICMaterial;
import crafttweaker.IAction;

public class SetModifierAction implements IAction
{
    private final ITICMaterial material;
    private final String stat;
    private final float newValue;
    
    public SetModifierAction(final ITICMaterial material, final String stat, final float newValue) {
        this.material = material;
        this.stat = stat;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final String stat, final float modifier) {
        final IMaterialStats oldStat = material.getStats(stat);
        if (oldStat instanceof HandleMaterialStats) {
            final HandleMaterialStats handleStat = (HandleMaterialStats)oldStat;
            final HandleMaterialStats newHandle = new HandleMaterialStats(modifier, handleStat.durability);
            material.addStats((IMaterialStats)newHandle);
        }
        else if (oldStat instanceof ArrowShaftMaterialStats) {
            final ArrowShaftMaterialStats shaftStat = (ArrowShaftMaterialStats)oldStat;
            final ArrowShaftMaterialStats newShaft = new ArrowShaftMaterialStats(modifier, shaftStat.bonusAmmo);
            material.addStats((IMaterialStats)newShaft);
        }
        else if (oldStat instanceof FletchingMaterialStats) {
            final FletchingMaterialStats fletch = (FletchingMaterialStats)oldStat;
            final FletchingMaterialStats newShaft2 = new FletchingMaterialStats(fletch.accuracy, modifier);
            material.addStats((IMaterialStats)newShaft2);
        }
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.stat, this.newValue);
    }
    
    public String describe() {
        return "Setting Modifier of " + this.material.getName() + " to " + this.newValue + " for " + this.stat;
    }
}
