// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import java.util.LinkedList;
import java.util.Iterator;
import jeresources.registry.WorldGenRegistry;
import jeresources.api.restrictions.Restriction;
import jeresources.util.LogHelper;
import jeresources.api.distributions.DistributionBase;
import javax.annotation.Nonnull;
import jeresources.api.drop.LootDrop;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import jeresources.entry.WorldGenEntry;
import java.util.List;
import jeresources.api.IWorldGenRegistry;

public class WorldGenRegistryImpl implements IWorldGenRegistry
{
    private static List<WorldGenEntry> registers;
    private static List<Tuple<ItemStack, LootDrop[]>> addedDrops;
    
    protected WorldGenRegistryImpl() {
    }
    
    @Override
    public void register(@Nonnull final ItemStack block, final DistributionBase distribution, final LootDrop... drops) {
        try {
            WorldGenRegistryImpl.registers.add(new WorldGenEntry(block, distribution, drops));
        }
        catch (final Exception e) {
            LogHelper.info("Error during worldgen registry for %s", block.toString());
        }
    }
    
    @Override
    public void register(@Nonnull final ItemStack block, final DistributionBase distribution, final Restriction restriction, final LootDrop... drops) {
        try {
            WorldGenRegistryImpl.registers.add(new WorldGenEntry(block, distribution, restriction, drops));
        }
        catch (final Exception e) {
            LogHelper.info("Error during worldgen registry for %s", block.toString());
        }
    }
    
    @Override
    public void register(@Nonnull final ItemStack block, final DistributionBase distribution, final boolean silktouch, final LootDrop... drops) {
        try {
            WorldGenRegistryImpl.registers.add(new WorldGenEntry(block, distribution, silktouch, drops));
        }
        catch (final Exception e) {
            LogHelper.info("Error during worldgen registry for %s", block.toString());
        }
    }
    
    @Override
    public void register(@Nonnull final ItemStack block, final DistributionBase distribution, final Restriction restriction, final boolean silktouch, final LootDrop... drops) {
        try {
            WorldGenRegistryImpl.registers.add(new WorldGenEntry(block, distribution, restriction, silktouch, drops));
        }
        catch (final Exception e) {
            LogHelper.info("Error during worldgen registry for %s", block.toString());
        }
    }
    
    @Override
    public void registerDrops(@Nonnull final ItemStack block, final LootDrop... drops) {
        if (drops.length > 0) {
            WorldGenRegistryImpl.addedDrops.add((Tuple<ItemStack, LootDrop[]>)new Tuple((Object)block, (Object)drops));
        }
    }
    
    protected static void commit() {
        for (final WorldGenEntry entry : WorldGenRegistryImpl.registers) {
            WorldGenRegistry.getInstance().registerEntry(entry);
        }
        for (final Tuple<ItemStack, LootDrop[]> tuple : WorldGenRegistryImpl.addedDrops) {
            WorldGenRegistry.getInstance().addDrops((ItemStack)tuple.func_76341_a(), (LootDrop[])tuple.func_76340_b());
        }
    }
    
    static {
        WorldGenRegistryImpl.registers = new LinkedList<WorldGenEntry>();
        WorldGenRegistryImpl.addedDrops = new LinkedList<Tuple<ItemStack, LootDrop[]>>();
    }
}
