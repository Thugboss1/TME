// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import net.minecraft.entity.Entity;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.google.common.collect.HashMultimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemArmor;

public class ItemArmorCore extends ItemArmor
{
    protected String repairIngot;
    protected String[] textures;
    protected boolean showInCreative;
    protected Multimap<String, AttributeModifier> field_185051_m;
    
    public ItemArmorCore(final ItemArmor.ArmorMaterial material, final EntityEquipmentSlot type) {
        super(material, 0, type);
        this.repairIngot = "";
        this.textures = new String[2];
        this.showInCreative = true;
        this.field_185051_m = (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public ItemArmorCore putAttribute(final String attribute, final AttributeModifier modifier) {
        this.field_185051_m.put((Object)attribute, (Object)modifier);
        return this;
    }
    
    public ItemArmorCore setArmorTextures(final String[] textures) {
        this.textures = textures;
        return this;
    }
    
    public ItemArmorCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemArmorCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (slot == EntityEquipmentSlot.LEGS) {
            return this.textures[1];
        }
        return this.textures[0];
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        if (slot == this.field_77881_a) {
            final Multimap<String, AttributeModifier> map = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
            map.putAll((Multimap)this.field_185051_m);
            return map;
        }
        return (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
    }
}
