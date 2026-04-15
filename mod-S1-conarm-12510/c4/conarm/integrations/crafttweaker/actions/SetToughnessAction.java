// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.actions;

import slimeknights.tconstruct.library.materials.IMaterialStats;
import c4.conarm.lib.materials.ArmorMaterialType;
import c4.conarm.lib.materials.PlatesMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import c4.conarm.integrations.crafttweaker.materials.IConArmMaterial;
import crafttweaker.IAction;

public class SetToughnessAction implements IAction
{
    private final IConArmMaterial material;
    private final float newValue;
    
    public SetToughnessAction(final IConArmMaterial material, final float newValue) {
        this.material = material;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final float toughness) {
        final PlatesMaterialStats oldStats = (PlatesMaterialStats)material.getStats(ArmorMaterialType.PLATES);
        final PlatesMaterialStats newPlates = new PlatesMaterialStats(oldStats.modifier, oldStats.durability, toughness);
        material.addStats((IMaterialStats)newPlates);
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.newValue);
    }
    
    public String describe() {
        return "Setting toughness of " + this.material.getName() + " to " + this.newValue;
    }
}
