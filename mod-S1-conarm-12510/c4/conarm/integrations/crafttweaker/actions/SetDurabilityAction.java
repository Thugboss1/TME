// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.actions;

import c4.conarm.lib.materials.TrimMaterialStats;
import c4.conarm.lib.materials.PlatesMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import c4.conarm.lib.materials.CoreMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import c4.conarm.integrations.crafttweaker.materials.IConArmMaterial;
import crafttweaker.IAction;

public class SetDurabilityAction implements IAction
{
    private final IConArmMaterial material;
    private final String stat;
    private final float newValue;
    
    public SetDurabilityAction(final IConArmMaterial material, final String stat, final float newValue) {
        this.material = material;
        this.stat = stat;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final String stat, final float durability) {
        final IMaterialStats oldStats = material.getStats(stat);
        if (oldStats instanceof CoreMaterialStats) {
            final CoreMaterialStats coreStats = (CoreMaterialStats)oldStats;
            final CoreMaterialStats newCore = new CoreMaterialStats(durability, coreStats.defense);
            material.addStats((IMaterialStats)newCore);
        }
        else if (oldStats instanceof PlatesMaterialStats) {
            final PlatesMaterialStats plateStats = (PlatesMaterialStats)oldStats;
            final PlatesMaterialStats newPlates = new PlatesMaterialStats(plateStats.modifier, durability, plateStats.toughness);
            material.addStats((IMaterialStats)newPlates);
        }
        else if (oldStats instanceof TrimMaterialStats) {
            final TrimMaterialStats newTrim = new TrimMaterialStats(durability);
            material.addStats((IMaterialStats)newTrim);
        }
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.stat, this.newValue);
    }
    
    public String describe() {
        return "Setting durability of " + this.material.getName() + " to " + this.newValue + " for " + this.stat;
    }
}
