// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init.guis;

import com.zeitheron.thaumicadditions.inventory.gui.GuiCrystalBag;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.inventory.container.ContainerCrystalBag;
import com.zeitheron.thaumicadditions.items.ItemCrystalBag;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.gui.IGuiCallback;

public class GuiCallbackCrystalBag implements IGuiCallback
{
    public Object getServerGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
        ItemStack held = player.func_184586_b(EnumHand.MAIN_HAND);
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemCrystalBag) {
            return new ContainerCrystalBag(player, EnumHand.MAIN_HAND);
        }
        held = player.func_184586_b(EnumHand.OFF_HAND);
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemCrystalBag) {
            return new ContainerCrystalBag(player, EnumHand.OFF_HAND);
        }
        return null;
    }
    
    public Object getClientGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
        final ContainerCrystalBag c = (ContainerCrystalBag)Cast.cast(this.getServerGuiElement(player, world, pos), (Class)ContainerCrystalBag.class);
        return (c != null) ? new GuiCrystalBag(c) : null;
    }
}
