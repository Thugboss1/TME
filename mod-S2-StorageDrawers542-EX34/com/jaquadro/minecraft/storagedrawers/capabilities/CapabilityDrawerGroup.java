// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.capabilities;

import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.StandardDrawerGroup;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilityDrawerGroup
{
    @CapabilityInject(IDrawerGroup.class)
    public static Capability<IDrawerGroup> DRAWER_GROUP_CAPABILITY;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IDrawerGroup.class, (Capability.IStorage)new DefaultStorage(), (Callable)DefaultImplementation::new);
    }
    
    static {
        CapabilityDrawerGroup.DRAWER_GROUP_CAPABILITY = null;
    }
    
    private static class DefaultStorage implements Capability.IStorage<IDrawerGroup>
    {
        @Nullable
        public NBTBase writeNBT(final Capability<IDrawerGroup> capability, final IDrawerGroup instance, final EnumFacing side) {
            if (instance instanceof INBTSerializable) {
                return ((INBTSerializable)instance).serializeNBT();
            }
            return (NBTBase)new NBTTagCompound();
        }
        
        public void readNBT(final Capability<IDrawerGroup> capability, final IDrawerGroup instance, final EnumFacing side, final NBTBase nbt) {
            if (instance instanceof INBTSerializable) {
                final INBTSerializable<NBTBase> serializer = (INBTSerializable<NBTBase>)instance;
                serializer.deserializeNBT(nbt);
            }
        }
    }
    
    private static class DefaultImplementation extends StandardDrawerGroup
    {
        public DefaultImplementation() {
            super(1);
        }
        
        @Nonnull
        @Override
        protected DrawerData createDrawer(final int slot) {
            return new DrawerData(this);
        }
    }
}
