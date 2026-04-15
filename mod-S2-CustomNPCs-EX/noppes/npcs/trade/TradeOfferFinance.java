// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.trade;

import org.rhino.economy.mod.common.account.Account;
import noppes.npcs.util.item.ItemMaterial;
import noppes.npcs.util.EconomyHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class TradeOfferFinance extends TradeOffer
{
    private final SimpleItemMaterial material;
    private final int cost;
    
    public static NBTTagCompound writeToNBT(final TradeOfferFinance offer) {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        tagCompound.func_74782_a("material", (NBTBase)SimpleItemMaterial.writeToNBT(offer.getMaterial()));
        tagCompound.func_74768_a("cost", offer.getCost());
        return tagCompound;
    }
    
    public static TradeOfferFinance readFromNBT(final NBTTagCompound tagCompound) {
        return new TradeOfferFinance(SimpleItemMaterial.readFromNBT(tagCompound.func_74775_l("material")), tagCompound.func_74762_e("cost"));
    }
    
    public TradeOfferFinance(final SimpleItemMaterial material, final int cost) {
        this.material = material;
        this.cost = cost;
    }
    
    public SimpleItemMaterial getMaterial() {
        return this.material;
    }
    
    public int getCost() {
        return this.cost;
    }
    
    public enum Type
    {
        BUY {
            @Override
            public Result prepare(final EntityPlayer player, final TradeOfferFinance offer) {
                final Account account = EconomyHelper.getAccount(player);
                if (account.getBalance() < offer.getCost()) {
                    return Result.failure("gui.market.message.failure.has_no_money");
                }
                final TradeTransaction transaction = TradeTransaction.builder(player).deposit(offer.getMaterial()).build();
                if (transaction.getResult() == TradeTransaction.Result.SUCCESS) {
                    return Result.success("gui.market.message.successful.buy", () -> {
                        account.decBalance(offer.getCost());
                        transaction.confirm();
                        return;
                    });
                }
                return Result.failure("gui.market.message.failure.inventory_is_full");
            }
        }, 
        SELL {
            @Override
            public Result prepare(final EntityPlayer player, final TradeOfferFinance offer) {
                final Account account = EconomyHelper.getAccount(player);
                final TradeTransaction transaction = TradeTransaction.builder(player).withdraw(offer.getMaterial()).build();
                if (transaction.getResult() == TradeTransaction.Result.SUCCESS) {
                    return Result.success("gui.market.message.successful.sell", () -> {
                        account.incBalance(offer.getCost());
                        transaction.confirm();
                        return;
                    });
                }
                return Result.failure("gui.market.message.failure.not_enough_of_items");
            }
        };
        
        public abstract Result prepare(final EntityPlayer p0, final TradeOfferFinance p1);
    }
}
