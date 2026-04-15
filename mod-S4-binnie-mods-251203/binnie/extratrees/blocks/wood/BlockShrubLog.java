// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import java.util.Collections;
import java.util.Collection;
import forestry.api.arboriculture.IWoodType;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import forestry.api.arboriculture.WoodBlockKind;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import binnie.extratrees.wood.EnumShrubLog;
import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.Block;

public class BlockShrubLog extends Block implements IWoodTyped, IStateMapperRegister, IItemModelRegister
{
    public static final PropertyBool FIREPROOF;
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool SOUTH;
    public static final PropertyBool WEST;
    public static final AxisAlignedBB PILLAR_AABB;
    public static final AxisAlignedBB SOUTH_AABB;
    public static final AxisAlignedBB WEST_AABB;
    public static final AxisAlignedBB NORTH_AABB;
    public static final AxisAlignedBB EAST_AABB;
    protected static final AxisAlignedBB[] BOUNDING_BOXES;
    
    public BlockShrubLog() {
        super(Material.field_151575_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockShrubLog.NORTH, (Comparable)false).func_177226_a((IProperty)BlockShrubLog.EAST, (Comparable)false).func_177226_a((IProperty)BlockShrubLog.SOUTH, (Comparable)false).func_177226_a((IProperty)BlockShrubLog.WEST, (Comparable)false).func_177226_a((IProperty)BlockShrubLog.FIREPROOF, (Comparable)false));
        this.setRegistryName(new ResourceLocation("extratrees", "shrub_log"));
        this.func_149663_c("shrub_log");
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149711_c(EnumShrubLog.INSTANCE.getHardness());
    }
    
    private static int getBoundingBoxIdx(final IBlockState state) {
        int i = 0;
        if (state.func_177229_b((IProperty)BlockShrubLog.NORTH)) {
            i |= 1 << EnumFacing.NORTH.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockShrubLog.EAST)) {
            i |= 1 << EnumFacing.EAST.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockShrubLog.SOUTH)) {
            i |= 1 << EnumFacing.SOUTH.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockShrubLog.WEST)) {
            i |= 1 << EnumFacing.WEST.func_176736_b();
        }
        return i;
    }
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        if (!p_185477_7_) {
            state = state.func_185899_b((IBlockAccess)worldIn, pos);
        }
        func_185492_a(pos, entityBox, (List)collidingBoxes, BlockShrubLog.PILLAR_AABB);
        if (state.func_177229_b((IProperty)BlockShrubLog.NORTH)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, BlockShrubLog.NORTH_AABB);
        }
        if (state.func_177229_b((IProperty)BlockShrubLog.EAST)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, BlockShrubLog.EAST_AABB);
        }
        if (state.func_177229_b((IProperty)BlockShrubLog.SOUTH)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, BlockShrubLog.SOUTH_AABB);
        }
        if (state.func_177229_b((IProperty)BlockShrubLog.WEST)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, BlockShrubLog.WEST_AABB);
        }
    }
    
    public AxisAlignedBB func_185496_a(IBlockState state, final IBlockAccess source, final BlockPos pos) {
        state = this.func_176221_a(state, source, pos);
        return BlockShrubLog.BOUNDING_BOXES[getBoundingBoxIdx(state)];
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public final int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177229_b((IProperty)BlockShrubLog.FIREPROOF)) {
            return 0;
        }
        if (face == EnumFacing.DOWN) {
            return 20;
        }
        if (face != EnumFacing.UP) {
            return 10;
        }
        return 5;
    }
    
    public final int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177229_b((IProperty)BlockShrubLog.FIREPROOF)) {
            return 0;
        }
        return 5;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BlockShrubLog.FIREPROOF)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockShrubLog.FIREPROOF, (Comparable)(meta == 1));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return state.func_177226_a((IProperty)BlockShrubLog.NORTH, (Comparable)this.canFenceConnectTo(worldIn, pos, EnumFacing.NORTH)).func_177226_a((IProperty)BlockShrubLog.EAST, (Comparable)this.canFenceConnectTo(worldIn, pos, EnumFacing.EAST)).func_177226_a((IProperty)BlockShrubLog.SOUTH, (Comparable)this.canFenceConnectTo(worldIn, pos, EnumFacing.SOUTH)).func_177226_a((IProperty)BlockShrubLog.WEST, (Comparable)this.canFenceConnectTo(worldIn, pos, EnumFacing.WEST));
    }
    
    private boolean canFenceConnectTo(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final IBlockState blockState = world.func_180495_p(pos.func_177972_a(facing));
        final Block block = blockState.func_177230_c();
        return block.isLeaves(blockState, world, pos) || block == this;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        Random rand;
        float chance;
        int amount;
        for (rand = ((world instanceof World) ? ((World)world).field_73012_v : BlockShrubLog.RANDOM), chance = 0.75f, amount = 2; chance >= rand.nextFloat(); chance -= 0.25, ++amount) {}
        drops.add((Object)new ItemStack(Items.field_151055_y, amount));
    }
    
    public boolean isWood(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean canSustainLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (worldIn.func_175707_a(pos.func_177982_a(-5, -5, -5), pos.func_177982_a(5, 5, 5))) {
            for (final BlockPos blockpos : BlockPos.func_177980_a(pos.func_177982_a(-4, -4, -4), pos.func_177982_a(4, 4, 4))) {
                final IBlockState iblockstate = worldIn.func_180495_p(blockpos);
                if (iblockstate.func_177230_c().isLeaves(iblockstate, (IBlockAccess)worldIn, blockpos)) {
                    iblockstate.func_177230_c().beginLeavesDecay(iblockstate, worldIn, blockpos);
                }
            }
        }
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        switch (rot) {
            case CLOCKWISE_180: {
                return state.func_177226_a((IProperty)BlockShrubLog.NORTH, state.func_177229_b((IProperty)BlockShrubLog.SOUTH)).func_177226_a((IProperty)BlockShrubLog.EAST, state.func_177229_b((IProperty)BlockShrubLog.WEST)).func_177226_a((IProperty)BlockShrubLog.SOUTH, state.func_177229_b((IProperty)BlockShrubLog.NORTH)).func_177226_a((IProperty)BlockShrubLog.WEST, state.func_177229_b((IProperty)BlockShrubLog.EAST));
            }
            case COUNTERCLOCKWISE_90: {
                return state.func_177226_a((IProperty)BlockShrubLog.NORTH, state.func_177229_b((IProperty)BlockShrubLog.EAST)).func_177226_a((IProperty)BlockShrubLog.EAST, state.func_177229_b((IProperty)BlockShrubLog.SOUTH)).func_177226_a((IProperty)BlockShrubLog.SOUTH, state.func_177229_b((IProperty)BlockShrubLog.WEST)).func_177226_a((IProperty)BlockShrubLog.WEST, state.func_177229_b((IProperty)BlockShrubLog.NORTH));
            }
            case CLOCKWISE_90: {
                return state.func_177226_a((IProperty)BlockShrubLog.NORTH, state.func_177229_b((IProperty)BlockShrubLog.WEST)).func_177226_a((IProperty)BlockShrubLog.EAST, state.func_177229_b((IProperty)BlockShrubLog.NORTH)).func_177226_a((IProperty)BlockShrubLog.SOUTH, state.func_177229_b((IProperty)BlockShrubLog.EAST)).func_177226_a((IProperty)BlockShrubLog.WEST, state.func_177229_b((IProperty)BlockShrubLog.SOUTH));
            }
            default: {
                return state;
            }
        }
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        switch (mirrorIn) {
            case LEFT_RIGHT: {
                return state.func_177226_a((IProperty)BlockShrubLog.NORTH, state.func_177229_b((IProperty)BlockShrubLog.SOUTH)).func_177226_a((IProperty)BlockShrubLog.SOUTH, state.func_177229_b((IProperty)BlockShrubLog.NORTH));
            }
            case FRONT_BACK: {
                return state.func_177226_a((IProperty)BlockShrubLog.EAST, state.func_177229_b((IProperty)BlockShrubLog.WEST)).func_177226_a((IProperty)BlockShrubLog.WEST, state.func_177229_b((IProperty)BlockShrubLog.EAST));
            }
            default: {
                return super.func_185471_a(state, mirrorIn);
            }
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockShrubLog.NORTH, (IProperty)BlockShrubLog.EAST, (IProperty)BlockShrubLog.WEST, (IProperty)BlockShrubLog.SOUTH, (IProperty)BlockShrubLog.FIREPROOF });
    }
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.LOG;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockShrubLog.FIREPROOF }).func_178441_a());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "shrub_trunk");
        manager.registerItemModel(item, 1, "shrub_trunk");
    }
    
    public boolean isFireproof() {
        return false;
    }
    
    public IWoodType getWoodType(final int meta) {
        return (IWoodType)EnumShrubLog.INSTANCE;
    }
    
    public Collection<? extends IWoodType> getWoodTypes() {
        return (Collection<? extends IWoodType>)Collections.singletonList(EnumShrubLog.INSTANCE);
    }
    
    static {
        FIREPROOF = PropertyBool.func_177716_a("fireproof");
        NORTH = PropertyBool.func_177716_a("north");
        EAST = PropertyBool.func_177716_a("east");
        SOUTH = PropertyBool.func_177716_a("south");
        WEST = PropertyBool.func_177716_a("west");
        PILLAR_AABB = new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.0, 0.625);
        SOUTH_AABB = new AxisAlignedBB(0.375, 0.0, 0.625, 0.625, 1.0, 1.0);
        WEST_AABB = new AxisAlignedBB(0.0, 0.0, 0.375, 0.375, 1.0, 0.625);
        NORTH_AABB = new AxisAlignedBB(0.375, 0.0, 0.0, 0.625, 1.0, 0.375);
        EAST_AABB = new AxisAlignedBB(0.625, 0.0, 0.375, 1.0, 1.0, 0.625);
        BOUNDING_BOXES = new AxisAlignedBB[] { new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.0, 0.625), new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.375, 0.625, 1.0, 0.625), new AxisAlignedBB(0.0, 0.0, 0.375, 0.625, 1.0, 1.0), new AxisAlignedBB(0.375, 0.0, 0.0, 0.625, 1.0, 0.625), new AxisAlignedBB(0.375, 0.0, 0.0, 0.625, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.625, 1.0, 0.625), new AxisAlignedBB(0.0, 0.0, 0.0, 0.625, 1.0, 1.0), new AxisAlignedBB(0.375, 0.0, 0.375, 1.0, 1.0, 0.625), new AxisAlignedBB(0.375, 0.0, 0.375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.375, 1.0, 1.0, 0.625), new AxisAlignedBB(0.0, 0.0, 0.375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.375, 0.0, 0.0, 1.0, 1.0, 0.625), new AxisAlignedBB(0.375, 0.0, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.625), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) };
    }
}
