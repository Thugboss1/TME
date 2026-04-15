// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.device;

import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLog;
import gnu.trove.iterator.TObjectIntIterator;
import java.util.Iterator;
import com.google.common.collect.HashMultimap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHugeMushroom;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.init.Blocks;
import cofh.thermalfoundation.item.ItemFertilizer;
import cofh.thermalfoundation.init.TFFluids;
import java.util.Set;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.google.common.collect.SetMultimap;
import cofh.core.util.ItemWrapper;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.BlockWrapper;
import java.util.Map;

public class TapperManager
{
    private static Map<BlockWrapper, FluidStack> blockMap;
    private static Map<ItemWrapper, FluidStack> itemMap;
    private static SetMultimap<BlockWrapper, BlockWrapper> leafMap;
    private static TObjectIntHashMap<ComparableItemStack> fertilizerMap;
    public static FluidStack DEFAULT_FLUID;
    public static final int ITEM_FLUID_FACTOR = 5;
    
    public static FluidStack getFluid(final IBlockState state) {
        final FluidStack ret = TapperManager.blockMap.get(new BlockWrapper(state.func_177230_c(), state.func_177230_c().func_176201_c(state)));
        return (ret != null) ? ret : TapperManager.DEFAULT_FLUID;
    }
    
    public static boolean mappingExists(final IBlockState state) {
        return getFluid(state) != TapperManager.DEFAULT_FLUID;
    }
    
    public static FluidStack getFluid(final ItemStack stack) {
        final FluidStack ret = TapperManager.itemMap.get(new ItemWrapper(stack.func_77973_b(), ItemHelper.getItemDamage(stack)));
        return (ret != null) ? ret : TapperManager.DEFAULT_FLUID;
    }
    
    public static boolean mappingExists(final ItemStack stack) {
        return getFluid(stack) != TapperManager.DEFAULT_FLUID;
    }
    
    public static Set<BlockWrapper> getLeaf(final IBlockState state) {
        return TapperManager.leafMap.get((Object)new BlockWrapper(state.func_177230_c(), state.func_177230_c().func_176201_c(state)));
    }
    
