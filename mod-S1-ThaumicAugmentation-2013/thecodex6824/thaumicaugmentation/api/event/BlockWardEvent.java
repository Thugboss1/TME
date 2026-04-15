// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.event;

import java.util.UUID;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import thecodex6824.thaumicaugmentation.api.ward.storage.ClientWardStorageValue;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageClient;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;

public abstract class BlockWardEvent<T extends IWardStorage> extends BlockEvent
{
    protected T storage;
    
    public BlockWardEvent(final World world, final BlockPos pos) {
        super(world, pos, world.func_180495_p(pos));
        this.storage = (T)world.func_175726_f(pos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
    }
    
    public T getChunkWardStorage() {
        return this.storage;
    }
    
    public abstract static class WardedClient extends BlockWardEvent<IWardStorageClient>
    {
        protected ClientWardStorageValue val;
        
        public WardedClient(final World world, final BlockPos pos, final ClientWardStorageValue newVal) {
            super(world, pos);
            this.val = newVal;
        }
        
        public ClientWardStorageValue getNewOwner() {
            return this.val;
        }
        
        @Cancelable
        public static class Pre extends WardedClient
        {
            public Pre(final World world, final BlockPos pos, final ClientWardStorageValue newVal) {
                super(world, pos, newVal);
            }
        }
        
        public static class Post extends WardedClient
        {
            public Post(final World world, final BlockPos pos, final ClientWardStorageValue newVal) {
                super(world, pos, newVal);
            }
        }
    }
    
    public abstract static class WardedServer extends BlockWardEvent<IWardStorageServer>
    {
        protected UUID val;
        
        public WardedServer(final World world, final BlockPos pos, final UUID newVal) {
            super(world, pos);
            this.val = newVal;
        }
        
        public UUID getNewOwner() {
            return this.val;
        }
        
        @Cancelable
        public static class Pre extends WardedServer
        {
            public Pre(final World world, final BlockPos pos, final UUID newVal) {
                super(world, pos, newVal);
            }
        }
        
        public static class Post extends WardedServer
        {
            public Post(final World world, final BlockPos pos, final UUID newVal) {
                super(world, pos, newVal);
            }
        }
    }
    
    public abstract static class DewardedClient extends BlockWardEvent<IWardStorageClient>
    {
        public DewardedClient(final World world, final BlockPos pos) {
            super(world, pos);
        }
        
        @Cancelable
        public static class Pre extends DewardedClient
        {
            public Pre(final World world, final BlockPos pos) {
                super(world, pos);
            }
        }
        
        public static class Post extends DewardedClient
        {
            public Post(final World world, final BlockPos pos) {
                super(world, pos);
            }
        }
    }
    
    public abstract static class DewardedServer extends BlockWardEvent<IWardStorageServer>
    {
        public DewardedServer(final World world, final BlockPos pos) {
            super(world, pos);
        }
        
        @Cancelable
        public static class Pre extends DewardedServer
        {
            public Pre(final World world, final BlockPos pos) {
                super(world, pos);
            }
        }
        
        public static class Post extends DewardedServer
        {
            public Post(final World world, final BlockPos pos) {
                super(world, pos);
            }
        }
    }
}
