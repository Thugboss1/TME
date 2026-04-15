// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import forestry.core.utils.Translator;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.api.modules.ForestryModule;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import forestry.api.modules.IForestryModule;
import forestry.modules.ModuleManager;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandModules extends SubCommand
{
    public CommandModules() {
        super("module");
        this.addAlias("mod");
        this.addChildCommand(new CommandPluginsInfo());
    }
    
    @Override
    public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0) {
            listModulesForSender(sender);
        }
        else {
            CommandHelpers.throwWrongUsage(sender, this);
        }
    }
    
    private static void listModulesForSender(final ICommandSender sender) {
        final StringBuilder pluginList = new StringBuilder();
        for (final IForestryModule module : ModuleManager.getLoadedModules()) {
            if (pluginList.length() > 0) {
                pluginList.append(", ");
            }
            pluginList.append(makeListEntry(module));
        }
        CommandHelpers.sendChatMessage(sender, pluginList.toString());
    }
    
    private static String makeListEntry(final IForestryModule module) {
        String entry = module.isAvailable() ? TextFormatting.GREEN.toString() : TextFormatting.RED.toString();
        final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
        if (info != null) {
            entry += info.moduleID();
            if (!info.version().isEmpty()) {
                entry = entry + " (" + info.version() + ")";
            }
        }
        else {
            entry += "???";
        }
        return entry;
    }
    
    public static class CommandPluginsInfo extends SubCommand
    {
        public CommandPluginsInfo() {
            super("info");
            this.addAlias("i");
        }
        
        @Override
        public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            if (args.length == 1) {
                listModuleInfoForSender(sender, args[0]);
            }
            else {
                CommandHelpers.throwWrongUsage(sender, this);
            }
        }
        
        @Override
        public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
            final List<String> tabCompletions = super.func_184883_a(server, sender, args, targetPos);
            for (final IForestryModule module : ModuleManager.getLoadedModules()) {
                final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
                if (info != null) {
                    tabCompletions.add(info.moduleID());
                }
            }
            return tabCompletions;
        }
        
        private static void listModuleInfoForSender(final ICommandSender sender, final String pluginUid) throws CommandException {
            IForestryModule found = null;
            for (final IForestryModule module : ModuleManager.getLoadedModules()) {
                final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
                if (info == null) {
                    continue;
                }
                if (info.moduleID().equalsIgnoreCase(pluginUid) || info.name().equalsIgnoreCase(pluginUid)) {
                    found = module;
                    break;
                }
            }
            if (found == null) {
                throw new CommandException(Translator.translateToLocalFormatted("for.chat.modules.error", pluginUid), new Object[0]);
            }
            final TextFormatting formatting = found.isAvailable() ? TextFormatting.GREEN : TextFormatting.RED;
            final ForestryModule info2 = found.getClass().getAnnotation(ForestryModule.class);
            if (info2 != null) {
                CommandHelpers.sendChatMessage(sender, formatting + "Module: " + info2.name());
                if (!info2.version().isEmpty()) {
                    CommandHelpers.sendChatMessage(sender, TextFormatting.BLUE + "Version: " + info2.version());
                }
                if (!info2.author().isEmpty()) {
                    CommandHelpers.sendChatMessage(sender, TextFormatting.BLUE + "Author(s): " + info2.author());
                }
                if (!info2.url().isEmpty()) {
                    CommandHelpers.sendChatMessage(sender, TextFormatting.BLUE + "URL: " + info2.url());
                }
                if (!info2.unlocalizedDescription().isEmpty()) {
                    CommandHelpers.sendChatMessage(sender, Translator.translateToLocal(info2.unlocalizedDescription()));
                }
            }
        }
    }
}
