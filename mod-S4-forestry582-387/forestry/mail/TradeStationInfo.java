// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import forestry.api.mail.EnumAddressee;
import forestry.api.mail.EnumTradeStationState;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import com.mojang.authlib.GameProfile;
import forestry.api.mail.IMailAddress;
import forestry.api.mail.ITradeStationInfo;

public class TradeStationInfo implements ITradeStationInfo
{
    private final IMailAddress address;
    private final GameProfile owner;
    private final ItemStack tradegood;
    private final NonNullList<ItemStack> required;
    private final EnumTradeStationState state;
    
    public TradeStationInfo(final IMailAddress address, final GameProfile owner, final ItemStack tradegood, final NonNullList<ItemStack> required, final EnumTradeStationState state) {
        if (address.getType() != EnumAddressee.TRADER) {
            throw new IllegalArgumentException("TradeStation address must be a trader");
        }
        this.address = address;
        this.owner = owner;
        this.tradegood = tradegood;
        this.required = required;
        this.state = state;
    }
    
    @Override
    public IMailAddress getAddress() {
        return this.address;
    }
    
    @Override
    public GameProfile getOwner() {
        return this.owner;
    }
    
    @Override
    public ItemStack getTradegood() {
        return this.tradegood;
    }
    
    @Override
    public NonNullList<ItemStack> getRequired() {
        return this.required;
    }
    
    @Override
    public EnumTradeStationState getState() {
        return this.state;
    }
}
