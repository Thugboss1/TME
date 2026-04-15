// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters;

import com.google.common.collect.UnmodifiableIterator;
import com.latmod.mods.itemfilters.item.ItemFiltersItems;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.latmod.mods.itemfilters.item.ItemMissing;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.creativetab.CreativeTabs;
import com.latmod.mods.itemfilters.item.ItemFilter;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "itemfilters")
public class ItemFiltersEventHandler
{
    private static Item withName(final Item item, final String name) {
        item.setRegistryName(name);
        item.func_77655_b("itemfilters." + name);
        return item;
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        event.getRegistry().register((IForgeRegistryEntry)withName(new ItemFilter(), "filter").func_77637_a(CreativeTabs.field_78029_e));
        event.getRegistry().register((IForgeRegistryEntry)withName(new ItemMissing(), "missing").func_77637_a(CreativeTabs.field_78026_f));
    }
    
    @SubscribeEvent
    public static void remapItems(final RegistryEvent.MissingMappings<Item> event) {
        final ResourceLocation MISSING_ID = new ResourceLocation("ftbquests:missing");
        for (final RegistryEvent.MissingMappings.Mapping<Item> mapping : event.getAllMappings()) {
            if (mapping.key.equals((Object)MISSING_ID)) {
                mapping.remap((IForgeRegistryEntry)ItemFiltersItems.MISSING);
            }
        }
    }
}
