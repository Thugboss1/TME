// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.storage;

import java.util.Arrays;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import thecodex6824.thaumicaugmentation.api.event.BlockWardEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.BlockPos;

public class WardStorageClient implements IWardStorageClient
{
    protected StorageManagersClient.IWardStorageManagerClient manager;
    
    public WardStorageClient() {
        this.manager = new StorageManagersClient.StorageManagerNull();
    }
    
    @Override
    public void setWard(final BlockPos pos, final ClientWardStorageValue val) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final BlockWardEvent.WardedClient event = new BlockWardEvent.WardedClient.Pre(world, pos, val);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (!event.isCanceled()) {
            if (this.manager.isNullStorage()) {
                this.manager = new StorageManagersClient.StorageManager2Bits();
            }
            this.manager.setOwner(pos, val);
            MinecraftForge.EVENT_BUS.post((Event)new BlockWardEvent.WardedClient.Post(world, pos, val));
        }
    }
    
    @Override
    public void clearWard(final BlockPos pos) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final BlockWardEvent.DewardedClient event = new BlockWardEvent.DewardedClient.Pre(world, pos);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (!event.isCanceled()) {
            this.manager.setOwner(pos, ClientWardStorageValue.EMPTY);
            MinecraftForge.EVENT_BUS.post((Event)new BlockWardEvent.DewardedClient.Post(world, pos));
        }
    }
    
    @Override
    public void clearAllWards() {
        this.manager.clearAll();
    }
    
    @Override
    public ClientWardStorageValue getWard(final BlockPos pos) {
        return this.manager.getOwner(pos);
    }
    
    @Override
    public boolean hasWard(final BlockPos pos) {
        return this.getWard(pos) != ClientWardStorageValue.EMPTY;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.manager = new StorageManagersClient.StorageManager2Bits(nbt.func_74770_j("d"));
    }
    
    private static final class StorageManagersClient
    {
        public static final int CHUNK_X_SIZE = 16;
        public static final int CHUNK_Y_SIZE = 256;
        public static final int CHUNK_Z_SIZE = 16;
        public static final int CHUNK_DATA_SIZE = 65536;
        
        public static class StorageManagerNull implements IWardStorageManagerClient
        {
            @Override
            public void setOwner(final BlockPos pos, final ClientWardStorageValue owner) {
            }
            
            @Override
            public ClientWardStorageValue getOwner(final BlockPos pos) {
                return ClientWardStorageValue.EMPTY;
            }
            
            @Override
            public boolean isNullStorage() {
                return true;
            }
            
            @Override
            public void clearAll() {
            }
        }
        
        public static class StorageManager2Bits implements IWardStorageManagerClient
        {
            private byte[] data;
            
            public StorageManager2Bits() {
                this.data = new byte[16384];
            }
            
            public StorageManager2Bits(final byte[] input) {
                this.data = input;
                if (this.data.length != 16384) {
                    throw new RuntimeException("Invalid ward storage size");
                }
            }
            
            @Override
            public ClientWardStorageValue getOwner(final BlockPos pos) {
                final int index = (pos.func_177958_n() & 0xF) + (pos.func_177956_o() & 0xFF) * 16 + (pos.func_177952_p() & 0xF) * 16 * 256;
                final int result = (this.data[index / 4] & 3 << index % 4 * 2) >>> index % 4 * 2;
                return ClientWardStorageValue.fromID((byte)result);
            }
            
            @Override
            public void setOwner(final BlockPos pos, final ClientWardStorageValue owner) {
                final byte id = owner.getID();
                final int index = (pos.func_177958_n() & 0xF) + (pos.func_177956_o() & 0xFF) * 16 + (pos.func_177952_p() & 0xF) * 16 * 256;
                this.data[index / 4] = (((id & 0x1) != 0x0) ? ((byte)(this.data[index / 4] | 1 << index % 4 * 2)) : ((byte)(this.data[index / 4] & ~(1 << index % 4 * 2))));
                this.data[index / 4] = (((id & 0x2) != 0x0) ? ((byte)(this.data[index / 4] | 2 << index % 4 * 2)) : ((byte)(this.data[index / 4] & ~(2 << index % 4 * 2))));
            }
            
            @Override
            public void clearAll() {
                Arrays.fill(this.data, 0, this.data.length, (byte)0);
            }
            
            @Override
            public boolean isNullStorage() {
                return false;
            }
        }
        
        public interface IWardStorageManagerClient
        {
            ClientWardStorageValue getOwner(final BlockPos p0);
            
            void setOwner(final BlockPos p0, final ClientWardStorageValue p1);
            
            boolean isNullStorage();
            
            void clearAll();
        }
    }
}
