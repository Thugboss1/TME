// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;
import net.minecraft.client.gui.FontRenderer;
import java.util.Collection;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.api.tools.IWrench;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.state.IBlockState;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.List;

public class ItemStackHelper
{
    static final List<Class<?>> validClazzes;
    public static Function<String, Object> getBauble;
    public static Supplier<Capability> capGetter;
    
    public static ItemStack addLore(final ItemStack a, final String... lore) {
        NBTTagCompound tag = a.func_77978_p();
        if (tag == null) {
            tag = new NBTTagCompound();
        }
        if (!tag.func_150297_b("display", 10)) {
            tag.func_74782_a("display", (NBTBase)new NBTTagCompound());
        }
        final NBTTagList l = new NBTTagList();
        for (final String s : lore) {
            l.func_74742_a((NBTBase)new NBTTagString(s));
        }
        tag.func_74775_l("display").func_74782_a("Lore", (NBTBase)l);
        a.func_77982_d(tag);
        return a;
    }
    
    public static void addBlockStates(final String oreDictName, final HashSet<IBlockState> stateList) {
        final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(oreDictName);
        for (final ItemStack ore : ores) {
            addBlockStates(ore, stateList);
        }
    }
    
    public static void addBlockStates(final ItemStack stack, final HashSet<IBlockState> stateList) {
        final Item item = stack.func_77973_b();
        if (!(item instanceof ItemBlock)) {
            return;
        }
        final Block block = ((ItemBlock)item).func_179223_d();
        for (final IBlockState iBlockState : block.func_176194_O().func_177619_a()) {
            if (block.hasTileEntity(iBlockState)) {
                continue;
            }
            final int itemDamage = stack.func_77952_i();
            if (itemDamage != 32767 && itemDamage != block.func_180651_a(iBlockState)) {
                continue;
            }
            stateList.add(iBlockState);
        }
    }
    
    public static boolean holdingWrench(final EntityPlayer player) {
        return isWrench(player.func_184614_ca());
    }
    
    public static boolean isWrench(final ItemStack wrench) {
        if (StackHelper.isNull(wrench)) {
            return false;
        }
        if (wrench.hasCapability((Capability)IWrench.CAPABILITY, (EnumFacing)null)) {
            return true;
        }
        final Item item = wrench.func_77973_b();
        final Class<? extends Item> aClass = item.getClass();
        for (final Class<?> clazz : ItemStackHelper.validClazzes) {
            if (clazz.isAssignableFrom(aClass)) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInfoWidth(final List<String> list, final ItemStack stack, final String data) {
        addInfoWidth(list, stack, data, 180);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInfoWidth(final List<String> list, final ItemStack stack, final String data, final int weight) {
        FontRenderer fontRenderer = (StackHelper.isNull(stack) || stack.func_77973_b() == StackHelper.nullItem()) ? null : stack.func_77973_b().getFontRenderer(stack);
        if (fontRenderer == null) {
            fontRenderer = Minecraft.func_71410_x().field_71466_p;
        }
        list.addAll(fontRenderer.func_78271_c(data, weight));
    }
    
    public static ItemStack addEnchants(final ItemStack input, final Map<Enchantment, Integer> map) {
        for (final Map.Entry<Enchantment, Integer> entry : map.entrySet()) {
            input.func_77966_a((Enchantment)entry.getKey(), (int)entry.getValue());
        }
        return input;
    }
    
    public static ICapabilityProvider getBaubleProvider(final String name) {
        return getBaubleProvider(name, null);
    }
    
    public static ICapabilityProvider getBaubleProvider(final String name, @Nullable final ICapabilityProvider base) {
        return (ICapabilityProvider)new ICapabilityProvider() {
            public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
                return (ItemStackHelper.capGetter != null && ItemStackHelper.getBauble != null && capability == ItemStackHelper.capGetter.get()) || (base != null && base.hasCapability((Capability)capability, facing));
            }
            
            @Nullable
            public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
                if (ItemStackHelper.capGetter != null && ItemStackHelper.getBauble != null && capability == ItemStackHelper.capGetter.get()) {
                    return (T)ItemStackHelper.getBauble.apply(name);
                }
                return (T)((base != null) ? base.getCapability((Capability)capability, facing) : null);
            }
        };
    }
    
    static {
        validClazzes = new ArrayList<Class<?>>();
        ItemStackHelper.getBauble = null;
        ItemStackHelper.capGetter = null;
        for (final String clazzName : ImmutableList.of((Object)"com.rwtema.extrautils2.api.tools.IWrench", (Object)"crazypants.enderio.api.tool.ITool", (Object)"buildcraft.api.tools.IToolWrench", (Object)"cofh.api.item.IToolHammer", (Object)"com.brandon3055.draconicevolution.api.ICrystalBinder")) {
            try {
                final Class<?> aClass = Class.forName(clazzName);
                ItemStackHelper.validClazzes.add(aClass);
            }
            catch (final ClassNotFoundException ex) {}
        }
    }
}
