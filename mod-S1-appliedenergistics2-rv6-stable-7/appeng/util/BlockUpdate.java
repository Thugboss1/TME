// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class BlockUpdate implements IWorldCallable<Boolean>
{
    private final BlockPos pos;
    
    BlockUpdate(final BlockPos pos) {
        this.pos = pos;
    }
    
    @Override
    public Boolean call(final World world) throws Exception {
        if (world.func_175667_e(this.pos)) {
            world.func_175685_c(this.pos, Platform.AIR_BLOCK, true);
        }
        return true;
    }
}
