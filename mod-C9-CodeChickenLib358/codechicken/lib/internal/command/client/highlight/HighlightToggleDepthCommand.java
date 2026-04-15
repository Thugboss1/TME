// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client.highlight;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.CommandException;
import codechicken.lib.internal.HighlightHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import codechicken.lib.command.help.IBetterHelpCommand;
import codechicken.lib.command.ClientCommandBase;

public class HighlightToggleDepthCommand extends ClientCommandBase implements IBetterHelpCommand
{
    @Override
    public void execute(final Minecraft mc, final EntityPlayerSP player, final String[] args) throws CommandException {
        if (HighlightHandler.highlight == null) {
            throw new CommandException("Highlight not enabled", new Object[0]);
        }
        final boolean curr = HighlightHandler.useDepth;
        HighlightHandler.useDepth = !curr;
        if (curr) {
            player.func_145747_a((ITextComponent)new TextComponentString("Disabled Highlight depth."));
        }
        else {
            player.func_145747_a((ITextComponent)new TextComponentString("Enabled Highlight depth."));
        }
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    @Override
    public String getDesc() {
        return "Toggles Highlight overlay depth on / off.";
    }
    
    @Override
    public List<String> getHelp() {
        final List<String> lines = new ArrayList<String>();
        lines.add("This toggles whether the Highlight overlay disables depth when rendering.");
        lines.add("That means you can see the box through walls and such.");
        lines.add("Useful to locate the block through a wall then turn depth off again.");
        return lines;
    }
    
    public String func_71517_b() {
        return "toggle_depth";
    }
}
