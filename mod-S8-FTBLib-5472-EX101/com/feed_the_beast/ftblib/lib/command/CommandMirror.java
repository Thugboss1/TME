// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;
import net.minecraft.command.CommandBase;

public class CommandMirror extends CommandBase
{
    public final ICommand mirrored;
    
    public CommandMirror(final ICommand c) {
        this.mirrored = c;
    }
    
    public String func_71517_b() {
        return this.mirrored.func_71517_b();
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return this.mirrored.func_71518_a(sender);
    }
    
    public List<String> func_71514_a() {
        return this.mirrored.func_71514_a();
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        this.mirrored.func_184881_a(server, sender, args);
    }
    
    public int func_82362_a() {
        return (this.mirrored instanceof CommandBase) ? ((CommandBase)this.mirrored).func_82362_a() : 4;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return this.mirrored.func_184882_a(server, sender);
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        return this.mirrored.func_184883_a(server, sender, args, pos);
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return this.mirrored.func_82358_a(args, index);
    }
    
    public int compareTo(final ICommand o) {
        return this.func_71517_b().compareTo(o.func_71517_b());
    }
}
