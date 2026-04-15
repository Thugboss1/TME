// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.capabilities;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class ShieldStateProvider implements ICapabilitySerializable<NBTBase>
{
    @CapabilityInject(IShieldState.class)
    public static final Capability<IShieldState> PLAYER_CAP;
    private IShieldState instance;
    
    public ShieldStateProvider() {
        this.instance = (IShieldState)ShieldStateProvider.PLAYER_CAP.getDefaultInstance();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == ShieldStateProvider.PLAYER_CAP;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)((capability == ShieldStateProvider.PLAYER_CAP) ? ShieldStateProvider.PLAYER_CAP.cast((Object)this.instance) : null);
    }
    
    public NBTBase serializeNBT() {
        return ShieldStateProvider.PLAYER_CAP.getStorage().writeNBT((Capability)ShieldStateProvider.PLAYER_CAP, (Object)this.instance, (EnumFacing)null);
    }
    
    public void deserializeNBT(final NBTBase nbt) {
        ShieldStateProvider.PLAYER_CAP.getStorage().readNBT((Capability)ShieldStateProvider.PLAYER_CAP, (Object)this.instance, (EnumFacing)null, nbt);
    }
    
    static {
        PLAYER_CAP = null;
    }
}
