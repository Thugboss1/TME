// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.command;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.command.ICommand;
import java.util.List;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.command.ICommandSender;
import crafttweaker.api.command.ICommandManager;

public class MCCommandManager implements ICommandManager
{
    private final net.minecraft.command.ICommandManager commandManager;
    
    public MCCommandManager(final net.minecraft.command.ICommandManager commandManager) {
        this.commandManager = commandManager;
    }
    
    @Override
    public int executeCommand(final ICommandSender sender, final String rawCommand) {
        return this.commandManager.func_71556_a(CraftTweakerMC.getICommandSender(sender), rawCommand);
    }
    
    @Override
    public List<String> getTabCompletions(final ICommandSender sender, final String input, final IBlockPos pos) {
        return this.commandManager.func_180524_a(CraftTweakerMC.getICommandSender(sender), input, CraftTweakerMC.getBlockPos(pos));
    }
    
    @Override
    public List<ICommand> getPossibleCommands(final ICommandSender sender) {
        return (List)this.commandManager.func_71557_a(CraftTweakerMC.getICommandSender(sender)).stream().map(CraftTweakerMC::getICommand).collect(Collectors.toList());
    }
    
    @Override
    public Map<String, ICommand> getCommands() {
        final Map<String, ICommand> out = new HashMap<String, ICommand>();
        this.commandManager.func_71555_a().forEach((key, command) -> {
            final ICommand command2 = out.put(key, CraftTweakerMC.getICommand(command));
            return;
        });
        return out;
    }
}
