// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import mekanism.common.base.ISustainedInventory;
import mekanism.api.energy.IEnergizedItem;
import mekanism.common.base.ITierItem;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.security.ISecurityItem;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.MekanismBlocks;
import net.minecraft.util.EnumBlockRenderType;
import mekanism.api.IMekWrench;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import mekanism.common.integration.wrenches.Wrenches;
import net.minecraft.util.EnumHand;
import mekanism.common.util.SecurityUtils;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.item.ItemBlockEnergyCube;
import mekanism.common.tier.EnergyCubeTier;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.states.BlockStateFacing;
import mekanism.common.tile.TileEntityEnergyCube;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import mekanism.common.block.states.BlockStateEnergyCube;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;

public class BlockEnergyCube extends BlockMekanismContainer
{
    public BlockEnergyCube() {
        super(Material.field_151573_f);
        this.func_149711_c(2.0f);
        this.func_149752_b(4.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateEnergyCube(this);
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe(worldIn, pos);
        if (tile instanceof TileEntityEnergyCube) {
            final TileEntityEnergyCube cube = (TileEntityEnergyCube)tile;
            if (cube.facing != null) {
                state = state.func_177226_a((IProperty)BlockStateFacing.facingProperty, (Comparable)cube.facing);
            }
            if (cube.tier != null) {
                state = state.func_177226_a((IProperty)BlockStateEnergyCube.typeProperty, (Comparable)cube.tier);
            }
        }
        return state;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileEntityBasicBlock) {
                ((TileEntityBasicBlock)tileEntity).onNeighborChange(neighborBlock);
            }
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        if (tileEntity == null) {
            return;
        }
        final int height = Math.round(placer.field_70125_A);
        EnumFacing change = EnumFacing.SOUTH;
        if (height >= 65) {
            change = EnumFacing.UP;
        }
        else if (height <= -65) {
            change = EnumFacing.DOWN;
        }
        else {
            final int side = MathHelper.func_76128_c(placer.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
            switch (side) {
                case 0: {
                    change = EnumFacing.NORTH;
                    break;
                }
                case 1: {
                    change = EnumFacing.EAST;
                    break;
                }
                case 2: {
                    change = EnumFacing.SOUTH;
                    break;
                }
                case 3: {
                    change = EnumFacing.WEST;
                    break;
                }
            }
        }
        tileEntity.setFacing(change);
        tileEntity.redstone = (world.func_175687_A(pos) > 0);
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final EnergyCubeTier tier : EnergyCubeTier.values()) {
            final ItemStack discharged = new ItemStack((Block)this);
            ((ItemBlockEnergyCube)discharged.func_77973_b()).setBaseTier(discharged, tier.getBaseTier());
            list.add((Object)discharged);
            final ItemStack charged = new ItemStack((Block)this);
            ((ItemBlockEnergyCube)charged.func_77973_b()).setBaseTier(charged, tier.getBaseTier());
            ((ItemBlockEnergyCube)charged.func_77973_b()).setEnergy(charged, tier.getMaxEnergy());
            list.add((Object)charged);
        }
    }
    
    @Deprecated
    public float func_180647_a(final IBlockState state, @Nonnull final EntityPlayer player, @Nonnull final World world, @Nonnull final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return SecurityUtils.canAccess(player, tile) ? super.func_180647_a(state, player, world, pos) : 0.0f;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer entityplayer, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntityEnergyCube tileEntity = (TileEntityEnergyCube)world.func_175625_s(pos);
        final ItemStack stack = entityplayer.func_184586_b(hand);
        if (!stack.func_190926_b()) {
            final IMekWrench wrenchHandler = Wrenches.getHandler(stack);
            if (wrenchHandler != null) {
                final RayTraceResult raytrace = new RayTraceResult(new Vec3d((double)hitX, (double)hitY, (double)hitZ), side, pos);
                if (wrenchHandler.canUseWrench(entityplayer, hand, stack, raytrace)) {
                    if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                        wrenchHandler.wrenchUsed(entityplayer, hand, stack, raytrace);
                        if (entityplayer.func_70093_af()) {
                            MekanismUtils.dismantleBlock((Block)this, state, world, pos);
                            return true;
                        }
                        if (tileEntity != null) {
                            tileEntity.setFacing(tileEntity.facing.func_176732_a(side.func_176740_k()));
                            world.func_175685_c(pos, (Block)this, true);
                        }
                    }
                    else {
                        SecurityUtils.displayNoAccess(entityplayer);
                    }
                    return true;
                }
            }
        }
        if (tileEntity != null && !entityplayer.func_70093_af()) {
            if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                entityplayer.openGui((Object)Mekanism.instance, 8, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
            else {
                SecurityUtils.displayNoAccess(entityplayer);
            }
            return true;
        }
        return false;
    }
    
    public TileEntity func_149915_a(@Nonnull final World world, final int meta) {
        return new TileEntityEnergyCube();
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Nonnull
    @Override
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        final TileEntityEnergyCube tileEntity = (TileEntityEnergyCube)world.func_175625_s(pos);
        final ItemStack itemStack = new ItemStack(MekanismBlocks.EnergyCube);
        if (!itemStack.func_77942_o()) {
            itemStack.func_77982_d(new NBTTagCompound());
        }
        if (tileEntity != null) {
            final ISecurityItem securityItem = (ISecurityItem)itemStack.func_77973_b();
            if (securityItem.hasSecurity(itemStack)) {
                securityItem.setOwnerUUID(itemStack, tileEntity.getSecurity().getOwnerUUID());
                securityItem.setSecurity(itemStack, tileEntity.getSecurity().getMode());
            }
            tileEntity.getConfig().write(ItemDataUtils.getDataMap(itemStack));
            tileEntity.getEjector().write(ItemDataUtils.getDataMap(itemStack));
        }
        final ITierItem tierItem = (ITierItem)itemStack.func_77973_b();
        tierItem.setBaseTier(itemStack, tileEntity.tier.getBaseTier());
        final IEnergizedItem energizedItem = (IEnergizedItem)itemStack.func_77973_b();
        energizedItem.setEnergy(itemStack, tileEntity.electricityStored);
        final ISustainedInventory inventory = (ISustainedInventory)itemStack.func_77973_b();
        inventory.setInventory(tileEntity.getInventory(new Object[0]), itemStack);
        return itemStack;
    }
    
    @Deprecated
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    @Deprecated
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntityEnergyCube tileEntity = (TileEntityEnergyCube)world.func_175625_s(pos);
        return tileEntity.getRedstoneLevel();
    }
    
    @Deprecated
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public EnumFacing[] getValidRotations(final World world, @Nonnull final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        final EnumFacing[] valid = new EnumFacing[6];
        if (tile instanceof TileEntityBasicBlock) {
            final TileEntityBasicBlock basicTile = (TileEntityBasicBlock)tile;
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                if (basicTile.canSetFacing(dir)) {
                    valid[dir.ordinal()] = dir;
                }
            }
        }
        return valid;
    }
    
    public boolean rotateBlock(final World world, @Nonnull final BlockPos pos, @Nonnull final EnumFacing axis) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBasicBlock) {
            final TileEntityBasicBlock basicTile = (TileEntityBasicBlock)tile;
            if (basicTile.canSetFacing(axis)) {
                basicTile.setFacing(axis);
                return true;
            }
        }
        return false;
    }
}
