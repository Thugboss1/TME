// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraftforge.server.permission.DefaultPermissionLevel;
import java.util.List;
import java.util.Collections;
import org.apache.logging.log4j.LogManager;

public class CustomNpcsPermissions
{
    public static final Permission NPC_DELETE;
    public static final Permission NPC_CREATE;
    public static final Permission NPC_GUI;
    public static final Permission NPC_FREEZE;
    public static final Permission NPC_RESET;
    public static final Permission NPC_AI;
    public static final Permission NPC_ADVANCED;
    public static final Permission NPC_DISPLAY;
    public static final Permission NPC_INVENTORY;
    public static final Permission NPC_STATS;
    public static final Permission NPC_CLONE;
    public static final Permission GLOBAL_LINKED;
    public static final Permission GLOBAL_PLAYERDATA;
    public static final Permission GLOBAL_BANK;
    public static final Permission GLOBAL_DIALOG;
    public static final Permission GLOBAL_QUEST;
    public static final Permission GLOBAL_FACTION;
    public static final Permission GLOBAL_TRANSPORT;
    public static final Permission GLOBAL_RECIPE;
    public static final Permission GLOBAL_NATURALSPAWN;
    public static final Permission SPAWNER_MOB;
    public static final Permission SPAWNER_CREATE;
    public static final Permission TOOL_MOUNTER;
    public static final Permission TOOL_PATHER;
    public static final Permission TOOL_SCRIPTER;
    public static final Permission TOOL_NBTBOOK;
    public static final Permission EDIT_VILLAGER;
    public static final Permission EDIT_BLOCKS;
    public static final Permission SOULSTONE_ALL;
    public static final Permission SCENES;
    public static CustomNpcsPermissions Instance;
    
    public CustomNpcsPermissions() {
        CustomNpcsPermissions.Instance = this;
        if (!CustomNpcs.DisablePermissions) {
            LogManager.getLogger((Class)CustomNpcs.class).info("CustomNPC Permissions available:");
            Collections.sort((List<Object>)Permission.permissions, (o1, o2) -> o1.name.compareToIgnoreCase(o2.name));
            for (final Permission p : Permission.permissions) {
                PermissionAPI.registerNode(p.name, p.defaultValue ? DefaultPermissionLevel.ALL : DefaultPermissionLevel.OP, p.name);
                LogManager.getLogger((Class)CustomNpcs.class).info(p.name);
            }
        }
    }
    
    public static boolean hasPermission(final EntityPlayer player, final Permission permission) {
        if (CustomNpcs.DisablePermissions) {
            return permission.defaultValue;
        }
        return hasPermissionString(player, permission.name);
    }
    
    public static boolean hasPermissionString(final EntityPlayer player, final String permission) {
        return CustomNpcs.DisablePermissions || PermissionAPI.hasPermission(player, permission);
    }
    
    static {
        NPC_DELETE = new Permission("customnpcs.npc.delete");
        NPC_CREATE = new Permission("customnpcs.npc.create");
        NPC_GUI = new Permission("customnpcs.npc.gui");
        NPC_FREEZE = new Permission("customnpcs.npc.freeze");
        NPC_RESET = new Permission("customnpcs.npc.reset");
        NPC_AI = new Permission("customnpcs.npc.ai");
        NPC_ADVANCED = new Permission("customnpcs.npc.advanced");
        NPC_DISPLAY = new Permission("customnpcs.npc.display");
        NPC_INVENTORY = new Permission("customnpcs.npc.inventory");
        NPC_STATS = new Permission("customnpcs.npc.stats");
        NPC_CLONE = new Permission("customnpcs.npc.clone");
        GLOBAL_LINKED = new Permission("customnpcs.global.linked");
        GLOBAL_PLAYERDATA = new Permission("customnpcs.global.playerdata");
        GLOBAL_BANK = new Permission("customnpcs.global.bank");
        GLOBAL_DIALOG = new Permission("customnpcs.global.dialog");
        GLOBAL_QUEST = new Permission("customnpcs.global.quest");
        GLOBAL_FACTION = new Permission("customnpcs.global.faction");
        GLOBAL_TRANSPORT = new Permission("customnpcs.global.transport");
        GLOBAL_RECIPE = new Permission("customnpcs.global.recipe");
        GLOBAL_NATURALSPAWN = new Permission("customnpcs.global.naturalspawn");
        SPAWNER_MOB = new Permission("customnpcs.spawner.mob");
        SPAWNER_CREATE = new Permission("customnpcs.spawner.create");
        TOOL_MOUNTER = new Permission("customnpcs.tool.mounter");
        TOOL_PATHER = new Permission("customnpcs.tool.pather");
        TOOL_SCRIPTER = new Permission("customnpcs.tool.scripter");
        TOOL_NBTBOOK = new Permission("customnpcs.tool.nbtbook");
        EDIT_VILLAGER = new Permission("customnpcs.edit.villager");
        EDIT_BLOCKS = new Permission("customnpcs.edit.blocks");
        SOULSTONE_ALL = new Permission("customnpcs.soulstone.all", false);
        SCENES = new Permission("customnpcs.scenes");
    }
    
    public static class Permission
    {
        private static final List<Permission> permissions;
        public String name;
        public boolean defaultValue;
        
        public Permission(final String name) {
            this.defaultValue = true;
            this.name = name;
            Permission.permissions.add(this);
        }
        
        public Permission(final String name, final boolean defaultValue) {
            this.defaultValue = true;
            this.name = name;
            Permission.permissions.add(this);
            this.defaultValue = defaultValue;
        }
        
        static {
            permissions = new ArrayList<Permission>();
        }
    }
}
