// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity.chunkdata;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.RunnableClient;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import com.rwtema.extrautils2.interblock.FlatTransferNodeHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityTracker;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.Validate;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.world.chunk.Chunk;
import java.util.HashMap;
import net.minecraft.world.World;
import net.minecraft.util.math.ChunkPos;
import java.util.Map;
import com.google.common.collect.HashBiMap;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraft.entity.Entity;

public class EntityChunkData extends Entity implements IEntityAdditionalSpawnData
{
    public static HashBiMap<String, ChunkDataModuleManager> managers;
    public Map<ChunkDataModuleManager, Object> objectHashMap;
    ChunkPos pos;
    private boolean dirty;
    
    public EntityChunkData(final World worldIn) {
        super(worldIn);
        this.objectHashMap = new HashMap<ChunkDataModuleManager, Object>();
        this.field_70145_X = true;
        this.func_184224_h(this.field_70178_ae = true);
        this.func_70105_a(0.0f, 0.0f);
        this.func_82142_c(true);
    }
    
    public EntityChunkData(final World world, final ChunkPos chunkPos) {
        this(world);
        this.pos = chunkPos;
        final double n = (this.pos.field_77276_a << 4) + 8;
        this.field_70165_t = n;
        this.field_70169_q = n;
        final double n2 = 512.0;
        this.field_70163_u = n2;
        this.field_70167_r = n2;
        final double n3 = (this.pos.field_77275_b << 4) + 8;
        this.field_70161_v = n3;
        this.field_70166_s = n3;
    }
    
    public static void markChunkDirty(final Chunk chunk) {
        final EntityChunkData dataEntity = getChunkDataEntity(chunk);
        if (dataEntity != null) {
            dataEntity.dirty = true;
        }
    }
    
    public static <T> T getChunkData(final Chunk chunk, final ChunkDataModuleManager<T> manager, final boolean create) {
        EntityChunkData dataEntity = getChunkDataEntity(chunk);
        if (dataEntity == null) {
            if (create) {
                final World world = chunk.func_177412_p();
                dataEntity = new EntityChunkData(world, new ChunkPos(chunk.field_76635_g, chunk.field_76647_h));
                final T blank = manager.createBlank();
                dataEntity.objectHashMap.put(manager, blank);
                world.func_72838_d((Entity)dataEntity);
                return blank;
            }
            return manager.getCachedBlank();
        }
        else {
            final Object o = dataEntity.objectHashMap.get(manager);
            if (o != null) {
                return (T)o;
            }
            if (create) {
                final T blank = manager.createBlank();
                dataEntity.objectHashMap.put(manager, blank);
                return blank;
            }
            return manager.getCachedBlank();
        }
    }
    
    @Nullable
    public static EntityChunkData getChunkDataEntity(final Chunk chunk) {
        final ClassInheritanceMultiMap<Entity>[] entityLists = (ClassInheritanceMultiMap<Entity>[])chunk.func_177429_s();
        for (int i = entityLists.length - 1; i >= 0; --i) {
            final ClassInheritanceMultiMap<Entity> entities = entityLists[i];
            if (!entities.isEmpty()) {
                for (final EntityChunkData entityChunkData : entities.func_180215_b((Class)EntityChunkData.class)) {
                    if (!entityChunkData.field_70128_L) {
                        return entityChunkData;
                    }
                }
            }
        }
        return null;
    }
    
    public static void writeData(final ByteBuf buffer, final Map<ChunkDataModuleManager, Object> objectHashMap) {
        final XUPacketBuffer packetBuffer = new XUPacketBuffer(buffer);
        packetBuffer.writeInt(objectHashMap.size());
        for (final Map.Entry<ChunkDataModuleManager, Object> entry : objectHashMap.entrySet()) {
            final ChunkDataModuleManager manager = entry.getKey();
            packetBuffer.writeString((String)EntityChunkData.managers.inverse().get((Object)manager));
            manager.writeData(entry.getValue(), packetBuffer);
        }
    }
    
    public static void readSpawnData(final ByteBuf additionalData, final Map<ChunkDataModuleManager, Object> objectHashMap) {
        objectHashMap.clear();
        final XUPacketBuffer buffer = new XUPacketBuffer(additionalData);
        for (int n = buffer.readInt(), i = 0; i < n; ++i) {
            final ChunkDataModuleManager manager = (ChunkDataModuleManager)EntityChunkData.managers.get((Object)buffer.readString());
            final Object blank = ((ChunkDataModuleManager)Validate.notNull((Object)manager)).createBlank();
            manager.readData(blank, buffer);
            objectHashMap.put(manager, blank);
        }
    }
    
    public int func_82145_z() {
        return Integer.MAX_VALUE;
    }
    
    public <T> boolean hasData(final ChunkDataModuleManager<T> manager) {
        return this.objectHashMap.containsKey(manager);
    }
    
