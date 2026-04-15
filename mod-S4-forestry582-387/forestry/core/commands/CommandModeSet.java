// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public final class CommandModeSet extends SubCommand
{
    private final String[] modeStringArr;
    private final ICommandModeHelper modeSetter;
    
    public CommandModeSet(final ICommandModeHelper modeSetter) {
        super("set");
        this.setPermLevel(PermLevel.ADMIN);
        this.modeSetter = modeSetter;
        this.modeStringArr = modeSetter.getModeNames();
    }
    
    @Override
    public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0 || args.length > 2) {
            this.printHelp(sender);
            return;
        }
        final World world = sender.func_130014_f_();
        final String modeName = args[args.length - 1];
        if (this.modeSetter.setMode(world, modeName)) {
            CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.mode.set.success", modeName);
        }
        else {
            CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.mode.set.error", modeName);
            this.printHelp(sender);
        }
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return CommandHelpers.getListOfStringsMatchingLastWord(args, this.modeStringArr);
    }
}
