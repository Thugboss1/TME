// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block;

import net.minecraft.block.BlockHorizontal;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import com.buuz135.industrial.tile.misc.BlackHoleUnitTile;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.buuz135.industrial.proxy.client.render.LabelTESR;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;
import javax.annotation.Nullable;
import com.buuz135.industrial.proxy.block.tile.TileEntityLabel;
import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.proxy.client.infopiece.IHasDisplayStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import java.util.HashMap;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyDirection;

public class BlockLabel extends BlockBase
{
    public static final PropertyDirection FACING;
    public static AxisAlignedBB NORTH_AABB;
    public static AxisAlignedBB SOUTH_AABB;
    public static AxisAlignedBB EAST_AABB;
    public static AxisAlignedBB WEST_AABB;
    private HashMap<UUID, Long> INTERACTION_LOGGER;
    
    public BlockLabel() {
        super("black_hole_label");
        this.INTERACTION_LOGGER = new HashMap<UUID, Long>();
        this.func_149711_c(1.5f).func_149752_b(10.0f);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 4, 0), "ppp", "iri", "ppp", 'p', ItemRegistry.plastic, 'i', Items.field_151121_aF, 'r', Items.field_151137_ax);
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.func_82600_a(meta);
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockLabel.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockLabel.FACING)).func_176745_a();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)BlockLabel.FACING }).build();
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLabel.FACING, (Comparable)placer.func_174811_aO());
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)BlockLabel.FACING)) {
            case NORTH: {
                return BlockLabel.NORTH_AABB;
            }
            case SOUTH: {
                return BlockLabel.SOUTH_AABB;
            }
            case WEST: {
                return BlockLabel.WEST_AABB;
            }
            case EAST: {
                return BlockLabel.EAST_AABB;
            }
            default: {
                return BlockLabel.NORTH_AABB;
            }
        }
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return true;
    }
    
    public boolean func_176198_a(final World worldIn, final BlockPos pos, final EnumFacing side) {
        return side.func_176740_k().func_176722_c() && worldIn.func_175625_s(pos.func_177972_a(side.func_176734_d())) instanceof IHasDisplayStack;
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborChange(world, pos, neighbor);
        if (world instanceof World && !((World)world).field_72995_K) {
            final EnumFacing facing = (EnumFacing)world.func_180495_p(pos).func_177229_b((IProperty)BlockLabel.FACING);
            if (!(world.func_175625_s(pos.func_177972_a(facing)) instanceof IHasDisplayStack)) {
                ((World)world).func_175655_b(pos, true);
            }
        }
    }
    
    public boolean func_149716_u() {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
        final TileEntity tileEntity = this.createTileEntity(worldIn, state);
        worldIn.func_175690_a(pos, tileEntity);
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final TileEntityLabel tile = new TileEntityLabel();
        tile.func_145834_a(world);
        return tile;
    }
    
    @Override
    public void registerBlock(final IForgeRegistry<Block> blocks) {
        super.registerBlock(blocks);
        GameRegistry.registerTileEntity((Class)TileEntityLabel.class, new ResourceLocation("industrialforegoing", this.getRegistryName().func_110623_a() + "_tile"));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerRender() {
        super.registerRender();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityLabel.class, (TileEntitySpecialRenderer)new LabelTESR());
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity entity = worldIn.func_175625_s(pos.func_177972_a((EnumFacing)state.func_177229_b((IProperty)BlockLabel.FACING)));
        final TileEntity self = worldIn.func_175625_s(pos);
        if (!worldIn.field_72995_K && self instanceof TileEntityLabel && entity instanceof IHasDisplayStack && !((IHasDisplayStack)entity).getItemStack().hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            if (playerIn.func_70093_af()) {
                playerIn.func_184185_a(SoundEvents.field_187750_dc, 1.0f, 1.0f);
                if (((TileEntityLabel)self).getFormatType() == TileEntityLabel.FormatType.STACKS) {
                    ((TileEntityLabel)self).setFormatType(TileEntityLabel.FormatType.MILL);
                }
                else {
                    ((TileEntityLabel)self).setFormatType(TileEntityLabel.FormatType.STACKS);
                }
            }
            else if (entity instanceof BlackHoleUnitTile && entity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH)) {
                final ItemStack stack = playerIn.func_184586_b(hand);
                if (!stack.func_190926_b() && ((BlackHoleUnitTile)entity).canInsertItem(stack)) {
                    playerIn.func_184611_a(hand, ((IItemHandler)entity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH)).insertItem(0, stack, false));
                }
                else if (System.currentTimeMillis() - this.INTERACTION_LOGGER.getOrDefault(playerIn.func_110124_au(), System.currentTimeMillis()) < 300L) {
                    final IItemHandler handler = (IItemHandler)entity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH);
                    for (final ItemStack itemStack : playerIn.field_71071_by.field_70462_a) {
                        if (!itemStack.func_190926_b() && handler.insertItem(0, itemStack, true).func_190926_b()) {
                            handler.insertItem(0, itemStack.func_77946_l(), false);
                            itemStack.func_190920_e(0);
                        }
                    }
                }
                this.INTERACTION_LOGGER.put(playerIn.func_110124_au(), System.currentTimeMillis());
            }
        }
        return true;
    }
    
    public void func_180649_a(final World worldIn, final BlockPos pos, final EntityPlayer playerIn) {
        if (!worldIn.field_72995_K) {
            final TileEntity entity = worldIn.func_175625_s(pos.func_177972_a((EnumFacing)worldIn.func_180495_p(pos).func_177229_b((IProperty)BlockLabel.FACING)));
            final TileEntity self = worldIn.func_175625_s(pos);
            if (self instanceof TileEntityLabel && entity instanceof BlackHoleUnitTile && ((BlackHoleUnitTile)entity).getDisplayAmount() > 0 && !((IHasDisplayStack)entity).getItemStack().hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                ItemHandlerHelper.giveItemToPlayer(playerIn, ((IItemHandler)entity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH)).extractItem(0, playerIn.func_70093_af() ? 64 : 1, false));
            }
        }
        super.func_180649_a(worldIn, pos, playerIn);
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        BlockLabel.NORTH_AABB = new AxisAlignedBB(0.125, 0.125, 0.0, 0.875, 0.875, 0.0625);
        BlockLabel.SOUTH_AABB = new AxisAlignedBB(0.125, 0.125, 1.0, 0.875, 0.875, 0.9375);
        BlockLabel.EAST_AABB = new AxisAlignedBB(1.0, 0.125, 0.125, 0.9375, 0.875, 0.875);
        BlockLabel.WEST_AABB = new AxisAlignedBB(0.0, 0.125, 0.125, 0.0625, 0.875, 0.875);
    }
}
