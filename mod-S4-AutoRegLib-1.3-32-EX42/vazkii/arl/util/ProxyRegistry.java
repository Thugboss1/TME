// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import com.google.common.collect.MultimapBuilder;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBlock;
import vazkii.arl.item.ItemMod;
import vazkii.arl.interf.IVariantHolder;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.HashMap;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.google.common.collect.Multimap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "autoreglib")
public class ProxyRegistry
{
    private static Multimap<Class<?>, IForgeRegistryEntry<?>> entries;
    private static HashMap<Block, Item> temporaryItemBlockMap;
    
    public static <T extends IForgeRegistryEntry<T>> void register(final IForgeRegistryEntry<T> obj) {
        if (obj == null) {
            return;
        }
        ProxyRegistry.entries.put((Object)obj.getRegistryType(), (Object)obj);
        if (obj instanceof IVariantHolder) {
            ItemMod.variantHolders.add((IVariantHolder)obj);
        }
        if (obj instanceof ItemBlock) {
            final ItemBlock iblock = (ItemBlock)obj;
            final Block block = iblock.func_179223_d();
            ProxyRegistry.temporaryItemBlockMap.put(block, (Item)iblock);
        }
    }
    
    public static Item getItemMapping(final Block block) {
        final Item i = Item.func_150898_a(block);
        if (i == Items.field_190931_a && ProxyRegistry.temporaryItemBlockMap.containsKey(block)) {
            return ProxyRegistry.temporaryItemBlockMap.get(block);
        }
        return i;
    }
    
    public static ItemStack newStack(final Block block) {
        return newStack(block, 1);
    }
    
    public static ItemStack newStack(final Block block, final int size) {
        return newStack(block, size, 0);
    }
    
    public static ItemStack newStack(final Block block, final int size, final int meta) {
        return newStack(getItemMapping(block), size, meta);
    }
    
    public static ItemStack newStack(final Item item) {
        return newStack(item, 1);
    }
    
    public static ItemStack newStack(final Item item, final int size) {
        return newStack(item, size, 0);
    }
    
    public static ItemStack newStack(final Item item, final int size, final int meta) {
        return new ItemStack(item, size, meta);
    }
    
    @SubscribeEvent
    public static void onRegistryEvent(final RegistryEvent.Register event) {
        final Class<?> type = event.getRegistry().getRegistrySuperType();
        if (ProxyRegistry.entries.containsKey((Object)type)) {
            final Collection<IForgeRegistryEntry<?>> ourEntries = ProxyRegistry.entries.get((Object)type);
            for (final IForgeRegistryEntry<?> entry : ourEntries) {
                event.getRegistry().register((IForgeRegistryEntry)entry);
            }
        }
    }
    
    static {
        ProxyRegistry.entries = (Multimap<Class<?>, IForgeRegistryEntry<?>>)MultimapBuilder.hashKeys().arrayListValues().build();
        ProxyRegistry.temporaryItemBlockMap = new HashMap<Block, Item>();
    }
}
