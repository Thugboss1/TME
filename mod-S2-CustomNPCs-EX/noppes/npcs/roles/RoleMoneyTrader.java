// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.constants.EnumGuiType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NpcMiscInventory;
import noppes.npcs.trade.TradeOfferFinance;

public class RoleMoneyTrader extends RoleMarket
{
    private TradeOfferFinance[] offers;
    public NpcMiscInventory inventorySold;
    
    public RoleMoneyTrader(final EntityNPCInterface npc) {
        super(npc);
        this.offers = new TradeOfferFinance[108];
        this.inventorySold = new NpcMiscInventory(54);
    }
    
    @Override
    public String getMarketType() {
        return "money";
    }
    
    public TradeOfferFinance getOffer(final int index, final TradeOfferFinance.Type type) {
        if (index >= 0 && index < 54 && type != null) {
            return this.offers[type.ordinal() * 54 + index];
        }
        return null;
    }
    
    public void setOffer(final TradeOfferFinance offer, final int index, final TradeOfferFinance.Type type) {
        if (index >= 0 && index < 54 && type != null) {
            this.offers[type.ordinal() * 54 + index] = offer;
        }
    }
    
    @Override
    public NBTTagCompound writeNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74782_a("buy-offers", (NBTBase)this.genTradeOffersTag(TradeOfferFinance.Type.BUY));
        nbttagcompound.func_74782_a("sell-offers", (NBTBase)this.genTradeOffersTag(TradeOfferFinance.Type.SELL));
        return nbttagcompound;
    }
    
    private NBTTagCompound genTradeOffersTag(final TradeOfferFinance.Type type) {
        final NBTTagCompound offersTag = new NBTTagCompound();
        for (int i = 0; i < 54; ++i) {
            final TradeOfferFinance offer = this.getOffer(i, type);
            if (offer != null) {
                final NBTTagCompound offerTag = TradeOfferFinance.writeToNBT(offer);
                if (offerTag != null) {
                    offersTag.func_74782_a("offer#" + i, (NBTBase)offerTag);
                }
            }
        }
        return offersTag;
    }
    
    @Override
    public void readNBT(final NBTTagCompound nbttagcompound) {
        this.offers = new TradeOfferFinance[108];
        this.readOffersTag(nbttagcompound.func_74775_l("buy-offers"), TradeOfferFinance.Type.BUY);
        this.readOffersTag(nbttagcompound.func_74775_l("sell-offers"), TradeOfferFinance.Type.SELL);
    }
    
    private void readOffersTag(final NBTTagCompound tag, final TradeOfferFinance.Type type) {
        for (int i = 0; i < 54; ++i) {
            if (tag.func_74764_b("offer#" + i)) {
                final TradeOfferFinance offer = TradeOfferFinance.readFromNBT(tag.func_74775_l("offer#" + i));
                if (offer != null) {
                    this.setOffer(offer, i, type);
                }
            }
        }
    }
    
    @Override
    public EnumGuiType getInteractGui() {
        return EnumGuiType.PlayerMoneyTrader;
    }
}
