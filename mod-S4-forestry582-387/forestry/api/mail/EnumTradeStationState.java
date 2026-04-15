// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import net.minecraft.util.text.translation.I18n;

public enum EnumTradeStationState implements IPostalState
{
    OK("for.chat.mail.ok"), 
    INSUFFICIENT_OFFER("for.chat.mail.insufficient.offer"), 
    INSUFFICIENT_TRADE_GOOD("for.chat.mail.insufficient.trade.good"), 
    INSUFFICIENT_BUFFER("for.chat.mail.insufficient.buffer"), 
    INSUFFICIENT_PAPER("for.chat.mail.insufficient.paper"), 
    INSUFFICIENT_STAMPS("for.chat.mail.insufficient.stamps");
    
    private final String unlocalizedDescription;
    
    private EnumTradeStationState(final String unlocalizedDescription) {
        this.unlocalizedDescription = unlocalizedDescription;
    }
    
    @Override
    public boolean isOk() {
        return this == EnumTradeStationState.OK;
    }
    
    @Override
    public String getDescription() {
        return I18n.func_74838_a(this.unlocalizedDescription);
    }
}
