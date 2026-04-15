// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.properties.IProperty;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.EnumPushReaction;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import blusunrize.immersiveengineering.common.blocks.BlockIEMultiblock;

public class BlockStoneDevice extends BlockIEMultiblock<BlockTypes_StoneDevices>
{
    private static final AxisAlignedBB AABB_CARPET;
    private static final AxisAlignedBB AABB_QUARTER;
    private static final AxisAlignedBB AABB_THREEQUARTER;
    private static final AxisAlignedBB AABB_CORESAMPLE_X;
    private static final AxisAlignedBB AABB_CORESAMPLE_Z;
    
    public BlockStoneDevice() {
        super("stone_device", Material.field_151576_e, PropertyEnum.func_177709_a("type", (Class)BlockTypes_StoneDevices.class), ItemBlockIEBase.class, new Object[] { IEProperties.BOOLEANS[0] });
        this.func_149711_c(2.0f);
        this.func_149752_b(20.0f);
        this.setAllNotNormalBlock();
        this.setMetaMobilityFlag(BlockTypes_StoneDevices.COKE_OVEN.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_StoneDevices.BLAST_FURNACE.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_StoneDevices.BLAST_FURNACE_ADVANCED.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_StoneDevices.ALLOY_SMELTER.getMeta(), EnumPushReaction.BLOCK);
        this.hasMultiblockTile[BlockTypes_StoneDevices.CONCRETE_SHEET.getMeta()] = false;
        this.hasMultiblockTile[BlockTypes_StoneDevices.CONCRETE_QUARTER.getMeta()] = false;
        this.hasMultiblockTile[BlockTypes_StoneDevices.CONCRETE_THREEQUARTER.getMeta()] = false;
        this.hasMultiblockTile[BlockTypes_StoneDevices.CORESAMPLE.getMeta()] = false;
        this.field_149786_r = 0;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        return !(te instanceof TileEntityBlastFurnaceAdvanced) || ((TileEntityBlastFurnaceAdvanced)te).field_174879_c == 1 || ((TileEntityBlastFurnaceAdvanced)te).field_174879_c == 4 || ((TileEntityBlastFurnaceAdvanced)te).field_174879_c == 7 || ((TileEntityBlastFurnaceAdvanced)te).field_174879_c == 31;
    }
    
    @Override
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BlockTypes_StoneDevices meta = (BlockTypes_StoneDevices)state.func_177229_b((IProperty)this.getMetaProperty());
        if (meta == BlockTypes_StoneDevices.CONCRETE_SHEET) {
            return BlockStoneDevice.AABB_CARPET;
        }
        if (meta == BlockTypes_StoneDevices.CONCRETE_QUARTER) {
            return BlockStoneDevice.AABB_QUARTER;
        }
        if (meta == BlockTypes_StoneDevices.CONCRETE_THREEQUARTER) {
            return BlockStoneDevice.AABB_THREEQUARTER;
        }
        if (meta == BlockTypes_StoneDevices.CORESAMPLE) {
            final TileEntity te = world.func_175625_s(pos);
            if (te != null && te instanceof TileEntityCoresample) {
                return (((TileEntityCoresample)te).facing.func_176740_k() == EnumFacing.Axis.Z) ? BlockStoneDevice.AABB_CORESAMPLE_Z : BlockStoneDevice.AABB_CORESAMPLE_X;
            }
        }
        return super.func_185496_a(state, world, pos);
    }
    
    @Override
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final BlockTypes_StoneDevices meta = (BlockTypes_StoneDevices)state.func_177229_b((IProperty)this.getMetaProperty());
        if (meta == BlockTypes_StoneDevices.CONCRETE_SHEET || meta == BlockTypes_StoneDevices.CONCRETE_QUARTER || meta == BlockTypes_StoneDevices.CONCRETE_THREEQUARTER) {
            return BlockFaceShape.UNDEFINED;
        }
        return super.func_193383_a(world, state, pos, side);
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        super.func_149666_a(tab, list);
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_StoneDevices type) {
        switch (type) {
            case COKE_OVEN: {
                return new TileEntityCokeOven();
            }
            case BLAST_FURNACE: {
                return new TileEntityBlastFurnace();
            }
            case BLAST_FURNACE_ADVANCED: {
                return new TileEntityBlastFurnaceAdvanced();
            }
            case CORESAMPLE: {
                return new TileEntityCoresample();
            }
            case ALLOY_SMELTER: {
                return new TileEntityAlloySmelter();
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        AABB_CARPET = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
        AABB_QUARTER = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.25, 1.0);
        AABB_THREEQUARTER = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.75, 1.0);
        AABB_CORESAMPLE_X = new AxisAlignedBB(0.0, 0.0, 0.28125, 1.0, 1.0, 0.71875);
        AABB_CORESAMPLE_Z = new AxisAlignedBB(0.28125, 0.0, 0.0, 0.71875, 1.0, 1.0);
    }
}
