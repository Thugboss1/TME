// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.trade;

import org.rhino.economy.mod.common.account.Account;
import java.util.function.Consumer;
import noppes.npcs.util.EconomyHelper;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;

public class TradeOfferBarter
{
    private final List<TradeOffer.SimpleItemMaterial> inMats;
    private final List<TradeOffer.SimpleItemMaterial> outMats;
    private int cost;
    
    public static Builder builder() {
        return new TradeOfferBarter().new Builder();
    }
    
    public static TradeOfferBarter readFromNBT(final NBTTagCompound tagCompound) {
        final Builder builder = builder();
        NBTTagList tagList = tagCompound.func_150295_c("in_mats", 10);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            builder.inner(TradeOffer.SimpleItemMaterial.readFromNBT(tagList.func_150305_b(i)));
        }
        tagList = tagCompound.func_150295_c("out_mats", 10);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            builder.outter(TradeOffer.SimpleItemMaterial.readFromNBT(tagList.func_150305_b(i)));
        }
        builder.cost(tagCompound.func_74762_e("cost"));
        return builder.build();
    }
    
    public static NBTTagCompound writeToNBT(final TradeOfferBarter offer) {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        NBTTagList tagList = new NBTTagList();
        for (final TradeOffer.SimpleItemMaterial material : offer.getInMats()) {
            tagList.func_74742_a((NBTBase)TradeOffer.SimpleItemMaterial.writeToNBT(material));
        }
        tagCompound.func_74782_a("in_mats", (NBTBase)tagList);
        tagList = new NBTTagList();
        for (final TradeOffer.SimpleItemMaterial material : offer.getOutMats()) {
            tagList.func_74742_a((NBTBase)TradeOffer.SimpleItemMaterial.writeToNBT(material));
        }
        tagCompound.func_74782_a("out_mats", (NBTBase)tagList);
        tagCompound.func_74768_a("cost", offer.getCost());
        return tagCompound;
    }
    
    private TradeOfferBarter() {
        this.inMats = new ArrayList<TradeOffer.SimpleItemMaterial>();
        this.outMats = new ArrayList<TradeOffer.SimpleItemMaterial>();
    }
    
    public List<TradeOffer.SimpleItemMaterial> getInMats() {
        return this.inMats;
    }
    
    public List<TradeOffer.SimpleItemMaterial> getOutMats() {
        return this.outMats;
    }
    
    public int getCost() {
        return this.cost;
    }
    
    public TradeOffer.Result prepare(final EntityPlayer player) {
        final Account account = EconomyHelper.getAccount(player);
        if (account.getBalance() < this.getCost()) {
            return TradeOffer.Result.failure("gui.market.message.failure.has_no_money");
        }
        final TradeTransaction.Builder builder = TradeTransaction.builder(player);
        this.inMats.forEach(builder::withdraw);
        if (builder.getResult() != TradeTransaction.Result.SUCCESS) {
            return TradeOffer.Result.failure("gui.market.message.failure.not_enough_of_items");
        }
        this.outMats.forEach(builder::deposit);
        if (builder.getResult() == TradeTransaction.Result.SUCCESS) {
            final TradeTransaction transaction = builder.build();
            return TradeOffer.Result.success("gui.market.message.successful.trade", () -> {
                account.decBalance(this.getCost());
                transaction.confirm();
                return;
            });
        }
        return TradeOffer.Result.failure("gui.market.message.failure.inventory_is_full");
    }
    
    public class Builder
    {
        public Builder inner(final TradeOffer.SimpleItemMaterial material) {
            TradeOfferBarter.this.inMats.add(material);
            return this;
        }
        
        public Builder outter(final TradeOffer.SimpleItemMaterial material) {
            TradeOfferBarter.this.outMats.add(material);
            return this;
        }
        
        public Builder cost(final int value) {
            TradeOfferBarter.this.cost = value;
            return this;
        }
        
        public TradeOfferBarter build() {
            return TradeOfferBarter.this;
        }
    }
}
