// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public interface ITeleportEndPoint
{
    BlockPos getArrivalPos(final String p0);
    
    void entityArriving(final Entity p0);
}
