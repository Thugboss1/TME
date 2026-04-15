// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket.messages;

import crafttweaker.runtime.CrTTweaker;
import java.util.List;
import crafttweaker.socket.SingleError;
import java.util.ArrayList;
import crafttweaker.CraftTweakerAPI;
import io.netty.channel.ChannelHandlerContext;

public class LintRequestMessage extends SocketMessage<LintRequestMessage> implements IRequestMessage<LintResponseMessage>
{
    public LintRequestMessage() {
        super("LintRequest");
    }
    
    @Override
    public LintResponseMessage handleReceive(final ChannelHandlerContext ctx) {
        CraftTweakerAPI.logInfo("Received a linting request, starting to lint.");
        final List<SingleError> errors = new ArrayList<SingleError>();
        final boolean didLoad = this.lint(errors);
        CraftTweakerAPI.logInfo("errors = " + errors);
        return new LintResponseMessage(errors, didLoad);
    }
    
    private boolean lint(final List<SingleError> list) {
        if (!(CraftTweakerAPI.tweaker instanceof CrTTweaker)) {
            CraftTweakerAPI.logError("We currently load with an unsupported loader class: " + CraftTweakerAPI.tweaker.getClass());
            return false;
        }
        final CrTTweaker tweaker = (CrTTweaker)CraftTweakerAPI.tweaker;
        return tweaker.loadScript(true, "NONE", list, true);
    }
    
    @Override
    public String toString() {
        return "LintRequestMessage{}";
    }
}
