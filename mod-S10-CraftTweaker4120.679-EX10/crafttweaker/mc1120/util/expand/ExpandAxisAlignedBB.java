// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.util.expand;

import crafttweaker.api.world.IVector3d;
import crafttweaker.api.world.IBlockPos;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.math.AxisAlignedBB;
import crafttweaker.api.util.IAxisAlignedBB;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.util.IAxisAlignedBB")
@ZenRegister
public class ExpandAxisAlignedBB
{
    @ZenMethodStatic
    public static IAxisAlignedBB create(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        final AxisAlignedBB aabb = new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ);
        return CraftTweakerMC.getIAxisAlignedBB(aabb);
    }
    
    @ZenMethodStatic
    public static IAxisAlignedBB create(final IBlockPos pos) {
        final AxisAlignedBB aabb = new AxisAlignedBB(CraftTweakerMC.getBlockPos(pos));
        return CraftTweakerMC.getIAxisAlignedBB(aabb);
    }
    
    @ZenMethodStatic
    public static IAxisAlignedBB create(final IBlockPos pos1, final IBlockPos pos2) {
        final AxisAlignedBB aabb = new AxisAlignedBB(CraftTweakerMC.getBlockPos(pos1), CraftTweakerMC.getBlockPos(pos2));
        return CraftTweakerMC.getIAxisAlignedBB(aabb);
    }
    
    @ZenMethodStatic
    public static IAxisAlignedBB create(final IVector3d min, final IVector3d max) {
        final AxisAlignedBB aabb = new AxisAlignedBB(CraftTweakerMC.getVec3d(min), CraftTweakerMC.getVec3d(max));
        return CraftTweakerMC.getIAxisAlignedBB(aabb);
    }
}
