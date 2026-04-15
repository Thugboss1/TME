// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import ic2.api.item.IC2Items;
import java.util.Iterator;
import ic2.core.util.StackUtil;
import ic2.api.item.ElectricItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemAdvancedNanoChestplate extends ItemAdvancedElectricJetpack
{
    protected static final ItemStack WATER_CELL;
    protected static final ItemStack EMPTY_CELL;
    protected static final byte TICK_RATE = 20;
    protected byte ticker;
    
    public ItemAdvancedNanoChestplate() {
        super("advancedNanoChestplate");
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack armour) {
        super.onArmorTick(world, player, armour);
        final byte ticker = this.ticker;
        this.ticker = (byte)(ticker + 1);
        if (ticker % 20 == 0 && player.func_70027_ad() && ElectricItem.manager.canUse(armour, 50000.0)) {
            for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                if (!StackUtil.isEmpty(stack) && StackUtil.checkItemEquality(ItemAdvancedNanoChestplate.WATER_CELL, stack.func_77946_l()) && StackUtil.storeInventoryItem(ItemAdvancedNanoChestplate.EMPTY_CELL, player, false)) {
                    stack.func_190918_g(1);
                    ElectricItem.manager.discharge(stack, 50000.0, Integer.MAX_VALUE, true, false, false);
                    player.func_70066_B();
                    break;
                }
            }
        }
    }
    
    @Override
    public int getEnergyPerDamage() {
        return 800;
    }
    
    @Override
    public double getDamageAbsorptionRatio() {
        return 0.9;
    }
    
    static {
        WATER_CELL = IC2Items.getItem("fluid_cell", "water");
        EMPTY_CELL = IC2Items.getItem("fluid_cell");
    }
}
