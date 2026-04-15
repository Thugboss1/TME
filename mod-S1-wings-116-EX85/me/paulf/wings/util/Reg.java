// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.function.Consumer;

public final class Reg
{
    private Reg() {
    }
    
    private static <T extends IForgeRegistryEntry.Impl<? super T>> T withName(final T entry, final String registryName, final Consumer<String> translationKeySetter) {
        entry.setRegistryName(registryName);
        translationKeySetter.accept(Util.getName((IForgeRegistryEntry<?>)entry).func_110624_b() + "." + Util.underScoreToCamel(registryName));
        return entry;
    }
    
    public static <I extends Item> I withName(final I item, final String registryName) {
        return withName(item, registryName, item::func_77655_b);
    }
    
    public static <B extends Block> B withName(final B block, final String registryName) {
        return withName(block, registryName, block::func_149663_c);
    }
    
    public static Item createItem(final Block block) {
        return (Item)new ItemBlock(block).setRegistryName(Util.getName((IForgeRegistryEntry<?>)block));
    }
}
