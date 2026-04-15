// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.capabilities;

import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilityItemRepository
{
    @CapabilityInject(IItemRepository.class)
    public static Capability<IItemRepository> ITEM_REPOSITORY_CAPABILITY;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IItemRepository.class, (Capability.IStorage)new DefaultStorage(), () -> new DefaultImplementation());
    }
    
    static {
        CapabilityItemRepository.ITEM_REPOSITORY_CAPABILITY = null;
    }
    
    private static class DefaultStorage implements Capability.IStorage<IItemRepository>
    {
        @Nullable
        public NBTBase writeNBT(final Capability<IItemRepository> capability, final IItemRepository instance, final EnumFacing side) {
            if (instance instanceof INBTSerializable) {
                return ((INBTSerializable)instance).serializeNBT();
            }
            return (NBTBase)new NBTTagCompound();
        }
        
        public void readNBT(final Capability<IItemRepository> capability, final IItemRepository instance, final EnumFacing side, final NBTBase nbt) {
            if (instance instanceof INBTSerializable) {
                final INBTSerializable<NBTBase> serializer = (INBTSerializable<NBTBase>)instance;
                serializer.deserializeNBT(nbt);
            }
        }
    }
    
    private static class DefaultImplementation implements IItemRepository
    {
        @Nonnull
        @Override
        public NonNullList<ItemRecord> getAllItems() {
            return (NonNullList<ItemRecord>)NonNullList.func_191196_a();
        }
        
        @Nonnull
        @Override
        public ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate, final Predicate<ItemStack> predicate) {
            return stack;
        }
        
        @Nonnull
        @Override
        public ItemStack extractItem(@Nonnull final ItemStack stack, final int amount, final boolean simulate, final Predicate<ItemStack> predicate) {
            return ItemStack.field_190927_a;
        }
    }
}
