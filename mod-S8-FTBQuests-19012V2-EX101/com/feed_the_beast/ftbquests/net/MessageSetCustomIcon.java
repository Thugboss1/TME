// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageSetCustomIcon extends MessageToServer
{
    private String icon;
    
    public MessageSetCustomIcon() {
    }
    
    public MessageSetCustomIcon(final String i) {
        this.icon = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeString(this.icon);
    }
    
    public void readData(final DataIn data) {
        this.icon = data.readString();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        ItemStack stack = player.func_184586_b(EnumHand.MAIN_HAND);
        if (stack.func_77973_b() != FTBQuestsItems.CUSTOM_ICON) {
            stack = player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (stack.func_77973_b() == FTBQuestsItems.CUSTOM_ICON) {
            stack.func_77983_a("icon", (NBTBase)new NBTTagString(this.icon));
            player.field_71069_bz.func_75142_b();
        }
    }
}
