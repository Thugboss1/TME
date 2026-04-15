// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.trade.TradeOfferBarter;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleBarterTrader;

public class ContainerNPCBarter extends ContainerNPCMarket<RoleBarterTrader>
{
    public ContainerNPCBarter(final EntityNPCInterface npc, final EntityPlayer player) {
        super(npc, player);
    }
    
    public TradeOfferBarter getOffer(final int index) {
        return this.getRole().getOffer(index);
    }
    
    public TradeOfferBarter[] getOffers() {
        return this.getRole().getOffers();
    }
    
    public void setOffers(final TradeOfferBarter[] offers) {
        this.getRole().setOffers(offers);
    }
}
