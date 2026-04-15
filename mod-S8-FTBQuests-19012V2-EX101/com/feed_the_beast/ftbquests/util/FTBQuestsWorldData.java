// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import com.feed_the_beast.ftbquests.net.MessageSyncEditingMode;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.events.universe.UniverseClosedEvent;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import com.feed_the_beast.ftblib.events.universe.UniverseSavedEvent;
import io.sommers.packmode.api.PackModeAPI;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftblib.events.universe.UniverseLoadedEvent;
import java.util.List;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraftforge.fml.common.Mod;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;

@Mod.EventBusSubscriber(modid = "ftbquests")
public class FTBQuestsWorldData implements IConfigCallback
{
    public static FTBQuestsWorldData INSTANCE;
    public final Universe universe;
    public final List<String> extraFiles;
    
    @SubscribeEvent
    public static void onUniversePreLoaded(final UniverseLoadedEvent.Pre event) {
        FTBQuestsWorldData.INSTANCE = new FTBQuestsWorldData(event.getUniverse());
        if (ServerQuestFile.INSTANCE != null) {
            ServerQuestFile.INSTANCE.unload();
        }
        (ServerQuestFile.INSTANCE = new ServerQuestFile(event.getUniverse())).load();
        final int c = ServerQuestFile.INSTANCE.chapters.size();
        int q = 0;
        int t = 0;
        int r = 0;
        for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
            q += chapter.quests.size();
            for (final Quest quest : chapter.quests) {
                t += quest.tasks.size();
                r += quest.rewards.size();
            }
        }
        FTBQuests.LOGGER.info(String.format("Loaded %d chapters, %d quests, %d tasks and %d rewards. In total, %d objects", c, q, t, r, ServerQuestFile.INSTANCE.getAllObjects().size()));
        final NBTTagCompound nbt = event.getData("ftbquests");
        FTBQuestsWorldData.INSTANCE.extraFiles.clear();
        final NBTTagList list = nbt.func_150295_c("ExtraFiles", 8);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            FTBQuestsWorldData.INSTANCE.extraFiles.add(list.func_150307_f(i));
        }
        if (ServerQuestFile.INSTANCE.fileVersion != 9) {
            FTBQuests.LOGGER.info("File version changed " + ServerQuestFile.INSTANCE.fileVersion + " -> " + 9);
            ServerQuestFile.INSTANCE.saveNow();
        }
    }
    
    private static String getFolderName() {
        if (Loader.isModLoaded("packmode")) {
            return getPackmodeFolderName();
        }
        return "normal";
    }
    
    private static String getPackmodeFolderName() {
        return PackModeAPI.getInstance().getCurrentPackMode();
    }
    
    @SubscribeEvent
    public static void onUniverseSaved(final UniverseSavedEvent event) {
        if (ServerQuestFile.INSTANCE != null && ServerQuestFile.INSTANCE.shouldSave) {
            ServerQuestFile.INSTANCE.saveNow();
            ServerQuestFile.INSTANCE.shouldSave = false;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        if (!FTBQuestsWorldData.INSTANCE.extraFiles.isEmpty()) {
            final NBTTagList list = new NBTTagList();
            for (final String file : FTBQuestsWorldData.INSTANCE.extraFiles) {
                list.func_74742_a((NBTBase)new NBTTagString(file));
            }
            nbt.func_74782_a("ExtraFiles", (NBTBase)list);
        }
        if (!nbt.func_82582_d()) {
            event.setData("ftbquests", nbt);
        }
    }
    
    @SubscribeEvent
    public static void onUniverseClosed(final UniverseClosedEvent event) {
        if (ServerQuestFile.INSTANCE != null) {
            ServerQuestFile.INSTANCE.unload();
            ServerQuestFile.INSTANCE = null;
        }
        FTBQuestsWorldData.INSTANCE = null;
    }
    
    private FTBQuestsWorldData(final Universe u) {
        this.universe = u;
        this.extraFiles = new ArrayList<String>();
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        for (final EntityPlayerMP player : this.universe.server.func_184103_al().func_181057_v()) {
            new MessageSyncEditingMode(FTBQuests.canEdit((EntityPlayer)player)).sendTo(player);
        }
    }
}
