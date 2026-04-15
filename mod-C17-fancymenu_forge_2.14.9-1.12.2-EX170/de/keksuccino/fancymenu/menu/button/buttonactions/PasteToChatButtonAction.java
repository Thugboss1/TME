// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.buttonactions;

import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.mixin.client.IMixinChatScreen;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;

public class PasteToChatButtonAction extends ButtonActionContainer
{
    public PasteToChatButtonAction() {
        super("fancymenu_buttonaction_paste_to_chat");
    }
    
    @Override
    public String getAction() {
        return "paste_to_chat";
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public void execute(final String value) {
        if (value != null) {
            boolean append = true;
            String msg;
            if (value.toLowerCase().startsWith("true:") || value.toLowerCase().startsWith("false:")) {
                msg = value.split("[:]", 2)[1];
                if (value.toLowerCase().startsWith("false:")) {
                    append = false;
                }
            }
            else {
                msg = value;
            }
            if (Minecraft.func_71410_x().field_71441_e != null && Minecraft.func_71410_x().field_71439_g != null) {
                final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
                if (s == null || !(s instanceof GuiChat)) {
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiChat(msg));
                }
                else if (s instanceof GuiChat) {
                    if (append) {
                        ((IMixinChatScreen)s).getInputFancyMenu().func_146191_b(msg);
                    }
                    else {
                        ((IMixinChatScreen)s).getInputFancyMenu().func_146180_a(msg);
                    }
                }
            }
        }
    }
    
    @Override
    public String getActionDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.paste_to_chat.desc", new String[0]);
    }
    
    @Override
    public String getValueDescription() {
        return Locals.localize("fancymenu.helper.buttonaction.paste_to_chat.value.desc", new String[0]);
    }
    
    @Override
    public String getValueExample() {
        return "true:Hi my name is Fred.";
    }
}
