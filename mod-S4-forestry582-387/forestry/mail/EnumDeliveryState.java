// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import forestry.core.utils.Translator;
import forestry.api.mail.IPostalState;

public enum EnumDeliveryState implements IPostalState
{
    OK("for.chat.mail.ok"), 
    NO_MAILBOX("for.chat.mail.no.mailbox"), 
    NOT_MAILABLE("for.chat.mail.not.mailable"), 
    ALREADY_MAILED("for.chat.mail.already.mailed"), 
    NOT_POSTPAID("for.chat.mail.not.postpaid"), 
    MAILBOX_FULL("for.chat.mail.mailbox.full");
    
    private final String unlocalizedDescription;
    
    private EnumDeliveryState(final String unlocalizedDescription) {
        this.unlocalizedDescription = unlocalizedDescription;
    }
    
    @Override
    public boolean isOk() {
        return this == EnumDeliveryState.OK;
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocal(this.unlocalizedDescription);
    }
}
