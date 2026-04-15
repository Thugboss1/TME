// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class ToastReward extends Reward
{
    public String description;
    
    public ToastReward(final Quest quest) {
        super(quest);
        this.description = "";
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.TOAST;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        if (!this.description.isEmpty()) {
            nbt.func_74778_a("description", this.description);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.description = nbt.func_74779_i("description");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.description);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.description = data.readString();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("description", () -> this.description, v -> this.description = v, "");
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
    }
}
