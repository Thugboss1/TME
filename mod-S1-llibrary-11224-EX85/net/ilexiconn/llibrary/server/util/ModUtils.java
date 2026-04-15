// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

import java.util.Iterator;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import net.minecraftforge.registries.GameData;
import net.minecraftforge.registries.RegistryManager;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.ModContainer;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraftforge.registries.ForgeRegistry;

public class ModUtils
{
    private static final ForgeRegistry<Item> ITEM_REGISTRY;
    private static final Map<String, ModContainer> resourceIDToContainerMap;
    
    public static String getModNameForStack(final ItemStack stack) {
        return getModNameForItem(stack.func_77973_b());
    }
    
    public static String getModNameForBlock(final Block block) {
        return getModNameForItem(Item.func_150898_a(block));
    }
    
    public static String getModNameForItem(final Item item) {
        final ResourceLocation resourceLocation = ModUtils.ITEM_REGISTRY.getKey((IForgeRegistryEntry)item);
        if (resourceLocation != null) {
            final String modID = resourceLocation.func_110624_b();
            final String resourceID = modID.toLowerCase(Locale.ENGLISH);
            return getNameForResourceID(resourceID);
        }
        return null;
    }
    
    public static String getNameForResourceID(final String resourceID) {
        return ModUtils.resourceIDToContainerMap.get(resourceID).getName();
    }
    
    public static ModContainer getContainerForStack(final ItemStack stack) {
        return getContainerForItem(stack.func_77973_b());
    }
    
    public static ModContainer getContainerForBlock(final Block block) {
        return getContainerForItem(Item.func_150898_a(block));
    }
    
    public static ModContainer getContainerForItem(final Item item) {
        final ResourceLocation resourceLocation = ModUtils.ITEM_REGISTRY.getKey((IForgeRegistryEntry)item);
        if (resourceLocation != null) {
            final String modID = resourceLocation.func_110624_b();
            final String resourceID = modID.toLowerCase(Locale.ENGLISH);
            return getContainerForResourceID(resourceID);
        }
        return null;
    }
    
    public static ModContainer getContainerForResourceID(final String resourceID) {
        return ModUtils.resourceIDToContainerMap.get(resourceID);
    }
    
    static {
        ITEM_REGISTRY = RegistryManager.ACTIVE.getRegistry(GameData.ITEMS);
        (resourceIDToContainerMap = new HashMap<String, ModContainer>()).put("minecraft", Loader.instance().getMinecraftModContainer());
        final Map<String, ModContainer> map = Loader.instance().getIndexedModList();
        for (final Map.Entry<String, ModContainer> modEntry : map.entrySet()) {
            final String resourceID = modEntry.getKey().toLowerCase(Locale.ENGLISH);
            final ModContainer modContainer = modEntry.getValue();
            ModUtils.resourceIDToContainerMap.put(resourceID, modContainer);
        }
    }
}
