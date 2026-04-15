// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

public abstract class ItemCover$class
{
    public static void tickCover(final ItemCover $this, final TileCoverable te, final EnumFacing side, final ItemStack cover) {
    }
    
    public static boolean clickCover(final ItemCover $this, final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayer player) {
        return false;
    }
    
    public static boolean isEmittingSignal(final ItemCover $this, final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return false;
    }
    
    public static ItemStack onInstall(final ItemCover $this, final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayerMP player) {
        return cover;
    }
    
    public static ItemStack onRemove(final ItemCover $this, final ItemStack cover) {
        return cover;
    }
    
    public static ItemStack getDisplayItem(final ItemCover $this, final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return cover;
    }
    
    public static void $init$(final ItemCover $this) {
    }
}
