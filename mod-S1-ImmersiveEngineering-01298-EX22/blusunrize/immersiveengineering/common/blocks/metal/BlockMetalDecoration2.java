// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.BlockFaceShape;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWallmount;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenPost;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import net.minecraftforge.common.property.Properties;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.api.IPostBlock;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockMetalDecoration2 extends BlockIETileProvider<BlockTypes_MetalDecoration2> implements IPostBlock
{
    public BlockMetalDecoration2() {
        super("metal_decoration2", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalDecoration2.class), ItemBlockIEBase.class, new Object[] { IEProperties.FACING_ALL, IEProperties.MULTIBLOCKSLAVE, IEProperties.INT_4, Properties.AnimationProperty, IOBJModelCallback.PROPERTY, IEProperties.CONNECTIONS });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setAllNotNormalBlock();
        this.setMetaBlockLayer(BlockTypes_MetalDecoration2.RAZOR_WIRE.getMeta(), BlockRenderLayer.CUTOUT, BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setMetaBlockLayer(BlockTypes_MetalDecoration2.STEEL_SLOPE.getMeta(), BlockRenderLayer.CUTOUT_MIPPED);
        this.setMetaBlockLayer(BlockTypes_MetalDecoration2.ALU_SLOPE.getMeta(), BlockRenderLayer.CUTOUT_MIPPED);
        this.field_149786_r = 0;
        this.setMetaMobilityFlag(BlockTypes_MetalDecoration2.STEEL_POST.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_MetalDecoration2.ALUMINUM_POST.getMeta(), EnumPushReaction.BLOCK);
    }
    
    @Override
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        if (this.func_176201_c(state) == BlockTypes_MetalDecoration2.ALUMINUM_POST.getMeta() || this.func_176201_c(state) == BlockTypes_MetalDecoration2.STEEL_POST.getMeta()) {
            return;
        }
        super.getDrops(drops, world, pos, state, fortune);
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityWoodenPost && !((TileEntityWoodenPost)tileEntity).isDummy() && !world.field_72995_K && world.func_82736_K().func_82766_b("doTileDrops") && !world.restoringBlockSnapshots) {
            world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, new ItemStack((Block)this, 1, this.func_176201_c(state))));
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean canBeConnectedTo(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final int meta = this.func_176201_c(world.func_180495_p(pos));
        if (meta == BlockTypes_MetalDecoration2.STEEL_WALLMOUNT.getMeta() || meta == BlockTypes_MetalDecoration2.ALUMINUM_WALLMOUNT.getMeta()) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileEntityWallmount) {
                if (facing == EnumFacing.UP) {
                    return ((TileEntityWallmount)te).orientation == 0 || ((TileEntityWallmount)te).orientation == 2;
                }
                if (facing == EnumFacing.DOWN) {
                    return ((TileEntityWallmount)te).orientation == 1 || ((TileEntityWallmount)te).orientation == 3;
                }
                return facing == ((((TileEntityWallmount)te).orientation > 1) ? ((TileEntityWallmount)te).facing.func_176734_d() : ((TileEntityWallmount)te).facing);
            }
        }
        return super.canBeConnectedTo(world, pos, facing);
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityWoodenPost) {
            return (((TileEntityWoodenPost)te).dummy == 0) ? (side == EnumFacing.DOWN) : ((((TileEntityWoodenPost)te).dummy == 3) ? (side == EnumFacing.UP) : ((((TileEntityWoodenPost)te).dummy > 3) ? (side.func_176740_k() == EnumFacing.Axis.Y) : (side.func_176740_k() != EnumFacing.Axis.Y)));
        }
        if (!(te instanceof TileEntityWallmount)) {
            return super.isSideSolid(state, world, pos, side);
        }
        if (side == EnumFacing.UP) {
            return ((TileEntityWallmount)te).orientation == 0 || ((TileEntityWallmount)te).orientation == 2;
        }
        if (side == EnumFacing.DOWN) {
            return ((TileEntityWallmount)te).orientation == 1 || ((TileEntityWallmount)te).orientation == 3;
        }
        return side == ((((TileEntityWallmount)te).orientation > 1) ? ((TileEntityWallmount)te).facing.func_176734_d() : ((TileEntityWallmount)te).facing);
    }
    
    @Override
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_MetalDecoration2.STEEL_WALLMOUNT.getMeta() || meta == BlockTypes_MetalDecoration2.ALUMINUM_WALLMOUNT.getMeta()) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileEntityWallmount) {
                if (side == EnumFacing.UP) {
                    return (((TileEntityWallmount)te).orientation == 0 || ((TileEntityWallmount)te).orientation == 2) ? BlockFaceShape.CENTER : BlockFaceShape.UNDEFINED;
                }
                if (side == EnumFacing.DOWN) {
                    return (((TileEntityWallmount)te).orientation == 1 || ((TileEntityWallmount)te).orientation == 3) ? BlockFaceShape.CENTER : BlockFaceShape.UNDEFINED;
                }
                return (side == ((((TileEntityWallmount)te).orientation > 1) ? ((TileEntityWallmount)te).facing.func_176734_d() : ((TileEntityWallmount)te).facing)) ? BlockFaceShape.CENTER : BlockFaceShape.UNDEFINED;
            }
        }
        return BlockFaceShape.SOLID;
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_77952_i() == BlockTypes_MetalDecoration2.STEEL_POST.getMeta() || stack.func_77952_i() == BlockTypes_MetalDecoration2.ALUMINUM_POST.getMeta()) {
            for (int hh = 1; hh <= 3; ++hh) {
                final BlockPos pos2 = pos.func_177981_b(hh);
                if (world.func_189509_E(pos2) || !world.func_180495_p(pos2).func_177230_c().func_176200_f((IBlockAccess)world, pos2)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return world.func_175625_s(pos) instanceof TileEntityWoodenPost;
    }
    
    @Override
    public TileEntity createBasicTE(final World worldIn, final BlockTypes_MetalDecoration2 type) {
        switch (type) {
            case STEEL_POST: {
                return new TileEntityWoodenPost();
            }
            case STEEL_WALLMOUNT: {
                return new TileEntityWallmount();
            }
            case ALUMINUM_POST: {
                return new TileEntityWoodenPost();
            }
            case ALUMINUM_WALLMOUNT: {
                return new TileEntityWallmount();
            }
            case LANTERN: {
                return new TileEntityLantern();
            }
            case RAZOR_WIRE: {
                return new TileEntityRazorWire();
            }
            case TOOLBOX: {
                return new TileEntityToolbox();
            }
            case STEEL_SLOPE:
            case ALU_SLOPE: {
                return new TileEntityStructuralArm();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public boolean canConnectTransformer(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final BlockTypes_MetalDecoration2 type = (BlockTypes_MetalDecoration2)state.func_177229_b((IProperty)this.property);
        final boolean slave = (boolean)state.func_177229_b((IProperty)IEProperties.MULTIBLOCKSLAVE);
        return slave && (type == BlockTypes_MetalDecoration2.STEEL_POST || type == BlockTypes_MetalDecoration2.ALUMINUM_POST);
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean allowWirecutterHarvest(final IBlockState state) {
        return this.func_176201_c(state) == BlockTypes_MetalDecoration2.RAZOR_WIRE.getMeta();
    }
}
