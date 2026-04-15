// 
// Decompiled by Procyon v0.6.0
// 

package primetoxinz.coralreef;

import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.init.Blocks;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.Block;

public class BlockCoral extends Block implements IPlantable
{
    public static final int NTYPES = 6;
    public static final EnumPlantType CORAL;
    public static final PropertyInteger TYPES;
    protected static final AxisAlignedBB CORAL_AABB;
    
    public BlockCoral() {
        super(Material.field_151586_h);
        this.func_149675_a(true);
        this.func_149647_a(CreativeTabs.field_78026_f);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockCoral.TYPES, (Comparable)0).func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)15));
    }
    
    public boolean highVariant(final int variant) {
        return variant > 3;
    }
    
    public boolean placeAt(final World world, final BlockPos bottom) {
        boolean placed = false;
        if (this.func_176196_c(world, bottom)) {
            final int variant = world.field_73012_v.nextInt(6);
            if (this.highVariant(variant)) {
                for (int height = world.field_73012_v.nextInt(4), i = 0; i < height; ++i) {
                    final BlockPos bp = bottom.func_177981_b(i);
                    if (world.func_180495_p(bp.func_177984_a()).func_185904_a() != Material.field_151586_h) {
                        break;
                    }
                    placed = world.func_175656_a(bp, this.func_176223_P().func_177226_a((IProperty)BlockCoral.TYPES, (Comparable)variant));
                }
            }
            else {
                placed = world.func_175656_a(bottom, this.func_176223_P().func_177226_a((IProperty)BlockCoral.TYPES, (Comparable)variant));
            }
        }
        return placed;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        final IBlockState state = worldIn.func_180495_p(pos.func_177977_b());
        final Block block = state.func_177230_c();
        if (worldIn.func_180495_p(pos.func_177984_a()).func_185904_a() != Material.field_151586_h) {
            return false;
        }
        if (block.canSustainPlant(state, (IBlockAccess)worldIn, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this)) {
            return true;
        }
        if (block == this) {
            final int variant = (int)state.func_177229_b((IProperty)BlockCoral.TYPES);
            return this.highVariant(variant);
        }
        return false;
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 6; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, (int)state.func_177229_b((IProperty)BlockCoral.TYPES));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockLiquid.field_176367_b, (IProperty)BlockCoral.TYPES });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCoral.TYPES, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockCoral.TYPES);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return Block.field_185506_k;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockCoral.CORAL_AABB;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        this.checkAndDropBlock(worldIn, pos, state);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        this.checkAndDropBlock(worldIn, pos, state);
    }
    
    public int func_180651_a(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockCoral.TYPES);
    }
    
    protected boolean checkAndDropBlock(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (this.canBlockStay(worldIn, pos, state)) {
            return true;
        }
        this.func_176226_b(worldIn, pos, state, 0);
        worldIn.func_175656_a(pos, Blocks.field_150350_a.func_176223_P());
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World world, final BlockPos pos, final Random rand) {
        if (CoralReef.ConfigHandler.bubbles && world.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151586_h) {
            final double offset = 0.0625;
            for (int i = 0; i < 6; ++i) {
                double x1 = pos.func_177958_n() + rand.nextDouble();
                double y1 = pos.func_177956_o() + rand.nextDouble();
                double z1 = pos.func_177952_p() + rand.nextDouble();
                if (i == 0 && !world.func_180495_p(pos.func_177984_a()).func_185898_k()) {
                    y1 = pos.func_177956_o() + 1 + offset;
                }
                if (i == 1 && !world.func_180495_p(pos.func_177977_b()).func_185898_k()) {
                    y1 = pos.func_177956_o() - offset;
                }
                if (i == 2 && !world.func_180495_p(pos.func_177972_a(EnumFacing.SOUTH)).func_185898_k()) {
                    z1 = pos.func_177952_p() + 1 + offset;
                }
                if (i == 3 && !world.func_180495_p(pos.func_177972_a(EnumFacing.NORTH)).func_185898_k()) {
                    z1 = pos.func_177952_p() - offset;
                }
                if (i == 4 && !world.func_180495_p(pos.func_177972_a(EnumFacing.EAST)).func_185898_k()) {
                    x1 = pos.func_177958_n() + 1 + offset;
                }
                if (i == 5 && !world.func_180495_p(pos.func_177972_a(EnumFacing.WEST)).func_185898_k()) {
                    x1 = pos.func_177958_n() - offset;
                }
                if (x1 < pos.func_177958_n() || x1 > pos.func_177956_o() + 1 || y1 < 0.0 || y1 > pos.func_177956_o() + 1 || z1 < pos.func_177952_p() || z1 > pos.func_177952_p() + 1) {
                    world.func_175688_a(EnumParticleTypes.WATER_BUBBLE, x1, y1, z1, 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
    }
    
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        return this.func_176196_c(world, pos);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return CoralReef.ConfigHandler.coralLightLevel;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return BlockCoral.CORAL;
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return world.func_180495_p(pos);
    }
    
    static {
        CORAL = EnumPlantType.getPlantType("Coral");
        TYPES = PropertyInteger.func_177719_a("types", 0, 5);
        CORAL_AABB = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
    }
}
