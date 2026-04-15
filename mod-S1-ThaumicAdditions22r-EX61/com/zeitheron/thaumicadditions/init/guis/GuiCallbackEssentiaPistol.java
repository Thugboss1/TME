// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init.guis;

import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.items.weapons.ItemEssentiaPistol;
import net.minecraft.util.EnumHand;
import com.zeitheron.thaumicadditions.inventory.gui.GuiEssentiaPistol;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.thaumicadditions.inventory.container.ContainerEssentiaPistol;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.gui.IGuiCallback;

public class GuiCallbackEssentiaPistol implements IGuiCallback
{
    public Object getClientGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
        final ContainerEssentiaPistol c = (ContainerEssentiaPistol)Cast.cast(this.getServerGuiElement(player, world, pos), (Class)ContainerEssentiaPistol.class);
        return (c != null) ? new GuiEssentiaPistol(c) : null;
    }
    
    public Object getServerGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
        ItemStack held = player.func_184586_b(EnumHand.MAIN_HAND);
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemEssentiaPistol) {
            return new ContainerEssentiaPistol(player, EnumHand.MAIN_HAND);
        }
        held = player.func_184586_b(EnumHand.OFF_HAND);
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemEssentiaPistol) {
            return new ContainerEssentiaPistol(player, EnumHand.OFF_HAND);
        }
        return null;
    }
}
