// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.handlers;

import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraft.client.gui.GuiScreen;
import com.github.mrnerdy42.keywizard.gui.GuiKeyWizard;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiControls;
import com.github.mrnerdy42.keywizard.KeyWizardConfig;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientEventHandler
{
    public static KeyBinding keyOpenKeyWizard;
    private Minecraft client;
    
    public ClientEventHandler() {
        this.client = FMLClientHandler.instance().getClient();
    }
    
    public static void register() {
        ClientRegistry.registerKeyBinding(ClientEventHandler.keyOpenKeyWizard);
    }
    
    @SubscribeEvent
    public void controlsGuiInit(final GuiScreenEvent.InitGuiEvent e) {
        if (KeyWizardConfig.openFromControlsGui && e.getGui() instanceof GuiControls) {
            final int width = e.getGui().field_146294_l;
            int buttonY = 0;
            for (final GuiButton b : e.getButtonList()) {
                if (b.field_146127_k == 200) {
                    b.field_146120_f = 100;
                    b.field_146128_h = width / 2 + 60;
                    buttonY = b.field_146129_i;
                }
                if (b.field_146127_k == 201) {
                    b.field_146120_f = 100;
                    b.field_146128_h = width / 2 - 160;
                }
            }
            e.getButtonList().add(new GuiButton(203, width / 2 - 50, buttonY, 100, 20, I18n.func_135052_a("gui.openKeyWiz", new Object[0])));
        }
    }
    
    @SubscribeEvent
    public void controlsGuiActionPreformed(final GuiScreenEvent.ActionPerformedEvent e) {
        if (KeyWizardConfig.openFromControlsGui && e.getGui() instanceof GuiControls && e.getButton().field_146127_k == 203) {
            this.client.func_147108_a((GuiScreen)new GuiKeyWizard(this.client, e.getGui()));
        }
    }
    
    @SubscribeEvent
    public void keyPressed(final InputEvent.KeyInputEvent e) {
        if (ClientEventHandler.keyOpenKeyWizard.func_151468_f()) {
            this.client.func_147108_a((GuiScreen)new GuiKeyWizard(this.client, null));
        }
    }
    
    static {
        ClientEventHandler.keyOpenKeyWizard = new KeyBinding(I18n.func_135052_a("keywizard.keybind.openKeyboardWizard", new Object[0]), 65, "key.categories.misc");
    }
}
