// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.items;

import com.zeitheron.hammercore.HammerCore;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemHammerCoreManual extends Item
{
    public ItemHammerCoreManual() {
        this.func_77655_b("manual");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        HammerCore.bookProxy.openNewBook();
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
}
