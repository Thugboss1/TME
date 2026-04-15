// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.capabilities;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class ChaosInBloodProvider implements ICapabilitySerializable<NBTBase>
{
    @CapabilityInject(IChaosInBlood.class)
    public static final Capability<IChaosInBlood> PLAYER_CAP;
    private IChaosInBlood instance;
    
    public ChaosInBloodProvider() {
        this.instance = (IChaosInBlood)ChaosInBloodProvider.PLAYER_CAP.getDefaultInstance();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == ChaosInBloodProvider.PLAYER_CAP;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)((capability == ChaosInBloodProvider.PLAYER_CAP) ? ChaosInBloodProvider.PLAYER_CAP.cast((Object)this.instance) : null);
    }
    
    public NBTBase serializeNBT() {
        return ChaosInBloodProvider.PLAYER_CAP.getStorage().writeNBT((Capability)ChaosInBloodProvider.PLAYER_CAP, (Object)this.instance, (EnumFacing)null);
    }
    
    public void deserializeNBT(final NBTBase nbt) {
        ChaosInBloodProvider.PLAYER_CAP.getStorage().readNBT((Capability)ChaosInBloodProvider.PLAYER_CAP, (Object)this.instance, (EnumFacing)null, nbt);
    }
    
    static {
        PLAYER_CAP = null;
    }
}
