// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.BlockPlanks;
import net.minecraft.util.NonNullList;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import ic2.core.item.block.ItemIc2Leaves;
import ic2.core.init.BlocksItems;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import ic2.core.ref.BlockName;
import net.minecraft.block.properties.PropertyEnum;
import ic2.core.ref.IBlockModelProvider;
import net.minecraft.block.BlockLeaves;

public class Ic2Leaves extends BlockLeaves implements IBlockModelProvider
{
    public static final PropertyEnum<LeavesType> typeProperty;
    private static final int checkDecayFlag = 8;
    private static final int decayableFlag = 4;
    
    public Ic2Leaves() {
        this.func_149663_c(BlockName.leaves.name());
        this.func_149647_a((CreativeTabs)IC2.tabIC2);
        final ResourceLocation name = IC2.getIdentifier(BlockName.leaves.name());
        BlocksItems.registerBlock(this, name);
        BlocksItems.registerItem(new ItemIc2Leaves((Block)this), name);
        BlockName.leaves.setInstance(this);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)Ic2Leaves.field_176236_b, (Comparable)true).func_177226_a((IProperty)Ic2Leaves.field_176237_a, (Comparable)true).func_177226_a((IProperty)Ic2Leaves.typeProperty, (Comparable)LeavesType.rubber));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final BlockName name) {
        final IStateMapper mapper = (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)Ic2Leaves.field_176236_b, (IProperty)Ic2Leaves.field_176237_a }).func_178441_a();
        ModelLoader.setCustomStateMapper((Block)this, mapper);
        final List<IBlockState> states = new ArrayList<IBlockState>(Ic2Leaves.typeProperty.func_177700_c().size());
        for (final LeavesType type : LeavesType.values) {
            states.add(getDropState(this.func_176223_P().func_177226_a((IProperty)Ic2Leaves.typeProperty, (Comparable)type)));
        }
        BlockBase.registerItemModels((Block)this, states, mapper);
    }
    
    private static IBlockState getDropState(final IBlockState state) {
        return state.func_177226_a((IProperty)Ic2Leaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)Ic2Leaves.field_176237_a, (Comparable)false);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)Ic2Leaves.field_176236_b, (IProperty)Ic2Leaves.field_176237_a, (IProperty)Ic2Leaves.typeProperty });
    }
    
    public IBlockState func_176203_a(int meta) {
        final boolean checkDecay = (meta & 0x8) != 0x0;
        final boolean decayable = (meta & 0x4) != 0x0;
        meta &= 0x3;
        IBlockState ret = this.func_176223_P().func_177226_a((IProperty)Ic2Leaves.field_176236_b, (Comparable)checkDecay).func_177226_a((IProperty)Ic2Leaves.field_176237_a, (Comparable)decayable);
        if (meta < LeavesType.values.length) {
            ret = ret.func_177226_a((IProperty)Ic2Leaves.typeProperty, (Comparable)LeavesType.values[meta]);
        }
        return ret;
    }
    
    public int func_176201_c(final IBlockState state) {
        int ret = 0;
        if (state.func_177229_b((IProperty)Ic2Leaves.field_176236_b)) {
            ret |= 0x8;
        }
        if (state.func_177229_b((IProperty)Ic2Leaves.field_176237_a)) {
            ret |= 0x4;
        }
        ret |= ((LeavesType)state.func_177229_b((IProperty)Ic2Leaves.typeProperty)).ordinal();
        return ret;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return Blocks.field_150362_t.func_149662_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return Blocks.field_150362_t.func_180664_k();
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final BlockPos nPos = pos.func_177972_a(side);
        return (!this.func_149662_c(state) || world.func_180495_p(nPos) != state) && !world.func_180495_p(nPos).doesSideBlockRendering(world, nPos, side.func_176734_d());
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return ((LeavesType)state.func_177229_b((IProperty)Ic2Leaves.typeProperty)).getSapling().func_77973_b();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((LeavesType)state.func_177229_b((IProperty)Ic2Leaves.typeProperty)).getSapling().func_77960_j();
    }
    
    protected int func_176232_d(final IBlockState state) {
        return ((LeavesType)state.func_177229_b((IProperty)Ic2Leaves.typeProperty)).saplingDropChance;
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final IBlockState state = getDropState(world.func_180495_p(pos));
        return Arrays.asList(new ItemStack((Block)this, 1, this.func_176201_c(state)));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        final IBlockState state = getDropState(this.func_176223_P());
        for (final LeavesType type : LeavesType.values) {
            list.add((Object)new ItemStack((Block)this, 1, this.func_176201_c(state.func_177226_a((IProperty)Ic2Leaves.typeProperty, (Comparable)type))));
        }
    }
    
    public BlockPlanks.EnumType func_176233_b(final int meta) {
        return null;
    }
    
    public boolean canBeReplacedByLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean isLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 30;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 20;
    }
    
    static {
        typeProperty = PropertyEnum.func_177709_a("type", (Class)LeavesType.class);
    }
    
    public enum LeavesType implements IStringSerializable
    {
        rubber(35);
        
        public final int saplingDropChance;
        private static final LeavesType[] values;
        
        private LeavesType(final int saplingDropChance) {
            this.saplingDropChance = saplingDropChance;
        }
        
        public String func_176610_l() {
            return this.name();
        }
        
        public ItemStack getSapling() {
            return new ItemStack(BlockName.sapling.getInstance());
        }
        
        static {
            values = values();
        }
    }
}
