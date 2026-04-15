// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib;

import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;
import com.feed_the_beast.ftblib.lib.config.RankConfigAPI;
import com.feed_the_beast.ftblib.lib.data.FTBLibTeamGuiActions;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.events.ServerReloadEvent;
import com.feed_the_beast.ftblib.lib.EnumReloadType;
import com.feed_the_beast.ftblib.lib.data.Action;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.config.ConfigTeamClient;
import net.minecraftforge.fluids.Fluid;
import com.feed_the_beast.ftblib.lib.config.ConfigFluid;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.config.ConfigNBT;
import com.feed_the_beast.ftblib.lib.config.ConfigTimer;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.lib.config.ConfigTextComponent;
import com.feed_the_beast.ftblib.lib.config.ConfigItemStack;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.config.ConfigBlockState;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import com.feed_the_beast.ftblib.lib.config.ConfigStringEnum;
import java.util.Collections;
import com.feed_the_beast.ftblib.lib.config.ConfigColor;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import com.feed_the_beast.ftblib.lib.config.ConfigLong;
import com.feed_the_beast.ftblib.lib.config.ConfigDouble;
import com.feed_the_beast.ftblib.lib.config.ConfigInt;
import com.feed_the_beast.ftblib.lib.config.ConfigBoolean;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigList;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import com.feed_the_beast.ftblib.events.FTBLibPreInitRegistryEvent;
import com.feed_the_beast.ftblib.net.FTBLibNetHandler;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.data.AdminPanelAction;
import com.feed_the_beast.ftblib.lib.data.TeamAction;
import com.feed_the_beast.ftblib.events.IReloadHandler;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import com.feed_the_beast.ftblib.lib.data.ISyncData;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.config.ConfigValueProvider;
import java.util.Map;

public class FTBLibCommon
{
    public static final Map<String, ConfigValueProvider> CONFIG_VALUE_PROVIDERS;
    public static final Map<UUID, EditingConfig> TEMP_SERVER_CONFIG;
    public static final Map<String, ISyncData> SYNCED_DATA;
    public static final HashMap<ResourceLocation, IReloadHandler> RELOAD_IDS;
    public static final Map<ResourceLocation, TeamAction> TEAM_GUI_ACTIONS;
    public static final Map<ResourceLocation, AdminPanelAction> ADMIN_PANEL_ACTIONS;
    private static final Map<String, Function<ForgePlayer, ITextComponent>> CHAT_FORMATTING_SUBSTITUTES;
    
    public static Function<String, ITextComponent> chatFormattingSubstituteFunction(final ForgePlayer player) {
        return (Function<String, ITextComponent>)(s -> {
            final Function<ForgePlayer, ITextComponent> sub = FTBLibCommon.CHAT_FORMATTING_SUBSTITUTES.get(s);
            return (sub == null) ? null : sub.apply(player);
        });
    }
    
