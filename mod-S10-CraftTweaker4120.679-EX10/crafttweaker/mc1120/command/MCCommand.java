// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.command;

import crafttweaker.api.world.IBlockPos;
import net.minecraft.command.CommandException;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.server.IServer;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.command.ICommandSender;
import crafttweaker.api.command.ICommand;

public class MCCommand implements ICommand
{
    private final net.minecraft.command.ICommand command;
    
    public MCCommand(final net.minecraft.command.ICommand iCommand) {
        this.command = iCommand;
    }
    
    @Override
    public String getName() {
        return this.command.func_71517_b();
    }
    
    @Override
    public String getUsage(final ICommandSender sender) {
        return this.command.func_71518_a(CraftTweakerMC.getICommandSender(sender));
    }
    
    @Override
    public List<String> getAliases() {
        return this.command.func_71514_a();
    }
    
    @Override
    public void execute(final IServer server, final ICommandSender sender, final String[] args) {
        try {
            this.command.func_184881_a(CraftTweakerMC.getMCServer(server), CraftTweakerMC.getICommandSender(sender), args);
        }
        catch (final CommandException ex) {
            CraftTweakerAPI.logError("Error during command execution: ", (Throwable)ex);
        }
    }
    
    @Override
    public boolean checkPermission(final IServer server, final ICommandSender sender) {
        return this.command.func_184882_a(CraftTweakerMC.getMCServer(server), CraftTweakerMC.getICommandSender(sender));
    }
    
    @Override
    public List<String> getTabCompletions(final IServer server, final ICommandSender sender, final String[] args, final IBlockPos targetPos) {
        return this.command.func_184883_a(CraftTweakerMC.getMCServer(server), CraftTweakerMC.getICommandSender(sender), args, CraftTweakerMC.getBlockPos(targetPos));
    }
    
    @Override
    public boolean isUsernameIndex(final String[] args, final int index) {
        return this.command.func_82358_a(args, index);
    }
    
    @Override
    public int compare(final ICommand other) {
        return this.command.compareTo((Object)CraftTweakerMC.getICommand(other));
    }
    
    @Override
    public net.minecraft.command.ICommand getInternal() {
        return this.command;
    }
}
