// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import java.util.concurrent.Callable;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilitySkyhookData
{
    @CapabilityInject(SkyhookUserData.class)
    public static Capability<SkyhookUserData> SKYHOOK_USER_DATA;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)SkyhookUserData.class, (Capability.IStorage)new Capability.IStorage<SkyhookUserData>() {
            public NBTBase writeNBT(final Capability<SkyhookUserData> capability, final SkyhookUserData instance, final EnumFacing side) {
                return (NBTBase)new NBTTagInt(instance.status.ordinal());
            }
            
            public void readNBT(final Capability<SkyhookUserData> capability, final SkyhookUserData instance, final EnumFacing side, final NBTBase nbt) {
                instance.status = SkyhookStatus.values()[((NBTTagInt)nbt).func_150287_d()];
            }
        }, (Callable)SkyhookUserData::new);
    }
    
    static {
        CapabilitySkyhookData.SKYHOOK_USER_DATA = null;
    }
    
    public static class SkyhookUserData
    {
        private SkyhookStatus status;
        @Nullable
        public EntitySkylineHook hook;
        
        public SkyhookUserData() {
            this.status = SkyhookStatus.NONE;
            this.hook = null;
        }
        
        public void release() {
            if (this.status.release != null) {
                this.status = this.status.release;
            }
        }
        
        public void dismount() {
            if (this.hook != null) {
                this.hook.func_70106_y();
                this.hook = null;
            }
            if (this.status.dismount != null) {
                this.status = this.status.dismount;
            }
        }
        
        public SkyhookStatus getStatus() {
            return this.status;
        }
        
        public void startHolding() {
            this.status = SkyhookStatus.HOLDING_CONNECTING;
        }
        
        public void startRiding() {
            this.status = this.status.mount;
        }
    }
    
    public static class SimpleSkyhookProvider implements ICapabilityProvider
    {
        SkyhookUserData data;
        
        public SimpleSkyhookProvider() {
            this.data = new SkyhookUserData();
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilitySkyhookData.SKYHOOK_USER_DATA && facing == EnumFacing.UP;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilitySkyhookData.SKYHOOK_USER_DATA && facing == EnumFacing.UP) {
                return (T)CapabilitySkyhookData.SKYHOOK_USER_DATA.cast((Object)this.data);
            }
            return null;
        }
    }
    
    public enum SkyhookStatus
    {
        NONE((SkyhookStatus)null, (SkyhookStatus)null), 
        RIDING(SkyhookStatus.NONE, (SkyhookStatus)null), 
        HOLDING_CONNECTING((SkyhookStatus)null, SkyhookStatus.NONE), 
        HOLDING_FAILED((SkyhookStatus)null, SkyhookStatus.NONE), 
        HOLDING_RIDING(SkyhookStatus.HOLDING_FAILED, SkyhookStatus.RIDING);
        
        @Nullable
        public final SkyhookStatus dismount;
        @Nullable
        public final SkyhookStatus release;
        @Nullable
        public SkyhookStatus mount;
        
        private SkyhookStatus(final SkyhookStatus dismount, final SkyhookStatus release) {
            this.dismount = dismount;
            this.release = release;
        }
        
        static {
            SkyhookStatus.NONE.mount = SkyhookStatus.RIDING;
            SkyhookStatus.HOLDING_CONNECTING.mount = SkyhookStatus.HOLDING_RIDING;
        }
    }
}
