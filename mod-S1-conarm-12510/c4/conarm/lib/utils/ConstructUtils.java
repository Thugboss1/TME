// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.utils;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import java.text.DecimalFormat;

public class ConstructUtils
{
    public static final DecimalFormat dfPercentSpec;
    
    public static String getPrefixedName(final String name) {
        if (!name.equals(name.toLowerCase(Locale.US))) {
            throw new IllegalArgumentException(String.format("Non-lowercase unlocalized name detected! %s", name));
        }
        return "conarm." + name;
    }
    
    public static ResourceLocation getResource(final String name) {
        return new ResourceLocation("conarm", name);
    }
    
    public static <T extends Block> T registerItemBlock(final IForgeRegistry<Item> registry, final ItemBlock itemBlock) {
        itemBlock.func_77655_b(itemBlock.func_179223_d().func_149739_a());
        register((net.minecraftforge.registries.IForgeRegistry<Object>)registry, itemBlock, itemBlock.func_179223_d().getRegistryName());
        return (T)itemBlock.func_179223_d();
    }
    
    public static <T extends Block> T registerBlock(final IForgeRegistry<Block> registry, final T block, final String name) {
        block.func_149663_c(getPrefixedName(name));
        register(registry, block, name);
        return block;
    }
    
    public static <T extends Item> T registerItem(final IForgeRegistry<Item> registry, final T item, final String name) {
        item.func_77655_b(getPrefixedName(name));
        register(registry, item, name);
        return item;
    }
    
    private static <T extends IForgeRegistryEntry<T>> void register(final IForgeRegistry<T> registry, final T toRegister, final String name) {
        register(registry, toRegister, getResource(name));
    }
    
    private static <T extends IForgeRegistryEntry<T>> void register(final IForgeRegistry<T> registry, final T toRegister, final ResourceLocation name) {
        toRegister.setRegistryName(name);
        registry.register((IForgeRegistryEntry)toRegister);
    }
    
    static {
        dfPercentSpec = new DecimalFormat("#.#%");
    }
}
