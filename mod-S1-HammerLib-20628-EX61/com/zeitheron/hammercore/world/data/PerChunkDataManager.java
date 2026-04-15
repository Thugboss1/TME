// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.data;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.world.chunk.Chunk;
import java.util.concurrent.Callable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class PerChunkDataManager
{
    @CapabilityInject(IChunkData.class)
    public static Capability<IChunkData> CHUNK_DATA;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IChunkData.class, (Capability.IStorage)new Capability.IStorage<IChunkData>() {
            public NBTBase writeNBT(final Capability<IChunkData> capability, final IChunkData instance, final EnumFacing side) {
                return instance.serializeNBT();
            }
            
            public void readNBT(final Capability<IChunkData> capability, final IChunkData instance, final EnumFacing side, final NBTBase nbt) {
                instance.deserializeNBT((NBTBase)nbt);
            }
        }, (Callable)ChunkData::new);
    }
    
    public static IChunkData getData(final Chunk chunk) {
        return (IChunkData)chunk.getCapability((Capability)PerChunkDataManager.CHUNK_DATA, (EnumFacing)null);
    }
    
    @SubscribeEvent
    public static void attachCaps(final AttachCapabilitiesEvent<Chunk> e) {
        e.addCapability(new ResourceLocation("hammercore", "data"), (ICapabilityProvider)new ChunkDataProvider());
    }
    
    public static String build(final Chunk c) {
        return c.func_177412_p().field_73011_w.getDimension() + ":" + c.field_76635_g + "," + c.field_76647_h;
    }
}
