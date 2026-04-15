// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import ic2.core.IC2;
import ic2.api.item.ElectricItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;

public class ItemGraviChestplate extends ItemAdvancedElectricJetpack
{
    protected static final int DEFAULT_COLOUR = -1;
    
    public ItemGraviChestplate() {
        super("graviChestplate", 6.0E7, 100000.0, 4);
    }
    
    @Override
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "gravisuite:textures/armour/" + this.name + ((type != null) ? "Overlay" : "") + ".png";
    }
    
    public void func_82813_b(final ItemStack stack, final int colour) {
        this.getDisplayNbt(stack, true).func_74768_a("colour", colour);
    }
    
    public boolean func_82816_b_(final ItemStack stack) {
        return this.func_82814_b(stack) != -1;
    }
    
    public int func_82814_b(final ItemStack stack) {
        final NBTTagCompound nbt = this.getDisplayNbt(stack, false);
        return (nbt == null || !nbt.func_150297_b("colour", 3)) ? -1 : nbt.func_74762_e("colour");
    }
    
    public void func_82815_c(final ItemStack stack) {
        final NBTTagCompound nbt = this.getDisplayNbt(stack, false);
        if (nbt == null || !nbt.func_150297_b("colour", 3)) {
            return;
        }
        nbt.func_82580_o("colour");
        if (nbt.func_82582_d()) {
            stack.func_77978_p().func_82580_o("display");
        }
    }
    
    protected NBTTagCompound getDisplayNbt(final ItemStack stack, final boolean create) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            if (!create) {
                return null;
            }
            nbt = new NBTTagCompound();
            stack.func_77982_d(nbt);
        }
        NBTTagCompound out;
        if (!nbt.func_150297_b("display", 10)) {
            if (!create) {
                return null;
            }
            out = new NBTTagCompound();
            nbt.func_74782_a("display", (NBTBase)out);
        }
        else {
            out = nbt.func_74775_l("display");
        }
        return out;
    }
    
    @Override
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.EPIC;
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        player.func_70066_B();
    }
    
    @Override
    public boolean isJetpackActive(final ItemStack stack) {
        return super.isJetpackActive(stack) && ElectricItem.manager.getCharge(stack) >= 10000.0;
    }
    
    @Override
    public float getPower(final ItemStack stack) {
        return 1.5f;
    }
    
    @Override
    public float getDropPercentage(final ItemStack stack) {
        return 0.01f;
    }
    
    @Override
    public float getBaseThrust(final ItemStack stack, final boolean hover) {
        return hover ? 1.0f : 0.5f;
    }
    
    @Override
    public float getBoostThrust(final EntityPlayer player, final ItemStack stack, final boolean hover) {
        return (IC2.keyboard.isBoostKeyDown(player) && ElectricItem.manager.getCharge(stack) >= 834.0) ? (hover ? 0.1f : 0.3f) : 0.0f;
    }
    
    @Override
    public boolean useBoostPower(final ItemStack stack, final float boostAmount) {
        return ElectricItem.manager.discharge(stack, 834.0, Integer.MAX_VALUE, true, false, false) > 0.0;
    }
    
    @Override
    public float getWorldHeightDivisor(final ItemStack stack) {
        return 0.91071427f;
    }
    
    @Override
    public float getHoverMultiplier(final ItemStack stack, final boolean upwards) {
        return 0.25f;
    }
    
    @Override
    public float getHoverBoost(final EntityPlayer player, final ItemStack stack, final boolean up) {
        if (IC2.keyboard.isBoostKeyDown(player) && ElectricItem.manager.getCharge(stack) >= 834.0) {
            if (!player.field_70122_E) {
                ElectricItem.manager.discharge(stack, 834.0, Integer.MAX_VALUE, true, false, false);
            }
            return 3.0f;
        }
        return 1.0f;
    }
    
    @Override
    public boolean drainEnergy(final ItemStack pack, final int amount) {
        return ElectricItem.manager.discharge(pack, 278.0, Integer.MAX_VALUE, true, false, false) > 0.0;
    }
    
    @Override
    public int getEnergyPerDamage() {
        return 20000;
    }
    
    @Override
    public double getDamageAbsorptionRatio() {
        return 1.1;
    }
    
    @Override
    public boolean canProvideEnergy(final ItemStack stack) {
        return true;
    }
}
