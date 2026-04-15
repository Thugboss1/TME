// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.DamageSource;
import net.minecraft.block.material.MapColor;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.Block;

public class BlockBOPBramblePlant extends Block implements IBOPBlock
{
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool SOUTH;
    public static final PropertyBool WEST;
    public static final PropertyBool UP;
    public static final PropertyBool DOWN;
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[0];
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return "";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPBramblePlant() {
        super(Material.field_151585_k);
        this.func_149711_c(0.5f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPBramblePlant.NORTH, (Comparable)false).func_177226_a((IProperty)BlockBOPBramblePlant.EAST, (Comparable)false).func_177226_a((IProperty)BlockBOPBramblePlant.SOUTH, (Comparable)false).func_177226_a((IProperty)BlockBOPBramblePlant.WEST, (Comparable)false).func_177226_a((IProperty)BlockBOPBramblePlant.UP, (Comparable)false).func_177226_a((IProperty)BlockBOPBramblePlant.DOWN, (Comparable)false));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final Block block = worldIn.func_180495_p(pos.func_177977_b()).func_177230_c();
        final Block block2 = worldIn.func_180495_p(pos.func_177984_a()).func_177230_c();
        final Block block3 = worldIn.func_180495_p(pos.func_177978_c()).func_177230_c();
        final Block block4 = worldIn.func_180495_p(pos.func_177974_f()).func_177230_c();
        final Block block5 = worldIn.func_180495_p(pos.func_177968_d()).func_177230_c();
        final Block block6 = worldIn.func_180495_p(pos.func_177976_e()).func_177230_c();
        return state.func_177226_a((IProperty)BlockBOPBramblePlant.DOWN, (Comparable)(block == this || worldIn.func_180495_p(pos.func_177977_b()).func_185917_h())).func_177226_a((IProperty)BlockBOPBramblePlant.UP, (Comparable)(block2 == this || worldIn.func_180495_p(pos.func_177984_a()).func_185917_h())).func_177226_a((IProperty)BlockBOPBramblePlant.NORTH, (Comparable)(block3 == this || worldIn.func_180495_p(pos.func_177978_c()).func_185917_h())).func_177226_a((IProperty)BlockBOPBramblePlant.EAST, (Comparable)(block4 == this || worldIn.func_180495_p(pos.func_177974_f()).func_185917_h())).func_177226_a((IProperty)BlockBOPBramblePlant.SOUTH, (Comparable)(block5 == this || worldIn.func_180495_p(pos.func_177968_d()).func_185917_h())).func_177226_a((IProperty)BlockBOPBramblePlant.WEST, (Comparable)(block6 == this || worldIn.func_180495_p(pos.func_177976_e()).func_185917_h()));
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess source, final BlockPos pos) {
        state = state.func_185899_b(source, pos);
        final float f = 0.25f;
        final float f2 = 0.75f;
        final float f3 = state.func_177229_b((IProperty)BlockBOPBramblePlant.WEST) ? 0.0f : f;
        final float f4 = state.func_177229_b((IProperty)BlockBOPBramblePlant.DOWN) ? 0.0f : f;
        final float f5 = state.func_177229_b((IProperty)BlockBOPBramblePlant.NORTH) ? 0.0f : f;
        final float f6 = state.func_177229_b((IProperty)BlockBOPBramblePlant.EAST) ? 1.0f : f2;
        final float f7 = state.func_177229_b((IProperty)BlockBOPBramblePlant.UP) ? 1.0f : f2;
        final float f8 = state.func_177229_b((IProperty)BlockBOPBramblePlant.SOUTH) ? 1.0f : f2;
        return new AxisAlignedBB((double)f3, (double)f4, (double)f5, (double)f6, (double)f7, (double)f8);
    }
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean isActualState) {
        if (!isActualState) {
            state = state.func_185899_b((IBlockAccess)worldIn, pos);
        }
        final float f = 0.25f;
        final float f2 = 0.75f;
        func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, (double)f, (double)f, (double)f2, (double)f2, (double)f2));
        if (state.func_177229_b((IProperty)BlockBOPBramblePlant.WEST)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB(0.0, (double)f, (double)f, (double)f, (double)f2, (double)f2));
        }
        if (state.func_177229_b((IProperty)BlockBOPBramblePlant.EAST)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f2, (double)f, (double)f, 1.0, (double)f2, (double)f2));
        }
        if (state.func_177229_b((IProperty)BlockBOPBramblePlant.UP)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, (double)f2, (double)f, (double)f2, 1.0, (double)f2));
        }
        if (state.func_177229_b((IProperty)BlockBOPBramblePlant.DOWN)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, 0.0, (double)f, (double)f2, (double)f, (double)f2));
        }
        if (state.func_177229_b((IProperty)BlockBOPBramblePlant.NORTH)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, (double)f, 0.0, (double)f2, (double)f2, (double)f));
        }
        if (state.func_177229_b((IProperty)BlockBOPBramblePlant.SOUTH)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, (double)f, (double)f2, (double)f2, (double)f2, 1.0));
        }
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_151645_D;
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        entityIn.func_70097_a(DamageSource.field_76367_g, 1.0f);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return super.func_176196_c(worldIn, pos);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPBramblePlant.NORTH, (IProperty)BlockBOPBramblePlant.EAST, (IProperty)BlockBOPBramblePlant.SOUTH, (IProperty)BlockBOPBramblePlant.WEST, (IProperty)BlockBOPBramblePlant.UP, (IProperty)BlockBOPBramblePlant.DOWN });
    }
    
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final Block block = blockAccess.func_180495_p(pos.func_177972_a(side)).func_177230_c();
        return block != this && (side != EnumFacing.DOWN || !blockState.func_185917_h());
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        NORTH = PropertyBool.func_177716_a("north");
        EAST = PropertyBool.func_177716_a("east");
        SOUTH = PropertyBool.func_177716_a("south");
        WEST = PropertyBool.func_177716_a("west");
        UP = PropertyBool.func_177716_a("up");
        DOWN = PropertyBool.func_177716_a("down");
    }
}
