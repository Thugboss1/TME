// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import net.minecraft.world.World;
import java.io.OutputStream;
import java.io.FileOutputStream;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.schematics.Blueprint;
import net.minecraft.nbt.NBTTagCompound;
import java.io.InputStream;
import java.io.IOException;
import noppes.npcs.LogWriter;
import noppes.npcs.schematics.Schematic;
import noppes.npcs.schematics.ISchematic;
import noppes.npcs.schematics.BlueprintUtil;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import noppes.npcs.CustomNpcs;
import java.io.File;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.command.ICommandSender;
import noppes.npcs.schematics.SchematicWrapper;

public class SchematicController
{
    public static SchematicController Instance;
    private SchematicWrapper building;
    private ICommandSender buildStarter;
    private int buildingPercentage;
    public List<String> included;
    
    public SchematicController() {
        this.building = null;
        this.buildStarter = null;
        this.buildingPercentage = 0;
        this.included = Arrays.asList("archery_range.schematic", "bakery.schematic", "barn.schematic", "building_site.schematic", "chapel.schematic", "church.schematic", "gate.schematic", "glassworks.schematic", "guard_Tower.schematic", "guild_house.schematic", "house.schematic", "house_small.schematic", "inn.schematic", "library.schematic", "lighthouse.schematic", "mill.schematic", "observatory.schematic", "ship.schematic", "shop.schematic", "stall.schematic", "stall2.schematic", "stall3.schematic", "tier_house1.schematic", "tier_house2.schematic", "tier_house3.schematic", "tower.schematic", "wall.schematic", "wall_corner.schematic");
    }
    
    public List<String> list() {
        final List<String> list = new ArrayList<String>();
        list.addAll(this.included);
        for (final File file : this.getDir().listFiles()) {
            final String name = file.getName();
            if (name.toLowerCase().endsWith(".schematic") || name.toLowerCase().endsWith(".blueprint")) {
                list.add(name);
            }
        }
        Collections.sort(list);
        return list;
    }
    
    public File getDir() {
        final File dir = new File(CustomNpcs.getWorldSaveDirectory(), "schematics");
        if (!dir.exists()) {
            dir.mkdir();
        }
        return dir;
    }
    
    public void info(final ICommandSender sender) {
        if (this.building == null) {
            this.sendMessage(sender, "Nothing is being build");
        }
        else {
            this.sendMessage(sender, "Already building: " + this.building.schema.getName() + " - " + this.building.getPercentage() + "%");
            if (this.buildStarter != null) {
                this.sendMessage(sender, "Build started by: " + this.buildStarter.func_70005_c_());
            }
        }
    }
    
    private void sendMessage(final ICommandSender sender, final String message) {
        if (sender == null) {
            return;
        }
        sender.func_145747_a((ITextComponent)new TextComponentString(message));
    }
    
    public void stop(final ICommandSender sender) {
        if (this.building == null || !this.building.isBuilding) {
            this.sendMessage(sender, "Not building");
        }
        else {
            this.sendMessage(sender, "Stopped building: " + this.building.schema.getName());
            this.building = null;
        }
    }
    
    public void build(final SchematicWrapper schem, final ICommandSender sender) {
        if (this.building != null && this.building.isBuilding) {
            this.info(sender);
            return;
        }
        this.buildingPercentage = 0;
        this.building = schem;
        this.building.isBuilding = true;
        this.buildStarter = sender;
    }
    
    public void updateBuilding() {
        if (this.building == null) {
            return;
        }
        this.building.build();
        if (this.buildStarter != null && this.building.getPercentage() - this.buildingPercentage >= 10) {
            this.sendMessage(this.buildStarter, "Building at " + this.building.getPercentage() + "%");
            this.buildingPercentage = this.building.getPercentage();
        }
        if (!this.building.isBuilding) {
            if (this.buildStarter != null) {
                this.sendMessage(this.buildStarter, "Building finished");
            }
            this.building = null;
        }
    }
    
    public SchematicWrapper load(final String name) {
        InputStream stream = null;
        if (this.included.contains(name)) {
            stream = MinecraftServer.class.getResourceAsStream("/assets/customnpcs/schematics/" + name);
        }
        if (stream == null) {
            final File file = new File(this.getDir(), name);
            if (!file.exists()) {
                return null;
            }
            try {
                stream = new FileInputStream(file);
            }
            catch (final FileNotFoundException e) {
                return null;
            }
        }
        try {
            final NBTTagCompound compound = CompressedStreamTools.func_74796_a(stream);
            stream.close();
            if (name.toLowerCase().endsWith(".blueprint")) {
                final Blueprint bp = BlueprintUtil.readBlueprintFromNBT(compound);
                bp.setName(name);
                return new SchematicWrapper(bp);
            }
            final Schematic schema = new Schematic(name);
            schema.load(compound);
            return new SchematicWrapper(schema);
        }
        catch (final IOException e2) {
            LogWriter.except(e2);
            return null;
        }
    }
    
    public void save(final ICommandSender sender, String name, final int type, final BlockPos pos, final short height, final short width, final short length) {
        name = name.replace(" ", "_");
        if (this.included.contains(name)) {
            return;
        }
        final World world = sender.func_130014_f_();
        File file = null;
        ISchematic schema = null;
        if (type == 0) {
            file = new File(this.getDir(), name + ".schematic");
            schema = Schematic.Create(world, name, pos, height, width, length);
        }
        else if (type == 1) {
            file = new File(this.getDir(), name + ".blueprint");
            schema = BlueprintUtil.createBlueprint(world, pos, width, length, height);
        }
        NoppesUtilServer.NotifyOPs("Schematic " + name + " succesfully created", new Object[0]);
        try {
            CompressedStreamTools.func_74799_a(schema.getNBT(), (OutputStream)new FileOutputStream(file));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        SchematicController.Instance = new SchematicController();
    }
}
