// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.blocks;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.BlockMagma;

public class BlockSoftObsidian extends BlockMagma
{
    public static final PropertyInteger AGE;
    
    public BlockSoftObsidian() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockSoftObsidian.AGE, (Comparable)0));
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149715_a(0.2f);
        this.func_149675_a(true);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockSoftObsidian.AGE);
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockSoftObsidian.AGE, (Comparable)MathHelper.func_76125_a(meta, 0, 3));
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (rand.nextInt(2) == 0 || this.countNeighbors(worldIn, pos) < 4) {
            this.slightlyMelt(worldIn, pos, state, rand, true);
        }
        else {
            worldIn.func_175684_a(pos, (Block)this, MathHelper.func_76136_a(rand, 20, 40));
        }
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (blockIn == this) {
            final int i = this.countNeighbors(worldIn, pos);
            if (i < 2) {
                this.turnIntoLava(worldIn, pos);
            }
        }
    }
    
    private int countNeighbors(final World worldIn, final BlockPos pos) {
        int i = 0;
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            if (worldIn.func_180495_p(pos.func_177972_a(enumfacing)).func_177230_c() == this && ++i >= 4) {
                return i;
            }
        }
        return i;
    }
    
    protected void slightlyMelt(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand, final boolean meltNeighbors) {
        final int i = (int)state.func_177229_b((IProperty)BlockSoftObsidian.AGE);
        if (i < 3) {
            worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockSoftObsidian.AGE, (Comparable)(i + 1)), 2);
            worldIn.func_175684_a(pos, (Block)this, MathHelper.func_76136_a(rand, 20, 40));
        }
        else {
            this.turnIntoLava(worldIn, pos);
            if (meltNeighbors) {
                for (final EnumFacing enumfacing : EnumFacing.values()) {
                    final BlockPos blockpos = pos.func_177972_a(enumfacing);
                    final IBlockState iblockstate = worldIn.func_180495_p(blockpos);
                    if (iblockstate.func_177230_c() == this) {
                        this.slightlyMelt(worldIn, blockpos, iblockstate, rand, false);
                    }
                }
            }
        }
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSoftObsidian.AGE });
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return ItemStack.field_190927_a;
    }
    
    protected void turnIntoLava(final World worldIn, final BlockPos pos) {
        this.func_176226_b(worldIn, pos, worldIn.func_180495_p(pos), 0);
        worldIn.func_175656_a(pos, Blocks.field_150353_l.func_176223_P());
        worldIn.func_190524_a(pos, (Block)Blocks.field_150353_l, pos);
    }
    
    static {
        AGE = PropertyInteger.func_177719_a("age", 0, 3);
    }
}
