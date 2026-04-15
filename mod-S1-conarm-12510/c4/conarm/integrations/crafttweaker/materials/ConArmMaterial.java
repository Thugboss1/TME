// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.materials;

import c4.conarm.integrations.crafttweaker.actions.SetToughnessAction;
import c4.conarm.integrations.crafttweaker.actions.SetModifierAction;
import c4.conarm.integrations.crafttweaker.actions.SetDefenseAction;
import c4.conarm.lib.materials.TrimMaterialStats;
import c4.conarm.lib.materials.PlatesMaterialStats;
import c4.conarm.lib.materials.CoreMaterialStats;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import c4.conarm.integrations.crafttweaker.actions.SetDurabilityAction;
import c4.conarm.lib.materials.ArmorMaterialType;
import slimeknights.tconstruct.library.materials.Material;

public class ConArmMaterial implements IConArmMaterial
{
    private final Material material;
    
    public ConArmMaterial(final Material material) {
        this.material = material;
    }
    
    @Override
    public String getName() {
        return this.material.getIdentifier();
    }
    
    @Override
    public boolean matches(final IConArmMaterial other) {
        return other.getName().equals(this.getName());
    }
    
    @Override
    public IConArmMatDefinition getDefinition() {
        return new ConArmMatDefinition(this.material);
    }
    
    @Override
    public Object getInternal() {
        return this.material;
    }
    
    @Override
    public void setDurabilityCore(final float durability) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, ArmorMaterialType.CORE, durability));
    }
    
    @Override
    public float getDurabilityCore() {
        return ((CoreMaterialStats)this.material.getStats(ArmorMaterialType.CORE)).durability;
    }
    
    @Override
    public void setDurabilityPlates(final float durability) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, ArmorMaterialType.PLATES, durability));
    }
    
    @Override
    public float getDurabilityPlates() {
        return ((PlatesMaterialStats)this.material.getStats(ArmorMaterialType.PLATES)).durability;
    }
    
    @Override
    public void setDurabilityTrim(final float durability) {
        CraftTweakerAPI.apply((IAction)new SetDurabilityAction(this, ArmorMaterialType.TRIM, durability));
    }
    
    @Override
    public float getDurabilityTrim() {
        return ((TrimMaterialStats)this.material.getStats(ArmorMaterialType.TRIM)).extraDurability;
    }
    
    @Override
    public void setDefense(final float defense) {
        CraftTweakerAPI.apply((IAction)new SetDefenseAction(this, defense));
    }
    
    @Override
    public float getDefense() {
        return ((CoreMaterialStats)this.material.getStats(ArmorMaterialType.CORE)).defense;
    }
    
    @Override
    public void setModifier(final float modifier) {
        CraftTweakerAPI.apply((IAction)new SetModifierAction(this, modifier));
    }
    
    @Override
    public float getModifier() {
        return ((PlatesMaterialStats)this.material.getStats(ArmorMaterialType.PLATES)).modifier;
    }
    
    @Override
    public void setToughness(final float toughness) {
        CraftTweakerAPI.apply((IAction)new SetToughnessAction(this, toughness));
    }
    
    @Override
    public float getToughness() {
        return ((PlatesMaterialStats)this.material.getStats(ArmorMaterialType.PLATES)).toughness;
    }
}
