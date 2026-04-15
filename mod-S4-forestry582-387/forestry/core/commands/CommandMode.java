// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

public class CommandMode extends SubCommand
{
    public CommandMode(final ICommandModeHelper modeHelper) {
        super("mode");
        this.addChildCommand(new CommandModeInfo(modeHelper));
        this.addChildCommand(new CommandModeSet(modeHelper));
    }
}
