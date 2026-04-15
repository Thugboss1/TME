// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface ISustainsPlantType
{
    boolean canSustainPlantType(final IBlockAccess p0, final BlockPos p1, final EnumPlantType p2);
}
