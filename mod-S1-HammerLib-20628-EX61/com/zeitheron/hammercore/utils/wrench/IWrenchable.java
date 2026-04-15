// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.wrench;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.WorldLocation;

public interface IWrenchable
{
    boolean onWrenchUsed(final WorldLocation p0, final EntityPlayer p1, final EnumHand p2);
}
