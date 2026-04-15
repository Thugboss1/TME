// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageGetEmergencyItems extends MessageToServer
{
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void onMessage(final EntityPlayerMP player) {
        for (final ItemStack stack : ServerQuestFile.INSTANCE.emergencyItems) {
            ItemHandlerHelper.giveItemToPlayer((EntityPlayer)player, stack.func_77946_l());
        }
    }
}
