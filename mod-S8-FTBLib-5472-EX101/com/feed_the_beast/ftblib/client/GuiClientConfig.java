// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import net.minecraftforge.fml.common.FMLLog;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.client.config.GuiMessageDialog;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.config.GuiConfig;
import java.util.Iterator;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Button;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.util.SidedUtils;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiLoading;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;

public class GuiClientConfig extends GuiButtonListBase
{
    public GuiClientConfig() {
        this.setTitle(I18n.func_135052_a("sidebar_button.ftblib.settings", new Object[0]));
    }
    
    @Override
    public void addButtons(final Panel panel) {
        panel.add(new SimpleTextButton(panel, I18n.func_135052_a("player_config", new Object[0]), GuiIcons.SETTINGS_RED) {
            @Override
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                new GuiLoading().openGui();
                ClientUtils.execClientCommand("/my_settings");
            }
            
            @Override
            public WidgetType getWidgetType() {
                return SidedUtils.isModLoadedOnServer("ftblib") ? super.getWidgetType() : WidgetType.DISABLED;
            }
        });
        panel.add(new SimpleTextButton(panel, I18n.func_135052_a("sidebar_button", new Object[0]), Icon.getIcon("ftblib:textures/gui/teams.png")) {
            @Override
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                new GuiSidebarButtonConfig().openGui();
            }
        });
        final List<Button> buttons = new ArrayList<Button>();
        for (final ClientConfig config : FTBLibClient.CLIENT_CONFIG_MAP.values()) {
            buttons.add(new ButtonClientConfig(panel, config));
        }
        buttons.sort((o1, o2) -> o1.getTitle().compareToIgnoreCase(o2.getTitle()));
        panel.addAll(buttons);
    }
    
    @Override
    public void onClosed() {
        super.onClosed();
        SidebarButtonManager.INSTANCE.saveConfig();
    }
    
    private class GuiCustomConfig extends GuiConfig
    {
        public GuiCustomConfig(final String modid, final String title) {
            super(Minecraft.func_71410_x().field_71462_r, modid, title);
        }
        
        protected void func_146284_a(final GuiButton button) {
            if (button.field_146127_k == 2000) {
                boolean flag = true;
                try {
                    if ((this.configID != null || !(this.parentScreen instanceof GuiConfig)) && this.entryList.hasChangedEntry(true)) {
                        final boolean requiresMcRestart = this.entryList.saveConfigElements();
                        final ConfigChangedEvent event = (ConfigChangedEvent)new ConfigChangedEvent.OnConfigChangedEvent(this.modID, this.configID, this.isWorldRunning, requiresMcRestart);
                        MinecraftForge.EVENT_BUS.post((Event)event);
                        if (!event.getResult().equals((Object)Event.Result.DENY)) {
                            MinecraftForge.EVENT_BUS.post((Event)new ConfigChangedEvent.PostConfigChangedEvent(this.modID, this.configID, this.isWorldRunning, requiresMcRestart));
                        }
                        if (requiresMcRestart) {
                            flag = false;
                            this.field_146297_k.func_147108_a((GuiScreen)new GuiMessageDialog(this.parentScreen, "fml.configgui.gameRestartTitle", (ITextComponent)new TextComponentString(I18n.func_135052_a("fml.configgui.gameRestartRequired", new Object[0])), "fml.configgui.confirmRestartMessage"));
                        }
                        if (this.parentScreen instanceof GuiConfig) {
                            ((GuiConfig)this.parentScreen).needsRefresh = true;
                        }
                    }
                }
                catch (final Throwable e) {
                    FMLLog.log.error("Error performing GuiConfig action:", e);
                }
                if (flag) {
                    this.field_146297_k.func_147108_a(this.parentScreen);
                }
            }
            else {
                super.func_146284_a(button);
            }
        }
    }
    
    private class ButtonClientConfig extends SimpleTextButton
    {
        private final String modId;
        
        public ButtonClientConfig(final Panel panel, final ClientConfig config) {
            super(panel, config.name.func_150254_d(), config.icon);
            this.modId = config.id;
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiCustomConfig(this.modId, this.getTitle()));
        }
    }
}
