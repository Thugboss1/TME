// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;

public abstract class GuiProvider$class
{
    @SideOnly(Side.CLIENT)
    public static Object getGui(final GuiProvider $this, final TileEntity te, final EntityPlayer player) {
        return (te == null) ? null : $this.getGui((Object)te, player);
    }
    
    public static Object getContainer(final GuiProvider $this, final TileEntity te, final EntityPlayer player) {
        return (te == null) ? null : $this.getContainer((Object)te, player);
    }
    
    public static void $init$(final GuiProvider $this) {
    }
}
