// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.material.EnumPushReaction;
import java.util.Random;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import ic2.core.item.type.MiscResourceType;
import ic2.core.ref.ItemName;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import ic2.core.ref.BlockName;
import net.minecraft.block.properties.PropertyEnum;

public class BlockRubWood extends BlockBase
{
    public static final PropertyEnum<RubberWoodState> stateProperty;
    
    public BlockRubWood() {
        super(BlockName.rubber_wood, Material.field_151575_d);
        this.func_149675_a(true);
        this.func_149711_c(1.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockRubWood.stateProperty, (Comparable)RubberWoodState.plain_y));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockRubWood.stateProperty });
    }
    
    public IBlockState func_176203_a(final int meta) {
        if (meta >= 0 && meta < RubberWoodState.values.length) {
            return this.func_176223_P().func_177226_a((IProperty)BlockRubWood.stateProperty, (Comparable)RubberWoodState.values[meta]);
        }
        return this.func_176223_P();
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((RubberWoodState)state.func_177229_b((IProperty)BlockRubWood.stateProperty)).ordinal();
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        final IBlockState state = super.func_180642_a(world, pos, facing, hitX, hitY, hitZ, meta, placer);
        return state.func_177226_a((IProperty)BlockRubWood.stateProperty, (Comparable)getPlainAxisState(facing.func_176740_k()));
    }
    
    private static RubberWoodState getPlainAxisState(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return RubberWoodState.plain_x;
            }
            case Y: {
                return RubberWoodState.plain_y;
            }
            case Z: {
                return RubberWoodState.plain_z;
            }
            default: {
                throw new IllegalArgumentException("invalid axis: " + axis);
            }
        }
    }
    
    public void func_180653_a(final World world, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        if (world.field_72995_K) {
            return;
        }
        for (int count = this.func_149745_a(world.field_73012_v), j1 = 0; j1 < count; ++j1) {
            if (world.field_73012_v.nextFloat() <= chance) {
                final Item item = this.func_180660_a(state, world.field_73012_v, fortune);
                if (item != null) {
                    func_180635_a(world, pos, new ItemStack(item, 1, 0));
                }
                if (!((RubberWoodState)state.func_177229_b((IProperty)BlockRubWood.stateProperty)).isPlain() && world.field_73012_v.nextInt(6) == 0) {
                    func_180635_a(world, pos, ItemName.misc_resource.getItemStack(MiscResourceType.resin));
                }
            }
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final int range = 4;
        final BlockPos.MutableBlockPos cPos = new BlockPos.MutableBlockPos();
        for (int y = -range; y <= range; ++y) {
            for (int z = -range; z <= range; ++z) {
                for (int x = -range; x <= range; ++x) {
                    cPos.func_181079_c(pos.func_177958_n() + x, pos.func_177956_o() + y, pos.func_177952_p() + z);
                    final IBlockState cState = world.func_180495_p((BlockPos)cPos);
                    final Block cBlock = cState.func_177230_c();
                    if (cBlock.isLeaves(cState, (IBlockAccess)world, (BlockPos)cPos)) {
                        cBlock.beginLeavesDecay(cState, world, new BlockPos((Vec3i)cPos));
                    }
                }
            }
        }
    }
    
    public void func_180645_a(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        if (random.nextInt(7) == 0) {
            final RubberWoodState rwState = (RubberWoodState)state.func_177229_b((IProperty)BlockRubWood.stateProperty);
            if (!rwState.canRegenerate()) {
                return;
            }
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockRubWood.stateProperty, (Comparable)rwState.getWet()));
        }
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        final RubberWoodState rstate = (RubberWoodState)state.func_177229_b((IProperty)BlockRubWood.stateProperty);
        if (rstate == RubberWoodState.plain_x || rstate == RubberWoodState.plain_y || rstate == RubberWoodState.plain_z) {
            return EnumPushReaction.NORMAL;
        }
        return EnumPushReaction.BLOCK;
    }
    
    public boolean canSustainLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean isWood(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 4;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 20;
    }
    
    static {
        stateProperty = PropertyEnum.func_177709_a("state", (Class)RubberWoodState.class);
    }
    
    public enum RubberWoodState implements IStringSerializable
    {
        plain_y(EnumFacing.Axis.Y, (EnumFacing)null, false), 
        plain_x(EnumFacing.Axis.X, (EnumFacing)null, false), 
        plain_z(EnumFacing.Axis.Z, (EnumFacing)null, false), 
        dry_north(EnumFacing.Axis.Y, EnumFacing.NORTH, false), 
        dry_south(EnumFacing.Axis.Y, EnumFacing.SOUTH, false), 
        dry_west(EnumFacing.Axis.Y, EnumFacing.WEST, false), 
        dry_east(EnumFacing.Axis.Y, EnumFacing.EAST, false), 
        wet_north(EnumFacing.Axis.Y, EnumFacing.NORTH, true), 
        wet_south(EnumFacing.Axis.Y, EnumFacing.SOUTH, true), 
        wet_west(EnumFacing.Axis.Y, EnumFacing.WEST, true), 
        wet_east(EnumFacing.Axis.Y, EnumFacing.EAST, true);
        
        public final EnumFacing.Axis axis;
        public final EnumFacing facing;
        public final boolean wet;
        private static final RubberWoodState[] values;
        
        private RubberWoodState(final EnumFacing.Axis axis, final EnumFacing facing, final boolean wet) {
            this.axis = axis;
            this.facing = facing;
            this.wet = wet;
        }
        
        public String func_176610_l() {
            return this.name();
        }
        
        public boolean isPlain() {
            return this.facing == null;
        }
        
        public boolean canRegenerate() {
            return !this.isPlain() && !this.wet;
        }
        
        public RubberWoodState getWet() {
            if (this.isPlain()) {
                return null;
            }
            if (this.wet) {
                return this;
            }
            return RubberWoodState.values[this.ordinal() + 4];
        }
        
        public RubberWoodState getDry() {
            if (this.isPlain() || !this.wet) {
                return this;
            }
            return RubberWoodState.values[this.ordinal() - 4];
        }
        
        public static RubberWoodState getWet(final EnumFacing facing) {
            switch (facing) {
                case NORTH: {
                    return RubberWoodState.wet_north;
                }
                case SOUTH: {
                    return RubberWoodState.wet_south;
                }
                case WEST: {
                    return RubberWoodState.wet_west;
                }
                case EAST: {
                    return RubberWoodState.wet_east;
                }
                default: {
                    throw new IllegalArgumentException("incompatible facing: " + facing);
                }
            }
        }
        
        static {
            values = values();
        }
    }
}
