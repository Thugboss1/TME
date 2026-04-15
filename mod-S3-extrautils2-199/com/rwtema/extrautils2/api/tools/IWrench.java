// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.tools;

import net.minecraftforge.items.IItemHandler;
import java.util.concurrent.Callable;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public interface IWrench
{
    @CapabilityInject(IWrench.class)
    public static final Capability<IWrench> CAPABILITY = null;
    
    public static class InitClass
    {
        @CapabilityInject(IItemHandler.class)
        public static void initializeMe(final Capability capability) {
            CapabilityManager.INSTANCE.register((Class)IWrench.class, (Capability.IStorage)new Capability.IStorage<IWrench>() {
                public NBTBase writeNBT(final Capability<IWrench> capability, final IWrench instance, final EnumFacing side) {
                    return (NBTBase)new NBTTagByte((byte)0);
                }
                
                public void readNBT(final Capability<IWrench> capability, final IWrench instance, final EnumFacing side, final NBTBase nbt) {
                }
            }, (Callable)new Callable<IWrench>() {
                @Override
                public IWrench call() throws Exception {
                    return new IWrench() {};
                }
            });
        }
    }
}
