// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageOpenQuestBook extends MessageToClient
{
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        ClientQuestFile.INSTANCE.openQuestGui((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
    }
}
