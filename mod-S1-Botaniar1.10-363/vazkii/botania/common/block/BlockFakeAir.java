// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import java.util.Random;
import vazkii.botania.common.block.tile.TileFakeAir;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockFakeAir extends BlockMod
{
    private static final AxisAlignedBB AABB;
    
    public BlockFakeAir() {
        super(Material.field_189963_J, "fakeAir");
        this.func_149675_a(true);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockFakeAir.AABB;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (this.shouldRemove(world, pos)) {
            world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
        }
    }
    
    private boolean shouldRemove(final World world, final BlockPos pos) {
        return (!world.field_72995_K && world.func_175625_s(pos) == null) || !(world.func_175625_s(pos) instanceof TileFakeAir) || !((TileFakeAir)world.func_175625_s(pos)).canStay();
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (this.shouldRemove(world, pos)) {
            world.func_175656_a(pos, (rand.nextInt(10) == 0) ? Blocks.field_150355_j.func_176223_P() : Blocks.field_150350_a.func_176223_P());
        }
    }
    
    public int func_149738_a(final World world) {
        return 4;
    }
    
    public boolean registerInCreative() {
        return false;
    }
    
    public boolean func_149637_q(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity e) {
        return false;
    }
    
    public boolean func_176209_a(final IBlockState state, final boolean hitIfLiquid) {
        return false;
    }
    
    public boolean canBeReplacedByLeaves(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return true;
    }
    
    public boolean func_149659_a(final Explosion par1Explosion) {
        return false;
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, @Nonnull final Random rand, final int fortune) {
        return Items.field_190931_a;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockFakeAir.field_185506_k;
    }
    
    public boolean isAir(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileFakeAir();
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
}
