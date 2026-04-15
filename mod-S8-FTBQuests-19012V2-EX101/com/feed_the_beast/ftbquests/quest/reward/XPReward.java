// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftbquests.net.MessageDisplayRewardToast;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class XPReward extends Reward
{
    public int xp;
    
    public XPReward(final Quest quest) {
        super(quest);
        this.xp = 100;
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.XP;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("xp", this.xp);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.xp = nbt.func_74762_e("xp");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.xp);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.xp = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("xp", () -> this.xp, v -> this.xp = v, 100, 1, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.reward.ftbquests.xp", new Object[0]));
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        player.func_71023_q(this.xp);
        if (notify) {
            final ITextComponent text = (ITextComponent)new TextComponentString("+" + this.xp);
            text.func_150256_b().func_150238_a(TextFormatting.GREEN);
            new MessageDisplayRewardToast(this.id, new TextComponentTranslation("ftbquests.reward.ftbquests.xp", new Object[0]).func_150258_a(": ").func_150257_a(text), (Icon)Icon.EMPTY).sendTo(player);
        }
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.reward.ftbquests.xp", new Object[0]) + ": " + TextFormatting.GREEN + "+" + this.xp;
    }
    
    @Override
    public String getButtonText() {
        return "+" + this.xp;
    }
}
