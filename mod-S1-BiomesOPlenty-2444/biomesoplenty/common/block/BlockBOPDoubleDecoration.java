// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;

public class BlockBOPDoubleDecoration extends BlockBOPDecoration
{
    public static final PropertyEnum HALF;
    public float radius;
    public float height;
    public boolean fromTop;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPDoubleDecoration.HALF });
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public BlockBOPDoubleDecoration() {
        this(Material.field_151585_k);
    }
    
    public BlockBOPDoubleDecoration(final Material material) {
        super(material);
        this.radius = 0.5f;
        this.height = 1.0f;
        this.fromTop = false;
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPDoubleDecoration.HALF, (Comparable)Half.LOWER));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPDoubleDecoration.HALF, (Comparable)Half.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Half)state.func_177229_b((IProperty)BlockBOPDoubleDecoration.HALF)).ordinal();
    }
    
    public BlockPos getLowerPos(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return pos;
        }
        return (world.func_180495_p(pos).func_177229_b((IProperty)BlockBOPDoubleDecoration.HALF) == Half.UPPER) ? pos.func_177977_b() : pos;
    }
    
    public BlockPos getUpperPos(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return pos.func_177984_a();
        }
        return (world.func_180495_p(pos).func_177229_b((IProperty)BlockBOPDoubleDecoration.HALF) == Half.UPPER) ? pos : pos.func_177984_a();
    }
    
    public IBlockState getLowerState(final IBlockAccess world, final BlockPos pos) {
        return world.func_180495_p(this.getLowerPos(world, pos));
    }
    
    public IBlockState getUpperState(final IBlockAccess world, final BlockPos pos) {
        return world.func_180495_p(this.getUpperPos(world, pos));
    }
    
    public boolean isValidDoubleBlock(final IBlockAccess world, final BlockPos pos) {
        final IBlockState lowerState = this.getLowerState(world, pos);
        final IBlockState upperState = this.getUpperState(world, pos);
        final Block lowerBlock = lowerState.func_177230_c();
        final Block upperBlock = upperState.func_177230_c();
        return lowerBlock instanceof BlockBOPDoubleDecoration && upperBlock instanceof BlockBOPDoubleDecoration && lowerBlock == upperBlock && lowerState.func_177229_b((IProperty)BlockBOPDoubleDecoration.HALF) == Half.LOWER && upperState.func_177229_b((IProperty)BlockBOPDoubleDecoration.HALF) == Half.UPPER;
    }
    
    @Override
    protected boolean checkAndDropBlock(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (this.isValidDoubleBlock((IBlockAccess)worldIn, pos) && this.canBlockStay(worldIn, this.getLowerPos((IBlockAccess)worldIn, pos), state)) {
            return true;
        }
        this.func_176226_b(worldIn, pos, state, 0);
        worldIn.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 3);
        return false;
    }
    
    @Override
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        if (world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && world.func_180495_p(pos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177984_a()) && this.canBlockStay(world, pos, this.func_176203_a(meta))) {
            return this.func_176203_a(meta).func_177226_a((IProperty)BlockBOPDoubleDecoration.HALF, (Comparable)Half.LOWER);
        }
        return world.func_180495_p(pos);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos.func_177984_a(), this.func_176203_a(stack.func_77960_j()).func_177226_a((IProperty)BlockBOPDoubleDecoration.HALF, (Comparable)Half.UPPER), 3);
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos lowerPos, final IBlockState state) {
        return true;
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        if (state.func_177229_b((IProperty)BlockBOPDoubleDecoration.HALF) == Half.UPPER) {
            return this.getUpperDrops(world, pos, state, fortune);
        }
        return this.getLowerDrops(world, pos, state, fortune);
    }
    
    public List<ItemStack> getUpperDrops(final IBlockAccess world, final BlockPos upperPos, final IBlockState upperState, final int fortune) {
        return new ArrayList<ItemStack>();
    }
    
    public List<ItemStack> getLowerDrops(final IBlockAccess world, final BlockPos lowerPos, final IBlockState lowerState, final int fortune) {
        return super.getDrops(world, lowerPos, lowerState, fortune);
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final List<ItemStack> drops = new ArrayList<ItemStack>();
        if (!this.isValidDoubleBlock(world, pos)) {
            return drops;
        }
        drops.addAll(this.getUpperShearDrops(item, world, this.getUpperPos(world, pos), this.getUpperState(world, pos), fortune));
        drops.addAll(this.getLowerShearDrops(item, world, this.getLowerPos(world, pos), this.getLowerState(world, pos), fortune));
        return drops;
    }
    
    public List<ItemStack> getUpperShearDrops(final ItemStack item, final IBlockAccess world, final BlockPos upperPos, final IBlockState upperState, final int fortune) {
        return new ArrayList<ItemStack>();
    }
    
    public List<ItemStack> getLowerShearDrops(final ItemStack item, final IBlockAccess world, final BlockPos lowerPos, final IBlockState lowerState, final int fortune) {
        return super.getDrops(world, lowerPos, lowerState, fortune);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state.func_177226_a((IProperty)BlockBOPDoubleDecoration.HALF, (Comparable)Half.LOWER));
    }
    
    static {
        HALF = PropertyEnum.func_177709_a("half", (Class)Half.class);
    }
    
    public enum Half implements IStringSerializable
    {
        LOWER, 
        UPPER;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
