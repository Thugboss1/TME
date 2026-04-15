// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.core;

import net.minecraft.entity.player.EntityPlayer;
import binnie.genetics.genetics.GeneTracker;
import binnie.core.BinnieCore;
import binnie.core.network.packet.MessageNBT;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import binnie.core.network.packet.MessageBinnie;
import binnie.core.network.IPacketID;

public enum GeneticsPacket implements IPacketID
{
    GENE_TRACKER_SYNC;
    
    @Override
    public void onMessage(final MessageBinnie message, final MessageContext context) {
        if (this != GeneticsPacket.GENE_TRACKER_SYNC || context.side != Side.CLIENT) {
            return;
        }
        final MessageNBT packet = new MessageNBT(message);
        final EntityPlayer player = BinnieCore.getBinnieProxy().getPlayer();
        final GeneTracker tracker = GeneTracker.getTracker(BinnieCore.getBinnieProxy().getWorld(), player.func_146103_bH());
        tracker.func_76184_a(packet.getTagCompound());
    }
}
