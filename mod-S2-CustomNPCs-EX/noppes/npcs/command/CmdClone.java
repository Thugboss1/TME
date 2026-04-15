// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.WorldServer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.EntityList;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import java.util.Iterator;
import java.util.List;
import noppes.npcs.controllers.ServerCloneController;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdClone extends CommandNoppesBase
{
    public String func_71517_b() {
        return "clone";
    }
    
    @Override
    public String getDescription() {
        return "Clone operation (server side)";
    }
    
    @SubCommand(desc = "Add NPC(s) to clone storage", usage = "<npc> <tab> [clonedname]", permission = 4)
    public void add(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        int tab = 0;
        try {
            tab = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex) {}
        final List<EntityNPCInterface> list = this.getEntities((Class<? extends EntityNPCInterface>)EntityNPCInterface.class, sender.func_130014_f_(), sender.func_180425_c(), 80);
        for (final EntityNPCInterface npc : list) {
            if (npc.display.getName().equalsIgnoreCase(args[0])) {
                String name = npc.display.getName();
                if (args.length > 2) {
                    name = args[2];
                }
                final NBTTagCompound compound = new NBTTagCompound();
                if (!npc.func_184198_c(compound)) {
                    return;
                }
                ServerCloneController.Instance.addClone(compound, name, tab);
            }
        }
    }
    
    @SubCommand(desc = "List NPC from clone storage", usage = "<tab>", permission = 2)
    public void list(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        this.sendMessage(sender, "--- Stored NPCs --- (server side)", new Object[0]);
        int tab = 0;
        try {
            tab = Integer.parseInt(args[0]);
        }
        catch (final NumberFormatException ex) {}
        for (final String name : ServerCloneController.Instance.getClones(tab)) {
            this.sendMessage(sender, name, new Object[0]);
        }
        this.sendMessage(sender, "------------------------------------", new Object[0]);
    }
    
    @SubCommand(desc = "Remove NPC from clone storage", usage = "<name> <tab>", permission = 4)
    public void del(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String nametodel = args[0];
        int tab = 0;
        try {
            tab = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex) {}
        boolean deleted = false;
        for (final String name : ServerCloneController.Instance.getClones(tab)) {
            if (nametodel.equalsIgnoreCase(name)) {
                ServerCloneController.Instance.removeClone(name, tab);
                deleted = true;
                break;
            }
        }
        if (!ServerCloneController.Instance.removeClone(nametodel, tab)) {
            throw new CommandException("Npc '%s' wasn't found", new Object[] { nametodel });
        }
    }
    
    @SubCommand(desc = "Spawn cloned NPC", usage = "<name> <tab> [[world:]x,y,z]] [newname]", permission = 2)
    public void spawn(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String name = args[0].replaceAll("%", " ");
        int tab = 0;
        try {
            tab = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex) {}
        String newname = null;
        final NBTTagCompound compound = ServerCloneController.Instance.getCloneData(sender, name, tab);
        if (compound == null) {
            throw new CommandException("Unknown npc", new Object[0]);
        }
        World world = sender.func_130014_f_();
        BlockPos pos = sender.func_180425_c();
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
                    throw new CommandException("Location need be x,y,z", new Object[0]);
                }
                try {
                    pos = CommandBase.func_175757_a(sender, par, 0, false);
                }
                catch (final NumberInvalidException e) {
                    throw new CommandException("Location should be in numbers", new Object[0]);
                }
                if (args.length > 3) {
                    newname = args[3];
                }
            }
            else {
                newname = location;
            }
        }
        if (pos.func_177958_n() == 0 && pos.func_177956_o() == 0 && pos.func_177952_p() == 0) {
            throw new CommandException("Location needed", new Object[0]);
        }
        final Entity entity = EntityList.func_75615_a(compound, world);
        entity.func_70107_b(pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5);
        if (entity instanceof EntityNPCInterface) {
            final EntityNPCInterface npc = (EntityNPCInterface)entity;
            npc.ais.setStartPos(pos);
            if (newname != null && !newname.isEmpty()) {
                npc.display.setName(newname.replaceAll("%", " "));
            }
        }
        world.func_72838_d(entity);
    }
    
    @SubCommand(desc = "Spawn multiple cloned NPC in a grid", usage = "<name> <tab> <lenght> <width> [[world:]x,y,z]] [newname]", permission = 2)
    public boolean grid(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String name = args[0].replaceAll("%", " ");
        int tab = 0;
        try {
            tab = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex2) {}
        int width;
        int height;
        try {
            width = Integer.parseInt(args[2]);
            height = Integer.parseInt(args[3]);
        }
        catch (final NumberFormatException ex) {
            throw new CommandException("lenght or width wasnt a number", new Object[0]);
        }
        String newname = null;
        final NBTTagCompound compound = ServerCloneController.Instance.getCloneData(sender, name, tab);
        if (compound == null) {
            throw new CommandException("Unknown npc", new Object[0]);
        }
        World world = sender.func_130014_f_();
        BlockPos curpos = sender.func_180425_c();
        if (args.length > 4) {
            String location = args[4];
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
                    throw new CommandException("Location need be x,y,z", new Object[0]);
                }
                try {
                    curpos = CommandBase.func_175757_a(sender, par, 0, false);
                }
                catch (final NumberInvalidException e) {
                    throw new CommandException("Location should be in numbers", new Object[0]);
                }
                if (args.length > 5) {
                    newname = args[5];
                }
            }
            else {
                newname = location;
            }
        }
        if (curpos.func_177958_n() == 0 && curpos.func_177956_o() == 0 && curpos.func_177952_p() == 0) {
            throw new CommandException("Location needed", new Object[0]);
        }
        for (int x = 0; x < width; ++x) {
            for (int z = 0; z < height; ++z) {
                BlockPos npcpos = curpos.func_177982_a(x, -2, z);
                for (int y = 0; y < 10; ++y) {
                    final BlockPos pos = npcpos.func_177981_b(y);
                    final BlockPos pos2 = pos.func_177984_a();
                    final IBlockState b = world.func_180495_p(pos);
                    final IBlockState b2 = world.func_180495_p(pos2);
                    if (b.func_191058_s() && !b2.func_191058_s()) {
                        npcpos = pos;
                        break;
                    }
                }
                final Entity entity = EntityList.func_75615_a(compound, world);
                entity.func_70107_b(npcpos.func_177958_n() + 0.5, (double)(npcpos.func_177956_o() + 1), npcpos.func_177952_p() + 0.5);
                if (entity instanceof EntityNPCInterface) {
                    final EntityNPCInterface npc = (EntityNPCInterface)entity;
                    npc.ais.setStartPos(npcpos);
                    if (newname != null && !newname.isEmpty()) {
                        npc.display.setName(newname.replaceAll("%", " "));
                    }
                }
                world.func_72838_d(entity);
            }
        }
        return true;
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
    
    public <T extends Entity> List<T> getEntities(final Class<? extends T> cls, final World world, final BlockPos pos, final int range) {
        return world.func_72872_a((Class)cls, new AxisAlignedBB(pos, pos.func_177982_a(1, 1, 1)).func_72314_b((double)range, (double)range, (double)range));
    }
}
