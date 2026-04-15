// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib;

import com.feed_the_beast.ftblib.lib.config.EnumTristate;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftblib")
@Config(modid = "ftblib", category = "")
public class FTBLibConfig
{
    @Config.LangKey("stat.generalButton")
    public static final General general;
    public static final Teams teams;
    @Config.Comment({ "Don't set any values to true, unless you are debugging the mod." })
    public static final Debugging debugging;
    
    public static boolean sync() {
        ConfigManager.sync("ftblib", Config.Type.INSTANCE);
        return true;
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("ftblib")) {
            sync();
        }
    }
    
    static {
        general = new General();
        teams = new Teams();
        debugging = new Debugging();
    }
    
    public static class General
    {
        @Config.Comment({ "When this mode is enabled, FTBLib assumes that server clients don't have FTBLib and/or other mods installed." })
        public boolean clientless_mode;
        @Config.Comment({ "This will replace /reload with FTB version of it." })
        @Config.RequiresWorldRestart
        public boolean replace_reload_command;
        @Config.Comment({ "Merges player profiles, in case player logged in without internet connection/in offline mode server.", "If set to DEFAULT, it will only merge on singleplayer worlds." })
        public EnumTristate merge_offline_mode_players;
        
        public General() {
            this.clientless_mode = false;
            this.replace_reload_command = true;
            this.merge_offline_mode_players = EnumTristate.TRUE;
        }
    }
    
    public static class Teams
    {
        public boolean disable_teams;
        @Config.Comment({ "Automatically creates a team for player on multiplayer, based on their username and with a random color." })
        public boolean autocreate_mp;
        @Config.Comment({ "Automatically creates (or joins) a team on singleplayer/LAN with ID 'singleplayer'." })
        public boolean autocreate_sp;
        @Config.Comment({ "Disable no team notification entirely." })
        @Config.LangKey("player_config.ftblib.hide_team_notification")
        public boolean hide_team_notification;
        
        public Teams() {
            this.disable_teams = false;
            this.autocreate_mp = false;
            this.autocreate_sp = true;
            this.hide_team_notification = false;
        }
    }
    
    public static class Debugging
    {
        @Config.Comment({ "Enables special debug commands." })
        public boolean special_commands;
        @Config.Comment({ "Print more info." })
        public boolean print_more_info;
        @Config.Comment({ "Print more errors." })
        public boolean print_more_errors;
        @Config.Comment({ "Log incoming and outgoing network messages." })
        public boolean log_network;
        @Config.Comment({ "Log player teleporting." })
        public boolean log_teleport;
        @Config.Comment({ "Log config editing." })
        public boolean log_config_editing;
        @Config.Comment({ "See dev-only sidebar buttons. They probably don't do anything." })
        public boolean dev_sidebar_buttons;
        @Config.Comment({ "See GUI widget bounds when you hold B." })
        public boolean gui_widget_bounds;
        @Config.Comment({ "Log all events that extend EventBase." })
        public boolean log_events;
        
        public Debugging() {
            this.special_commands = false;
            this.print_more_info = false;
            this.print_more_errors = false;
            this.log_network = false;
            this.log_teleport = false;
            this.log_config_editing = false;
            this.dev_sidebar_buttons = false;
            this.gui_widget_bounds = false;
            this.log_events = false;
        }
    }
}
