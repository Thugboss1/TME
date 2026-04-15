// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.gui.toasts.IToast;
import com.feed_the_beast.ftbquests.gui.RewardToast;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.gui.IRewardListenerGui;
import com.feed_the_beast.ftbquests.gui.RewardKey;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import net.minecraftforge.items.ItemHandlerHelper;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageDisplayItemRewardToast extends MessageToClient
{
    private ItemStack stack;
    public int count;
    
    public MessageDisplayItemRewardToast() {
    }
    
    public MessageDisplayItemRewardToast(final ItemStack is, final int s) {
        this.stack = is;
        this.count = s;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeItemStack(this.stack);
        data.writeVarInt(this.count);
    }
    
    public void readData(final DataIn data) {
        this.stack = data.readItemStack();
        this.count = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        final ItemStack stack1 = ItemHandlerHelper.copyStackWithSize(this.stack, 1);
        final Icon icon = ItemIcon.getItemIcon(stack1);
        if (!IRewardListenerGui.add(new RewardKey(this.stack.func_82833_r(), icon).setStack(stack1), this.count)) {
            String s = this.stack.func_82833_r();
            if (this.count > 1) {
                s = this.count + "x " + s;
            }
            Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)new RewardToast(this.stack.func_77953_t().field_77937_e + s, icon));
        }
    }
}
