// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.commands;

import forestry.core.commands.ICommandModeHelper;
import forestry.core.commands.IStatsSaveHelper;
import forestry.core.commands.CommandSaveStats;
import forestry.core.commands.CommandMode;
import forestry.core.commands.SubCommand;

public class CommandBee extends SubCommand
{
    public CommandBee() {
        super("bee");
        this.addAlias("beekeeping");
        final IStatsSaveHelper saveHelper = new BeeStatsSaveHelper();
        final ICommandModeHelper modeHelper = new BeeModeHelper();
        this.addChildCommand(new CommandMode(modeHelper));
        this.addChildCommand(new CommandSaveStats(saveHelper, modeHelper));
        this.addChildCommand(new CommandBeeGive());
    }
}
