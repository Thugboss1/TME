// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.biome;

import net.minecraft.client.multiplayer.WorldClient;
import java.util.HashSet;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.RunnableClient;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import net.minecraft.init.Items;
import com.google.common.collect.ImmutableMap;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.server.management.PlayerChunkMap;
import java.util.Set;
import net.minecraft.world.chunk.Chunk;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.ChunkPos;
import com.google.common.collect.HashMultimap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Map;

public class BiomeManip
{
    public static final Map<BiomeDictionary.Type, ItemRef> types;
    
    public static void setMultiBiome(final World world, final Biome biome, final BlockPos... poses) {
        final byte id = (byte)Biome.func_185362_a(biome);
        final HashMultimap<ChunkPos, BlockPos> changes = (HashMultimap<ChunkPos, BlockPos>)HashMultimap.create();
        for (final BlockPos pos : poses) {
            changes.put((Object)new ChunkPos(pos), (Object)pos);
        }
        for (final ChunkPos chunkPos : changes.keySet()) {
            final Chunk chunk = world.func_72964_e(chunkPos.field_77276_a, chunkPos.field_77275_b);
            final byte[] biomeArray = chunk.func_76605_m();
            final Set<BlockPos> changeSet = changes.get((Object)chunkPos);
            final Iterator<BlockPos> iterator = changeSet.iterator();
            while (iterator.hasNext()) {
                final BlockPos pos2 = iterator.next();
                final int i = pos2.func_177958_n() & 0xF;
                final int j = pos2.func_177952_p() & 0xF;
                if (biomeArray[j << 4 | i] == id) {
                    iterator.remove();
                }
                else {
                    biomeArray[j << 4 | i] = id;
                }
            }
        }
        if (world instanceof WorldServer) {
            final PlayerChunkMap playerChunkMap = ((WorldServer)world).func_184164_w();
            for (final ChunkPos chunkPos2 : changes.keySet()) {
                final Set<BlockPos> changeSet2 = changes.get((Object)chunkPos2);
                if (changeSet2.isEmpty()) {
                    continue;
                }
                final PlayerChunkMapEntry entry = playerChunkMap.func_187301_b(chunkPos2.field_77276_a, chunkPos2.field_77275_b);
                if (entry == null) {
                    continue;
                }
                entry.func_187267_a(NetworkHandler.channels.get(Side.SERVER).generatePacketFrom((Object)new PacketBiomeChange(biome, (BlockPos[])changeSet2.toArray(new BlockPos[0]))));
            }
        }
    }
    
    public static void setBiome(final World world, final Biome biome, final BlockPos pos) {
        final Chunk chunk = world.func_175726_f(pos);
        final int i = pos.func_177958_n() & 0xF;
        final int j = pos.func_177952_p() & 0xF;
        final byte id = (byte)Biome.func_185362_a(biome);
        final byte b = chunk.func_76605_m()[j << 4 | i];
        if (b == id) {
            return;
        }
        chunk.func_76605_m()[j << 4 | i] = id;
        chunk.func_76630_e();
        if (world instanceof WorldServer) {
            final PlayerChunkMap playerChunkMap = ((WorldServer)world).func_184164_w();
            final int chunkX = pos.func_177958_n() >> 4;
            final int chunkZ = pos.func_177952_p() >> 4;
            final PlayerChunkMapEntry entry = playerChunkMap.func_187301_b(chunkX, chunkZ);
            if (entry != null) {
                entry.func_187267_a(NetworkHandler.channels.get(Side.SERVER).generatePacketFrom((Object)new PacketBiomeChange(world, pos)));
            }
        }
    }
    
    static {
        types = (Map)ImmutableMap.builder().put((Object)BiomeDictionary.Type.END, (Object)ItemRef.wrap(Items.field_151079_bi)).put((Object)BiomeDictionary.Type.NETHER, (Object)ItemRef.wrap(Items.field_151075_bm)).build();
    }
    
    @NetworkHandler.XUPacket
    public static class PacketBiomeChange extends XUPacketServerToClient
    {
        BlockPos[] positions;
        Biome biome;
        
        public PacketBiomeChange(final World world, final BlockPos pos) {
            this(world.getBiomeForCoordsBody(pos), new BlockPos[] { pos });
        }
        
        public PacketBiomeChange(final Biome biome, final BlockPos... positions) {
            this.positions = positions;
            this.biome = biome;
        }
        
        public PacketBiomeChange() {
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeByte(Biome.func_185362_a(this.biome));
            this.writeShort(this.positions.length);
            for (final BlockPos position : this.positions) {
                this.writeBlockPos(position);
            }
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.biome = Biome.func_150568_d((int)this.readUnsignedByte());
            final int len = this.readShort();
            this.positions = new BlockPos[len];
            for (int i = 0; i < len; ++i) {
                this.positions[i] = this.readBlockPos();
            }
        }
        
        @Override
        public Runnable doStuffClient() {
            return new RunnableClient() {
                @Override
                public void run() {
                    final WorldClient theWorld = Minecraft.func_71410_x().field_71441_e;
                    BiomeManip.setMultiBiome((World)theWorld, PacketBiomeChange.this.biome, PacketBiomeChange.this.positions);
                    final HashSet<ChunkPos> finishedPos = new HashSet<ChunkPos>();
                    for (final BlockPos pos : PacketBiomeChange.this.positions) {
                        if (finishedPos.add(new ChunkPos(pos))) {
                            final int chunkX = pos.func_177958_n() >> 4;
                            final int chunkZ = pos.func_177952_p() >> 4;
                            theWorld.func_147458_c(chunkX << 4, 0, chunkZ << 4, (chunkX << 4) + 15, 256, (chunkZ << 4) + 15);
                        }
                    }
                }
            };
        }
    }
}
