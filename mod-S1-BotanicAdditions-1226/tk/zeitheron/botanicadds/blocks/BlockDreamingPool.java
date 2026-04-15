// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import net.minecraft.block.state.BlockFaceShape;
import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import java.util.List;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import tk.zeitheron.botanicadds.blocks.tiles.TileDreamingPool;
import com.zeitheron.hammercore.api.ITileBlock;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.wand.IWandHUD;
import net.minecraft.block.Block;

public class BlockDreamingPool extends Block implements IWandHUD, IWandable, ILexiconable, ITileBlock<TileDreamingPool>
{
    private static final AxisAlignedBB AABB;
    private static final AxisAlignedBB BOTTOM_AABB;
    private static final AxisAlignedBB NORTH_AABB;
    private static final AxisAlignedBB SOUTH_AABB;
    private static final AxisAlignedBB WEST_AABB;
    private static final AxisAlignedBB EAST_AABB;
    
    public BlockDreamingPool() {
        super(Material.field_151576_e);
        this.func_149663_c("pool_dreaming");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        BotaniaAPI.blacklistBlockFromMagnet((Block)this, 32767);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.COLOR });
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TileDreamingPool) {
            return state.func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)((TileDreamingPool)te).color);
        }
        return state.func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockDreamingPool.AABB;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileDreamingPool && !((TileDreamingPool)te).fragile) {
            super.getDrops((NonNullList)drops, world, pos, state, fortune);
        }
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack tool) {
        super.func_180657_a(world, player, pos, state, te, tool);
        world.func_175698_g(pos);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return (TileEntity)new TileDreamingPool();
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity par5Entity) {
        if (par5Entity instanceof EntityItem) {
            final TileDreamingPool tile = (TileDreamingPool)world.func_175625_s(pos);
            if (tile.collideEntityItem((EntityItem)par5Entity)) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, pos);
            }
        }
    }
    
    public void func_185477_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> boxes, final Entity entity, final boolean isActualState) {
        func_185492_a(pos, entityBox, (List)boxes, BlockDreamingPool.BOTTOM_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockDreamingPool.NORTH_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockDreamingPool.SOUTH_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockDreamingPool.WEST_AABB);
        func_185492_a(pos, entityBox, (List)boxes, BlockDreamingPool.EAST_AABB);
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
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileDreamingPool pool = (TileDreamingPool)world.func_175625_s(pos);
        return TileDreamingPool.calculateComparatorLevel(pool.getCurrentMana(), 2000000);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileDreamingPool)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        ((TileDreamingPool)world.func_175625_s(pos)).onWanded(player, stack);
        return true;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconBA.dreaming_pool;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    public Class<TileDreamingPool> getTileClass() {
        return TileDreamingPool.class;
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, world, pos, id, param);
        final TileEntity tileentity = world.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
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
