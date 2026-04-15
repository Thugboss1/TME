// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import net.minecraft.world.WorldServer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.schematics.SchematicWrapper;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import noppes.npcs.controllers.SchematicController;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdSchematics extends CommandNoppesBase
{
    public String func_71517_b() {
        return "schema";
    }
    
    @Override
    public String getDescription() {
        return "Schematic operation";
    }
    
    @SubCommand(desc = "Build the schematic", usage = "<name> [rotation] [[world:]x,y,z]]", permission = 4)
    public void build(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String name = args[0];
        final SchematicWrapper schem = SchematicController.Instance.load(name);
        if (schem == null) {
            throw new CommandException("Unknown schematic: " + name, new Object[0]);
        }
        this.sendMessage(sender, "width: " + schem.schema.getWidth() + ", length: " + schem.schema.getLength() + ", height: " + schem.schema.getHeight(), new Object[0]);
        BlockPos pos = sender.func_180425_c();
        World world = sender.func_130014_f_();
        int rotation = 0;
        if (args.length > 1) {
            try {
                rotation = Integer.parseInt(args[1]);
            }
            catch (final NumberFormatException ex) {}
        }
        if (args.length > 2) {
            String location = args[2];
            if (location.contains(":")) {
                final String[] par = location.split(":");
                location = par[1];
                world = this.getWorld(server, par[0]);
                if (world == null) {
                    throw new CommandException("'%s' is an unknown world", new Object[] { par[0] });
                }
            }
            if (location.contains(",")) {
                final String[] par = location.split(",");
                if (par.length != 3) {
                    throw new CommandException("Location should be x,y,z", new Object[0]);
                }
                try {
                    pos = CommandBase.func_175757_a(sender, par, 0, false);
                }
                catch (final NumberInvalidException e) {
                    throw new CommandException("Location should be in numbers", new Object[0]);
                }
            }
        }
        if (pos.func_177958_n() == 0 && pos.func_177956_o() == 0 && pos.func_177952_p() == 0) {
            throw new CommandException("Location needed", new Object[0]);
        }
        schem.init(pos, world, rotation);
        SchematicController.Instance.build(schem, sender);
    }
    
    @SubCommand(desc = "Stops the current build", permission = 4)
    public void stop(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        SchematicController.Instance.stop(sender);
    }
    
    @SubCommand(desc = "Gives info about the current build", permission = 4)
    public void info(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        SchematicController.Instance.info(sender);
    }
    
    @SubCommand(desc = "Lists available schematics", permission = 4)
    public void list(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final List<String> list = SchematicController.Instance.list();
        if (list.isEmpty()) {
            throw new CommandException("No available schematics", new Object[0]);
        }
        String s = "";
        for (final String file : list) {
            s = s + file + ", ";
        }
        this.sendMessage(sender, s, new Object[0]);
    }
    
    public List func_184883_a(final MinecraftServer server, final ICommandSender par1, final String[] args, final BlockPos pos) {
        if (args[0].equalsIgnoreCase("build") && args.length == 2) {
            final List<String> list = SchematicController.Instance.list();
            return CommandBase.func_71530_a(args, (String[])list.toArray(new String[list.size()]));
        }
        return null;
    }
    
    public World getWorld(final MinecraftServer server, final String t) {
        final WorldServer[] field_71305_c;
        final WorldServer[] ws = field_71305_c = server.field_71305_c;
        for (final WorldServer w : field_71305_c) {
            if (w != null && (w.field_73011_w.getDimension() + "").equalsIgnoreCase(t)) {
                return (World)w;
            }
        }
        return null;
    }
}
