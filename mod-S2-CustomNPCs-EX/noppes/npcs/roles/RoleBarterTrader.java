// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.constants.EnumGuiType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.trade.TradeOfferBarter;

public class RoleBarterTrader extends RoleMarket
{
    private static final TradeOfferBarter[] EMPTY;
    private TradeOfferBarter[] offers;
    
    public RoleBarterTrader(final EntityNPCInterface npc) {
        super(npc);
        this.offers = RoleBarterTrader.EMPTY;
    }
    
    @Override
    public String getMarketType() {
        return "barter";
    }
    
    public TradeOfferBarter getOffer(final int index) {
        return this.offers[index];
    }
    
    public TradeOfferBarter[] getOffers() {
        return this.offers;
    }
    
    public void setOffers(final TradeOfferBarter[] offers) {
        this.offers = offers;
    }
    
    @Override
    public NBTTagCompound writeNBT(final NBTTagCompound tagCompound) {
        final NBTTagList tagList = new NBTTagList();
        for (final TradeOfferBarter offer : this.offers) {
            tagList.func_74742_a((NBTBase)TradeOfferBarter.writeToNBT(offer));
        }
        tagCompound.func_74782_a("offers", (NBTBase)tagList);
        return tagCompound;
    }
    
    @Override
    public void readNBT(final NBTTagCompound tagCompound) {
        final NBTTagList tagList = tagCompound.func_150295_c("offers", 10);
        final TradeOfferBarter[] offers = new TradeOfferBarter[tagList.func_74745_c()];
        for (int i = 0; i < offers.length; ++i) {
            offers[i] = TradeOfferBarter.readFromNBT(tagList.func_150305_b(i));
        }
        this.offers = offers;
    }
    
    @Override
    public EnumGuiType getInteractGui() {
        return EnumGuiType.PlayerBarterTrader;
    }
    
    static {
        EMPTY = new TradeOfferBarter[0];
    }
}
