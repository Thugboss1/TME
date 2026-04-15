// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.armor;

public class ArmorModifications
{
    public float armor;
    public float toughness;
    public float armorMod;
    public float toughnessMod;
    public float effective;
    
    public ArmorModifications() {
        this.armorMod = 1.0f;
        this.toughnessMod = 1.0f;
        this.effective = 1.0f;
        this.armor = 0.0f;
        this.toughness = 0.0f;
    }
    
    public ArmorModifications(final float armor, final float toughness) {
        this.armorMod = 1.0f;
        this.toughnessMod = 1.0f;
        this.effective = 1.0f;
        this.armor = armor;
        this.toughness = toughness;
    }
    
    public void setArmor(final float armor) {
        this.armor = armor;
    }
    
    public void addArmor(final float armor) {
        this.armor += armor;
    }
    
    public void setToughness(final float toughness) {
        this.toughness = toughness;
    }
    
    public void addToughness(final float toughness) {
        this.toughness += toughness;
    }
    
    public void addArmorMod(final float armorMod) {
        this.armorMod += armorMod;
    }
    
    public void addToughnessMod(final float toughnessMod) {
        this.toughnessMod += toughnessMod;
    }
    
    public void addEffectiveness(final float effective) {
        this.effective += effective;
    }
}
