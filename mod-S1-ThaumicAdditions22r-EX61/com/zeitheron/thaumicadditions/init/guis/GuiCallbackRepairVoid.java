// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init.guis;

import com.zeitheron.thaumicadditions.inventory.gui.GuiRepairVoid;
import com.zeitheron.thaumicadditions.inventory.container.ContainerRepairVoid;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.gui.IGuiCallback;

public class GuiCallbackRepairVoid implements IGuiCallback
{
    public Object getServerGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
        return new ContainerRepairVoid(player.field_71071_by, world, pos, player);
    }
    
    public Object getClientGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
        return new GuiRepairVoid(player.field_71071_by, world, pos);
    }
}
