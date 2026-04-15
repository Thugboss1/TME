// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.commands;

import net.minecraft.command.CommandException;
import net.minecraft.world.World;
import net.minecraft.util.text.Style;
import forestry.api.mail.IMailAddress;
import forestry.mail.MailAddress;
import forestry.core.commands.IForestryCommand;
import forestry.core.utils.StringUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import forestry.api.mail.ITradeStationInfo;
import java.util.Iterator;
import forestry.core.commands.CommandHelpers;
import forestry.api.mail.ITradeStation;
import forestry.api.mail.PostManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import forestry.core.commands.SubCommand;

public class CommandMail extends SubCommand
{
    public CommandMail() {
        super("mail");
        this.addChildCommand(new CommandMailTrades());
        this.addChildCommand(new CommandMailVirtualize());
        this.addAlias("ml");
    }
    
    public static class CommandMailTrades extends SubCommand
    {
        public CommandMailTrades() {
            super("trades");
            this.addAlias("tr");
        }
        
        @Override
        public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
            if (!(sender instanceof EntityPlayer)) {
                return;
            }
            for (final ITradeStation trade : PostManager.postRegistry.getPostOffice(((EntityPlayer)sender).field_70170_p).getActiveTradeStations(((EntityPlayer)sender).field_70170_p).values()) {
                CommandHelpers.sendChatMessage(sender, makeTradeListEntry(trade.getTradeInfo()));
            }
        }
        
        private static String makeTradeListEntry(final ITradeStationInfo info) {
            final TextFormatting formatting = info.getState().isOk() ? TextFormatting.GREEN : TextFormatting.RED;
            String tradegood = "[ ? ]";
            if (!info.getTradegood().func_190926_b()) {
                tradegood = info.getTradegood().func_190916_E() + "x" + info.getTradegood().func_82833_r();
            }
            String demand = "[ ? ]";
            if (!info.getRequired().isEmpty()) {
                demand = "";
                for (final ItemStack dmd : info.getRequired()) {
                    demand = StringUtil.append(", ", demand, dmd.func_190916_E() + "x" + dmd.func_82833_r());
                }
            }
            return String.format("%s%-12s | %-20s | %s", formatting, info.getAddress().getName(), tradegood, demand);
        }
    }
    
    public static class CommandMailVirtualize extends SubCommand
    {
        public CommandMailVirtualize() {
            super("virtualize");
            this.addAlias("virt");
            this.setPermLevel(PermLevel.ADMIN);
        }
        
        @Override
        public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            if (args.length != 1) {
                CommandHelpers.throwWrongUsage(sender, this);
            }
            final World world = sender.func_130014_f_();
            final MailAddress address = new MailAddress(args[0]);
            final ITradeStation trade = PostManager.postRegistry.getTradeStation(world, address);
            if (trade == null) {
                final Style red = new Style();
                red.func_150238_a(TextFormatting.RED);
                CommandHelpers.sendLocalizedChatMessage(sender, red, "for.chat.command.forestry.mail.virtualize.no_tradestation", args[0]);
                return;
            }
            trade.setVirtual(!trade.isVirtual());
            final Style green = new Style();
            green.func_150238_a(TextFormatting.GREEN);
            CommandHelpers.sendLocalizedChatMessage(sender, green, "for.chat.command.forestry.mail.virtualize.set", trade.getAddress().getName(), trade.isVirtual());
        }
    }
}
