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

public class XPLevelsReward extends Reward
{
    public int xpLevels;
    
    public XPLevelsReward(final Quest quest) {
        super(quest);
        this.xpLevels = 1;
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.XP_LEVELS;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("xp_levels", this.xpLevels);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.xpLevels = nbt.func_74762_e("xp_levels");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.xpLevels);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.xpLevels = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("xp_levels", () -> this.xpLevels, v -> this.xpLevels = v, 1, 1, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.reward.ftbquests.xp_levels", new Object[0]));
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        player.func_82242_a(this.xpLevels);
        if (notify) {
            final ITextComponent text = (ITextComponent)new TextComponentString("+" + this.xpLevels);
            text.func_150256_b().func_150238_a(TextFormatting.GREEN);
            new MessageDisplayRewardToast(this.id, new TextComponentTranslation("ftbquests.reward.ftbquests.xp_levels", new Object[0]).func_150258_a(": ").func_150257_a(text), (Icon)Icon.EMPTY).sendTo(player);
        }
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.reward.ftbquests.xp_levels", new Object[0]) + ": " + TextFormatting.GREEN + "+" + this.xpLevels;
    }
    
    @Override
    public String getButtonText() {
        return "+" + this.xpLevels;
    }
}
