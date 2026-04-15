// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.particle;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import mekanism.api.EnumColor;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import mekanism.common.base.ITieredTile;
import net.minecraft.world.IBlockAccess;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MekanismParticleHelper
{
    private static final double OFFSET_1 = 0.20000000298023224;
    private static final double OFFSET_2 = 0.10000000149011612;
    
    public static boolean addBlockHitEffects(final World world, final BlockPos pos, final EnumFacing side, final ParticleManager manager) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe((IBlockAccess)world, pos);
        EnumColor color = null;
        IBlockState iblockstate = world.func_180495_p(pos);
        iblockstate = iblockstate.func_177230_c().func_176221_a(iblockstate, (IBlockAccess)world, pos);
        if (tile instanceof ITieredTile) {
            color = ((ITieredTile)tile).getTier().getColor();
        }
        if (iblockstate.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
            final int blockX = pos.func_177958_n();
            final int blockY = pos.func_177956_o();
            final int blockZ = pos.func_177952_p();
            final AxisAlignedBB axisalignedbb = iblockstate.func_185900_c((IBlockAccess)world, pos);
            double particleX = blockX + world.field_73012_v.nextDouble() * (axisalignedbb.field_72336_d - axisalignedbb.field_72340_a - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72340_a;
            double particleY = blockY + world.field_73012_v.nextDouble() * (axisalignedbb.field_72337_e - axisalignedbb.field_72338_b - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72338_b;
            double particleZ = blockZ + world.field_73012_v.nextDouble() * (axisalignedbb.field_72334_f - axisalignedbb.field_72339_c - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72339_c;
            switch (side) {
                case DOWN: {
                    particleY = blockY + axisalignedbb.field_72338_b - 0.10000000149011612;
                    break;
                }
                case UP: {
                    particleY = blockY + axisalignedbb.field_72337_e + 0.10000000149011612;
                    break;
                }
                case NORTH: {
                    particleZ = blockZ + axisalignedbb.field_72339_c - 0.10000000149011612;
                    break;
                }
                case SOUTH: {
                    particleZ = blockZ + axisalignedbb.field_72334_f + 0.10000000149011612;
                    break;
                }
                case WEST: {
                    particleX = blockX + axisalignedbb.field_72340_a - 0.10000000149011612;
                    break;
                }
                case EAST: {
                    particleX = blockX + axisalignedbb.field_72336_d + 0.10000000149011612;
                    break;
                }
            }
            manager.func_78873_a(new TieredParticleDigging(world, particleX, particleY, particleZ, 0.0, 0.0, 0.0, iblockstate, color).func_174846_a(pos).func_70543_e(0.2f).func_70541_f(0.6f));
        }
        return true;
    }
}
