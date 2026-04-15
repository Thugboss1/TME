// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command.argument;

import java.util.Collection;
import net.minecraft.item.Item;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public enum ArgumentParsers implements IArgumentParser
{
    INTEGER {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return CommandBase.func_175755_a(argument);
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return Collections.emptyList();
        }
    }, 
    BOOLEAN {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return CommandBase.func_180527_d(argument);
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return CommandBase.func_71530_a(args, new String[] { "true", "false" });
        }
    }, 
    STRING {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return argument;
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return Collections.emptyList();
        }
    }, 
    FLOAT {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return (float)CommandBase.func_175765_c(argument);
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return Collections.emptyList();
        }
    }, 
    DOUBLE {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return CommandBase.func_175765_c(argument);
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return Collections.emptyList();
        }
    }, 
    PLAYER {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return CommandBase.func_184888_a(server, sender, argument);
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return CommandBase.func_71530_a(args, server.func_71213_z());
        }
    }, 
    ITEM_STACK {
        @Override
        public Object parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) throws CommandException {
            return new ItemStack(CommandBase.func_147179_f(sender, argument));
        }
        
        @Override
        public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
            return CommandBase.func_175762_a(args, (Collection)Item.field_150901_e.func_148742_b());
        }
    };
    
    public static <T> IArgumentParser<T> getBuiltinParser(final Class<T> type) {
        if (Integer.class.isAssignableFrom(type) || Integer.TYPE.isAssignableFrom(type)) {
            return ArgumentParsers.INTEGER;
        }
        if (Boolean.class.isAssignableFrom(type) || Boolean.TYPE.isAssignableFrom(type)) {
            return ArgumentParsers.BOOLEAN;
        }
        if (String.class.isAssignableFrom(type)) {
            return ArgumentParsers.STRING;
        }
        if (Float.class.isAssignableFrom(type) || Float.TYPE.isAssignableFrom(type)) {
            return ArgumentParsers.FLOAT;
        }
        if (Double.class.isAssignableFrom(type) || Double.TYPE.isAssignableFrom(type)) {
            return ArgumentParsers.DOUBLE;
        }
        if (EntityPlayer.class.isAssignableFrom(type)) {
            return ArgumentParsers.PLAYER;
        }
        if (ItemStack.class.isAssignableFrom(type)) {
            return ArgumentParsers.ITEM_STACK;
        }
        return null;
    }
}
