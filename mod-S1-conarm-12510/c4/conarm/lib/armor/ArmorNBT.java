// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.armor;

import c4.conarm.lib.materials.PlatesMaterialStats;
import c4.conarm.lib.materials.TrimMaterialStats;
import c4.conarm.common.armor.utils.ArmorHelper;
import c4.conarm.lib.materials.CoreMaterialStats;
import net.minecraft.nbt.NBTTagCompound;

public class ArmorNBT
{
    public int durability;
    public float defense;
    public float toughness;
    public int modifiers;
    private final NBTTagCompound parent;
    
    public ArmorNBT() {
        this.durability = 0;
        this.defense = 0.0f;
        this.toughness = 0.0f;
        this.modifiers = 3;
        this.parent = new NBTTagCompound();
    }
    
    public ArmorNBT(final NBTTagCompound tag) {
        this.durability = 0;
        this.defense = 0.0f;
        this.toughness = 0.0f;
        this.modifiers = 3;
        this.read(tag);
        this.parent = tag;
    }
    
    public ArmorNBT core(final int slotIn, final CoreMaterialStats core) {
        if (core != null) {
            this.durability += Math.round(core.durability * ArmorHelper.durabilityMultipliers[slotIn]);
            this.defense += core.defense;
        }
        this.durability = Math.max(1, this.durability);
        return this;
    }
    
    public ArmorNBT trim(final int slotIn, final TrimMaterialStats trim) {
        if (trim != null) {
            this.durability += Math.round(trim.extraDurability * ArmorHelper.durabilityMultipliers[slotIn]);
        }
        this.durability = Math.max(1, this.durability);
        return this;
    }
    
    public void plating(final int slotIn, final PlatesMaterialStats plating) {
        int dur = 0;
        float mod = 0.0f;
        if (plating != null) {
            dur += Math.round(plating.durability * ArmorHelper.durabilityMultipliers[slotIn]);
            mod += plating.modifier;
            this.toughness += plating.toughness;
        }
        this.durability = Math.round(this.durability * mod);
        this.durability += dur;
        this.durability = Math.max(1, this.durability);
    }
    
    public void read(final NBTTagCompound tag) {
        this.durability = tag.func_74762_e("Durability");
        this.defense = tag.func_74760_g("Defense");
        this.toughness = tag.func_74760_g("Toughness");
        this.modifiers = tag.func_74762_e("FreeModifiers");
    }
    
    public void write(final NBTTagCompound tag) {
        tag.func_74768_a("Durability", this.durability);
        tag.func_74776_a("Defense", this.defense);
        tag.func_74776_a("Toughness", this.toughness);
        tag.func_74768_a("FreeModifiers", this.modifiers);
    }
    
    public NBTTagCompound get() {
        final NBTTagCompound tag = this.parent.func_74737_b();
        this.write(tag);
        return tag;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ArmorNBT armorNBT = (ArmorNBT)o;
        return this.durability == armorNBT.durability && Float.compare(armorNBT.defense, this.defense) == 0 && Float.compare(armorNBT.toughness, this.toughness) == 0 && this.modifiers == armorNBT.modifiers;
    }
    
    @Override
    public int hashCode() {
        int result = this.durability;
        result = 31 * result + ((this.defense != 0.0f) ? Float.floatToIntBits(this.defense) : 0);
        result = 31 * result + ((this.toughness != 0.0f) ? Float.floatToIntBits(this.toughness) : 0);
        result = 31 * result + this.modifiers;
        return result;
    }
}
