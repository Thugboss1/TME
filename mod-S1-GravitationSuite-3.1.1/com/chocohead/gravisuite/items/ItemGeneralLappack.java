// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.CaseFormat;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import ic2.core.ref.ItemName;
import net.minecraft.inventory.EntityEquipmentSlot;
import ic2.core.item.armor.ItemArmorElectric;

public abstract class ItemGeneralLappack extends ItemArmorElectric
{
    protected final String name;
    
    protected ItemGeneralLappack(final String name, final double maxCharge, final double transferLimit, final int tier) {
        super((ItemName)null, (String)null, EntityEquipmentSlot.CHEST, maxCharge, transferLimit, tier);
        ((ItemGeneralLappack)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", this.name = name))).func_77655_b(name);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("gravisuite:" + CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, this.name), (String)null));
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "gravisuite:textures/armour/" + this.name + ".png";
    }
    
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(4);
    }
    
    public boolean canProvideEnergy(final ItemStack stack) {
        return true;
    }
    
    public double getDamageAbsorptionRatio() {
        return 0.0;
    }
    
    public int getEnergyPerDamage() {
        return 0;
    }
}
