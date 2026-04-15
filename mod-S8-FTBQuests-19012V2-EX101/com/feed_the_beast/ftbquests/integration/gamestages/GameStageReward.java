// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.gamestages;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.darkhax.gamestages.GameStageHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.reward.RewardAutoClaim;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.reward.Reward;

public class GameStageReward extends Reward
{
    public String stage;
    public boolean remove;
    
    public GameStageReward(final Quest quest) {
        super(quest);
        this.stage = "";
        this.remove = false;
        this.autoclaim = RewardAutoClaim.NO_TOAST;
    }
    
    @Override
    public RewardType getType() {
        return GameStagesIntegration.GAMESTAGE_REWARD;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("stage", this.stage);
        if (this.remove) {
            nbt.func_74757_a("remove", true);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.stage = nbt.func_74779_i("stage");
        this.remove = nbt.func_74767_n("remove");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.stage);
        data.writeBoolean(this.remove);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.stage = data.readString();
        this.remove = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("stage", () -> this.stage, v -> this.stage = v, "").setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.reward.ftbquests.gamestage", new Object[0]));
        config.addBool("remove", () -> this.remove, v -> this.remove = v, false);
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        if (this.remove) {
            GameStageHelper.removeStage((EntityPlayer)player, this.stage);
        }
        else {
            GameStageHelper.addStage((EntityPlayer)player, this.stage);
        }
        GameStageHelper.syncPlayer(player);
        if (notify) {
            if (this.remove) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("commands.gamestage.remove.target", new Object[] { this.stage }));
            }
            else {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("commands.gamestage.add.target", new Object[] { this.stage }));
            }
        }
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.reward.ftbquests.gamestage", new Object[0]) + ": " + TextFormatting.YELLOW + this.stage;
    }
}
