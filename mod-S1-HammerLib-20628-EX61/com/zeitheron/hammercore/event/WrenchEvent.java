// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class WrenchEvent extends Event
{
    public final EntityPlayer player;
    public final BlockPos pos;
    public final EnumHand hand;
    @Nullable
    public final EnumFacing facing;
    
    public WrenchEvent(final EntityPlayer player, final BlockPos pos, final EnumHand hand, @Nullable final EnumFacing facing) {
        this.player = player;
        this.pos = pos;
        this.hand = hand;
        this.facing = facing;
    }
}
