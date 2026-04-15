// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.chat;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.api.chat.IChatMessage;

public class MCChatMessage implements IChatMessage
{
    private final ITextComponent data;
    
    public MCChatMessage(final String message) {
        this.data = (ITextComponent)new TextComponentString(message);
    }
    
    public MCChatMessage(final ITextComponent data) {
        this.data = data;
    }
    
    @Override
    public IChatMessage add(final IChatMessage other) {
        return new MCChatMessage(this.data.func_150257_a((ITextComponent)other.getInternal()));
    }
    
    @Override
    public Object getInternal() {
        return this.data;
    }
}
