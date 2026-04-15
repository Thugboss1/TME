// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker;

import crafttweaker.api.data.IData;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.event.PlayerInteractEvent;
import java.io.Serializable;
import java.util.HashSet;
import crafttweaker.runtime.IScriptProvider;
import crafttweaker.api.event.PlayerLoggedOutEvent;
import crafttweaker.api.event.PlayerLoggedInEvent;
import crafttweaker.util.IEventHandler;
import crafttweaker.api.server.IServer;
import crafttweaker.api.recipes.IBrewingManager;
import crafttweaker.api.item.IItemUtils;
import crafttweaker.api.vanilla.IVanilla;
import crafttweaker.api.formatting.IFormatter;
import crafttweaker.api.mods.ILoadedMods;
import crafttweaker.api.game.IGame;
import crafttweaker.api.recipes.IFurnaceManager;
import crafttweaker.api.recipes.IRecipeManager;
import crafttweaker.api.oredict.IOreDict;
import crafttweaker.api.event.IEventHandle;
import crafttweaker.api.player.IPlayer;
import java.util.Set;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.api.block.IBlockDefinition;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.api.item.IItemDefinition;
import java.util.Comparator;
import crafttweaker.api.logger.MTLogger;
import crafttweaker.api.event.MTEventManager;

public class CrafttweakerImplementationAPI
{
    public static final MTEventManager events;
    public static final MTLogger logger;
    public static final Comparator<IItemDefinition> ITEM_COMPARATOR;
    public static final Comparator<ILiquidDefinition> LIQUID_COMPARATOR;
    public static final Comparator<IBlockDefinition> BLOCK_COMPARATOR;
    public static final Comparator<IEntityDefinition> ENTITY_COMPARATOR;
    private static final ListenPlayerLoggedIn LISTEN_LOGIN;
    private static final ListenPlayerLoggedOut LISTEN_LOGOUT;
    public static final ListenBlockInfo LISTEN_BLOCK_INFO;
    public static IPlatformFunctions platform;
    public static Set<IPlayer> blockInfoPlayers;
    public static IEventHandle blockEventHandler;
    
    public static void init(final IOreDict oreDict, final IRecipeManager recipes, final IFurnaceManager furnace, final IGame game, final ILoadedMods mods, final IFormatter formatter, final IVanilla vanilla, final IItemUtils itemUtils, final IBrewingManager brewing) {
        CraftTweakerAPI.oreDict = oreDict;
        CraftTweakerAPI.recipes = recipes;
        CraftTweakerAPI.furnace = furnace;
        CraftTweakerAPI.game = game;
        CraftTweakerAPI.loadedMods = mods;
        CraftTweakerAPI.format = formatter;
        CraftTweakerAPI.vanilla = vanilla;
        CraftTweakerAPI.itemUtils = itemUtils;
        CraftTweakerAPI.brewingManager = brewing;
    }
    
    public static void onServerStart(final IServer server) {
        CraftTweakerAPI.server = server;
        CrafttweakerImplementationAPI.events.onPlayerLoggedIn(CrafttweakerImplementationAPI.LISTEN_LOGIN);
        CrafttweakerImplementationAPI.events.onPlayerLoggedOut(CrafttweakerImplementationAPI.LISTEN_LOGOUT);
    }
    
    public static void onServerStop() {
        CraftTweakerAPI.server = null;
    }
    
    public static void setScriptProvider(final IScriptProvider provider) {
        CraftTweakerAPI.tweaker.setScriptProvider(provider);
    }
    
    public static void load() {
        CraftTweakerAPI.tweaker.load();
    }
    
    static {
        events = new MTEventManager();
        logger = new MTLogger();
        ITEM_COMPARATOR = new ItemComparator();
        LIQUID_COMPARATOR = new LiquidComparator();
        BLOCK_COMPARATOR = new BlockComparator();
        ENTITY_COMPARATOR = new EntityComparator();
        LISTEN_LOGIN = new ListenPlayerLoggedIn();
        LISTEN_LOGOUT = new ListenPlayerLoggedOut();
        LISTEN_BLOCK_INFO = new ListenBlockInfo();
        CrafttweakerImplementationAPI.platform = null;
        CrafttweakerImplementationAPI.blockInfoPlayers = new HashSet<IPlayer>();
        CrafttweakerImplementationAPI.blockEventHandler = null;
    }
    
    private static class ItemComparator implements Comparator<IItemDefinition>, Serializable
    {
        private static final long serialVersionUID = 1047125497711966185L;
        
        @Override
        public int compare(final IItemDefinition o1, final IItemDefinition o2) {
            return o1.getId().compareTo(o2.getId());
        }
    }
    
    private static class LiquidComparator implements Comparator<ILiquidDefinition>, Serializable
    {
        private static final long serialVersionUID = 2898678569745013186L;
        
        @Override
        public int compare(final ILiquidDefinition o1, final ILiquidDefinition o2) {
            return o1.getName().compareTo(o2.getName());
        }
    }
    
    private static class BlockComparator implements Comparator<IBlockDefinition>, Serializable
    {
        private static final long serialVersionUID = 3985011053165711684L;
        
        @Override
        public int compare(final IBlockDefinition o1, final IBlockDefinition o2) {
            return o1.getId().compareTo(o2.getId());
        }
    }
    
    private static class EntityComparator implements Comparator<IEntityDefinition>, Serializable
    {
        private static final long serialVersionUID = -7796000270425458072L;
        
        @Override
        public int compare(final IEntityDefinition o1, final IEntityDefinition o2) {
            return o1.getId().compareTo(o2.getId());
        }
    }
    
    private static class ListenPlayerLoggedIn implements IEventHandler<PlayerLoggedInEvent>
    {
        @Override
        public void handle(final PlayerLoggedInEvent event) {
            CrafttweakerImplementationAPI.logger.addPlayer(event.getPlayer());
        }
    }
    
    private static class ListenPlayerLoggedOut implements IEventHandler<PlayerLoggedOutEvent>
    {
        @Override
        public void handle(final PlayerLoggedOutEvent event) {
            CrafttweakerImplementationAPI.logger.removePlayer(event.getPlayer());
        }
    }
    
    private static class ListenBlockInfo implements IEventHandler<PlayerInteractEvent>
    {
        @Override
        public void handle(final PlayerInteractEvent event) {
            if (CrafttweakerImplementationAPI.blockInfoPlayers.contains(event.getPlayer())) {
                final IBlock block = event.getBlock();
                event.getPlayer().sendChat("Block Name: " + block.getDefinition().getId());
                event.getPlayer().sendChat("Meta value: " + block.getMeta());
                final IData data = block.getTileData();
                if (data != null) {
                    event.getPlayer().sendChat("Tile entity data: " + data.asString());
                }
            }
        }
    }
}
