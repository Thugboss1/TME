// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import thaumcraft.api.items.IGoggles;
import thaumcraft.api.items.IVisDiscountGear;
import net.minecraft.item.ItemArmor;

public class ItemAdaminiteDress extends ItemArmor implements IVisDiscountGear, IGoggles
{
    public static final ItemArmor.ArmorMaterial ADAMINITE;
    private final int[] discounts;
    
    public ItemAdaminiteDress(final EntityEquipmentSlot slot) {
        super(ItemAdaminiteDress.ADAMINITE, (int)((slot == EntityEquipmentSlot.LEGS) ? 1 : 0), slot);
        this.discounts = new int[] { 0, 0, 4, 8, 10, 8 };
    }
    
    public ItemAdaminiteDress setTranslationKey(final String key) {
        return (ItemAdaminiteDress)super.func_77655_b(key);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return (slot == EntityEquipmentSlot.LEGS) ? "thaumadditions:textures/armor/adaminite_1.png" : "thaumadditions:textures/armor/adaminite_0.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        return null;
    }
    
    public int getVisDiscount(final ItemStack stack, final EntityPlayer player) {
        return this.discounts[this.field_77881_a.ordinal()];
    }
    
    public boolean showIngamePopups(final ItemStack stack, final EntityLivingBase owner) {
        return this.field_77881_a == EntityEquipmentSlot.HEAD;
    }
    
    static {
        ADAMINITE = EnumHelper.addArmorMaterial("TAR_ADAMINITE", "tar_adaminite", 0, new int[] { 4, 6, 8, 5 }, 40, SoundEvents.field_187728_s, 8.0f);
    }
}
