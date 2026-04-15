// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandTimeToTicks extends CommandBase
{
    public String func_71517_b() {
        return "hc_timetoticks";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Use /hc_timetoticks <time:string> (time example: 1t1s1m1h1d1M1y - 1 tick and 1 second and 1 minute and 1 hour and 1 day and 1 month and 1 year)";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        sender.func_145747_a((ITextComponent)new TextComponentString("In ticks: " + fancyFormat(formatTimeToTicksWithCommandException(args[0]))));
    }
    
    public static long formatTimeToTicksWithCommandException(final String time) throws CommandException {
        try {
            return formatTimeToTicks(time);
        }
        catch (final RuntimeException e) {
            throw new CommandException(e.getMessage(), new Object[0]);
        }
    }
    
    public static String fancyFormat(final long num) {
        final String n0 = num + "";
        String n2 = "";
        final char splitter = '\t';
        for (int i = n0.length() - 1; i >= 0; --i) {
            n2 = n0.charAt(i) + n2;
            if ((n0.length() - i) % 3 == 0) {
                n2 = splitter + n2;
            }
        }
        while (n2.startsWith(splitter + "")) {
            n2 = n2.substring(1);
        }
        while (n2.endsWith(splitter + "")) {
            n2 = n2.substring(0, n2.length() - 1);
        }
        return n2;
    }
    
    public static long formatTimeToTicks(final String time) {
        long ticksElapsed = 0L;
        int last = 0;
        final char[] arr = time.toCharArray();
        for (int i = 0; i < arr.length; ++i) {
            if (arr[i] < '0' || arr[i] > '9') {
                if (arr[i] != '-') {
                    if (arr[i] == 't') {
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last));
                        }
                        catch (final Throwable t) {}
                        last = i + 1;
                    }
                    else if (arr[i] == 's') {
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last)) * 20L;
                        }
                        catch (final Throwable t2) {}
                        last = i + 1;
                    }
                    else if (arr[i] == 'm') {
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last)) * 20L * 60L;
                        }
                        catch (final Throwable t3) {}
                        last = i + 1;
                    }
                    else if (arr[i] == 'h') {
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last)) * 20L * 60L * 60L;
                        }
                        catch (final Throwable t4) {}
                        last = i + 1;
                    }
                    else if (arr[i] == 'd') {
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last)) * 20L * 60L * 60L * 24L;
                        }
                        catch (final Throwable t5) {}
                        last = i + 1;
                    }
                    else if (arr[i] == 'M') {
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last)) * 20L * 60L * 60L * 24L * 30L;
                        }
                        catch (final Throwable t6) {}
                        last = i + 1;
                    }
                    else {
                        if (arr[i] != 'y') {
                            throw new RuntimeException("Undefined time unit: " + arr[i]);
                        }
                        try {
                            ticksElapsed += Integer.parseInt(new String(arr, last, i - last)) * 20L * 60L * 60L * 24L * 30L * 365L;
                        }
                        catch (final Throwable t7) {}
                        last = i + 1;
                    }
                }
            }
        }
        return ticksElapsed;
    }
}
