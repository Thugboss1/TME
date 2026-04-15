// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommand;
import net.minecraft.command.CommandBase;

public abstract class CmdBase extends CommandBase implements ICommandWithParent
{
    private final String name;
    public final Level level;
    private ICommand parent;
    
    public CmdBase(final String n, final Level l) {
        this.name = n;
        this.level = l;
    }
    
    public final String func_71517_b() {
        return this.name;
    }
    
    public int func_82362_a() {
        return this.level.requiredPermissionLevel;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return this.level.permissionChecker.checkPermission(server, sender, (ICommand)this);
    }
    
    public void checkArgs(final ICommandSender sender, final String[] args, final int i) throws CommandException {
        if (args.length < i) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 0) {
            return Collections.emptyList();
        }
        if (this.func_82358_a(args, args.length - 1)) {
            return func_71530_a(args, server.func_71213_z());
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public ICommand getParent() {
        return this.parent;
    }
    
    public void setParent(@Nullable final ICommand c) {
        this.parent = c;
    }
    
    public static class Level
    {
        public static final Level ALL;
        public static final Level OP_OR_SP;
        public static final Level OP;
        public static final Level STRONG_OP_OR_SP;
        public static final Level STRONG_OP;
        public static final Level SERVER;
        public final int requiredPermissionLevel;
        public final PermissionChecker permissionChecker;
        
        public Level(final int l, final PermissionChecker p) {
            this.requiredPermissionLevel = l;
            this.permissionChecker = p;
        }
        
        static {
            ALL = new Level(0, (server, sender, command) -> true);
            OP_OR_SP = new Level(2, (server, sender, command) -> server.func_71264_H() || sender.func_70003_b(2, command.func_71517_b()));
            OP = new Level(2, (server, sender, command) -> sender.func_70003_b(2, command.func_71517_b()));
            STRONG_OP_OR_SP = new Level(4, (server, sender, command) -> server.func_71264_H() || sender.func_70003_b(4, command.func_71517_b()));
            STRONG_OP = new Level(4, (server, sender, command) -> sender.func_70003_b(4, command.func_71517_b()));
            SERVER = new Level(4, (server, sender, command) -> sender instanceof MinecraftServer);
        }
        
        public interface PermissionChecker
        {
            boolean checkPermission(final MinecraftServer p0, final ICommandSender p1, final ICommand p2);
        }
    }
}