    public void preInit(final FMLPreInitializationEvent event) {
        if (Launch.blackboard.get("fml.deobfuscatedEnvironment")) {
            FTBLib.LOGGER.info("Loading FTBLib in development environment");
        }
        FTBLibNetHandler.init();
        final FTBLibPreInitRegistryEvent.Registry registry = new FTBLibPreInitRegistryEvent.Registry() {
            @Override
            public void registerConfigValueProvider(final String id, final ConfigValueProvider provider) {
                FTBLibCommon.CONFIG_VALUE_PROVIDERS.put(id, provider);
            }
            
            @Override
            public void registerSyncData(final String mod, final ISyncData data) {
                FTBLibCommon.SYNCED_DATA.put(mod, data);
            }
            
            @Override
            public void registerServerReloadHandler(final ResourceLocation id, final IReloadHandler handler) {
                FTBLibCommon.RELOAD_IDS.put(id, handler);
            }
            
            @Override
            public void registerAdminPanelAction(final AdminPanelAction action) {
                FTBLibCommon.ADMIN_PANEL_ACTIONS.put(action.getId(), action);
            }
            
            @Override
            public void registerTeamAction(final TeamAction action) {
                FTBLibCommon.TEAM_GUI_ACTIONS.put(action.getId(), action);
            }
        };
        registry.registerConfigValueProvider("null", () -> ConfigNull.INSTANCE);
        registry.registerConfigValueProvider("list", () -> new ConfigList(ConfigNull.INSTANCE));
        registry.registerConfigValueProvider("bool", () -> new ConfigBoolean(false));
        registry.registerConfigValueProvider("int", () -> new ConfigInt(0));
        registry.registerConfigValueProvider("double", () -> new ConfigDouble(0.0));
        registry.registerConfigValueProvider("long", () -> new ConfigLong(0L));
        registry.registerConfigValueProvider("string", () -> new ConfigString(""));
        registry.registerConfigValueProvider("color", () -> new ConfigColor(Color4I.WHITE));
        registry.registerConfigValueProvider("enum", () -> new ConfigStringEnum(Collections.emptyList(), ""));
        registry.registerConfigValueProvider("blockstate", () -> new ConfigBlockState(BlockUtils.AIR_STATE));
        registry.registerConfigValueProvider("item_stack", () -> new ConfigItemStack(ItemStack.field_190927_a));
        registry.registerConfigValueProvider("text_component", () -> {
            new ConfigTextComponent((ITextComponent)new TextComponentString(""));
            return;
        });
        registry.registerConfigValueProvider("timer", () -> new ConfigTimer(Ticks.NO_TICKS));
        registry.registerConfigValueProvider("nbt", () -> new ConfigNBT(null));
        registry.registerConfigValueProvider("fluid", () -> new ConfigFluid(null, null));
        registry.registerConfigValueProvider("team", () -> new ConfigTeamClient(""));
        registry.registerAdminPanelAction(new AdminPanelAction("ftblib", "reload", GuiIcons.REFRESH, -1000) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return Type.fromBoolean(player.isOP());
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                FTBLibAPI.reloadServer(player.team.universe, (ICommandSender)player.getPlayer(), EnumReloadType.RELOAD_COMMAND, ServerReloadEvent.ALL);
            }
        }.setTitle((ITextComponent)new TextComponentTranslation("ftblib.lang.reload_server_button", new Object[0])));
        registry.registerTeamAction(FTBLibTeamGuiActions.CONFIG);
        registry.registerTeamAction(FTBLibTeamGuiActions.INFO);
        registry.registerTeamAction(FTBLibTeamGuiActions.MEMBERS);
        registry.registerTeamAction(FTBLibTeamGuiActions.ALLIES);
        registry.registerTeamAction(FTBLibTeamGuiActions.MODERATORS);
        registry.registerTeamAction(FTBLibTeamGuiActions.ENEMIES);
        registry.registerTeamAction(FTBLibTeamGuiActions.LEAVE);
        registry.registerTeamAction(FTBLibTeamGuiActions.TRANSFER_OWNERSHIP);
        new FTBLibPreInitRegistryEvent(registry).post();
        RankConfigAPI.getHandler();
        FTBLibCommon.CHAT_FORMATTING_SUBSTITUTES.put("name", ForgePlayer::getDisplayName);
        FTBLibCommon.CHAT_FORMATTING_SUBSTITUTES.put("team", player -> player.team.getTitle());
    }
    
    public void postInit() {
    }
    
    public void handleClientMessage(final MessageToClient message) {
    }
    
    public void spawnDust(final World world, final double x, final double y, final double z, final float r, final float g, final float b, final float a) {
    }
    
    public void spawnDust(final World world, final double x, final double y, final double z, final Color4I col) {
        this.spawnDust(world, x, y, z, col.redf(), col.greenf(), col.bluef(), col.alphaf());
    }
    
    public long getWorldTime() {
        return FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(0).func_82737_E();
    }
    
    static {
        CONFIG_VALUE_PROVIDERS = new HashMap<String, ConfigValueProvider>();
        TEMP_SERVER_CONFIG = new HashMap<UUID, EditingConfig>();
        SYNCED_DATA = new HashMap<String, ISyncData>();
        RELOAD_IDS = new HashMap<ResourceLocation, IReloadHandler>();
        TEAM_GUI_ACTIONS = new HashMap<ResourceLocation, TeamAction>();
        ADMIN_PANEL_ACTIONS = new HashMap<ResourceLocation, AdminPanelAction>();
        CHAT_FORMATTING_SUBSTITUTES = new HashMap<String, Function<ForgePlayer, ITextComponent>>();
    }
    
    public static class EditingConfig
    {
        public final ConfigGroup group;
        public final IConfigCallback callback;
        
        public EditingConfig(final ConfigGroup g, final IConfigCallback c) {
            this.group = g;
            this.callback = c;
        }
    }
}
