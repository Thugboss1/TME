// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import javax.annotation.Nonnull;
import com.google.common.collect.Lists;
import java.util.function.Supplier;
import java.util.function.Function;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTTagString;
import java.util.List;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import org.apache.commons.lang3.StringUtils;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public class NBTHelper
{
    public static NBTTagCompound getPersistentTag(final EntityPlayer player) {
        return getOrInitTagCompound(player.getEntityData(), "PlayerPersisted", null);
    }
    
    public static NBTTagCompound getOrCreatePersistentTag(final EntityPlayer player) {
        return getOrInitTagCompound(player.getEntityData(), "PlayerPersisted", new NBTTagCompound());
    }
    
    public static NBTTagCompound getOrInitTagCompound(final NBTTagCompound parent, final String key) {
        return getOrInitTagCompound(parent, key, null);
    }
    
    public static NBTTagCompound getOrInitTagCompound(final NBTTagCompound parent, final String key, NBTTagCompound defaultTag) {
        if (parent.func_150297_b(key, 10)) {
            return parent.func_74775_l(key);
        }
        if (defaultTag == null) {
            defaultTag = new NBTTagCompound();
        }
        else {
            defaultTag = defaultTag.func_74737_b();
        }
        parent.func_74782_a(key, (NBTBase)defaultTag);
        return defaultTag;
    }
    
    public static NBTTagCompound proifleToNBT(final GameProfile profile) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("Name", profile.getName());
        final UUID id = profile.getId();
        if (id != null) {
            tag.func_74772_a("UUIDL", id.getLeastSignificantBits());
            tag.func_74772_a("UUIDU", id.getMostSignificantBits());
        }
        return tag;
    }
    
    public static GameProfile profileFromNBT(final NBTTagCompound tag) {
        final String name = tag.func_74779_i("Name");
        UUID uuid = null;
        if (tag.func_74764_b("UUIDL")) {
            uuid = new UUID(tag.func_74763_f("UUIDU"), tag.func_74763_f("UUIDL"));
        }
        else if (StringUtils.isBlank((CharSequence)name)) {
            return null;
        }
        return new GameProfile(uuid, name);
    }
    
    public static Iterable<NBTTagCompound> iterateNBTTagList(final NBTTagList list) {
        return new Iterable<NBTTagCompound>() {
            @Override
            public Iterator<NBTTagCompound> iterator() {
                return new Iterator<NBTTagCompound>() {
                    private int i = 0;
                    
                    @Override
                    public boolean hasNext() {
                        return this.i < list.func_74745_c();
                    }
                    
                    @Override
                    public NBTTagCompound next() {
                        return list.func_150305_b(this.i++);
                    }
                    
                    @Override
                    public void remove() {
                        list.func_74744_a(this.i--);
                    }
                };
            }
        };
    }
    
    public static NBTTagCompound getOrInitTagCompound(final ItemStack stack) {
        NBTTagCompound tags = stack.func_77978_p();
        if (tags != null) {
            return tags;
        }
        tags = new NBTTagCompound();
        stack.func_77982_d(tags);
        return tags;
    }
    
    public static boolean hasPersistantNBT(final Entity entity) {
        return entity.getEntityData().func_150297_b("PlayerPersisted", 10);
    }
    
    public static NBTTagCompound getPersistantNBT(final Entity entity) {
        final NBTTagCompound t = entity.getEntityData();
        return getOrInitTagCompound(t, "PlayerPersisted");
    }
    
    public static NBTTagCompound blockPosToNBT(final BlockPos pos) {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74768_a("x", pos.func_177958_n());
        nbt.func_74774_a("y", (byte)pos.func_177956_o());
        nbt.func_74768_a("z", pos.func_177952_p());
        return nbt;
    }
    
    public static BlockPos nbtToBlockPos(final NBTTagCompound nbt) {
        final int x = nbt.func_74762_e("x");
        final int y = nbt.func_74771_c("y") & 0xFF;
        final int z = nbt.func_74762_e("z");
        return new BlockPos(x, y, z);
    }
    
    public static <T extends NBTBase> void deserializeSubTag(final INBTSerializable<T> serializable, final NBTTagCompound parent, final String key) {
        final T tag = (T)parent.func_74781_a(key);
        if (tag != null) {
            serializable.deserializeNBT((NBTBase)tag);
        }
    }
    
    public static List<String> getFluidStackRecipeEntry(final NBTBase base) {
        switch (base.func_74732_a()) {
            case 8: {
                return (List<String>)ImmutableList.of((Object)((NBTTagString)base).func_150285_a_());
            }
            case 10: {
                return (List<String>)ImmutableList.of((Object)FluidStack.loadFluidStackFromNBT((NBTTagCompound)base).getFluid().getName());
            }
            case 9: {
                final ArrayList<String> objects = new ArrayList<String>();
                final NBTTagList list = (NBTTagList)base;
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final NBTBase nbtBase = list.func_179238_g(i);
                    objects.addAll(getFluidStackRecipeEntry(nbtBase));
                }
                return objects;
            }
            default: {
                throw new IllegalArgumentException("Unable to process fluidstack tag, " + base);
            }
        }
    }
    
    public static List<ItemStack> getItemStackRecipeEntry(final NBTBase base) {
        switch (base.func_74732_a()) {
            case 8: {
                return (List<ItemStack>)OreDictionary.getOres(((NBTTagString)base).func_150285_a_());
            }
            case 10: {
                return (List<ItemStack>)ImmutableList.of((Object)StackHelper.loadFromNBT((NBTTagCompound)base));
            }
            case 9: {
                final ArrayList<ItemStack> objects = new ArrayList<ItemStack>();
                final NBTTagList list = (NBTTagList)base;
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final NBTBase nbtBase = list.func_179238_g(i);
                    objects.addAll(getItemStackRecipeEntry(nbtBase));
                }
                return objects;
            }
            default: {
                throw new IllegalArgumentException("Unable to process itemstack/ore tag, " + base);
            }
        }
    }
    
    @Nullable
    public static String getStringOrNull(final NBTTagCompound nbt, final String key) {
        return nbt.func_74764_b("background_texture") ? nbt.func_74779_i(key) : null;
    }
    
    public static <T, N extends NBTBase> NBTTagList createList(final Collection<T> list, final Function<T, N> convertor) {
        final NBTTagList nbtTagList = new NBTTagList();
        for (final T t : list) {
            final N tag = convertor.apply(t);
            nbtTagList.func_74742_a((NBTBase)tag);
        }
        return nbtTagList;
    }
    
    public static <T extends INBTSerializable<N>, N extends NBTBase> List<T> processList(final NBTTagList list, final Supplier<T> blankSupplier) {
        final ArrayList<T> objects = Lists.newArrayListWithExpectedSize(list.func_74745_c());
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final T newInstance = blankSupplier.get();
            newInstance.deserializeNBT(list.func_179238_g(i));
            objects.add(newInstance);
        }
        return objects;
    }
    
    public static <T, N extends NBTBase> List<T> processList(final NBTTagList list, final Function<N, T> convertor) {
        final ArrayList<T> objects = Lists.newArrayListWithExpectedSize(list.func_74745_c());
        for (int i = 0; i < list.func_74745_c(); ++i) {
            objects.add(convertor.apply((N)list.func_179238_g(i)));
        }
        return objects;
    }
    
    public static NBTTagList getTagListAnyType(final NBTTagCompound tag, final String key) {
        final NBTBase base = NullHelper.nullable(tag.func_74781_a(key));
        if (base == null || base.func_74732_a() != 9) {
            return new NBTTagList();
        }
        return (NBTTagList)base;
    }
    
    @Nonnull
    public static NBTChainBuilder builder() {
        return new NBTChainBuilder(new NBTTagCompound());
    }
    
    public static class NBTChainBuilder
    {
        final NBTTagCompound tag;
        
        public NBTChainBuilder() {
            this(new NBTTagCompound());
        }
        
        public NBTChainBuilder(final NBTTagCompound tag) {
            this.tag = tag;
        }
        
        public NBTTagCompound build() {
            return this.tag;
        }
        
        @Nonnull
        public NBTChainBuilder setTag(@Nonnull final String key, @Nonnull final NBTBase value) {
            this.tag.func_74782_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setByte(@Nonnull final String key, final byte value) {
            this.tag.func_74774_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setShort(@Nonnull final String key, final short value) {
            this.tag.func_74777_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setInteger(@Nonnull final String key, final int value) {
            this.tag.func_74768_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setLong(@Nonnull final String key, final long value) {
            this.tag.func_74772_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setUniqueId(final String key, @Nonnull final UUID value) {
            this.tag.func_186854_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setFloat(@Nonnull final String key, final float value) {
            this.tag.func_74776_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setDouble(@Nonnull final String key, final double value) {
            this.tag.func_74780_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setString(@Nonnull final String key, @Nonnull final String value) {
            this.tag.func_74778_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setByteArray(@Nonnull final String key, @Nonnull final byte[] value) {
            this.tag.func_74773_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setIntArray(@Nonnull final String key, @Nonnull final int[] value) {
            this.tag.func_74783_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder setBoolean(@Nonnull final String key, final boolean value) {
            this.tag.func_74757_a(key, value);
            return this;
        }
        
        @Nonnull
        public NBTChainBuilder merge(@Nonnull final NBTTagCompound other) {
            this.tag.func_179237_a(other);
            return this;
        }
    }
}
