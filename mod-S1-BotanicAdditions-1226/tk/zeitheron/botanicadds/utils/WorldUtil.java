// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.utils;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WorldUtil
{
    public static boolean isSnowingAt(final World world, final BlockPos position) {
        return world.func_72896_J() && !world.func_175727_C(position) && world.func_175710_j(position);
    }
}
