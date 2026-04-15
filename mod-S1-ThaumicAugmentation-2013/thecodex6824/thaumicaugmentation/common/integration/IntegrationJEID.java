// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.integration;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketBiomeUpdate;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.tileentity.TileEntity;
import org.dimdev.jeid.INewChunk;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class IntegrationJEID implements IIntegrationHolder
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    public void setBiomeJEID(final World world, final BlockPos pos, final Biome newBiome) {
        final INewChunk newChunk = (INewChunk)world.func_175726_f(pos);
        final int[] biomes = newChunk.getIntBiomeArray();
        biomes[(pos.func_177952_p() & 0xF) << 4 | (pos.func_177958_n() & 0xF)] = Biome.func_185362_a(newBiome);
        if (!world.field_72995_K) {
            world.func_175646_b(pos, (TileEntity)null);
            final NetworkRegistry.TargetPoint point = new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 64.0);
            TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketBiomeUpdate(pos.func_177958_n(), pos.func_177952_p(), Biome.func_185362_a(newBiome)), point);
        }
        else {
            world.func_72975_g(pos.func_177958_n(), pos.func_177952_p(), 0, 255);
        }
    }
}
