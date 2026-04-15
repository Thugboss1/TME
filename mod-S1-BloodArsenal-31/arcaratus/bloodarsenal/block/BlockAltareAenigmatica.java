// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import WayofTime.bloodmagic.altar.IBloodAltar;
import WayofTime.bloodmagic.orb.IBloodOrb;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import arcaratus.bloodarsenal.tile.TileAltareAenigmatica;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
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

public class BlockAltareAenigmatica extends Block implements IVariantProvider, IBABlock
{
    public static final PropertyDirection FACING;
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool NORTHEAST;
    public static final PropertyBool NORTHWEST;
    private static final ImmutableMap<EnumFacing, AxisAlignedBB> BOUNDS;
    
    public BlockAltareAenigmatica(final String name) {
        super(Material.field_151576_e);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockAltareAenigmatica.FACING, (Comparable)EnumFacing.DOWN).func_177226_a((IProperty)BlockAltareAenigmatica.NORTH, (Comparable)false).func_177226_a((IProperty)BlockAltareAenigmatica.EAST, (Comparable)false).func_177226_a((IProperty)BlockAltareAenigmatica.NORTHEAST, (Comparable)false).func_177226_a((IProperty)BlockAltareAenigmatica.NORTHWEST, (Comparable)false));
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        this.checkFacingAltar((IBlockAccess)worldIn, pos);
        return super.func_189539_a(state, worldIn, pos, id, param);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileAltareAenigmatica();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAltareAenigmatica) {
            this.checkFacingAltar((IBlockAccess)world, pos);
            if (player.func_184614_ca().func_77973_b() instanceof IBloodOrb) {
                return ((TileAltareAenigmatica)tile).setLinkedOrbOwner(player);
            }
        }
        player.openGui((Object)BloodArsenal.INSTANCE, 1, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState blockState) {
        final TileAltareAenigmatica tile = (TileAltareAenigmatica)world.func_175625_s(pos);
        if (tile != null) {
            tile.dropItems();
        }
        super.func_180663_b(world, pos, blockState);
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAltareAenigmatica) {
            this.checkFacingAltar(world, pos);
        }
    }
    
    private void checkFacingAltar(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAltareAenigmatica) {
            final BlockPos altarPos = pos.func_177972_a(((EnumFacing)world.func_180495_p(pos).func_177229_b((IProperty)BlockAltareAenigmatica.FACING)).func_176734_d());
            if (world.func_175625_s(altarPos) instanceof IBloodAltar) {
                ((TileAltareAenigmatica)tile).setAltarPos(altarPos);
            }
            else {
                ((TileAltareAenigmatica)tile).setAltarPos(BlockPos.field_177992_a);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAltareAenigmatica.FACING, (IProperty)BlockAltareAenigmatica.NORTH, (IProperty)BlockAltareAenigmatica.EAST, (IProperty)BlockAltareAenigmatica.NORTHEAST, (IProperty)BlockAltareAenigmatica.NORTHWEST });
    }
    
    public IBlockState func_176203_a(int meta) {
        if (meta >= EnumFacing.values().length) {
            meta = EnumFacing.DOWN.ordinal();
        }
        final EnumFacing face = EnumFacing.values()[meta];
        return this.func_176223_P().func_177226_a((IProperty)BlockAltareAenigmatica.FACING, (Comparable)face);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockAltareAenigmatica.FACING)).ordinal();
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockAltareAenigmatica.FACING);
        final int off = -facing.ordinal() % 2;
        final EnumFacing face1 = EnumFacing.values()[(facing.ordinal() + 2) % 6];
        final EnumFacing face2 = EnumFacing.values()[(facing.ordinal() + 4 + off) % 6];
        final IBlockState north = worldIn.func_180495_p(pos.func_177972_a(face1));
        final IBlockState east = worldIn.func_180495_p(pos.func_177972_a(face2));
        if (north.func_177230_c() == this && north.func_177229_b((IProperty)BlockAltareAenigmatica.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockAltareAenigmatica.NORTH, (Comparable)true);
        }
        if (east.func_177230_c() == this && east.func_177229_b((IProperty)BlockAltareAenigmatica.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockAltareAenigmatica.EAST, (Comparable)true);
        }
        final IBlockState northeast = worldIn.func_180495_p(pos.func_177972_a(face1).func_177972_a(face2));
        final IBlockState northwest = worldIn.func_180495_p(pos.func_177972_a(face1).func_177972_a(face2.func_176734_d()));
        if (northeast.func_177230_c() == this && northeast.func_177229_b((IProperty)BlockAltareAenigmatica.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockAltareAenigmatica.NORTHEAST, (Comparable)true);
        }
        if (northwest.func_177230_c() == this && northwest.func_177229_b((IProperty)BlockAltareAenigmatica.FACING) == facing) {
            state = state.func_177226_a((IProperty)BlockAltareAenigmatica.NORTHWEST, (Comparable)true);
        }
        return state;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAltareAenigmatica.FACING, (Comparable)facing.func_176734_d());
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return (AxisAlignedBB)BlockAltareAenigmatica.BOUNDS.get((Object)state.func_177229_b((IProperty)BlockAltareAenigmatica.FACING));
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
        builder.put((Object)EnumFacing.DOWN, (Object)new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.3125, 1.0));
        builder.put((Object)EnumFacing.UP, (Object)new AxisAlignedBB(0.0, 0.6875, 0.0, 1.0, 1.0, 1.0));
        builder.put((Object)EnumFacing.NORTH, (Object)new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.3125));
        builder.put((Object)EnumFacing.SOUTH, (Object)new AxisAlignedBB(0.0, 0.0, 0.6875, 1.0, 1.0, 1.0));
        builder.put((Object)EnumFacing.EAST, (Object)new AxisAlignedBB(0.6875, 0.0, 0.0, 1.0, 1.0, 1.0));
        builder.put((Object)EnumFacing.WEST, (Object)new AxisAlignedBB(0.0, 0.0, 0.0, 0.3125, 1.0, 1.0));
        BOUNDS = builder.build();
    }
}
