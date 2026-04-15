// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BlockFilterAir$ implements BlockFilter
{
    public static final BlockFilterAir$ MODULE$;
    
    static {
        new BlockFilterAir$();
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        return world.func_175623_d(pos);
    }
    
    @Override
    public String getDescription() {
        return "[AIR]";
    }
    
    private BlockFilterAir$() {
        MODULE$ = this;
    }
}
