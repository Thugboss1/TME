// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler;

import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.konkrete.sound.SoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraft.client.gui.GuiScreen;

public class MenuHandlerEvents
{
    private MenuHandlerBase current;
    private GuiScreen lastScreen;
    
    @SubscribeEvent
    public void onOpenGui(final GuiOpenEvent e) {
        this.initHandler(e.getGui());
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onScreenInitPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        this.initHandler(e.getGui());
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent e) {
        if (MenuHandlerBase.scaleChangedIn != null && Minecraft.func_71410_x().field_71462_r == null) {
            MenuHandlerBase.scaleChangedIn = null;
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = MenuHandlerBase.oriscale;
        }
        if (Minecraft.func_71410_x().field_71462_r == null) {
            MenuHandlerRegistry.setActiveHandler(null);
        }
        if (this.lastScreen != Minecraft.func_71410_x().field_71462_r && this.lastScreen != null) {
            final MenuHandlerBase handler = MenuHandlerRegistry.getHandlerFor(this.lastScreen);
            if (handler != null) {
                final String audio = handler.closeAudio;
                if (audio != null) {
                    SoundHandler.resetSound(audio);
                    SoundHandler.playSound(audio);
                }
            }
        }
        this.current = MenuHandlerRegistry.getLastActiveHandler();
        this.lastScreen = Minecraft.func_71410_x().field_71462_r;
    }
    
    private void initHandler(final GuiScreen s) {
        if (s != null) {
            if (MenuCustomization.isBlacklistedMenu(s.getClass().getName())) {
                return;
            }
            if (s instanceof CustomGuiBase) {
                if (!MenuHandlerRegistry.isHandlerRegistered(((CustomGuiBase)s).getIdentifier())) {
                    MenuHandlerRegistry.registerHandler(new CustomGuiMenuHandlerBase(((CustomGuiBase)s).getIdentifier()));
                }
            }
            else if (!MenuHandlerRegistry.isHandlerRegistered(s.getClass().getName())) {
                MenuHandlerRegistry.registerHandler(new MenuHandlerBase(s.getClass().getName()));
            }
        }
    }
}
