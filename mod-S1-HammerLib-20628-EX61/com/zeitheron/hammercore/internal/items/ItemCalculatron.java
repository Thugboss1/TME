// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.items;

import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public final class ItemCalculatron extends Item
{
    public ItemCalculatron() {
        this.func_77655_b("calculatron");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!worldIn.field_72995_K) {
            FMLNetworkHandler.openGui(playerIn, (Object)HammerCore.instance, 1, worldIn, 0, 0, 0);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
}
