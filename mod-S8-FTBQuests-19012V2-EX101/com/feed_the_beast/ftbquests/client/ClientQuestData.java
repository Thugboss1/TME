// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import com.feed_the_beast.ftbquests.quest.reward.Reward;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftbquests.quest.QuestData;

public class ClientQuestData extends QuestData
{
    private final short teamUID;
    private final String teamID;
    private final ITextComponent displayName;
    
    public ClientQuestData(final short uid, final String id, final ITextComponent n) {
        this.teamUID = uid;
        this.teamID = id;
        this.displayName = n;
    }
    
    @Override
    public short getTeamUID() {
        return this.teamUID;
    }
    
    @Override
    public String getTeamID() {
        return this.teamID;
    }
    
    @Override
    public ITextComponent getDisplayName() {
        return this.displayName;
    }
    
    @Override
    public QuestFile getFile() {
        return ClientQuestFile.INSTANCE;
    }
    
    @Override
    public List<EntityPlayer> getOnlineMembers() {
        if (this == ClientQuestFile.INSTANCE.self) {
            return Collections.singletonList((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        }
        return Collections.emptyList();
    }
    
    public boolean isRewardClaimedSelf(final Reward reward) {
        return this.isRewardClaimed(Minecraft.func_71410_x().field_71439_g.func_110124_au(), reward);
    }
}
