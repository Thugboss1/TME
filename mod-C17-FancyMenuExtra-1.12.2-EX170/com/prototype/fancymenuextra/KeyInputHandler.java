// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.fancymenuextra;

import lombok.Generated;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.command.ICommandSender;
import com.prototype.fancymenuextra.mixin.OpenGuiScreenCommandInvoker;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import java.util.List;

public class KeyInputHandler
{
    private final List<FancyMenuExtraMod.Action> actions;
    
    @SubscribeEvent
    public void onKeyInput(final InputEvent.KeyInputEvent event) {
        for (final FancyMenuExtraMod.Action action : this.actions) {
            if (action.getKeyboardShortcuts().forEach(Keyboard::isKeyDown)) {
                if (action.getCommand() != null) {
                    Minecraft.func_71410_x().field_71439_g.func_71165_d(action.getCommand());
                }
                if (action.getOpenGuiClass() != null) {
                    OpenGuiScreenCommandInvoker.openGui((ICommandSender)Minecraft.func_71410_x().field_71439_g, action.getOpenGuiClass());
                    break;
                }
                break;
            }
        }
    }
    
    @Generated
    public KeyInputHandler(final List<FancyMenuExtraMod.Action> actions) {
        this.actions = actions;
    }
}
