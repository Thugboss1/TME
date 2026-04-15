// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import java.util.List;
import com.feed_the_beast.ftbquests.quest.reward.RewardAutoClaim;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.Iterator;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.function.Predicate;
import java.util.ArrayList;

public enum QuestRegistry
{
    INSTANCE;
    
    public final ArrayList<QuestWrapper> list;
    
    private QuestRegistry() {
        this.list = new ArrayList<QuestWrapper>();
    }
    
    public void removeQuestIf(final Predicate<QuestWrapper> shouldRemove) {
        if (FTBQuestsJEIIntegration.runtime == null || this.list.isEmpty()) {
            return;
        }
        final Iterator<QuestWrapper> iterator = this.list.iterator();
        while (iterator.hasNext()) {
            final QuestWrapper wrapper = iterator.next();
            if (!shouldRemove.test(wrapper)) {
                continue;
            }
            FTBQuestsJEIIntegration.runtime.getRecipeRegistry().removeRecipe((IRecipeWrapper)wrapper, "ftbquests.quests");
            iterator.remove();
        }
    }
    
    public void refresh(final QuestObjectBase object) {
        if (object instanceof Chapter) {
            final Chapter chapter = (Chapter)object;
            this.removeQuestIf(wrapper -> wrapper.quest.chapter.id == chapter.id);
            this.refreshChapter(chapter);
            return;
        }
        if (object instanceof Quest) {
            final Quest quest = (Quest)object;
            this.removeQuestIf(wrapper -> quest.id == wrapper.quest.id);
            this.refreshQuest(quest);
            return;
        }
        Task task = null;
        if (object instanceof Task) {
            task = (Task)object;
            this.removeQuestIf(wrapper -> task.quest.id == wrapper.quest.id);
            this.refreshQuest(task.quest);
            return;
        }
        if (object instanceof Reward) {
            final Reward task2 = (Reward)object;
            this.removeQuestIf(wrapper -> task.quest.id == wrapper.quest.id);
            this.refreshQuest(task2.quest);
            return;
        }
        FTBQuests.LOGGER.info("Doing full refresh, received {}", (Object)object.getClass());
        this.refresh();
    }
    
    public void refreshChapter(final Chapter chapter) {
        for (final Quest quest : chapter.quests) {
            this.refreshQuest(quest);
        }
    }
    
    public void refreshQuest(final Quest quest) {
        if (quest.rewards.isEmpty() || quest.disableJEI.get(ClientQuestFile.INSTANCE.defaultQuestDisableJEI)) {
            return;
        }
        final List<Reward> rewards = new ArrayList<Reward>();
        for (final Reward reward : quest.rewards) {
            if (reward.getAutoClaimType() != RewardAutoClaim.INVISIBLE && reward.getIngredient() != null) {
                rewards.add(reward);
            }
        }
        if (!rewards.isEmpty()) {
            final QuestWrapper wrapper = new QuestWrapper(quest, rewards);
            this.list.add(wrapper);
            FTBQuestsJEIIntegration.runtime.getRecipeRegistry().addRecipe((IRecipeWrapper)wrapper, "ftbquests.quests");
        }
    }
    
    public void refresh() {
        this.removeQuestIf(wrapper -> true);
        this.list.clear();
        if (ClientQuestFile.exists()) {
            for (final Chapter chapter : ClientQuestFile.INSTANCE.chapters) {
                this.refreshChapter(chapter);
            }
        }
    }
}
