// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockBed;

public class BlockBedInject extends BlockBed
{
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)BlockBedInject.field_185512_D);
        if (state.func_177229_b((IProperty)BlockBedInject.field_176472_a) == BlockBed.EnumPartType.FOOT) {
            final BlockPos pos2 = pos.func_177972_a(enumfacing);
            if ((fromPos == null || fromPos.equals((Object)pos2)) && worldIn.func_180495_p(pos2).func_177230_c() != this) {
                worldIn.func_175698_g(pos);
            }
        }
        else {
            final BlockPos pos2 = pos.func_177972_a(enumfacing.func_176734_d());
            if ((fromPos == null || fromPos.equals((Object)pos2)) && worldIn.func_180495_p(pos2).func_177230_c() != this) {
                if (!worldIn.field_72995_K) {
                    this.func_176226_b(worldIn, pos, state, 0);
                }
                worldIn.func_175698_g(pos);
            }
        }
    }
}
