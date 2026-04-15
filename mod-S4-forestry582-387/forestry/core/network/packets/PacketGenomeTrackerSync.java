// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.core.ForestryEvent;
import net.minecraftforge.common.MinecraftForge;
import forestry.api.genetics.AlleleManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketGenomeTrackerSync extends ForestryPacket implements IForestryPacketClient
{
    private final NBTTagCompound nbt;
    
    public PacketGenomeTrackerSync(final NBTTagCompound nbtTagCompound) {
        this.nbt = nbtTagCompound;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.GENOME_TRACKER_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_150786_a(this.nbt);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final NBTTagCompound nbt = data.func_150793_b();
            if (nbt != null) {
                final String type = nbt.func_74779_i("TYPE");
                final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(type);
                if (root != null) {
                    final IBreedingTracker tracker = root.getBreedingTracker(player.func_130014_f_(), player.func_146103_bH());
                    tracker.decodeFromNBT(nbt);
                    MinecraftForge.EVENT_BUS.post((Event)new ForestryEvent.SyncedBreedingTracker(tracker, player));
                }
            }
        }
    }
}
