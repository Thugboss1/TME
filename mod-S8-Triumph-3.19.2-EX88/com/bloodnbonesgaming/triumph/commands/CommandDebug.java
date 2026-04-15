// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.commands;

import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;

public class CommandDebug extends CommandBase
{
    final List<String> aliases;
    
    public CommandDebug() {
        this.aliases = new ArrayList<String>();
    }
    
    public int compareTo(final ICommand arg0) {
        return 0;
    }
    
    public String func_71517_b() {
        return "debug";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Use /triumph debug";
    }
    
    public List<String> func_71514_a() {
        return this.aliases;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP player = (EntityPlayerMP)sender;
        for (final Map.Entry<PlayerAdvancements, InventoryChangeTrigger.Listeners> entry : CriteriaTriggers.field_192125_e.field_192210_b.entrySet()) {
            if (entry.getKey().field_192762_j.func_110124_au().equals(player.func_110124_au())) {
                String string = "";
                for (final ICriterionTrigger.Listener<InventoryChangeTrigger.Instance> listener : entry.getValue().field_192491_b) {
                    if (string.isEmpty()) {
                        string = listener.field_192161_b.func_192067_g() + " " + listener.field_192162_c;
                    }
                    else {
                        string = string.concat(System.lineSeparator() + listener.field_192161_b.func_192067_g() + " " + listener.field_192162_c);
                    }
                }
                sender.func_145747_a(new TextComponentString(string).func_150255_a(new Style().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/clipboard " + string))));
                sender.func_145747_a(new TextComponentString("[Copied To Clipboard]").func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
                return;
            }
        }
        throw new CommandException("Found no listeners for player.", new Object[0]);
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        return null;
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public int func_82362_a() {
        return 3;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return sender.func_70003_b(this.func_82362_a(), this.func_71517_b());
    }
}
