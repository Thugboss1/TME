// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import com.feed_the_beast.ftbquests.gui.GuiRewardNotifications;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import java.util.UUID;
import java.util.Random;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.Quest;

public class LootReward extends RandomReward
{
    public LootReward(final Quest quest) {
        super(quest);
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.LOOT;
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        if (this.getTable() == null) {
            return;
        }
        final int totalWeight = this.getTable().getTotalWeight(true);
        if (totalWeight <= 0) {
            return;
        }
        for (int i = 0; i < this.getTable().lootSize; ++i) {
            final int number = player.field_70170_p.field_73012_v.nextInt(totalWeight) + 1;
            int currentWeight = this.getTable().emptyWeight;
            if (currentWeight < number) {
                for (final WeightedReward reward : this.getTable().rewards) {
                    currentWeight += reward.weight;
                    if (currentWeight >= number) {
                        reward.reward.claim(player, notify);
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean automatedClaimPre(final TileEntity tileEntity, final List<ItemStack> items, final Random random, final UUID playerId, @Nullable final EntityPlayerMP player) {
        return false;
    }
    
    @Override
    public void automatedClaimPost(final TileEntity tileEntity, final UUID playerId, @Nullable final EntityPlayerMP player) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addMouseOverText(final List<String> list) {
        if (this.getTable() != null) {
            this.getTable().addMouseOverText(list, true, true);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
        if (canClick) {
            new GuiRewardNotifications().openGui();
        }
        super.onButtonClicked(canClick);
    }
    
    @Override
    public boolean getExcludeFromClaimAll() {
        return true;
    }
}
