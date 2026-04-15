// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Optional;

public interface IRemoteTarget
{
    Optional<Pair<World, BlockPos>> getTargetPos();
    
    void onSuccessfulInteract(final World p0, final BlockPos p1, @Nullable final EnumFacing p2, final boolean p3);
}
