// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.shield;

import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.Item;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemManasteelShield extends ItemShieldCopy implements IManaUsingItem
{
    private static final int MANA_PER_DAMAGE = 60;
    
    public ItemManasteelShield(final Item.ToolMaterial tool, final String name) {
        super(tool, name);
    }
    
    public ItemManasteelShield() {
        this(BotaniaAPI.manasteelToolMaterial, "manasteelshield");
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 120, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public int getRepairSpeed() {
        return 40;
    }
    
    public int getManaPerDmg() {
        return 60;
    }
}
