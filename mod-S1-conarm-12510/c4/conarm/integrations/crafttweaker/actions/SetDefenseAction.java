// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.actions;

import slimeknights.tconstruct.library.materials.IMaterialStats;
import c4.conarm.lib.materials.ArmorMaterialType;
import c4.conarm.lib.materials.CoreMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import c4.conarm.integrations.crafttweaker.materials.IConArmMaterial;
import crafttweaker.IAction;

public class SetDefenseAction implements IAction
{
    private final IConArmMaterial material;
    private final float newValue;
    
    public SetDefenseAction(final IConArmMaterial material, final float newValue) {
        this.material = material;
        this.newValue = newValue;
    }
    
    private static void set(final Material material, final float defense) {
        final CoreMaterialStats oldStats = (CoreMaterialStats)material.getStats(ArmorMaterialType.CORE);
        final CoreMaterialStats newCore = new CoreMaterialStats(oldStats.durability, defense);
        material.addStats((IMaterialStats)newCore);
    }
    
    public void apply() {
        set((Material)this.material.getInternal(), this.newValue);
    }
    
    public String describe() {
        return "Setting defense of " + this.material.getName() + " to " + this.newValue;
    }
}
