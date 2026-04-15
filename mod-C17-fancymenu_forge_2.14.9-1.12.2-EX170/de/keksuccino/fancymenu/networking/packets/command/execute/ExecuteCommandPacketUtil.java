// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking.packets.command.execute;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;

public class ExecuteCommandPacketUtil
{
    public static void sendChatMessage(final String msg) {
        try {
            final GuiScreen s = new CustomGuiBase("", "", true, null, null);
            s.func_146280_a(Minecraft.func_71410_x(), 1000, 1000);
            s.func_175281_b(msg, true);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
