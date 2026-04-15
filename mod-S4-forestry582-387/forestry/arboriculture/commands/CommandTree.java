// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import forestry.core.commands.ICommandModeHelper;
import forestry.core.commands.IStatsSaveHelper;
import forestry.core.commands.CommandSaveStats;
import forestry.core.commands.CommandMode;
import forestry.core.commands.SubCommand;

public class CommandTree extends SubCommand
{
    public CommandTree() {
        super("tree");
        final IStatsSaveHelper saveHelper = new TreeStatsSaveHelper();
        final ICommandModeHelper modeHelper = new TreeModeHelper();
        this.addChildCommand(new CommandTreeSpawn("spawnTree", new TreeSpawner()));
        this.addChildCommand(new CommandTreeSpawn("spawnForest", new ForestSpawner()));
        this.addChildCommand(new CommandMode(modeHelper));
        this.addChildCommand(new CommandSaveStats(saveHelper, modeHelper));
    }
}
