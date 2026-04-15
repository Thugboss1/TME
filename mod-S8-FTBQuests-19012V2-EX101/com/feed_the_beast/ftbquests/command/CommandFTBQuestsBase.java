// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.command;

import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public abstract class CommandFTBQuestsBase extends CommandBase
{
    public String func_71518_a(final ICommandSender sender) {
        return "commands.ftbquests." + this.func_71517_b() + ".usage";
    }
    
    public int func_82362_a() {
        return 2;
    }
}
