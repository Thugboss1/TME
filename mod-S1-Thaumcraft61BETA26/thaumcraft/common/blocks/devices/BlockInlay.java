// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.devices;

import net.minecraft.util.IStringSerializable;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.common.tiles.devices.TileStabilizer;
import java.util.List;
import java.util.Set;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Iterator;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import thaumcraft.api.blocks.BlocksTC;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.properties.PropertyEnum;
import thaumcraft.api.crafting.IInfusionStabiliserExt;
import thaumcraft.common.blocks.BlockTC;

public class BlockInlay extends BlockTC implements IInfusionStabiliserExt
{
    public static final PropertyEnum<EnumAttachPosition> NORTH;
    public static final PropertyEnum<EnumAttachPosition> EAST;
    public static final PropertyEnum<EnumAttachPosition> SOUTH;
    public static final PropertyEnum<EnumAttachPosition> WEST;
    public static final PropertyInteger CHARGE;
    protected static final AxisAlignedBB[] REDSTONE_WIRE_AABB;
    
    public BlockInlay() {
        super(Material.field_151573_f, "inlay");
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149711_c(0.5f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockInlay.NORTH, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockInlay.EAST, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockInlay.SOUTH, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockInlay.WEST, (Comparable)EnumAttachPosition.NONE).func_177226_a((IProperty)BlockInlay.CHARGE, (Comparable)0));
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockInlay.REDSTONE_WIRE_AABB[getAABBIndex(state.func_185899_b(source, pos))];
    }
    
    private static int getAABBIndex(final IBlockState state) {
        int i = 0;
        final boolean flag = state.func_177229_b((IProperty)BlockInlay.NORTH) != EnumAttachPosition.NONE;
        final boolean flag2 = state.func_177229_b((IProperty)BlockInlay.EAST) != EnumAttachPosition.NONE;
        final boolean flag3 = state.func_177229_b((IProperty)BlockInlay.SOUTH) != EnumAttachPosition.NONE;
        final boolean flag4 = state.func_177229_b((IProperty)BlockInlay.WEST) != EnumAttachPosition.NONE;
        if (flag || (flag3 && !flag && !flag2 && !flag4)) {
            i |= 1 << EnumFacing.NORTH.func_176736_b();
        }
        if (flag2 || (flag4 && !flag && !flag2 && !flag3)) {
            i |= 1 << EnumFacing.EAST.func_176736_b();
        }
        if (flag3 || (flag && !flag2 && !flag3 && !flag4)) {
            i |= 1 << EnumFacing.SOUTH.func_176736_b();
        }
        if (flag4 || (flag2 && !flag && !flag3 && !flag4)) {
            i |= 1 << EnumFacing.WEST.func_176736_b();
        }
        return i;
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        state = state.func_177226_a((IProperty)BlockInlay.WEST, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.WEST));
        state = state.func_177226_a((IProperty)BlockInlay.EAST, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.EAST));
        state = state.func_177226_a((IProperty)BlockInlay.NORTH, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.NORTH));
        state = state.func_177226_a((IProperty)BlockInlay.SOUTH, (Comparable)this.getAttachPosition(worldIn, pos, EnumFacing.SOUTH));
        return state;
    }
    
    private EnumAttachPosition getAttachPosition(final IBlockAccess worldIn, final BlockPos pos, final EnumFacing direction) {
        final BlockPos blockpos = pos.func_177972_a(direction);
        final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177972_a(direction));
        if (canConnectTo(worldIn.func_180495_p(blockpos), direction, worldIn, blockpos)) {
            return EnumAttachPosition.SIDE;
        }
        final Block b = worldIn.func_180495_p(blockpos).func_177230_c();
        if (isSourceBlock(worldIn, blockpos)) {
            return EnumAttachPosition.EXT;
        }
        return EnumAttachPosition.NONE;
    }
    
    protected static boolean canConnectTo(final IBlockState blockState, @Nullable final EnumFacing side, final IBlockAccess world, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        return block == BlocksTC.inlay || block instanceof BlockPedestal;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return worldIn.func_180495_p(pos.func_177977_b()).func_185896_q();
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockInlay.field_185506_k;
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return super.func_185473_a(worldIn, pos, state);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return super.func_180660_a(state, rand, fortune);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockInlay.CHARGE, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockInlay.CHARGE);
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        switch (rot) {
            case CLOCKWISE_180: {
                return state.func_177226_a((IProperty)BlockInlay.NORTH, state.func_177229_b((IProperty)BlockInlay.SOUTH)).func_177226_a((IProperty)BlockInlay.EAST, state.func_177229_b((IProperty)BlockInlay.WEST)).func_177226_a((IProperty)BlockInlay.SOUTH, state.func_177229_b((IProperty)BlockInlay.NORTH)).func_177226_a((IProperty)BlockInlay.WEST, state.func_177229_b((IProperty)BlockInlay.EAST));
            }
            case COUNTERCLOCKWISE_90: {
                return state.func_177226_a((IProperty)BlockInlay.NORTH, state.func_177229_b((IProperty)BlockInlay.EAST)).func_177226_a((IProperty)BlockInlay.EAST, state.func_177229_b((IProperty)BlockInlay.SOUTH)).func_177226_a((IProperty)BlockInlay.SOUTH, state.func_177229_b((IProperty)BlockInlay.WEST)).func_177226_a((IProperty)BlockInlay.WEST, state.func_177229_b((IProperty)BlockInlay.NORTH));
            }
            case CLOCKWISE_90: {
                return state.func_177226_a((IProperty)BlockInlay.NORTH, state.func_177229_b((IProperty)BlockInlay.WEST)).func_177226_a((IProperty)BlockInlay.EAST, state.func_177229_b((IProperty)BlockInlay.NORTH)).func_177226_a((IProperty)BlockInlay.SOUTH, state.func_177229_b((IProperty)BlockInlay.EAST)).func_177226_a((IProperty)BlockInlay.WEST, state.func_177229_b((IProperty)BlockInlay.SOUTH));
            }
            default: {
                return state;
            }
        }
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        switch (mirrorIn) {
            case LEFT_RIGHT: {
                return state.func_177226_a((IProperty)BlockInlay.NORTH, state.func_177229_b((IProperty)BlockInlay.SOUTH)).func_177226_a((IProperty)BlockInlay.SOUTH, state.func_177229_b((IProperty)BlockInlay.NORTH));
            }
            case FRONT_BACK: {
                return state.func_177226_a((IProperty)BlockInlay.EAST, state.func_177229_b((IProperty)BlockInlay.WEST)).func_177226_a((IProperty)BlockInlay.WEST, state.func_177229_b((IProperty)BlockInlay.EAST));
            }
            default: {
                return super.func_185471_a(state, mirrorIn);
            }
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockInlay.NORTH, (IProperty)BlockInlay.EAST, (IProperty)BlockInlay.SOUTH, (IProperty)BlockInlay.WEST, (IProperty)BlockInlay.CHARGE });
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final int charge = (int)stateIn.func_177229_b((IProperty)BlockInlay.CHARGE);
        if (charge > 0 && rand.nextInt(20 - charge) == 0) {
            final EnumFacing face = EnumFacing.field_176754_o[rand.nextInt(EnumFacing.field_176754_o.length)];
            if (this.getAttachPosition((IBlockAccess)worldIn, pos, face) != EnumAttachPosition.NONE) {
                final double d0 = pos.func_177958_n() + 0.5 + rand.nextGaussian() * 0.08;
                final double d2 = pos.func_177956_o() + 0.025f;
                final double d3 = pos.func_177952_p() + 0.5 + rand.nextGaussian() * 0.08;
                final double f0 = face.func_82601_c() / 70.0 * (1.0 - rand.nextFloat() * 0.1);
                final double f2 = face.func_82599_e() / 70.0 * (1.0 - rand.nextFloat() * 0.1);
                final float r = MathHelper.func_76136_a(rand, 150, 200) / 255.0f;
                final float g = MathHelper.func_76136_a(rand, 0, 200) / 255.0f;
                FXDispatcher.INSTANCE.drawLineSparkle(rand, d0, d2, d3, f0, 0.0, f2, 0.33f, r, g, g / 2.0f, 0, 1.0f, 0.0f, 16);
            }
        }
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    public static int colorMultiplier(final int meta) {
        final float f = meta / 15.0f;
        float f2 = f * 0.5f + 0.5f;
        if (meta == 0) {
            f2 = 0.3f;
        }
        final int i = MathHelper.func_76125_a((int)(f2 * 255.0f), 0, 255);
        final int j = MathHelper.func_76125_a((int)(f2 * 255.0f), 0, 255);
        final int k = MathHelper.func_76125_a((int)(f2 * 255.0f), 0, 255);
        return 0xFF000000 | i << 16 | j << 8 | k;
    }
    
    public int func_149750_m(final IBlockState state) {
        return 1;
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int par5, final int par6) {
        return super.func_189539_a(state, worldIn, pos, par5, par6);
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (!worldIn.field_72995_K) {
            updateSurroundingInlay(worldIn, pos, state);
            for (final EnumFacing enumfacing1 : EnumFacing.Plane.HORIZONTAL) {
                notifyInlayNeighborsOfStateChange(worldIn, pos.func_177972_a(enumfacing1));
            }
        }
    }
    
    public static void notifyInlayNeighborsOfStateChange(final World worldIn, final BlockPos pos) {
        final IBlockState bs = worldIn.func_180495_p(pos);
        if (bs.func_177230_c() == BlocksTC.inlay || bs.func_177230_c() instanceof BlockPedestal) {
            worldIn.func_175685_c(pos, bs.func_177230_c(), false);
            for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                worldIn.func_175685_c(pos.func_177972_a(enumfacing), bs.func_177230_c(), false);
            }
        }
    }
    
    public static IBlockState updateSurroundingInlay(final World worldIn, final BlockPos pos, IBlockState state) {
        final Set<BlockPos> blocksNeedingUpdate = Sets.newHashSet();
        state = calculateChanges(worldIn, pos, pos, state, blocksNeedingUpdate);
        final List<BlockPos> list = Lists.newArrayList((Iterable)blocksNeedingUpdate);
        for (final BlockPos blockpos : list) {
            worldIn.func_175685_c(blockpos, worldIn.func_180495_p(pos).func_177230_c(), false);
        }
        return state;
    }
    
    public static int getMaxStrength(final World worldIn, final BlockPos pos, final int strength) {
        final IBlockState bs = worldIn.func_180495_p(pos);
        if (bs.func_177230_c() != BlocksTC.inlay && !(bs.func_177230_c() instanceof BlockPedestal)) {
            return strength;
        }
        final int i = (int)bs.func_177229_b((IProperty)BlockInlay.CHARGE);
        return (i > strength) ? i : strength;
    }
    
    public static int getSourceStrength(final IBlockAccess world, final BlockPos pos) {
        for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
            final int e = getSourceStrengthAt(world, pos.func_177972_a(enumfacing));
            if (e > 0) {
                return e;
            }
        }
        return 0;
    }
    
    public static int getSourceStrengthAt(final IBlockAccess world, final BlockPos pos) {
        if (isSourceBlock(world, pos)) {
            final TileEntity te = world.func_175625_s(pos);
            if (te != null && te instanceof TileStabilizer) {
                return ((TileStabilizer)te).getEnergy();
            }
        }
        return 0;
    }
    
    public static boolean isSourceBlock(final IBlockAccess world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == BlocksTC.stabilizer;
    }
    
    public static IBlockState calculateChanges(final World worldIn, final BlockPos pos1, final BlockPos pos2, IBlockState state, final Set<BlockPos> blocksNeedingUpdate) {
        final IBlockState iblockstate = state;
        final int current = (int)state.func_177229_b((IProperty)BlockInlay.CHARGE);
        int max = 0;
        max = getMaxStrength(worldIn, pos2, max);
        final int source = getSourceStrength((IBlockAccess)worldIn, pos1);
        if (source > 0 && source > max - 1) {
            max = source;
        }
        int neighbour = 0;
        for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
            final BlockPos blockpos = pos1.func_177972_a(enumfacing);
            final boolean flag = blockpos.func_177958_n() != pos2.func_177958_n() || blockpos.func_177952_p() != pos2.func_177952_p();
            if (flag) {
                neighbour = getMaxStrength(worldIn, blockpos, neighbour);
            }
        }
        if (neighbour > max) {
            max = neighbour - 1;
        }
        else if (max > 0) {
            --max;
        }
        else {
            max = 0;
        }
        if (source > max - 1) {
            max = source;
        }
        if (current != max) {
            state = state.func_177226_a((IProperty)BlockInlay.CHARGE, (Comparable)max);
            if (worldIn.func_180495_p(pos1) == iblockstate) {
                worldIn.func_180501_a(pos1, state, 2);
            }
            blocksNeedingUpdate.add(pos1);
            for (final EnumFacing enumfacing2 : EnumFacing.values()) {
                blocksNeedingUpdate.add(pos1.func_177972_a(enumfacing2));
            }
        }
        return state;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        if (!worldIn.field_72995_K) {
            for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                worldIn.func_175685_c(pos.func_177972_a(enumfacing), (Block)this, false);
            }
            updateSurroundingInlay(worldIn, pos, state);
            for (final EnumFacing enumfacing2 : EnumFacing.Plane.HORIZONTAL) {
                notifyInlayNeighborsOfStateChange(worldIn, pos.func_177972_a(enumfacing2));
            }
        }
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!worldIn.field_72995_K) {
            if (this.func_176196_c(worldIn, pos)) {
                updateSurroundingInlay(worldIn, pos, state);
            }
            else {
                this.func_176226_b(worldIn, pos, state, 0);
                worldIn.func_175698_g(pos);
            }
        }
    }
    
    public boolean canStabaliseInfusion(final World world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public float getStabilizationAmount(final World world, final BlockPos pos) {
        return 0.025f;
    }
    
    static {
        NORTH = PropertyEnum.func_177709_a("north", (Class)EnumAttachPosition.class);
        EAST = PropertyEnum.func_177709_a("east", (Class)EnumAttachPosition.class);
        SOUTH = PropertyEnum.func_177709_a("south", (Class)EnumAttachPosition.class);
        WEST = PropertyEnum.func_177709_a("west", (Class)EnumAttachPosition.class);
        CHARGE = PropertyInteger.func_177719_a("charge", 0, 15);
        REDSTONE_WIRE_AABB = new AxisAlignedBB[] { new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.1875, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.1875, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.1875, 0.0, 0.0, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.0, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.8125, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.0, 0.8125, 0.0625, 1.0), new AxisAlignedBB(0.1875, 0.0, 0.1875, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.1875, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.1875, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.1875, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.1875, 0.0, 0.0, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.1875, 0.0, 0.0, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 0.8125), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0) };
    }
    
    enum EnumAttachPosition implements IStringSerializable
    {
        SIDE("side"), 
        NONE("none"), 
        EXT("ext");
        
        private final String name;
        
        private EnumAttachPosition(final String name) {
            this.name = name;
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
