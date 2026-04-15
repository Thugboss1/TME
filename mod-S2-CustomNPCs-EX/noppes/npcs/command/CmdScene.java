// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import java.util.Iterator;
import net.minecraft.command.CommandException;
import java.util.Map;
import noppes.npcs.entity.data.DataScenes;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdScene extends CommandNoppesBase
{
    public String func_71517_b() {
        return "scene";
    }
    
    @Override
    public String getDescription() {
        return "Scene operations";
    }
    
    @SubCommand(desc = "Get/Set scene time", usage = "[time] [name]", permission = 2)
    public void time(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0) {
            this.sendMessage(sender, "Active scenes:", new Object[0]);
            for (final Map.Entry<String, DataScenes.SceneState> entry : DataScenes.StartedScenes.entrySet()) {
                this.sendMessage(sender, "Scene %s time is %s", entry.getKey(), entry.getValue().ticks);
            }
        }
        else if (args.length == 1) {
            final int ticks = Integer.parseInt(args[0]);
            for (final DataScenes.SceneState state : DataScenes.StartedScenes.values()) {
                state.ticks = ticks;
            }
            this.sendMessage(sender, "All Scene times are set to " + ticks, new Object[0]);
        }
        else {
            final DataScenes.SceneState state2 = DataScenes.StartedScenes.get(args[1].toLowerCase());
            if (state2 == null) {
                throw new CommandException("Unknown scene name %s", new Object[] { args[1] });
            }
            state2.ticks = Integer.parseInt(args[0]);
            this.sendMessage(sender, "Scene %s set to %s", args[1], state2.ticks);
        }
    }
    
    @SubCommand(desc = "Reset scene", usage = "[name]", permission = 2)
    public void reset(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        DataScenes.Reset(sender, (args.length == 0) ? null : args[0]);
    }
    
    @SubCommand(desc = "Start scene", usage = "<name>", permission = 2)
    public void start(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        DataScenes.Start(sender, args[0]);
    }
    
    @SubCommand(desc = "Pause scene", usage = "[name]", permission = 2)
    public void pause(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        DataScenes.Pause(sender, (args.length == 0) ? null : args[0]);
    }
}
