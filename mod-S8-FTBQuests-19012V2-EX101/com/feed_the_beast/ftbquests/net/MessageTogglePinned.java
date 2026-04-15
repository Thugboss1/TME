// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageTogglePinned extends MessageToServer
{
    private int id;
    
    public MessageTogglePinned() {
    }
    
    public MessageTogglePinned(final int i) {
        this.id = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        final int[] fav = NBTUtils.getPersistedData((EntityPlayer)player, false).func_74759_k("ftbquests_pinned");
        final IntOpenHashSet set = new IntOpenHashSet(fav.length);
        for (final int i : fav) {
            set.add(i);
        }
        if (set.contains(this.id)) {
            set.rem(this.id);
        }
        else {
            set.add(this.id);
        }
        NBTUtils.getPersistedData((EntityPlayer)player, true).func_74783_a("ftbquests_pinned", set.toIntArray());
        new MessageTogglePinnedResponse(this.id).sendTo(player);
    }
}
