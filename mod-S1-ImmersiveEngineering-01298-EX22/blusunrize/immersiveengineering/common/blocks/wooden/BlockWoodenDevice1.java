// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraftforge.common.property.Properties;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.api.IPostBlock;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockWoodenDevice1 extends BlockIETileProvider<BlockTypes_WoodenDevice1> implements IPostBlock
{
    public BlockWoodenDevice1() {
        super("wooden_device1", Material.field_151575_d, PropertyEnum.func_177709_a("type", (Class)BlockTypes_WoodenDevice1.class), ItemBlockIEBase.class, new Object[] { IEProperties.FACING_ALL, IEProperties.MULTIBLOCKSLAVE, IEProperties.INT_4, Properties.AnimationProperty });
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setAllNotNormalBlock();
        this.field_149786_r = 0;
        this.setMetaMobilityFlag(BlockTypes_WoodenDevice1.POST.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_WoodenDevice1.WATERMILL.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_WoodenDevice1.WINDMILL.getMeta(), EnumPushReaction.BLOCK);
    }
    
    @Override
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        if (this.func_176201_c(state) == BlockTypes_WoodenDevice1.POST.getMeta()) {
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
        if (meta == BlockTypes_WoodenDevice1.WALLMOUNT.getMeta()) {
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
    
    @Override
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_WoodenDevice1.WALLMOUNT.getMeta()) {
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
        if (meta == BlockTypes_WoodenDevice1.WATERMILL.getMeta() || meta == BlockTypes_WoodenDevice1.WINDMILL.getMeta()) {
            return BlockFaceShape.UNDEFINED;
        }
        return BlockFaceShape.SOLID;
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
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return world.func_175625_s(pos) instanceof TileEntityWoodenPost;
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_77952_i() == BlockTypes_WoodenDevice1.WATERMILL.getMeta()) {
            final EnumFacing f = EnumFacing.func_176733_a((double)player.field_70177_z);
            for (int hh = -2; hh <= 2; ++hh) {
                for (int ww = -2; ww <= 2; ++ww) {
                    if ((hh > -2 && hh < 2) || (ww > -2 && ww < 2)) {
                        final BlockPos pos2 = pos.func_177982_a((f.func_176740_k() == EnumFacing.Axis.Z) ? ww : 0, hh, (f.func_176740_k() == EnumFacing.Axis.Z) ? 0 : ww);
                        if (world.func_189509_E(pos2) || !world.func_180495_p(pos2).func_177230_c().func_176200_f((IBlockAccess)world, pos2)) {
                            return false;
                        }
                    }
                }
            }
        }
        else if (stack.func_77952_i() == BlockTypes_WoodenDevice1.POST.getMeta()) {
            for (int hh2 = 1; hh2 <= 3; ++hh2) {
                final BlockPos pos3 = pos.func_177982_a(0, hh2, 0);
                if (world.func_189509_E(pos3) || !world.func_180495_p(pos3).func_177230_c().func_176200_f((IBlockAccess)world, pos3)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_WoodenDevice1 type) {
        switch (type) {
            case WATERMILL: {
                return new TileEntityWatermill();
            }
            case WINDMILL: {
                return new TileEntityWindmill();
            }
            case POST: {
                return new TileEntityWoodenPost();
            }
            case WALLMOUNT: {
                return new TileEntityWallmount();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public boolean canConnectTransformer(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final BlockTypes_WoodenDevice1 type = (BlockTypes_WoodenDevice1)state.func_177229_b((IProperty)this.property);
        final boolean slave = (boolean)state.func_177229_b((IProperty)IEProperties.MULTIBLOCKSLAVE);
        return slave && type == BlockTypes_WoodenDevice1.POST;
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
}
