// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import net.minecraft.command.CommandException;
import java.io.File;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.zeitheron.hammercore.cfg.tickslip.TickSlipConfig;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandReloadTickRates extends CommandBase
{
    public String func_71517_b() {
        return "hc_reload_tick_rates";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Used to reload tick rates configs in HammerCore";
    }
    
    public int func_82362_a() {
        return 4;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        sender.func_145747_a((ITextComponent)new TextComponentString("Reloading server " + TickSlipConfig.ioFile.getName() + "...."));
        TickSlipConfig.reload(null);
        sender.func_145747_a((ITextComponent)new TextComponentString("Done!"));
    }
}
