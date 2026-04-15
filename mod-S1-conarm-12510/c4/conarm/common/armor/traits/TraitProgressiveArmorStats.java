// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.nbt.NBTBase;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.armor.ArmorNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.armor.utils.ArmorTagUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public abstract class TraitProgressiveArmorStats extends AbstractArmorTrait
{
    protected final String pool_key;
    protected final String applied_key;
    
    public TraitProgressiveArmorStats(final String identifier, final TextFormatting color) {
        super(identifier, color);
        this.pool_key = identifier + "StatPool";
        this.applied_key = identifier + "StatBonus";
    }
    
    public TraitProgressiveArmorStats(final String identifier, final int color) {
        super(identifier, color);
        this.pool_key = identifier + "StatPool";
        this.applied_key = identifier + "StatBonus";
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final ArmorNBT data = ArmorTagUtil.getArmorStats(rootCompound);
        final StatNBT bonus = this.getBonus(rootCompound);
        final ArmorNBT armorNBT = data;
        armorNBT.durability += bonus.durability;
        final ArmorNBT armorNBT2 = data;
        armorNBT2.defense += bonus.defense;
        final ArmorNBT armorNBT3 = data;
        armorNBT3.toughness += bonus.toughness;
        TagUtil.setToolTag(rootCompound, data.get());
    }
    
    protected boolean hasPool(final NBTTagCompound root) {
        return TagUtil.getExtraTag(root).func_74764_b(this.pool_key);
    }
    
    protected StatNBT getPool(final NBTTagCompound root) {
        return getStats(root, this.pool_key);
    }
    
    protected void setPool(final NBTTagCompound root, final StatNBT data) {
        setStats(root, data, this.pool_key);
    }
    
    protected StatNBT getBonus(final NBTTagCompound root) {
        return getStats(root, this.applied_key);
    }
    
    protected void setBonus(final NBTTagCompound root, final StatNBT data) {
        setStats(root, data, this.applied_key);
    }
    
    protected static StatNBT getStats(final NBTTagCompound root, final String key) {
        return (StatNBT)ModifierNBT.readTag(TagUtil.getTagSafe(TagUtil.getExtraTag(root), key), (Class)StatNBT.class);
    }
    
    protected static void setStats(final NBTTagCompound root, final StatNBT data, final String key) {
        final NBTTagCompound extra = TagUtil.getExtraTag(root);
        final NBTTagCompound tag = new NBTTagCompound();
        data.write(tag);
        extra.func_74782_a(key, (NBTBase)tag);
        TagUtil.setExtraTag(root, extra);
    }
    
    public static class StatNBT extends ModifierNBT
    {
        public int durability;
        public float defense;
        public float toughness;
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.durability = tag.func_74762_e("durability");
            this.defense = tag.func_74760_g("defense");
            this.toughness = tag.func_74760_g("toughness");
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74768_a("durability", this.durability);
            tag.func_74776_a("defense", this.defense);
            tag.func_74776_a("toughness", this.toughness);
        }
    }
}
