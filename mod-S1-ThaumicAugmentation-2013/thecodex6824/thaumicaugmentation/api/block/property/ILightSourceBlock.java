// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyInteger;

public interface ILightSourceBlock
{
    public static final PropertyInteger LIGHT_LEVEL = PropertyInteger.func_177719_a("ta_light_level", 0, 15);
    
    int getLightLevel(final IBlockState p0, final IBlockAccess p1, final BlockPos p2);
}
