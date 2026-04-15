// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.devices;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.common.tiles.devices.TileCondenser;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import thaumcraft.common.config.ConfigItems;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import java.util.ArrayList;
import net.minecraft.block.properties.PropertyBool;
import thaumcraft.common.blocks.BlockTC;

public class BlockCondenserLattice extends BlockTC
{
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool SOUTH;
    public static final PropertyBool WEST;
    public static final PropertyBool UP;
    public static final PropertyBool DOWN;
    private ArrayList<Long> history;
    
    public BlockCondenserLattice(final boolean dirty) {
        super(Material.field_151573_f, dirty ? "condenser_lattice_dirty" : "condenser_lattice");
        this.history = new ArrayList<Long>();
        this.func_149711_c(0.5f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149715_a(dirty ? 0.0f : 0.33f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCondenserLattice.NORTH, (Comparable)false).func_177226_a((IProperty)BlockCondenserLattice.EAST, (Comparable)false).func_177226_a((IProperty)BlockCondenserLattice.SOUTH, (Comparable)false).func_177226_a((IProperty)BlockCondenserLattice.WEST, (Comparable)false).func_177226_a((IProperty)BlockCondenserLattice.UP, (Comparable)false).func_177226_a((IProperty)BlockCondenserLattice.DOWN, (Comparable)false));
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCondenserLattice.NORTH, (IProperty)BlockCondenserLattice.EAST, (IProperty)BlockCondenserLattice.SOUTH, (IProperty)BlockCondenserLattice.WEST, (IProperty)BlockCondenserLattice.UP, (IProperty)BlockCondenserLattice.DOWN });
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final Boolean[] cons = this.makeConnections(state, worldIn, pos);
        return state.func_177226_a((IProperty)BlockCondenserLattice.DOWN, (Comparable)cons[0]).func_177226_a((IProperty)BlockCondenserLattice.UP, (Comparable)cons[1]).func_177226_a((IProperty)BlockCondenserLattice.NORTH, (Comparable)cons[2]).func_177226_a((IProperty)BlockCondenserLattice.SOUTH, (Comparable)cons[3]).func_177226_a((IProperty)BlockCondenserLattice.WEST, (Comparable)cons[4]).func_177226_a((IProperty)BlockCondenserLattice.EAST, (Comparable)cons[5]);
    }
    
    private Boolean[] makeConnections(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final Boolean[] cons = { false, false, false, false, false, false };
        int a = 0;
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final Block b = world.func_180495_p(pos.func_177972_a(face)).func_177230_c();
            if (b instanceof BlockCondenserLattice || (face == EnumFacing.DOWN && b == BlocksTC.condenser)) {
                cons[a] = true;
            }
            ++a;
        }
        return cons;
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(worldIn, pos, state);
        this.triggerUpdate(worldIn, pos);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        super.func_189540_a(state, worldIn, pos, blockIn, fromPos);
        if (blockIn == BlocksTC.condenserlattice || blockIn == BlocksTC.condenserlatticeDirty || blockIn == BlocksTC.condenser) {
            this.triggerUpdate(worldIn, pos);
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        if (state.func_177230_c() == BlocksTC.condenserlatticeDirty && playerIn.func_184586_b(hand).func_77973_b() == ItemsTC.filter) {
            playerIn.func_184586_b(hand).func_190918_g(1);
            if (worldIn.field_73012_v.nextBoolean()) {
                worldIn.func_72838_d((Entity)new EntityItem(worldIn, (double)(pos.func_177958_n() + 0.5f + facing.func_82601_c() / 3.0f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f + facing.func_82599_e() / 3.0f), ConfigItems.FLUX_CRYSTAL.func_77946_l()));
            }
            worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187638_cR, SoundCategory.BLOCKS, 0.2f, ((worldIn.field_73012_v.nextFloat() - worldIn.field_73012_v.nextFloat()) * 0.7f + 1.0f) * 1.6f);
            worldIn.func_180501_a(pos, BlocksTC.condenserlattice.func_176223_P(), 3);
            final IBlockState state2 = worldIn.func_180495_p(pos);
            if (state2.func_177230_c() instanceof BlockCondenserLattice) {
                ((BlockCondenserLattice)state2.func_177230_c()).triggerUpdate(worldIn, pos);
            }
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        super.func_176208_a(worldIn, pos, state, player);
        this.triggerUpdate(worldIn, pos);
    }
    
    public void triggerUpdate(final World world, final BlockPos pos) {
        this.history.clear();
        final BlockPos p = this.processUpdate(world, pos);
        if (p == null || p.func_177951_i((Vec3i)pos) > 74.0) {
            this.func_176226_b(world, pos, this.func_176223_P(), 0);
            world.func_175698_g(pos);
        }
        this.history.clear();
    }
    
    private BlockPos processUpdate(final World world, final BlockPos pos) {
        this.history.add(pos.func_177986_g());
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final BlockPos p2 = pos.func_177972_a(face);
            if (!this.history.contains(p2.func_177986_g())) {
                final Block b = world.func_180495_p(p2).func_177230_c();
                if (b instanceof BlockCondenserLattice) {
                    final BlockPos pp = this.processUpdate(world, p2);
                    if (pp != null) {
                        return pp;
                    }
                }
                if (face == EnumFacing.DOWN && b == BlocksTC.condenser) {
                    final TileEntity te = world.func_175625_s(p2);
                    if (te != null && te instanceof TileCondenser) {
                        ((TileCondenser)te).latticeCount = -1.0f;
                    }
                    return p2;
                }
            }
        }
        return null;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        float minx = 0.3125f;
        float maxx = 0.6875f;
        float miny = 0.3125f;
        float maxy = 0.6875f;
        float minz = 0.3125f;
        float maxz = 0.6875f;
        EnumFacing fd = null;
        for (int side = 0; side < 6; ++side) {
            fd = EnumFacing.field_82609_l[side];
            final Block b = source.func_180495_p(pos.func_177972_a(fd)).func_177230_c();
            if (b instanceof BlockCondenserLattice || (fd == EnumFacing.DOWN && b == BlocksTC.condenser)) {
                switch (side) {
                    case 0: {
                        miny = 0.0f;
                        break;
                    }
                    case 1: {
                        maxy = 1.0f;
                        break;
                    }
                    case 2: {
                        minz = 0.0f;
                        break;
                    }
                    case 3: {
                        maxz = 1.0f;
                        break;
                    }
                    case 4: {
                        minx = 0.0f;
                        break;
                    }
                    case 5: {
                        maxx = 1.0f;
                        break;
                    }
                }
            }
        }
        return new AxisAlignedBB((double)minx, (double)miny, (double)minz, (double)maxx, (double)maxy, (double)maxz);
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
