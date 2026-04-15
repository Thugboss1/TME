// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.commands;

import mekanism.api.gas.Gas;
import java.util.List;
import mekanism.api.gas.GasRegistry;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class GasesCommand extends CraftTweakerCommand
{
    public GasesCommand() {
        super("gases");
    }
    
    protected void init() {
        this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText(TextFormatting.DARK_GREEN + "/ct " + this.subCommandName, "/ct " + this.subCommandName, true), SpecialMessagesChat.getNormalMessage(TextFormatting.DARK_AQUA + "Outputs a list of all registered gases to the crafttweaker.log") });
    }
    
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        CraftTweakerAPI.logCommand("Gases:");
        final List<Gas> gases = GasRegistry.getRegisteredGasses();
        gases.forEach(gas -> CraftTweakerAPI.logCommand(String.format("<gas:%s>, %s", gas.getName(), gas.getLocalizedName())));
        sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of " + gases.size() + " gases generated;", sender));
    }
}
