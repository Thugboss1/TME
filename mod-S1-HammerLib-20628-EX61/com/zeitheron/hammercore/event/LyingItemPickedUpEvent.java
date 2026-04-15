// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.event.entity.player.PlayerEvent;

@Cancelable
public class LyingItemPickedUpEvent extends PlayerEvent
{
    public final BlockPos pickPos;
    public ItemStack drop;
    public final boolean natural;
    
    public LyingItemPickedUpEvent(final EntityPlayer player, final BlockPos pickPos, final ItemStack pickedStack, final boolean natural) {
        super(player);
        this.pickPos = pickPos;
        this.drop = pickedStack;
        this.natural = natural;
    }
}
