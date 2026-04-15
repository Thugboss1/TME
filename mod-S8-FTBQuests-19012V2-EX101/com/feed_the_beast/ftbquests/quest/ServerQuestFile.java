// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftbquests.net.edit.MessageDeleteObjectResponse;
import com.feed_the_beast.ftblib.lib.util.FileUtils;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import java.util.UUID;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import com.feed_the_beast.ftbquests.FTBQuests;
import io.sommers.packmode.api.PackModeAPI;
import net.minecraftforge.fml.common.Loader;
import java.io.File;
import com.feed_the_beast.ftblib.lib.data.Universe;

public class ServerQuestFile extends QuestFile
{
    public static ServerQuestFile INSTANCE;
    public final Universe universe;
    public boolean shouldSave;
    private boolean isLoading;
    private File folder;
    
    public ServerQuestFile(final Universe u) {
        this.shouldSave = false;
        this.isLoading = false;
        this.universe = u;
    }
    
    private String getFolderName() {
        if (this.universe.world.func_82736_K().func_82765_e("questfile")) {
            return this.universe.world.func_82736_K().func_82767_a("questfile");
        }
        if (Loader.isModLoaded("packmode")) {
            return getPackmodeFolderName();
        }
        return "normal";
    }
    
    private static String getPackmodeFolderName() {
        return PackModeAPI.getInstance().getCurrentPackMode();
    }
    
    public void load() {
        this.folderName = this.getFolderName();
        this.folder = new File(Loader.instance().getConfigDir(), "ftbquests/" + this.folderName);
        if (this.folder.exists()) {
            FTBQuests.LOGGER.info("Loading quests from " + this.folder.getAbsolutePath());
            this.isLoading = true;
            this.readDataFull(this.folder);
            this.isLoading = false;
        }
    }
    
    @Override
    public boolean isClient() {
        return false;
    }
    
    @Override
    public boolean isLoading() {
        return this.isLoading;
    }
    
    @Override
    public File getFolder() {
        return this.folder;
    }
    
    @Nullable
    @Override
    public ServerQuestData getData(final short team) {
        if (team == 0) {
            return null;
        }
        final ForgeTeam t = this.universe.getTeam(team);
        return t.isValid() ? ServerQuestData.get(t) : null;
    }
    
    @Nullable
    @Override
    public ServerQuestData getData(final String team) {
        if (team.isEmpty()) {
            return null;
        }
        final ForgeTeam t = this.universe.getTeam(team);
        return t.isValid() ? ServerQuestData.get(t) : null;
    }
    
    @Nullable
    @Override
    public ServerQuestData getData(final UUID player) {
        return this.getData(FTBLibAPI.getTeamID(player));
    }
    
    @Override
    public Collection<ServerQuestData> getAllData() {
        final Collection<ForgeTeam> teams = this.universe.getTeams();
        final List<ServerQuestData> list = new ArrayList<ServerQuestData>(teams.size());
        for (final ForgeTeam team : teams) {
            if (team.isValid()) {
                list.add(ServerQuestData.get(team));
            }
        }
        return list;
    }
    
    @Override
    public void deleteObject(final int id) {
        final QuestObjectBase object = this.getBase(id);
        if (object != null) {
            final File file = object.getFile();
            object.deleteChildren();
            object.deleteSelf();
            this.refreshIDMap();
            this.save();
            if (file != null) {
                FileUtils.deleteSafe(file);
            }
        }
        new MessageDeleteObjectResponse(id).sendToAll();
    }
    
    public void save() {
        this.shouldSave = true;
        this.universe.markDirty();
    }
    
    public void saveNow() {
        this.writeDataFull(this.getFolder());
    }
    
    public void unload() {
        if (this.shouldSave) {
            this.saveNow();
            this.shouldSave = false;
        }
        this.deleteChildren();
        this.deleteSelf();
    }
}
