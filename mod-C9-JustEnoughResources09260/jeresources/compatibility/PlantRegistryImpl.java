// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import java.util.Iterator;
import jeresources.registry.PlantRegistry;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import jeresources.util.LogHelper;
import net.minecraftforge.common.IPlantable;
import jeresources.api.drop.PlantDrop;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import jeresources.entry.PlantEntry;
import java.util.List;
import jeresources.api.IPlantRegistry;

public class PlantRegistryImpl implements IPlantRegistry
{
    private static List<PlantEntry> registers;
    private static List<Tuple<ItemStack, PlantDrop[]>> addedDrops;
    private static final ItemStack grass;
    
    protected PlantRegistryImpl() {
    }
    
    @Override
    public void register(final ItemStack itemStack, final IPlantable plant, final PlantDrop... drops) {
        try {
            PlantRegistryImpl.registers.add(new PlantEntry(itemStack, plant, drops));
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering plant %s", itemStack.toString());
        }
    }
    
    @Override
    public void register(final ItemStack itemStack, final PlantDrop... drops) {
        try {
            PlantRegistryImpl.registers.add(new PlantEntry(itemStack, drops));
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering plant %s", itemStack.toString());
        }
    }
    
    @Override
    public <T extends Item & IPlantable> void register(final T plant, final PlantDrop... drops) {
        try {
            PlantRegistryImpl.registers.add(new PlantEntry((T)plant, drops));
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering plant %s", plant.getRegistryName());
        }
    }
    
    @Override
    public void registerWithSoil(final ItemStack stack, final IPlantable plant, final IBlockState soil, final PlantDrop... drops) {
        try {
            final PlantEntry entry = new PlantEntry(stack, plant, drops);
            entry.setSoil(soil);
            PlantRegistryImpl.registers.add(entry);
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering plant %s", stack.toString());
        }
    }
    
    @Override
    public void registerWithSoil(final ItemStack stack, final IBlockState soil, final PlantDrop... drops) {
        try {
            final PlantEntry entry = new PlantEntry(stack, drops);
            entry.setSoil(soil);
            PlantRegistryImpl.registers.add(entry);
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering plant %s", stack.toString());
        }
    }
    
    @Override
    public <T extends Item & IPlantable> void registerWithSoil(final T plant, final IBlockState soil, final PlantDrop... drops) {
        try {
            final PlantEntry entry = new PlantEntry((T)plant, drops);
            entry.setSoil(soil);
            PlantRegistryImpl.registers.add(entry);
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering plant %s", plant.getRegistryName());
        }
    }
    
    @Override
    public void registerDrops(@Nonnull final ItemStack itemStack, final PlantDrop... drops) {
        try {
            if (drops.length > 0 || ItemStack.func_77989_b(itemStack, PlantRegistryImpl.grass)) {
                PlantRegistryImpl.addedDrops.add((Tuple<ItemStack, PlantDrop[]>)new Tuple((Object)itemStack, (Object)drops));
            }
        }
        catch (final Exception e) {
            LogHelper.debug("Error while registering drops for %s", itemStack.toString());
        }
    }
    
    protected static void commit() {
        for (final PlantEntry entry : PlantRegistryImpl.registers) {
            PlantRegistry.getInstance().registerPlant(entry);
        }
        for (final Tuple<ItemStack, PlantDrop[]> tuple : PlantRegistryImpl.addedDrops) {
            PlantRegistry.getInstance().addDrops((ItemStack)tuple.func_76341_a(), (PlantDrop[])tuple.func_76340_b());
        }
    }
    
    static {
        PlantRegistryImpl.registers = new ArrayList<PlantEntry>();
        PlantRegistryImpl.addedDrops = new ArrayList<Tuple<ItemStack, PlantDrop[]>>();
        grass = new ItemStack((Block)Blocks.field_150329_H, 1, 1);
    }
}
