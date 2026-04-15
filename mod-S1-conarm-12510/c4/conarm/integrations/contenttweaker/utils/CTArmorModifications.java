// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.utils;

import c4.conarm.lib.armor.ArmorModifications;

public class CTArmorModifications implements IArmorModifications
{
    private final ArmorModifications mods;
    
    public CTArmorModifications(final ArmorModifications mods) {
        this.mods = mods;
    }
    
    @Override
    public float getArmor() {
        return this.mods.armor;
    }
    
    @Override
    public void setArmor(final float armor) {
        this.mods.setArmor(armor);
    }
    
    @Override
    public void addArmor(final float armor) {
        this.mods.addArmor(armor);
    }
    
    @Override
    public float getToughness() {
        return this.mods.toughness;
    }
    
    @Override
    public void setToughness(final float toughness) {
        this.mods.setToughness(toughness);
    }
    
    @Override
    public void addToughness(final float toughness) {
        this.mods.addToughness(toughness);
    }
    
    @Override
    public float getArmorMod() {
        return this.mods.armorMod;
    }
    
    @Override
    public void setArmorMod(final float armorMod) {
        this.mods.armorMod = armorMod;
    }
    
    @Override
    public void addArmorMod(final float armorMod) {
        this.mods.addArmorMod(armorMod);
    }
    
    @Override
    public float getToughnessMod() {
        return this.mods.toughnessMod;
    }
    
    @Override
    public void setToughnessMod(final float toughnessMod) {
        this.mods.toughnessMod = toughnessMod;
    }
    
    @Override
    public void addToughnessMod(final float toughnessMod) {
        this.mods.addToughnessMod(toughnessMod);
    }
    
    @Override
    public float getEffectiveness() {
        return this.mods.effective;
    }
    
    @Override
    public void setEffectiveness(final float effective) {
        this.mods.effective = effective;
    }
    
    @Override
    public void addEffectiveness(final float effective) {
        this.mods.addEffectiveness(effective);
    }
}
