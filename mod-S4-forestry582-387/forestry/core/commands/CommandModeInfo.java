// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.StringUtils;

public class CommandModeInfo extends SubCommand
{
    private final String[] modeStringArr;
    private final String helpString;
    private final ICommandModeHelper modeHelper;
    
    public CommandModeInfo(final ICommandModeHelper modeHelper) {
        super("info");
        this.modeHelper = modeHelper;
        this.modeStringArr = modeHelper.getModeNames();
        this.helpString = StringUtils.join((Object[])this.modeStringArr, ", ");
    }
    
    @Override
    public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length <= 0) {
            this.printHelp(sender);
            return;
        }
        final String modeName = args[0];
        if (modeName == null) {
            CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.mode.info.error", args[0]);
            this.printHelp(sender);
            return;
        }
        final Style green = new Style();
        green.func_150238_a(TextFormatting.GREEN);
        CommandHelpers.sendLocalizedChatMessage(sender, green, modeName, new Object[0]);
        for (final String desc : this.modeHelper.getDescription(modeName)) {
            CommandHelpers.sendLocalizedChatMessage(sender, "for." + desc, new Object[0]);
        }
    }
    
    @Override
    public void printHelp(final ICommandSender sender) {
        super.printHelp(sender);
        final World world = sender.func_130014_f_();
        final String modeName = this.modeHelper.getModeName(world);
        final String worldName = String.valueOf(world.func_72912_H().func_76088_k());
        CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.mode.info.current", modeName, worldName);
        CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.mode.info.available", this.helpString);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return CommandHelpers.getListOfStringsMatchingLastWord(args, this.modeStringArr);
    }
}
