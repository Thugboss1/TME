// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiChat;
import com.feed_the_beast.ftblib.lib.gui.IGuiWrapper;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageCloseGui extends MessageToClient
{
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.GENERAL;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71462_r instanceof IGuiWrapper) {
            ((IGuiWrapper)mc.field_71462_r).getGui().closeGui();
        }
        else if (!(mc.field_71462_r instanceof GuiChat)) {
            mc.field_71439_g.func_71053_j();
        }
    }
}