    public <T> T getData(final ChunkDataModuleManager<T> manager) {
        return (T)this.objectHashMap.get(manager);
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    protected boolean func_184228_n(final Entity entityIn) {
        return false;
    }
    
    protected boolean func_184219_q(final Entity passenger) {
        return false;
    }
    
    public boolean func_70075_an() {
        return false;
    }
    
    public boolean canRiderInteract() {
        return false;
    }
    
    public boolean func_90999_ad() {
        return false;
    }
    
    public boolean func_174814_R() {
        return true;
    }
    
    @Nullable
    public Entity func_184204_a(final int dimensionIn) {
        return null;
    }
    
    protected void func_70081_e(final int amount) {
    }
    
    protected void func_70088_a() {
    }
    
    public void func_70071_h_() {
        if (this.field_70170_p.field_72995_K) {
            final Chunk chunkFromChunkCoords = this.field_70170_p.func_175726_f(new BlockPos((Entity)this));
            final Iterator<Map.Entry<ChunkDataModuleManager, Object>> iterator = this.objectHashMap.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<ChunkDataModuleManager, Object> entry = iterator.next();
                try {
                    entry.getKey().clientTick(chunkFromChunkCoords, entry.getValue());
                }
                catch (final ClassCastException exception) {
                    exception.printStackTrace();
                    iterator.remove();
                }
            }
        }
        else {
            final double n = (this.pos.field_77276_a << 4) + 8;
            this.field_70165_t = n;
            this.field_70169_q = n;
            final double n2 = 512.0;
            this.field_70163_u = n2;
            this.field_70167_r = n2;
            final double n3 = (this.pos.field_77275_b << 4) + 8;
            this.field_70161_v = n3;
            this.field_70166_s = n3;
            if (this.objectHashMap.isEmpty()) {
                this.func_70106_y();
            }
            else {
                final Chunk chunkFromChunkCoords = this.field_70170_p.func_72964_e(this.pos.field_77276_a, this.pos.field_77275_b);
                final Iterator<Map.Entry<ChunkDataModuleManager, Object>> iterator = this.objectHashMap.entrySet().iterator();
                while (iterator.hasNext()) {
                    final Map.Entry<ChunkDataModuleManager, Object> entry = iterator.next();
                    try {
                        if (!entry.getKey().onUpdate(chunkFromChunkCoords, entry.getValue())) {
                            continue;
                        }
                        iterator.remove();
                        this.dirty = true;
                    }
                    catch (final ClassCastException exception) {
                        exception.printStackTrace();
                        iterator.remove();
                        this.dirty = true;
                    }
                }
                if (this.dirty) {
                    this.dirty = false;
                    if (this.field_70170_p instanceof WorldServer) {
                        final EntityTracker tracker = ((WorldServer)this.field_70170_p).func_73039_n();
                        for (final EntityPlayer player : tracker.getTrackingPlayers((Entity)this)) {
                            NetworkHandler.sendPacketToPlayer(new PacketEntityChunkData(this.func_145782_y(), this.objectHashMap), player);
                        }
                    }
                }
            }
        }
        super.func_70071_h_();
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound compound) {
        this.pos = new ChunkPos(compound.func_74762_e("chunk_x"), compound.func_74762_e("chunk_z"));
        this.objectHashMap.clear();
        final NBTTagList data = compound.func_150295_c("xudata", 10);
        for (int i = 0; i < data.func_74745_c(); ++i) {
            final NBTTagCompound tagAt = data.func_150305_b(i);
            final ChunkDataModuleManager manager = (ChunkDataModuleManager)EntityChunkData.managers.get((Object)tagAt.func_74779_i("key"));
            if (manager != null) {
                final Object o = manager.readFromNBT(tagAt);
                this.objectHashMap.put(manager, o);
            }
        }
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound compound) {
        compound.func_74768_a("chunk_x", this.pos.field_77276_a);
        compound.func_74768_a("chunk_z", this.pos.field_77275_b);
        final NBTTagList data = new NBTTagList();
        final Iterator<Map.Entry<ChunkDataModuleManager, Object>> iterator = this.objectHashMap.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<ChunkDataModuleManager, Object> entry = iterator.next();
            final String s = (String)EntityChunkData.managers.inverse().get((Object)entry.getKey());
            final NBTTagCompound nbtTagCompound = new NBTTagCompound();
            nbtTagCompound.func_74778_a("key", s);
            try {
                entry.getKey().writeToNBT(nbtTagCompound, entry.getValue());
            }
            catch (final ClassCastException exception) {
                iterator.remove();
                exception.printStackTrace();
                continue;
            }
            data.func_74742_a((NBTBase)nbtTagCompound);
        }
        compound.func_74782_a("xudata", (NBTBase)data);
    }
    
    public void writeSpawnData(final ByteBuf buffer) {
        writeData(buffer, this.objectHashMap);
    }
    
    public void readSpawnData(final ByteBuf additionalData) {
        readSpawnData(additionalData, this.objectHashMap);
    }
    
    static {
        (EntityChunkData.managers = (HashBiMap<String, ChunkDataModuleManager>)HashBiMap.create()).put((Object)"flattransfernodes", (Object)FlatTransferNodeHandler.INSTANCE);
    }
    
    @NetworkHandler.XUPacket
    public static class PacketEntityChunkData extends XUPacketServerToClient
    {
        int entityId;
        Map<ChunkDataModuleManager, Object> objectHashMap;
        
        public PacketEntityChunkData() {
        }
        
        public PacketEntityChunkData(final int entityId, final Map<ChunkDataModuleManager, Object> objectHashMap) {
            this.entityId = entityId;
            this.objectHashMap = objectHashMap;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.entityId);
            EntityChunkData.writeData(this.data, this.objectHashMap);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.entityId = this.readInt();
            this.objectHashMap = new HashMap<ChunkDataModuleManager, Object>();
            EntityChunkData.readSpawnData(this.data, this.objectHashMap);
        }
        
        @Override
        public Runnable doStuffClient() {
            return new RunnableClient() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    final Entity entityByID = Minecraft.func_71410_x().field_71441_e.func_73045_a(PacketEntityChunkData.this.entityId);
                    if (entityByID instanceof EntityChunkData) {
                        ((EntityChunkData)entityByID).objectHashMap = PacketEntityChunkData.this.objectHashMap;
                    }
                }
            };
        }
    }
}
