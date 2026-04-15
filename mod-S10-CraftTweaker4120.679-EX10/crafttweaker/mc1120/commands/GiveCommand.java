// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import crafttweaker.api.item.IItemStack;
import crafttweaker.mc1120.player.MCPlayer;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.mc1120.data.StringIDataParser;
import crafttweaker.mc1120.brackets.BracketHandlerItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;

public class GiveCommand extends CraftTweakerCommand
{
    GiveCommand() {
        super("give");
    }
    
    @Override
    protected void init() {
        this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct give", "/ct give", true), SpecialMessagesChat.getNormalMessage(" §3Gives an item using the BH"));
    }
    
    @Override
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final String s = String.join(" ", (CharSequence[])args);
        if (!s.matches("<\\w+:\\w+(:\\d+)?>(.withTag\\(\\{.*}\\))?")) {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Invalid string " + s));
            return;
        }
        if (!(sender instanceof EntityPlayerMP)) {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Only players can execute this command!"));
            return;
        }
        final String[] exParts = s.split(">", 2)[0].substring(1).split(":");
        final String call = exParts[0] + ":" + exParts[1];
        final int meta = (exParts.length > 2) ? Integer.parseInt(exParts[2]) : 0;
        IItemStack item = BracketHandlerItem.getItem(call, meta);
        if (item == null) {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Could not find item: " + call));
            return;
        }
        if (s.contains("withTag")) {
            final String expression = s.split("withTag\\(")[1];
            item = item.withTag(StringIDataParser.parse(expression.substring(0, expression.length() - 1)), false);
        }
        new MCPlayer((EntityPlayer)sender).give(item);
    }
}
