// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import com.feed_the_beast.ftbquests.gui.GuiSelectChoiceReward;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import java.util.UUID;
import java.util.Random;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.Quest;

public class ChoiceReward extends RandomReward
{
    public ChoiceReward(final Quest quest) {
        super(quest);
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.CHOICE;
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
    }
    
    @Override
    public boolean automatedClaimPre(final TileEntity tileEntity, final List<ItemStack> items, final Random random, final UUID playerId, @Nullable final EntityPlayerMP player) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addMouseOverText(final List<String> list) {
        if (this.getTable() != null) {
            this.getTable().addMouseOverText(list, false, false);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
        if (canClick) {
            GuiHelper.playClickSound();
            new GuiSelectChoiceReward(this).openGui();
        }
    }
    
    @Override
    public boolean getExcludeFromClaimAll() {
        return true;
    }
}
