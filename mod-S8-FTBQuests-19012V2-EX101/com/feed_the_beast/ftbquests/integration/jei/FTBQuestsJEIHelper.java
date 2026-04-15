// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import net.minecraftforge.fml.common.Loader;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class FTBQuestsJEIHelper
{
    public static int QUESTS;
    public static int LOOTCRATES;
    
    public static void refresh(final QuestObjectBase object) {
        final int i = object.refreshJEI();
        if (i != 0 && Loader.isModLoaded("jei")) {
            if ((i & FTBQuestsJEIHelper.QUESTS) != 0x0) {
                refreshQuests(object);
            }
            if ((i & FTBQuestsJEIHelper.LOOTCRATES) != 0x0) {
                refreshLootcrates(object);
            }
        }
    }
    
    private static void refreshQuests(final QuestObjectBase object) {
        QuestRegistry.INSTANCE.refresh(object);
    }
    
    private static void refreshLootcrates(final QuestObjectBase object) {
        LootCrateRegistry.INSTANCE.refresh();
    }
    
    static {
        FTBQuestsJEIHelper.QUESTS = 1;
        FTBQuestsJEIHelper.LOOTCRATES = 2;
    }
}
