// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftblib", value = { Side.CLIENT })
@Config(modid = "ftblib_client", name = "../local/client/ftblib")
public class FTBLibClientConfig
{
    @Config.Comment({ "Show item Ore Dictionary names in inventory." })
    public static boolean item_ore_names;
    @Config.Comment({ "Show item NBT in inventory." })
    public static boolean item_nbt;
    @Config.Comment({ "DISABLED: Buttons are hidden;", "TOP_LEFT: Buttons are placed on top-left corner, where NEI has it's buttons;", "INVENTORY_SIDE: Buttons are placed on the side or top of your inventory, depending on potion effects and crafting book;", "AUTO: When NEI is installed, INVENTORY_SIDE, else TOP_LEFT." })
    @Config.LangKey("sidebar_button")
    public static EnumSidebarButtonPlacement action_buttons;
    @Config.Comment({ "Replace vanilla status message with Notifications, which support colors and timers." })
    public static boolean replace_vanilla_status_messages;
    @Config.Comment({ "Show help text while holding F3." })
    public static boolean debug_helper;
    
    public static void sync() {
        ConfigManager.sync("ftblib_client", Config.Type.INSTANCE);
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("ftblib_client")) {
            sync();
        }
    }
    
    static {
        FTBLibClientConfig.item_ore_names = false;
        FTBLibClientConfig.item_nbt = false;
        FTBLibClientConfig.action_buttons = EnumSidebarButtonPlacement.AUTO;
        FTBLibClientConfig.replace_vanilla_status_messages = true;
        FTBLibClientConfig.debug_helper = true;
    }
}
