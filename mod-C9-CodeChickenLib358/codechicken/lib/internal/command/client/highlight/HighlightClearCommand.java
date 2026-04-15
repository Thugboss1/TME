// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client.highlight;

import java.util.Collections;
import java.util.List;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.CommandException;
import codechicken.lib.internal.HighlightHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import codechicken.lib.command.help.IBetterHelpCommand;
import codechicken.lib.command.ClientCommandBase;

public class HighlightClearCommand extends ClientCommandBase implements IBetterHelpCommand
{
    @Override
    public void execute(final Minecraft mc, final EntityPlayerSP player, final String[] args) throws CommandException {
        if (HighlightHandler.highlight == null) {
            throw new CommandException("Not set.", new Object[0]);
        }
        HighlightHandler.highlight = null;
        HighlightHandler.useDepth = true;
        player.func_145747_a((ITextComponent)new TextComponentString("Highlight position cleared."));
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    @Override
    public String getDesc() {
        return "Clears the current highlight.";
    }
    
    @Override
    public List<String> getHelp() {
        return Collections.singletonList(this.getDesc());
    }
    
    public String func_71517_b() {
        return "clear";
    }
}
