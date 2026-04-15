// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import net.minecraft.command.CommandException;
import java.util.Iterator;
import java.util.List;
import noppes.npcs.controllers.data.MarkData;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdMark extends CommandNoppesBase
{
    public String func_71517_b() {
        return "mark";
    }
    
    @Override
    public String getDescription() {
        return "Mark operations";
    }
    
    @SubCommand(desc = "Set mark (warning overrides existing marks)", usage = "<@e> <type> [color]")
    public void set(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final List<Entity> list = func_184890_c(server, sender, args[0]);
        int type = 0;
        try {
            type = Integer.parseInt(args[1]);
        }
        catch (final Exception ex) {}
        int color = 16777215;
        if (args.length > 2) {
            try {
                color = Integer.parseInt(args[2], 16);
            }
            catch (final Exception ex2) {}
        }
        for (final Entity e : list) {
            if (!(e instanceof EntityLivingBase)) {
                continue;
            }
            final MarkData data = MarkData.get((EntityLivingBase)e);
            data.marks.clear();
            data.addMark(type, color);
        }
    }
    
    @SubCommand(desc = "Clear mark", usage = "<@e>")
    public void clear(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final List<Entity> list = func_184890_c(server, sender, args[0]);
        for (final Entity e : list) {
            if (!(e instanceof EntityLivingBase)) {
                continue;
            }
            final MarkData data = MarkData.get((EntityLivingBase)e);
            data.marks.clear();
            data.syncClients();
        }
    }
}
