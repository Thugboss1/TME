// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol;

import java.util.UUID;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.config.Config;

@Config(modid = "energycontrol")
@Config.LangKey("ec.config.title")
@Mod.EventBusSubscriber(modid = "energycontrol")
public class EnergyControlConfig
{
    @Config.RangeInt(min = 0, max = 256)
    @Config.LangKey("ec.config.howlerAlarmRange")
    public static int howlerAlarmRange;
    @Config.RangeInt(min = 0, max = 256)
    @Config.LangKey("ec.config.maxAlarmRange")
    public static int maxAlarmRange;
    @Config.LangKey("ec.config.allowedAlarms")
    public static String[] allowedAlarms;
    @Config.RangeInt(min = 0, max = 2000)
    @Config.LangKey("ec.config.infoPanelRefreshPeriod")
    public static int infoPanelRefreshPeriod;
    @Config.RangeInt(min = 0, max = 2000)
    @Config.LangKey("ec.config.rangeTriggerRefreshPeriod")
    public static int rangeTriggerRefreshPeriod;
    @Config.RangeInt(min = 0, max = 2000)
    @Config.LangKey("ec.config.thermalMonitorRefreshPeriod")
    public static int thermalMonitorRefreshPeriod;
    @Config.LangKey("ec.config.useCustomSounds")
    public static boolean useCustomSounds;
    @Config.LangKey("ec.config.alarmPause")
    public static int alarmPause;
    @Config.LangKey("ec.config.disableRangeCheck")
    public static boolean disableRangeCheck;
    @Config.LangKey("ec.config.showOreInfo")
    public static boolean showOreInfo;
    public static WebSocket webSocket;
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("energycontrol")) {
            ConfigManager.sync("energycontrol", Config.Type.INSTANCE);
        }
    }
    
    static {
        EnergyControlConfig.howlerAlarmRange = 64;
        EnergyControlConfig.maxAlarmRange = 128;
        EnergyControlConfig.allowedAlarms = new String[] { "default", "sci-fi", "siren" };
        EnergyControlConfig.infoPanelRefreshPeriod = 20;
        EnergyControlConfig.rangeTriggerRefreshPeriod = 20;
        EnergyControlConfig.thermalMonitorRefreshPeriod = 20;
        EnergyControlConfig.useCustomSounds = false;
        EnergyControlConfig.alarmPause = 60;
        EnergyControlConfig.disableRangeCheck = false;
        EnergyControlConfig.showOreInfo = true;
        EnergyControlConfig.webSocket = new WebSocket();
    }
    
    public static class WebSocket
    {
        @Config.LangKey("ec.config.wsEnabled")
        public boolean wsEnabled;
        @Config.LangKey("ec.config.wsHost")
        public String wsHost;
        @Config.LangKey("ec.config.wsPort")
        public int wsPort;
        @Config.LangKey("ec.config.wsToken")
        public String wsToken;
        @Config.LangKey("ec.config.wsRefreshRate")
        public int wsRefreshRate;
        @Config.LangKey("ec.config.wsServerID")
        public String wsServerID;
        
        public WebSocket() {
            this.wsEnabled = false;
            this.wsHost = "";
            this.wsPort = 0;
            this.wsToken = "78c2b80a-1203-43fd-a9af-75cec29f5acf";
            this.wsRefreshRate = 100;
            this.wsServerID = UUID.randomUUID().toString();
        }
    }
}
