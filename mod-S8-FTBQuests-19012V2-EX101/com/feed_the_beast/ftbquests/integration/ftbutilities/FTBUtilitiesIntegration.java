// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.ftbutilities;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftbutilities.data.Leaderboard;
import java.util.Comparator;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftbutilities.events.LeaderboardRegistryEvent;
import net.minecraftforge.common.MinecraftForge;

public class FTBUtilitiesIntegration
{
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)FTBUtilitiesIntegration.class);
    }
    
    @SubscribeEvent
    public static void registerLeaderboards(final LeaderboardRegistryEvent event) {
        event.register(new Leaderboard(new ResourceLocation("ftbquests", "progress"), (ITextComponent)new TextComponentTranslation("ftbquests.leaderboard_progress", new Object[0]), player -> {
            final QuestData data = ServerQuestFile.INSTANCE.getData(player.team.getUID());
            if (data == null) {
                return new TextComponentString("0%");
            }
            else {
                new TextComponentString(ServerQuestFile.INSTANCE.getRelativeProgress(data) + "%");
                return;
            }
        }, (Comparator)Comparator.comparingLong(player -> {
            final QuestData data2 = ServerQuestFile.INSTANCE.getData(player.team.getUID());
            return (data2 == null) ? 0L : (-ServerQuestFile.INSTANCE.getRelativeProgress(data2));
        }), player -> {
            final QuestData data3 = ServerQuestFile.INSTANCE.getData(player.team.getUID());
            return data3 != null && ServerQuestFile.INSTANCE.isStarted(data3);
        }));
    }
}
