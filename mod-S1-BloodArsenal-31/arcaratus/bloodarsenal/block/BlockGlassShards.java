// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.potion.PotionEffect;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenal;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import net.minecraft.util.DamageSource;
import arcaratus.bloodarsenal.util.DamageSourceGlass;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableMap;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockGlassShards extends Block implements IVariantProvider, IBABlock
{
    public static final PropertyDirection FACING;
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool NORTHEAST;
    public static final PropertyBool NORTHWEST;
    private static final ImmutableMap<EnumFacing, AxisAlignedBB> BOUNDS;
    
    public BlockGlassShards(final String name) {
        super(Material.field_151592_s);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(0.75f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockGlassShards.FACING, (Comparable)EnumFacing.DOWN).func_177226_a((IProperty)BlockGlassShards.NORTH, (Comparable)false).func_177226_a((IProperty)BlockGlassShards.EAST, (Comparable)false).func_177226_a((IProperty)BlockGlassShards.NORTHEAST, (Comparable)false).func_177226_a((IProperty)BlockGlassShards.NORTHWEST, (Comparable)false));
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)EnumBaseTypes.GLASS_SHARD.getStack(BlockGlassShards.RANDOM.nextInt(6)));
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockGlassShards.field_185506_k;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockGlassShards.FACING, (IProperty)BlockGlassShards.NORTH, (IProperty)BlockGlassShards.EAST, (IProperty)BlockGlassShards.NORTHEAST, (IProperty)BlockGlassShards.NORTHWEST });
    }
    
    public IBlockState func_176203_a(int meta) {
        if (meta >= EnumFacing.values().length) {
            meta = EnumFacing.DOWN.ordinal();
        }
        final EnumFacing face = EnumFacing.values()[meta];
        return this.func_176223_P().func_177226_a((IProperty)BlockGlassShards.FACING, (Comparable)face);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockGlassShards.FACING)).ordinal();
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockGlassShards.FACING);
        final int off = -facing.ordinal() % 2;
        final EnumFacing face1 = EnumFacing.values()[(facing.ordinal() + 2) % 6];
        final EnumFacing face2 = EnumFacing.values()[(facing.ordinal() + 4 + off) % 6];
        final IBlockState north = worldIn.func_180495_p(pos.func_177972_a(face1));
        final IBlockState east = worldIn.func_180495_p(pos.func_177972_a(face2));
        if (north.func_177230_c() == this && north.func_177229_b((IProperty)BlockGlassShards.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockGlassShards.NORTH, (Comparable)true);
        }
        if (east.func_177230_c() == this && east.func_177229_b((IProperty)BlockGlassShards.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockGlassShards.EAST, (Comparable)true);
        }
        final IBlockState northeast = worldIn.func_180495_p(pos.func_177972_a(face1).func_177972_a(face2));
        final IBlockState northwest = worldIn.func_180495_p(pos.func_177972_a(face1).func_177972_a(face2.func_176734_d()));
        if (northeast.func_177230_c() == this && northeast.func_177229_b((IProperty)BlockGlassShards.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockGlassShards.NORTHEAST, (Comparable)true);
        }
        if (northwest.func_177230_c() == this && northwest.func_177229_b((IProperty)BlockGlassShards.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockGlassShards.NORTHWEST, (Comparable)true);
        }
        return state;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final EnumFacing enumfacing = facing.func_176734_d();
        return this.func_176223_P().func_177226_a((IProperty)BlockGlassShards.FACING, (Comparable)enumfacing);
    }
    
    public boolean func_176198_a(final World worldIn, final BlockPos pos, final EnumFacing side) {
        return worldIn.isSideSolid(pos.func_177972_a(side.func_176734_d()), side, true);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockGlassShards.FACING);
        if (!worldIn.isSideSolid(pos.func_177972_a(facing), facing.func_176734_d(), true)) {
            this.func_176226_b(worldIn, pos, state, 0);
            worldIn.func_175698_g(pos);
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return (AxisAlignedBB)BlockGlassShards.BOUNDS.get((Object)state.func_177229_b((IProperty)BlockGlassShards.FACING));
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (worldIn.func_72820_D() % 10L == 0L && entityIn instanceof EntityLivingBase) {
            double damage = ConfigHandler.values.glassShardsDamage;
            if (entityIn.field_70143_R > 0.0f) {
                damage += entityIn.field_70143_R * 1.5 + 1.0;
            }
            if (entityIn.func_70097_a((DamageSource)DamageSourceGlass.INSTANCE, (float)damage)) {
                PlayerSacrificeHelper.findAndFillAltar(worldIn, (EntityLivingBase)entityIn, (int)Math.round(damage * BlockGlassShards.RANDOM.nextInt(101)), false);
            }
            ((EntityLivingBase)entityIn).func_70690_d(new PotionEffect(RegistrarBloodArsenal.BLEEDING, BlockGlassShards.RANDOM.nextInt(100), 0));
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
        NORTH = PropertyBool.func_177716_a("north");
        EAST = PropertyBool.func_177716_a("east");
        NORTHEAST = PropertyBool.func_177716_a("northeast");
        NORTHWEST = PropertyBool.func_177716_a("northwest");
        final ImmutableMap.Builder<EnumFacing, AxisAlignedBB> builder = (ImmutableMap.Builder<EnumFacing, AxisAlignedBB>)ImmutableMap.builder();
        builder.put((Object)EnumFacing.DOWN, (Object)new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.25, 0.875));
        builder.put((Object)EnumFacing.UP, (Object)new AxisAlignedBB(0.125, 0.75, 0.125, 0.875, 1.0, 0.875));
        builder.put((Object)EnumFacing.NORTH, (Object)new AxisAlignedBB(0.125, 0.125, 0.0, 0.875, 0.875, 0.25));
        builder.put((Object)EnumFacing.SOUTH, (Object)new AxisAlignedBB(0.125, 0.125, 0.75, 0.875, 0.875, 1.0));
        builder.put((Object)EnumFacing.EAST, (Object)new AxisAlignedBB(0.75, 0.125, 0.125, 1.0, 0.875, 0.875));
        builder.put((Object)EnumFacing.WEST, (Object)new AxisAlignedBB(0.0, 0.125, 0.125, 0.25, 0.875, 0.875));
        BOUNDS = builder.build();
    }
}
