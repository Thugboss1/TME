// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import net.minecraft.command.CommandBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.command.CommandException;
import java.util.List;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.monster.EntityGhast;
import java.util.ArrayList;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.EntityLivingBase;
import java.util.LinkedHashMap;
import java.util.Map;
import noppes.npcs.api.CommandNoppesBase;

public class CmdSlay extends CommandNoppesBase
{
    public Map<String, Class<?>> SlayMap;
    
    public CmdSlay() {
        (this.SlayMap = new LinkedHashMap<String, Class<?>>()).clear();
        this.SlayMap.put("all", EntityLivingBase.class);
        this.SlayMap.put("mobs", EntityMob.class);
        this.SlayMap.put("animals", EntityAnimal.class);
        this.SlayMap.put("items", EntityItem.class);
        this.SlayMap.put("xporbs", EntityXPOrb.class);
        this.SlayMap.put("npcs", EntityNPCInterface.class);
        for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
            final String name = ent.getName();
            final Class<? extends Entity> cls = ent.getEntityClass();
            if (EntityNPCInterface.class.isAssignableFrom(cls)) {
                continue;
            }
            if (!EntityLivingBase.class.isAssignableFrom(cls)) {
                continue;
            }
            this.SlayMap.put(name.toLowerCase(), cls);
        }
        this.SlayMap.remove("monster");
        this.SlayMap.remove("mob");
    }
    
    public String func_71517_b() {
        return "slay";
    }
    
    @Override
    public String getDescription() {
        return "Kills given entity within range. Also has all, mobs, animal options. Can have multiple types";
    }
    
    @Override
    public String getUsage() {
        return "<type>.. [range]";
    }
    
    @Override
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final ArrayList<Class<?>> toDelete = new ArrayList<Class<?>>();
        boolean deleteNPCs = false;
        for (String delete : args) {
            delete = delete.toLowerCase();
            final Class<?> cls = this.SlayMap.get(delete);
            if (cls != null) {
                toDelete.add(cls);
            }
            if (delete.equals("mobs")) {
                toDelete.add(EntityGhast.class);
                toDelete.add(EntityDragon.class);
            }
            if (delete.equals("npcs")) {
                deleteNPCs = true;
            }
        }
        int count = 0;
        int range = 120;
        try {
            range = Integer.parseInt(args[args.length - 1]);
        }
        catch (final NumberFormatException ex) {}
        final AxisAlignedBB box = new AxisAlignedBB(sender.func_180425_c(), sender.func_180425_c().func_177982_a(1, 1, 1)).func_72314_b((double)range, (double)range, (double)range);
        List<? extends Entity> list = sender.func_130014_f_().func_72872_a((Class)EntityLivingBase.class, box);
        for (final Entity entity : list) {
            if (entity instanceof EntityPlayer) {
                continue;
            }
            if (entity instanceof EntityTameable && ((EntityTameable)entity).func_70909_n()) {
                continue;
            }
            if (entity instanceof EntityNPCInterface && !deleteNPCs) {
                continue;
            }
            if (!this.delete(entity, toDelete)) {
                continue;
            }
            ++count;
        }
        if (toDelete.contains(EntityXPOrb.class)) {
            list = sender.func_130014_f_().func_72872_a((Class)EntityXPOrb.class, box);
            for (final Entity entity : list) {
                entity.field_70128_L = true;
                ++count;
            }
        }
        if (toDelete.contains(EntityItem.class)) {
            list = sender.func_130014_f_().func_72872_a((Class)EntityItem.class, box);
            for (final Entity entity : list) {
                entity.field_70128_L = true;
                ++count;
            }
        }
        sender.func_145747_a((ITextComponent)new TextComponentTranslation(count + " entities deleted", new Object[0]));
    }
    
    private boolean delete(final Entity entity, final ArrayList<Class<?>> toDelete) {
        for (final Class<?> delete : toDelete) {
            if (delete == EntityAnimal.class && entity instanceof EntityHorse) {
                continue;
            }
            if (delete.isAssignableFrom(entity.getClass())) {
                return entity.field_70128_L = true;
            }
        }
        return false;
    }
    
    public List func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
        return CommandBase.func_71530_a(args, (String[])this.SlayMap.keySet().toArray(new String[this.SlayMap.size()]));
    }
}
