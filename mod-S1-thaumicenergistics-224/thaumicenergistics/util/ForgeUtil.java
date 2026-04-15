// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;

public class ForgeUtil
{
    public static boolean isClient() {
        return getSide().isClient();
    }
    
    public static boolean isServer() {
        return getSide().isServer();
    }
    
    public static Side getSide() {
        return FMLCommonHandler.instance().getEffectiveSide();
    }
    
    public static <K extends IForgeRegistryEntry<K>> IForgeRegistry<K> getRegistry(final Class<K> reg) {
        return (IForgeRegistry<K>)GameRegistry.findRegistry((Class)reg);
    }
    
    public static <K extends IForgeRegistryEntry<K>> IForgeRegistryEntry getRegistryEntry(final Class<K> reg, final ResourceLocation resourceLocation) {
        return getRegistry(reg).getValue(resourceLocation);
    }
    
    public static ItemStack addStackToPlayerInventory(final EntityPlayer player, final ItemStack stack, final boolean simulate) {
        if (stack == null || stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return ItemHandlerUtil.insert((IItemHandler)new PlayerMainInvWrapper(player.field_71071_by), stack, simulate);
    }
    
    public static boolean areItemStacksEqual(final ItemStack a, final ItemStack b) {
        return a != null && b != null && ItemStack.func_179545_c(a, b) && areNBTTagsEqual((NBTBase)a.func_77978_p(), (NBTBase)b.func_77978_p());
    }
    
    public static boolean areNBTTagsEqual(final NBTBase a, final NBTBase b) {
        return a == b || (a.func_82582_d() && b.func_82582_d()) || a.func_82582_d() != b.func_82582_d() || a.equals((Object)b);
    }
    
    public static NBTTagList mergeTagLists(final NBTTagList a, final NBTTagList b) {
        b.forEach((Consumer)a::func_74742_a);
        return a;
    }
    
    public static List<NBTBase> toArrayList(final NBTTagList tags) {
        return toList(tags, new ArrayList<NBTBase>());
    }
    
    public static List<NBTBase> toList(final NBTTagList tags, final List<NBTBase> list) {
        tags.forEach((Consumer)list::add);
        return list;
    }
}
