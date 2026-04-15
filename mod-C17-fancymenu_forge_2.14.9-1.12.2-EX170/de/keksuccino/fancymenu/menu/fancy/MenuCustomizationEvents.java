// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.fancymenu.events.RenderGuiListBackgroundEvent;
import net.minecraft.client.gui.ScaledResolution;
import java.io.IOException;
import de.keksuccino.konkrete.file.FileUtils;
import java.io.File;
import de.keksuccino.fancymenu.mainwindow.MainWindowHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.audio.MusicTicker;
import de.keksuccino.fancymenu.menu.fancy.music.AdvancedMusicTicker;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.events.SoftMenuReloadEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.button.ButtonMimeHandler;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.button.ButtonCache;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.GuiScreen;
import org.apache.logging.log4j.Logger;

public class MenuCustomizationEvents
{
    private static final Logger LOGGER;
    private boolean idle;
    private boolean iconSetAfterFullscreen;
    private boolean scaleChecked;
    private boolean resumeWorldMusic;
    protected GuiScreen lastScreen;
    
    public MenuCustomizationEvents() {
        this.idle = false;
        this.iconSetAfterFullscreen = false;
        this.scaleChecked = false;
        this.resumeWorldMusic = false;
        this.lastScreen = null;
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onInitPrePre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        if (!ButtonCache.isCaching() && MenuCustomization.isValidScreen(e.getGui())) {
            final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
            if (current != null) {
                if (this.lastScreen != null) {
                    if (!this.lastScreen.getClass().getName().equals(current.getClass().getName())) {
                        MenuCustomization.isNewMenu = true;
                    }
                    else {
                        MenuCustomization.isNewMenu = false;
                    }
                }
                else {
                    MenuCustomization.isNewMenu = true;
                }
            }
            else {
                MenuCustomization.isNewMenu = true;
            }
            this.lastScreen = current;
            if (MenuCustomization.isNewMenu) {
                ButtonMimeHandler.clearCache();
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onMenuReloaded(final MenuReloadedEvent e) {
        ButtonMimeHandler.clearCache();
        MenuCustomization.isNewMenu = true;
        this.lastScreen = null;
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onSoftReload(final SoftMenuReloadEvent e) {
        ButtonMimeHandler.clearCache();
        MenuCustomization.isNewMenu = true;
        this.lastScreen = null;
    }
    
    @SubscribeEvent
    public void onInitPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        MenuCustomization.isCurrentScrollable = false;
        if (MenuCustomization.isValidScreen(e.getGui()) && !LayoutEditorScreen.isActive) {
            this.idle = false;
        }
        if (MenuCustomization.isValidScreen(e.getGui()) && !MenuCustomization.isMenuCustomizable(e.getGui()) && !(e.getGui() instanceof LayoutEditorScreen)) {
            MenuCustomization.stopSounds();
            MenuCustomization.resetSounds();
        }
        if (Minecraft.func_71410_x().field_71441_e == null) {
            if (!(boolean)FancyMenu.config.getOrDefault("playmenumusic", (Object)true)) {
                final MusicTicker m = Minecraft.func_71410_x().func_181535_r();
                if (m instanceof AdvancedMusicTicker) {
                    ((AdvancedMusicTicker)m).stop();
                }
            }
        }
        else if (MenuCustomization.isMenuCustomizable(e.getGui()) && (boolean)FancyMenu.config.getOrDefault("stopworldmusicwhencustomizable", (Object)false)) {
            Minecraft.func_71410_x().func_147118_V().func_147689_b();
            this.resumeWorldMusic = true;
        }
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent e) {
        if (Minecraft.func_71410_x().field_71462_r == null) {
            this.lastScreen = null;
        }
        if (Minecraft.func_71410_x().field_71462_r == null && !this.idle) {
            MenuCustomization.stopSounds();
            MenuCustomization.resetSounds();
            this.idle = true;
        }
        if (Minecraft.func_71410_x().field_71441_e != null && Minecraft.func_71410_x().field_71462_r == null && this.resumeWorldMusic) {
            Minecraft.func_71410_x().func_147118_V().func_147687_e();
            this.resumeWorldMusic = false;
        }
        if (Minecraft.func_71410_x().func_71372_G()) {
            this.iconSetAfterFullscreen = false;
        }
        else if (!this.iconSetAfterFullscreen) {
            MainWindowHandler.updateWindowIcon();
            this.iconSetAfterFullscreen = true;
        }
        if (!this.scaleChecked && Minecraft.func_71410_x().field_71474_y != null) {
            this.scaleChecked = true;
            final int scale = (int)FancyMenu.config.getOrDefault("defaultguiscale", (Object)(-1));
            if (scale != -1 && scale != 0) {
                final File f = FancyMenu.INSTANCE_DATA_DIR;
                if (!f.exists()) {
                    f.mkdirs();
                }
                final File f2 = new File(f.getPath() + "/default_scale_set.fm");
                final File f3 = new File("mods/fancymenu/defaultscaleset.fancymenu");
                if (!f2.exists() && !f3.exists()) {
                    try {
                        f2.createNewFile();
                        FileUtils.writeTextToFile(f2, false, new String[] { "you're not supposed to be here! shoo!" });
                    }
                    catch (final IOException e2) {
                        e2.printStackTrace();
                    }
                    MenuCustomizationEvents.LOGGER.info("########################### FANCYMENU: SETTING DEFAULT GUI SCALE!");
                    Minecraft.func_71410_x().field_71474_y.field_74335_Z = scale;
                    Minecraft.func_71410_x().field_71474_y.func_74303_b();
                    final Minecraft mc = Minecraft.func_71410_x();
                    if (mc.field_71462_r != null) {
                        final ScaledResolution scaledresolution = new ScaledResolution(mc);
                        final int j = scaledresolution.func_78326_a();
                        final int k = scaledresolution.func_78328_b();
                        mc.field_71462_r.func_146280_a(mc, j, k);
                    }
                }
            }
        }
        if (Minecraft.func_71410_x().field_71462_r == null) {
            MenuCustomization.isCurrentScrollable = false;
        }
    }
    
    @SubscribeEvent
    public void onRenderListBackground(final RenderGuiListBackgroundEvent.Pre e) {
        MenuCustomization.isCurrentScrollable = true;
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/MenuCustomizationEvents");
    }
}
