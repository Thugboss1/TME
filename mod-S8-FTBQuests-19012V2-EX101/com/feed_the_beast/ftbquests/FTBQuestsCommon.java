// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests;

import com.feed_the_beast.ftbquests.quest.QuestData;
import java.util.UUID;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import javax.annotation.Nullable;
import net.minecraft.world.World;

public class FTBQuestsCommon
{
    public void preInit() {
    }
    
    @Nullable
    public QuestFile getQuestFile(@Nullable final World world) {
        return ServerQuestFile.INSTANCE;
    }
    
    @Nullable
    public QuestFile getQuestFile(final boolean clientSide) {
        return ServerQuestFile.INSTANCE;
    }
    
    public void setTaskGuiProviders() {
    }
    
    public void setRewardGuiProviders() {
    }
    
    public String getLanguageCode() {
        return "en_us";
    }
    
    public void openCustomIconGui(final ItemStack stack) {
    }
    
    @Nullable
    public QuestData getQuestData(@Nullable final World world, final UUID owner) {
        final QuestFile file = this.getQuestFile(world);
        return (file == null) ? null : file.getData(owner);
    }
}
