// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import java.util.List;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.PoolVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.Block;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.common.block.BlockMod;

public class BlockPool extends BlockMod implements IWandHUD, IWandable, ILexiconable
{
    private static final AxisAlignedBB AABB;
    private static final AxisAlignedBB BOTTOM_AABB;
    private static final AxisAlignedBB NORTH_AABB;
    private static final AxisAlignedBB SOUTH_AABB;
    private static final AxisAlignedBB WEST_AABB;
    private static final AxisAlignedBB EAST_AABB;
    
    public BlockPool() {
        super(Material.field_151576_e, "pool");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        BotaniaAPI.blacklistBlockFromMagnet(this, 32767);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.POOL_VARIANT, (Comparable)PoolVariant.DEFAULT).func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.POOL_VARIANT, (IProperty)BotaniaStateProps.COLOR });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((PoolVariant)state.func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta > PoolVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POOL_VARIANT, (Comparable)PoolVariant.values()[meta]);
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TilePool) {
            return state.func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)((TilePool)te).color);
        }
        return state.func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockPool.AABB;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TilePool && !((TilePool)te).fragile) {
            super.getDrops((NonNullList)drops, world, pos, state, fortune);
        }
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack tool) {
        super.func_180657_a(world, player, pos, state, te, tool);
        world.func_175698_g(pos);
    }
    
    public void func_149666_a(final CreativeTabs par2, final NonNullList<ItemStack> par3) {
        par3.add((Object)new ItemStack((Block)this, 1, 0));
        par3.add((Object)new ItemStack((Block)this, 1, 2));
        par3.add((Object)new ItemStack((Block)this, 1, 3));
        par3.add((Object)new ItemStack((Block)this, 1, 1));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePool();
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (entity instanceof EntityItem) {
            final TilePool tile = (TilePool)world.func_175625_s(pos);
            if (tile.collideEntityItem((EntityItem)entity)) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, pos);
            }
        }
    }
    
    public void func_185477_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> boxes, final Entity entity, final boolean isActualState) {
        func_185492_a(pos, entityBox, (List)boxes, BlockPool.BOTTOM_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockPool.NORTH_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockPool.SOUTH_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockPool.WEST_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockPool.EAST_AABB);
    }
    
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.DOWN;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        if (state.func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT) == PoolVariant.FABULOUS) {
            return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
        }
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TilePool pool = (TilePool)world.func_175625_s(pos);
        return TilePool.calculateComparatorLevel(pool.getCurrentMana(), pool.manaCap);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TilePool)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        ((TilePool)world.func_175625_s(pos)).onWanded(player, stack);
        return true;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return (world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT) == PoolVariant.FABULOUS) ? LexiconData.rainbowRod : LexiconData.pool;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.COLOR }).func_178441_a());
        ModelHandler.registerBlockToState(this, PoolVariant.values().length);
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        BOTTOM_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
        NORTH_AABB = new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 0.5, 1.0);
        SOUTH_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 0.0625);
        WEST_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 0.5, 1.0);
        EAST_AABB = new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 0.5, 1.0);
    }
}
