// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.commands;

import java.util.Iterator;
import mcp.mobius.waila.api.IWailaEntityProvider;
import mcp.mobius.waila.api.IWailaDataProvider;
import java.util.ArrayList;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import net.minecraft.command.CommandException;
import mcp.mobius.waila.Waila;
import java.io.FileWriter;
import java.io.File;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandDumpHandlers extends CommandBase
{
    public String func_71517_b() {
        return "dumphandlers";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/dumphandlers";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        try {
            final File dumpFile = new File("WailaHandlerDump.md");
            if (dumpFile.exists()) {
                dumpFile.delete();
            }
            final FileWriter writer = new FileWriter(dumpFile);
            writer.write(getHandlerDump());
            writer.close();
            Waila.LOGGER.info("Printed handler dump to {}", (Object)dumpFile.getAbsolutePath());
        }
        catch (final Exception e) {
            Waila.LOGGER.error("Error dumping handlers to file. Falling back to log.");
            Waila.LOGGER.error("\n" + getHandlerDump());
        }
    }
    
    public int func_82362_a() {
        return 3;
    }
    
    public static String getHandlerDump() {
        String toPrint = "# Waila Handler Dump\n\n";
        toPrint += "### HEAD BLOCK PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().headBlockProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaDataProvider provider : ModuleRegistrar.instance().headBlockProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### BODY BLOCK PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().bodyBlockProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaDataProvider provider : ModuleRegistrar.instance().bodyBlockProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### TAIL BLOCK PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().tailBlockProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaDataProvider provider : ModuleRegistrar.instance().tailBlockProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### STACK BLOCK PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().stackBlockProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaDataProvider provider : ModuleRegistrar.instance().stackBlockProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### HEAD ENTITY PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().headEntityProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaEntityProvider provider2 : ModuleRegistrar.instance().headEntityProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider2.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### BODY ENTITY PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().bodyEntityProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaEntityProvider provider2 : ModuleRegistrar.instance().bodyEntityProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider2.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### TAIL ENTITY PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().tailEntityProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaEntityProvider provider2 : ModuleRegistrar.instance().tailEntityProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider2.getClass().getName());
            }
            toPrint += "\n";
        }
        toPrint += "\n\n### STACK ENTITY PROVIDERS\n";
        for (final Class clazz : ModuleRegistrar.instance().overrideEntityProviders.keySet()) {
            toPrint += String.format("* %s\n", clazz.getName());
            for (final IWailaEntityProvider provider2 : ModuleRegistrar.instance().overrideEntityProviders.get(clazz)) {
                toPrint += String.format("  * %s\n", provider2.getClass().getName());
            }
            toPrint += "\n";
        }
        return toPrint;
    }
}