    public static int getFertilizerMultiplier(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return TapperManager.fertilizerMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static void initialize() {
        final FluidStack sap = new FluidStack(TFFluids.fluidSap, 50);
        final FluidStack resin = new FluidStack(TFFluids.fluidResin, 50);
        final FluidStack mushroom_stew = new FluidStack(TFFluids.fluidMushroomStew, 50);
        addFertilizer(ItemFertilizer.fertilizerBasic, 2);
        addFertilizer(ItemFertilizer.fertilizerRich, 3);
        addFertilizer(ItemFertilizer.fertilizerFlux, 4);
        addStandardMapping(new ItemStack(Blocks.field_150364_r, 1, 0), new FluidStack(sap, 50));
        addStandardMapping(new ItemStack(Blocks.field_150364_r, 1, 1), new FluidStack(resin, 100));
        addStandardMapping(new ItemStack(Blocks.field_150364_r, 1, 2), new FluidStack(resin, 50));
        addStandardMapping(new ItemStack(Blocks.field_150364_r, 1, 3), new FluidStack(resin, 50));
        addStandardMapping(new ItemStack(Blocks.field_150363_s, 1, 0), new FluidStack(resin, 50));
        addStandardMapping(new ItemStack(Blocks.field_150363_s, 1, 1), new FluidStack(sap, 100));
        addBlockStateMapping(new ItemStack(Blocks.field_150420_aW, 1, 10), new FluidStack(mushroom_stew, 50));
        addBlockStateMapping(new ItemStack(Blocks.field_150419_aX, 1, 10), new FluidStack(mushroom_stew, 50));
        addVanillaLeafMappings(Blocks.field_150364_r, (PropertyEnum<BlockPlanks.EnumType>)BlockOldLog.field_176301_b, (Block)Blocks.field_150362_t, (PropertyEnum<BlockPlanks.EnumType>)BlockOldLeaf.field_176239_P);
        addVanillaLeafMappings(Blocks.field_150363_s, (PropertyEnum<BlockPlanks.EnumType>)BlockNewLog.field_176300_b, (Block)Blocks.field_150361_u, (PropertyEnum<BlockPlanks.EnumType>)BlockNewLeaf.field_176240_P);
        addLeafMapping(Blocks.field_150420_aW.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150420_aW.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.CENTER));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.NORTH_WEST));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.NORTH));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.NORTH_EAST));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.WEST));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.CENTER));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.EAST));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.SOUTH_WEST));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.SOUTH));
        addLeafMapping(Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.STEM), Blocks.field_150419_aX.func_176223_P().func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)BlockHugeMushroom.EnumType.SOUTH_EAST));
        loadMappings();
    }
    
    public static void loadMappings() {
    }
    
    public static boolean addStandardMapping(final ItemStack item, final FluidStack fluid) {
        if (item.func_190926_b() || fluid == null) {
            return false;
        }
        addBlockStateMapping(item, fluid);
        addItemMapping(item, new FluidStack(fluid, fluid.amount / 5));
        return true;
    }
    
    public static boolean addBlockStateMapping(final ItemStack item, final FluidStack fluid) {
        if (item.func_190926_b() || fluid == null) {
            return false;
        }
        TapperManager.blockMap.put(new BlockWrapper(((ItemBlock)item.func_77973_b()).func_179223_d(), ItemHelper.getItemDamage(item)), fluid.copy());
        return true;
    }
    
    public static boolean addBlockStateMapping(final IBlockState state, final FluidStack fluid) {
        if (fluid == null) {
            return false;
        }
        TapperManager.blockMap.put(new BlockWrapper(state.func_177230_c(), state.func_177230_c().func_176201_c(state)), fluid.copy());
        return true;
    }
    
    public static boolean addItemMapping(final ItemStack item, final FluidStack fluid) {
        if (item.func_190926_b() || fluid == null) {
            return false;
        }
        TapperManager.itemMap.put(new ItemWrapper(item.func_77973_b(), ItemHelper.getItemDamage(item)), fluid.copy());
        return true;
    }
    
    public static boolean addLeafMapping(final IBlockState logState, final IBlockState leafState) {
        if (logState == null || leafState == null) {
            return false;
        }
        TapperManager.leafMap.put((Object)new BlockWrapper(logState), (Object)new BlockWrapper(leafState));
        return true;
    }
    
    public static void refresh() {
        final Map<BlockWrapper, FluidStack> tempBlockMap = (Map<BlockWrapper, FluidStack>)new Object2ObjectOpenHashMap(TapperManager.blockMap.size());
        final Map<ItemWrapper, FluidStack> tempItemMap = (Map<ItemWrapper, FluidStack>)new Object2ObjectOpenHashMap(TapperManager.itemMap.size());
        final HashMultimap<BlockWrapper, BlockWrapper> tempLeafMap = (HashMultimap<BlockWrapper, BlockWrapper>)HashMultimap.create(TapperManager.leafMap.keySet().size(), TapperManager.leafMap.size() / TapperManager.leafMap.keySet().size());
        final TObjectIntHashMap<ComparableItemStack> tempFertilizerMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(TapperManager.fertilizerMap.size());
        for (final Map.Entry<BlockWrapper, FluidStack> entry : TapperManager.blockMap.entrySet()) {
            final BlockWrapper tempBlock = new BlockWrapper(entry.getKey().block, entry.getKey().metadata);
            tempBlockMap.put(tempBlock, entry.getValue());
        }
        for (final Map.Entry<ItemWrapper, FluidStack> entry2 : TapperManager.itemMap.entrySet()) {
            final ItemWrapper tempItem = new ItemWrapper(entry2.getKey().item, entry2.getKey().metadata);
            tempItemMap.put(tempItem, entry2.getValue());
        }
        for (final Map.Entry<BlockWrapper, BlockWrapper> entry3 : TapperManager.leafMap.entries()) {
            final BlockWrapper tempLeaf = new BlockWrapper(entry3.getKey().block, entry3.getKey().metadata);
            tempLeafMap.put((Object)tempLeaf, (Object)entry3.getValue());
        }
        final TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)TapperManager.fertilizerMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempFertilizerMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        TapperManager.blockMap.clear();
        TapperManager.itemMap.clear();
        TapperManager.leafMap.clear();
        TapperManager.fertilizerMap.clear();
        TapperManager.blockMap = tempBlockMap;
        TapperManager.itemMap = tempItemMap;
        TapperManager.leafMap = (SetMultimap<BlockWrapper, BlockWrapper>)tempLeafMap;
        TapperManager.fertilizerMap = tempFertilizerMap;
    }
    
    private static void addVanillaLeafMappings(final Block logBlock, final PropertyEnum<BlockPlanks.EnumType> logVariantProperty, final Block leavesBlock, final PropertyEnum<BlockPlanks.EnumType> leafVariantProperty) {
        for (final BlockPlanks.EnumType variant : logVariantProperty.func_177700_c()) {
            final IBlockState logState = logBlock.func_176223_P().func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y).func_177226_a((IProperty)logVariantProperty, (Comparable)variant);
            for (final Boolean check_decay : BlockLeaves.field_176236_b.func_177700_c()) {
                final IBlockState leafState = leavesBlock.func_176223_P().func_177226_a((IProperty)leafVariantProperty, (Comparable)variant).func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)Boolean.TRUE).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)check_decay);
                TapperManager.leafMap.put((Object)new BlockWrapper(logState), (Object)new BlockWrapper(leafState));
            }
        }
    }
    
    private static void addFertilizer(final ItemStack fertilizer, final int multiplier) {
        TapperManager.fertilizerMap.put((Object)new ComparableItemStack(fertilizer), multiplier);
    }
    
    static {
        TapperManager.blockMap = (Map<BlockWrapper, FluidStack>)new Object2ObjectOpenHashMap();
        TapperManager.itemMap = (Map<ItemWrapper, FluidStack>)new Object2ObjectOpenHashMap();
        TapperManager.leafMap = (SetMultimap<BlockWrapper, BlockWrapper>)HashMultimap.create();
        TapperManager.fertilizerMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        TapperManager.DEFAULT_FLUID = new FluidStack(TFFluids.fluidResin, 0);
    }
}
