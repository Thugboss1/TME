// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.devices;

import thaumcraft.common.lib.utils.Utils;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.common.lib.utils.BlockStateUtils;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import thaumcraft.common.tiles.devices.TileVisGenerator;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockEnabled;
import thaumcraft.common.blocks.IBlockFacing;
import thaumcraft.common.blocks.BlockTCDevice;

public class BlockVisGenerator extends BlockTCDevice implements IBlockFacing, IBlockEnabled
{
    public BlockVisGenerator() {
        super(Material.field_151575_d, TileVisGenerator.class, "vis_generator");
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Override
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final TileEntity tileentity = worldIn.func_175625_s(pos.func_177972_a(face));
            if (tileentity != null && tileentity.hasCapability(CapabilityEnergy.ENERGY, face.func_176734_d())) {
                final IEnergyStorage capability = (IEnergyStorage)tileentity.getCapability(CapabilityEnergy.ENERGY, face.func_176734_d());
                if (capability.canReceive()) {
                    IBlockState bs = this.func_176223_P();
                    bs = bs.func_177226_a((IProperty)IBlockFacing.FACING, (Comparable)face);
                    bs = bs.func_177226_a((IProperty)IBlockEnabled.ENABLED, (Comparable)true);
                    return bs;
                }
            }
        }
        return super.func_180642_a(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final Block block = state.func_177230_c();
        if (block.hasTileEntity(state)) {
            final TileEntity tileentity = world.func_175625_s(pos);
            if (tileentity != null) {
                final EnumFacing face = BlockStateUtils.getFacing(state);
                if (tileentity.hasCapability(CapabilityEnergy.ENERGY, face)) {
                    final IEnergyStorage capability = (IEnergyStorage)tileentity.getCapability(CapabilityEnergy.ENERGY, face);
                    if (capability.getEnergyStored() > 0) {
                        final double x = (face.func_82601_c() == 0) ? (rand.nextGaussian() * 0.1) : (face.func_82601_c() * 0.1);
                        final double y = (face.func_96559_d() == 0) ? (rand.nextGaussian() * 0.1) : (face.func_96559_d() * 0.1);
                        final double z = (face.func_82599_e() == 0) ? (rand.nextGaussian() * 0.1) : (face.func_82599_e() * 0.1);
                        FXDispatcher.INSTANCE.spark(pos.func_177958_n() + 0.5 + x, pos.func_177956_o() + 0.5 + y, pos.func_177952_p() + 0.5 + z, 0.66f + rand.nextFloat(), 0.65f + rand.nextFloat() * 0.1f, 1.0f, 1.0f, 0.8f);
                    }
                }
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return Utils.rotateBlockAABB(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.875, 0.75), BlockStateUtils.getFacing(this.func_176201_c(state)));
    }
}
