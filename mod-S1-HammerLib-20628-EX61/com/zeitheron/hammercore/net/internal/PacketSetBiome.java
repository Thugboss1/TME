// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketSetBiome implements IPacket
{
    int x;
    int z;
    int id;
    byte biome;
    
    public PacketSetBiome(final int x, final int z, final int id, final byte biome) {
        this.x = x;
        this.z = z;
        this.id = id;
        this.biome = biome;
    }
    
    public PacketSetBiome() {
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74783_a("d", new int[] { this.x, this.z, this.id, this.biome });
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        final int[] d = nbt.func_74759_k("d");
        this.x = d[0];
        this.z = d[1];
        this.id = d[2];
        this.biome = (byte)d[3];
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        final BlockPos pos = new BlockPos(this.x, 0, this.z);
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world == null) {
            return;
        }
        final Chunk c = world.func_175726_f(pos);
        if (c == null) {
            return;
        }
        final byte[] blockBiomeArray = c.func_76605_m();
        blockBiomeArray[this.id] = this.biome;
        c.func_76616_a(blockBiomeArray);
    }
    
    static {
        IPacket.handle(PacketSetBiome.class, PacketSetBiome::new);
    }
}
