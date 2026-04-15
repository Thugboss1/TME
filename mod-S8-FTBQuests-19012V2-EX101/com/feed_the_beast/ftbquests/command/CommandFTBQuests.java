// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.command;

import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class CommandFTBQuests extends CommandTreeBase
{
    public CommandFTBQuests() {
        this.addSubcommand((ICommand)new CommandEditingMode());
        this.addSubcommand((ICommand)new CommandChangeProgress());
        this.addSubcommand((ICommand)new CommandImportRewardsFromChest());
        this.addSubcommand((ICommand)new CommandExportRewardsToChest());
        this.addSubcommand((ICommand)new CommandGenerateItemChapter());
    }
    
    public String func_71517_b() {
        return "ftbquests";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "commands.ftbquests.usage";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
}
