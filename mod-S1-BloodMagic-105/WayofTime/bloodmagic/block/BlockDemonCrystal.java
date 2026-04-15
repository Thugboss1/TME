// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.entity.Entity;
import java.util.Iterator;
import com.google.common.collect.Lists;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.item.block.ItemBlockDemonCrystal;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nullable;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import WayofTime.bloodmagic.item.ItemDemonCrystal;
import WayofTime.bloodmagic.tile.TileDemonCrystal;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.EnumMap;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockDemonCrystal extends Block implements IBMBlock, IVariantProvider
{
    public static final PropertyInteger AGE;
    public static final PropertyEnum<EnumDemonWillType> TYPE;
    public static final PropertyEnum<EnumFacing> ATTACHED;
    private static final EnumMap<EnumFacing, AxisAlignedBB> bounds;
    private static final AxisAlignedBB[] UP;
    private static final AxisAlignedBB[] DOWN;
    private static final AxisAlignedBB[] NORTH;
    private static final AxisAlignedBB[] SOUTH;
    private static final AxisAlignedBB[] EAST;
    private static final AxisAlignedBB[] WEST;
    
    public BlockDemonCrystal() {
        super(Material.field_151576_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockDemonCrystal.TYPE, (Comparable)EnumDemonWillType.DEFAULT).func_177226_a((IProperty)BlockDemonCrystal.ATTACHED, (Comparable)EnumFacing.UP));
        this.func_149663_c("bloodmagic.demonCrystal.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public static ItemStack getItemStackDropped(final EnumDemonWillType type, final int crystalNumber) {
        ItemStack stack = ItemStack.field_190927_a;
        switch (type) {
            case CORROSIVE: {
                stack = EnumDemonWillType.CORROSIVE.getStack();
                break;
            }
            case DEFAULT: {
                stack = EnumDemonWillType.DEFAULT.getStack();
                break;
            }
            case DESTRUCTIVE: {
                stack = EnumDemonWillType.DESTRUCTIVE.getStack();
                break;
            }
            case STEADFAST: {
                stack = EnumDemonWillType.STEADFAST.getStack();
                break;
            }
            case VENGEFUL: {
                stack = EnumDemonWillType.VENGEFUL.getStack();
                break;
            }
        }
        stack.func_190920_e(crystalNumber);
        return stack;
    }
    
    private static List<AxisAlignedBB> getCollisionBoxList(final IBlockState state) {
        final int age = (int)state.func_177229_b((IProperty)BlockDemonCrystal.AGE) + 1;
        switch ((EnumFacing)state.func_177229_b((IProperty)BlockDemonCrystal.ATTACHED)) {
            case DOWN: {
                return Arrays.asList(BlockDemonCrystal.DOWN).subList(0, age);
            }
            case NORTH: {
                return Arrays.asList(BlockDemonCrystal.NORTH).subList(0, age);
            }
            case SOUTH: {
                return Arrays.asList(BlockDemonCrystal.SOUTH).subList(0, age);
            }
            case WEST: {
                return Arrays.asList(BlockDemonCrystal.WEST).subList(0, age);
            }
            case EAST: {
                return Arrays.asList(BlockDemonCrystal.EAST).subList(0, age);
            }
            default: {
                return Arrays.asList(BlockDemonCrystal.UP).subList(0, age);
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity tile = source.func_175625_s(pos);
        if (tile != null) {
            state = this.func_176221_a(state, (IBlockAccess)tile.func_145831_w(), pos);
        }
        switch ((EnumFacing)state.func_177229_b((IProperty)BlockDemonCrystal.ATTACHED)) {
            case DOWN: {
                return BlockDemonCrystal.DOWN[0];
            }
            case NORTH: {
                return BlockDemonCrystal.NORTH[0];
            }
            case SOUTH: {
                return BlockDemonCrystal.SOUTH[0];
            }
            case EAST: {
                return BlockDemonCrystal.EAST[0];
            }
            case WEST: {
                return BlockDemonCrystal.WEST[0];
            }
            default: {
                return BlockDemonCrystal.UP[0];
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileDemonCrystal) {
                final TileDemonCrystal crystal = (TileDemonCrystal)tile;
                final boolean isCreative = player.field_71075_bZ.field_75098_d;
                final boolean holdsCrystal = player.func_184586_b(hand).func_77973_b() instanceof ItemDemonCrystal;
                if (PlayerDemonWillHandler.getTotalDemonWill(EnumDemonWillType.DEFAULT, player) > 1024.0 && (!holdsCrystal || !isCreative)) {
                    crystal.dropSingleCrystal();
                }
                if (!crystal.func_145831_w().field_72995_K && isCreative && holdsCrystal && crystal.crystalCount < 7) {
                    crystal.internalCounter = 0;
                    if (crystal.progressToNextCrystal > 0.0) {
                        final TileDemonCrystal tileDemonCrystal = crystal;
                        --tileDemonCrystal.progressToNextCrystal;
                    }
                    final TileDemonCrystal tileDemonCrystal2 = crystal;
                    ++tileDemonCrystal2.crystalCount;
                    crystal.func_70296_d();
                    crystal.notifyUpdate();
                }
            }
        }
        return true;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileDemonCrystal) {
            final EnumDemonWillType type = (EnumDemonWillType)state.func_177229_b((IProperty)BlockDemonCrystal.TYPE);
            final int number = ((TileDemonCrystal)tile).getCrystalCount();
            drops.add((Object)getItemStackDropped(type, number));
        }
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileDemonCrystal) {
            final TileDemonCrystal crystal = (TileDemonCrystal)tile;
            state = state.func_177226_a((IProperty)BlockDemonCrystal.AGE, (Comparable)crystal.getCrystalCountForRender());
            state = state.func_177226_a((IProperty)BlockDemonCrystal.ATTACHED, (Comparable)crystal.getPlacement());
        }
        return state;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileDemonCrystal) {
            final TileDemonCrystal crystal = (TileDemonCrystal)tile;
            final EnumFacing placement = crystal.getPlacement();
            final BlockPos offsetPos = pos.func_177972_a(placement.func_176734_d());
            final IBlockState offsetState = world.func_180495_p(offsetPos);
            if (!offsetState.isSideSolid((IBlockAccess)world, offsetPos, placement)) {
                world.func_175655_b(pos, true);
            }
        }
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        final BlockPos offsetPos = pos.func_177972_a(side.func_176734_d());
        final IBlockState offsetState = world.func_180495_p(offsetPos);
        return offsetState.isSideSolid((IBlockAccess)world, offsetPos, side) && this.func_176196_c(world, pos);
    }
    
    public void func_149666_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        for (final EnumDemonWillType willType : EnumDemonWillType.values()) {
            list.add((Object)new ItemStack((Block)this, 1, willType.ordinal()));
        }
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity tile, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, tile, stack);
        world.func_175698_g(pos);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, false);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDemonCrystal.TYPE, (Comparable)EnumDemonWillType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDemonWillType)state.func_177229_b((IProperty)BlockDemonCrystal.TYPE)).ordinal();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockDemonCrystal.TYPE, (IProperty)BlockDemonCrystal.AGE, (IProperty)BlockDemonCrystal.ATTACHED });
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileDemonCrystal();
    }
    
    public ItemBlock getItem() {
        return new ItemBlockDemonCrystal(this);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        for (final EnumDemonWillType willType : EnumDemonWillType.values()) {
            variants.put(willType.ordinal(), (Object)("age=3,attached=up,type=" + willType.func_176610_l()));
        }
    }
    
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final List<RayTraceResult> list = Lists.newArrayList();
        for (final AxisAlignedBB axisalignedbb : getCollisionBoxList(this.func_176221_a(blockState, (IBlockAccess)worldIn, pos))) {
            list.add(this.func_185503_a(pos, start, end, axisalignedbb));
        }
        RayTraceResult rayTrace = null;
        double d1 = 0.0;
        for (final RayTraceResult raytraceresult : list) {
            if (raytraceresult != null) {
                final double d2 = raytraceresult.field_72307_f.func_72436_e(end);
                if (d2 <= d1) {
                    continue;
                }
                rayTrace = raytraceresult;
                d1 = d2;
            }
        }
        return rayTrace;
    }
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean bool) {
        state = this.func_176221_a(state, (IBlockAccess)worldIn, pos);
        for (final AxisAlignedBB axisalignedbb : getCollisionBoxList(state)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, axisalignedbb);
        }
    }
    
    static {
        AGE = PropertyInteger.func_177719_a("age", 0, 6);
        TYPE = PropertyEnum.func_177709_a("type", (Class)EnumDemonWillType.class);
        ATTACHED = PropertyEnum.func_177709_a("attached", (Class)EnumFacing.class);
        bounds = new EnumMap<EnumFacing, AxisAlignedBB>(EnumFacing.class);
        UP = new AxisAlignedBB[] { new AxisAlignedBB(0.375, 0.0, 0.3125, 0.625, 0.8125, 0.5625), new AxisAlignedBB(0.4375, 0.0, 0.0, 0.8125, 0.375, 0.3125), new AxisAlignedBB(0.5625, 0.0, 0.5625, 0.8125, 0.3125, 0.875), new AxisAlignedBB(0.125, 0.0, 0.0625, 0.4375, 0.375, 0.4375), new AxisAlignedBB(0.3125, 0.0, 0.5625, 0.5625, 0.4375, 0.9375), new AxisAlignedBB(0.0, 0.0, 0.4375, 0.375, 0.375, 0.625), new AxisAlignedBB(0.625, 0.0, 0.375, 0.9375, 0.375, 0.5625) };
        DOWN = new AxisAlignedBB[] { new AxisAlignedBB(0.375, 0.1875, 0.4375, 0.625, 1.0, 0.6875), new AxisAlignedBB(0.4375, 0.625, 0.6875, 0.8125, 1.0, 1.0), new AxisAlignedBB(0.5625, 0.6875, 0.125, 0.8125, 1.0, 0.4375), new AxisAlignedBB(0.125, 0.5625, 0.6875, 0.4375, 1.0, 0.9375), new AxisAlignedBB(0.3125, 0.5625, 0.0625, 0.5625, 1.0, 0.4375), new AxisAlignedBB(0.0, 0.625, 0.375, 0.375, 1.0, 0.5625), new AxisAlignedBB(0.625, 0.6875, 0.4375, 0.9375, 1.0, 0.625) };
        NORTH = new AxisAlignedBB[] { new AxisAlignedBB(0.375, 0.3125, 0.1875, 0.625, 0.5625, 1.0), new AxisAlignedBB(0.5625, 0.0, 0.375, 0.8125, 0.3125, 1.0), new AxisAlignedBB(0.5, 0.5625, 0.6875, 0.8125, 0.875, 1.0), new AxisAlignedBB(0.125, 0.0625, 0.5625, 0.4375, 0.4375, 1.0), new AxisAlignedBB(0.3125, 0.5625, 0.5625, 0.5625, 0.9375, 1.0), new AxisAlignedBB(0.0, 0.4375, 0.625, 0.375, 0.625, 1.0), new AxisAlignedBB(0.625, 0.4375, 0.625, 0.9375, 0.5625, 0.9375) };
        SOUTH = new AxisAlignedBB[] { new AxisAlignedBB(0.375, 0.4375, 0.0, 0.625, 0.6875, 0.8125), new AxisAlignedBB(0.4375, 0.6875, 0.0, 0.8125, 1.0, 0.375), new AxisAlignedBB(0.5, 0.125, 0.5625, 0.8125, 0.4375, 0.875), new AxisAlignedBB(0.125, 0.5625, 0.0625, 0.4375, 0.875, 0.4375), new AxisAlignedBB(0.3125, 0.0625, 0.5625, 0.5625, 0.4375, 0.5625), new AxisAlignedBB(0.0, 0.375, 0.0625, 0.375, 0.5625, 0.4375), new AxisAlignedBB(0.625, 0.5, 0.0625, 0.9375, 0.625, 0.375) };
        EAST = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.375, 0.3125, 0.8125, 0.625, 0.5625), new AxisAlignedBB(0.0, 0.1875, 0.0, 0.375, 0.5625, 0.3125), new AxisAlignedBB(0.0, 0.1875, 0.5625, 0.3125, 0.5, 0.875), new AxisAlignedBB(0.0625, 0.5625, 0.0625, 0.4375, 0.8125, 0.4375), new AxisAlignedBB(0.0625, 0.0, 0.5625, 0.4375, 0.6875, 0.9375), new AxisAlignedBB(0.0, 0.625, 0.4375, 0.375, 1.0, 0.625), new AxisAlignedBB(0.0, 0.0625, 0.375, 0.3125, 0.375, 0.5625) };
        WEST = new AxisAlignedBB[] { new AxisAlignedBB(0.1875, 0.375, 0.3125, 1.0, 0.625, 0.5625), new AxisAlignedBB(0.5625, 0.4375, 0.0, 1.0, 0.75, 0.3125), new AxisAlignedBB(0.6875, 0.25, 0.5625, 1.0, 0.8125, 0.875), new AxisAlignedBB(0.5625, 0.1875, 0.0625, 1.0, 0.5, 0.4375), new AxisAlignedBB(0.5625, 0.375, 0.5625, 1.0, 0.5, 0.9375), new AxisAlignedBB(0.625, 0.0625, 0.4375, 1.0, 0.375, 0.625), new AxisAlignedBB(0.625, 0.375, 0.375, 0.9375, 0.9375, 0.5625) };
    }
}
