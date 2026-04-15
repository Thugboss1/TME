// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.commands;

import java.util.Set;
import java.util.function.Consumer;
import mekanism.api.infuse.InfuseRegistry;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class InfuseTypesCommand extends CraftTweakerCommand
{
    public InfuseTypesCommand() {
        super("infuseTypes");
    }
    
    protected void init() {
        this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText(TextFormatting.DARK_GREEN + "/ct " + this.subCommandName, "/ct " + this.subCommandName, true), SpecialMessagesChat.getNormalMessage(TextFormatting.DARK_AQUA + "Outputs a list of all registered metallurgic infuser infusion types to the crafttweaker.log") });
    }
    
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        CraftTweakerAPI.logCommand("Infuse Types:");
        final Set<String> names = InfuseRegistry.getInfuseMap().keySet();
        names.forEach(CraftTweakerAPI::logCommand);
        sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of " + names.size() + " metallurgic infuser infusion types generated;", sender));
    }
}
