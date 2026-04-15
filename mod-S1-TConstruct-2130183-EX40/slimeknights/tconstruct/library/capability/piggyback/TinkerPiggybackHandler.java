// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.capability.piggyback;

import net.minecraft.network.Packet;
import slimeknights.tconstruct.common.TinkerNetwork;
import net.minecraft.network.play.server.SPacketSetPassengers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public class TinkerPiggybackHandler implements ITinkerPiggyback
{
    private EntityPlayer riddenPlayer;
    private List<Entity> lastPassengers;
    
    @Override
    public void setRiddenPlayer(final EntityPlayer entityPlayer) {
        this.riddenPlayer = entityPlayer;
    }
    
    @Override
    public void updatePassengers() {
        if (this.riddenPlayer != null) {
            if (!this.riddenPlayer.func_184188_bt().equals(this.lastPassengers) && this.riddenPlayer instanceof EntityPlayerMP) {
                TinkerNetwork.sendPacket((Entity)this.riddenPlayer, (Packet<?>)new SPacketSetPassengers((Entity)this.riddenPlayer));
            }
            this.lastPassengers = this.riddenPlayer.func_184188_bt();
        }
    }
}
