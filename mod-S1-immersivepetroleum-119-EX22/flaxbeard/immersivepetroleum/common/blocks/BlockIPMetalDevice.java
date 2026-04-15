// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityGasGenerator;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityAutoLubricator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import flaxbeard.immersivepetroleum.common.blocks.metal.BlockTypes_IPMetalDevice;

public class BlockIPMetalDevice extends BlockIPTileProvider<BlockTypes_IPMetalDevice>
{
    public BlockIPMetalDevice() {
        super("metal_device", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_IPMetalDevice.class), ItemBlockIPBase.class, new Object[] { IEProperties.FACING_HORIZONTAL, IEProperties.MULTIBLOCKSLAVE });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.field_149786_r = 0;
        this.setNotNormalBlock(BlockTypes_IPMetalDevice.GAS_GENERATOR.getMeta());
        this.setNotNormalBlock(BlockTypes_IPMetalDevice.AUTOMATIC_LUBRICATOR.getMeta());
        this.setMetaBlockLayer(BlockTypes_IPMetalDevice.AUTOMATIC_LUBRICATOR.getMeta(), BlockRenderLayer.CUTOUT);
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        return null;
    }
    
    @Override
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        return state;
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        switch (BlockTypes_IPMetalDevice.values()[meta]) {
            case AUTOMATIC_LUBRICATOR: {
                return (TileEntity)new TileEntityAutoLubricator();
            }
            case GAS_GENERATOR: {
                return (TileEntity)new TileEntityGasGenerator();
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
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        return stack.func_77952_i() != BlockTypes_IPMetalDevice.AUTOMATIC_LUBRICATOR.getMeta() || world.func_180495_p(pos.func_177982_a(0, 1, 0)).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177982_a(0, 1, 0));
    }
    
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        if (this.func_176201_c(state) == BlockTypes_IPMetalDevice.GAS_GENERATOR.getMeta()) {
            return EnumBlockRenderType.MODEL;
        }
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (this.func_176201_c(state) != BlockTypes_IPMetalDevice.GAS_GENERATOR.getMeta()) {
            return false;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityGasGenerator) {
            return side == EnumFacing.UP || side == ((TileEntityGasGenerator)te).facing.func_176734_d();
        }
        return side == EnumFacing.UP;
    }
}
