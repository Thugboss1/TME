// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;

public interface ITooltipTile
{
    public static final ProgressBar[] NO_BARS = new ProgressBar[0];
    
    void getTextTooltip(final List<String> p0, final EntityPlayer p1);
    
    default boolean isEngineSupported(final eTooltipEngine engine) {
        return true;
    }
    
    default boolean hasProgressBars(final EntityPlayer player) {
        final ProgressBar[] bars = this.getProgressBars(player);
        return bars != null && bars.length > 0;
    }
    
    default ProgressBar[] getProgressBars(final EntityPlayer player) {
        return ITooltipTile.NO_BARS;
    }
    
    default boolean hasItemIconOverride() {
        return false;
    }
    
    default ItemStack getItemIconOverride() {
        return ItemStack.field_190927_a;
    }
}
