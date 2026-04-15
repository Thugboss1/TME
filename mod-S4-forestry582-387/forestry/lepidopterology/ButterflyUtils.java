// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology;

import forestry.lepidopterology.entities.EntityButterfly;
import net.minecraft.entity.EntityLiving;
import forestry.core.utils.Log;
import forestry.api.lepidopterology.ButterflyManager;
import net.minecraft.util.math.BlockPos;
import forestry.api.lepidopterology.IButterfly;
import net.minecraft.world.World;

public class ButterflyUtils
{
    static boolean attemptButterflySpawn(final World world, final IButterfly butterfly, final BlockPos pos) {
        final EntityLiving entityLiving = ButterflyManager.butterflyRoot.spawnButterflyInWorld(world, butterfly.copy(), pos.func_177958_n(), pos.func_177956_o() + 0.1f, pos.func_177952_p());
        Log.trace("Spawned a butterfly '{}' at {}/{}/{}.", butterfly.getDisplayName(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        return entityLiving != null;
    }
    
    public static boolean spawnButterfly(final IButterfly butterfly, final World world, final BlockPos pos) {
        return world.func_72907_a((Class)EntityButterfly.class) <= ModuleLepidopterology.spawnConstraint && butterfly.canSpawn(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p()) && world.func_175623_d(pos) && attemptButterflySpawn(world, butterfly, pos);
    }
    
    public static boolean spawnButterflyWithoutCheck(final IButterfly butterfly, final World world, final BlockPos pos) {
        return world.func_72907_a((Class)EntityButterfly.class) <= ModuleLepidopterology.spawnConstraint && world.func_175623_d(pos) && attemptButterflySpawn(world, butterfly, pos);
    }
}
