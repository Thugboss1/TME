// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockMetalDevice0 extends BlockIETileProvider<BlockTypes_MetalDevice0>
{
    public BlockMetalDevice0() {
        super("metal_device0", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalDevice0.class), ItemBlockIEBase.class, new Object[] { IEProperties.MULTIBLOCKSLAVE, IEProperties.SIDECONFIG[0], IEProperties.SIDECONFIG[1], IEProperties.SIDECONFIG[2], IEProperties.SIDECONFIG[3], IEProperties.SIDECONFIG[4], IEProperties.SIDECONFIG[5] });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setMetaBlockLayer(BlockTypes_MetalDevice0.FLUID_PLACER.getMeta(), BlockRenderLayer.CUTOUT);
        this.setNotNormalBlock(BlockTypes_MetalDevice0.FLUID_PUMP.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice0.FLUID_PLACER.getMeta());
        this.setMetaMobilityFlag(BlockTypes_MetalDevice0.FLUID_PUMP.getMeta(), EnumPushReaction.BLOCK);
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (BlockTypes_MetalDevice0.values()[meta] == BlockTypes_MetalDevice0.FLUID_PUMP) {
            return "fluid_pump";
        }
        return null;
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_77952_i() == BlockTypes_MetalDevice0.FLUID_PUMP.getMeta()) {
            final BlockPos above = pos.func_177984_a();
            return !world.func_189509_E(above) && world.func_180495_p(above).func_177230_c().func_176200_f((IBlockAccess)world, above);
        }
        return true;
    }
    
    @Override
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        return state;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        return !(te instanceof TileEntityFluidPump) || !((TileEntityFluidPump)te).dummy || side == EnumFacing.UP;
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_MetalDevice0 type) {
        switch (type) {
            case CAPACITOR_LV: {
                return new TileEntityCapacitorLV();
            }
            case CAPACITOR_MV: {
                return new TileEntityCapacitorMV();
            }
            case CAPACITOR_HV: {
                return new TileEntityCapacitorHV();
            }
            case CAPACITOR_CREATIVE: {
                return new TileEntityCapacitorCreative();
            }
            case BARREL: {
                return new TileEntityMetalBarrel();
            }
            case FLUID_PUMP: {
                return new TileEntityFluidPump();
            }
            case FLUID_PLACER: {
                return new TileEntityFluidPlacer();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
}
