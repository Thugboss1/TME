// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import de.teamlapen.vampirism.core.VampirismRegistries;
import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraftforge.server.permission.DefaultPermissionLevel;

public class Permissions
{
    public static final String VAMPIRISM = "vampirism.check";
    public static final String BITE_PLAYER = "vampirism.bite.attack.player";
    public static final String BITE = "vampirism.bite.attack";
    public static final String FEED = "vampirism.bite.feed";
    public static final String FEED_PLAYER = "vampirism.bite.feed.player";
    public static final String INFECT_PLAYER = "vampirism.infect.player";
    public static final String ACTION_PREFIX = "vampirism.action.";
    
    public static void init() {
        PermissionAPI.registerNode("vampirism.check", DefaultPermissionLevel.ALL, "Used to check if permission system works");
        PermissionAPI.registerNode("vampirism.bite.attack.player", DefaultPermissionLevel.ALL, "Allow players to bite attack players");
        PermissionAPI.registerNode("vampirism.bite.attack", DefaultPermissionLevel.ALL, "Allow players to bite attack creatures");
        PermissionAPI.registerNode("vampirism.bite.feed", DefaultPermissionLevel.ALL, "Allow feeding");
        PermissionAPI.registerNode("vampirism.bite.feed.player", DefaultPermissionLevel.ALL, "Allow feeding from players");
        PermissionAPI.registerNode("vampirism.infect.player", DefaultPermissionLevel.ALL, "Allow players to infect other players");
        for (final IAction action : VampirismRegistries.ACTIONS.getValuesCollection()) {
            PermissionAPI.registerNode("vampirism.action." + action.getRegistryName().func_110624_b() + "." + action.getRegistryName().func_110623_a(), DefaultPermissionLevel.ALL, "Use action " + action.getUnlocalizedName());
        }
    }
    
    public static boolean isPvpEnabled(final EntityPlayer player) {
        return player.func_130014_f_().field_72995_K || FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W();
    }
}
