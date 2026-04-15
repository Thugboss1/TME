// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import forestry.core.utils.Translator;
import forestry.api.mail.IPostalState;

public class ResponseNotMailable implements IPostalState
{
    private final IPostalState state;
    
    public ResponseNotMailable(final IPostalState state) {
        this.state = state;
    }
    
    @Override
    public boolean isOk() {
        return false;
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocalFormatted("for.chat.mail.response.not.mailable.format", this.state.getDescription());
    }
}
