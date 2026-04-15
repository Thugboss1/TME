// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import noppes.npcs.api.handler.data.IQuest;
import java.util.Collection;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuestCategory;
import java.util.List;
import noppes.npcs.NoppesStringUtils;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import noppes.npcs.util.NBTJsonUtil;
import java.util.Iterator;
import noppes.npcs.LogWriter;
import java.io.File;
import noppes.npcs.CustomNpcs;
import noppes.npcs.controllers.data.Quest;
import noppes.npcs.controllers.data.QuestCategory;
import java.util.HashMap;
import noppes.npcs.api.handler.IQuestHandler;

public class QuestController implements IQuestHandler
{
    public HashMap<Integer, QuestCategory> categoriesSync;
    public HashMap<Integer, QuestCategory> categories;
    public HashMap<Integer, Quest> quests;
    public static QuestController instance;
    private int lastUsedCatID;
    private int lastUsedQuestID;
    
    public QuestController() {
        this.categoriesSync = new HashMap<Integer, QuestCategory>();
        this.categories = new HashMap<Integer, QuestCategory>();
        this.quests = new HashMap<Integer, Quest>();
        this.lastUsedCatID = 0;
        this.lastUsedQuestID = 0;
        QuestController.instance = this;
    }
    
    public void load() {
        this.categories.clear();
        this.quests.clear();
        this.lastUsedCatID = 0;
        this.lastUsedQuestID = 0;
        try {
            File file = new File(CustomNpcs.getWorldSaveDirectory(), "quests.dat");
            if (file.exists()) {
                this.loadCategoriesOld(file);
                file.delete();
                file = new File(CustomNpcs.getWorldSaveDirectory(), "quests.dat_old");
                if (file.exists()) {
                    file.delete();
                }
                return;
            }
        }
        catch (final Exception ex) {}
        final File dir = this.getDir();
        if (!dir.exists()) {
            dir.mkdir();
        }
        else {
            for (final File file2 : dir.listFiles()) {
                if (file2.isDirectory()) {
                    final QuestCategory category = this.loadCategoryDir(file2);
                    final Iterator<Integer> ite = category.quests.keySet().iterator();
                    while (ite.hasNext()) {
                        final int id = ite.next();
                        if (id > this.lastUsedQuestID) {
                            this.lastUsedQuestID = id;
                        }
                        final Quest quest = category.quests.get(id);
                        if (this.quests.containsKey(id)) {
                            LogWriter.error("Duplicate id " + quest.id + " from category " + category.title);
                            ite.remove();
                        }
                        else {
                            this.quests.put(id, quest);
                        }
                    }
                    ++this.lastUsedCatID;
                    category.id = this.lastUsedCatID;
                    this.categories.put(category.id, category);
                }
            }
        }
    }
    
    private QuestCategory loadCategoryDir(final File dir) {
        final QuestCategory category = new QuestCategory();
        category.title = dir.getName();
        for (final File file : dir.listFiles()) {
            if (file.isFile()) {
                if (file.getName().endsWith(".json")) {
                    try {
                        final Quest quest = new Quest(category);
                        quest.id = Integer.parseInt(file.getName().substring(0, file.getName().length() - 5));
                        quest.readNBTPartial(NBTJsonUtil.LoadFile(file));
                        category.quests.put(quest.id, quest);
                    }
                    catch (final Exception e) {
                        LogWriter.error("Error loading: " + file.getAbsolutePath(), e);
                    }
                }
            }
        }
        return category;
    }
    
    private void loadCategoriesOld(final File file) throws Exception {
        final NBTTagCompound nbttagcompound1 = CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file));
        this.lastUsedCatID = nbttagcompound1.func_74762_e("lastID");
        this.lastUsedQuestID = nbttagcompound1.func_74762_e("lastQuestID");
        final NBTTagList list = nbttagcompound1.func_150295_c("Data", 10);
        if (list != null) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final QuestCategory category = new QuestCategory();
                category.readNBT(list.func_150305_b(i));
                this.categories.put(category.id, category);
                this.saveCategory(category);
                final Iterator<Map.Entry<Integer, Quest>> ita = category.quests.entrySet().iterator();
                while (ita.hasNext()) {
                    final Map.Entry<Integer, Quest> entry = ita.next();
                    final Quest quest = entry.getValue();
                    quest.id = entry.getKey();
                    if (this.quests.containsKey(quest.id)) {
                        ita.remove();
                    }
                    else {
                        this.saveQuest(category, quest);
                    }
                }
            }
        }
    }
    
    public void removeCategory(final int category) {
        final QuestCategory cat = this.categories.get(category);
        if (cat == null) {
            return;
        }
        final File dir = new File(this.getDir(), cat.title);
        if (!dir.delete()) {
            return;
        }
        for (final int dia : cat.quests.keySet()) {
            this.quests.remove(dia);
        }
        this.categories.remove(category);
        Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_REMOVE, 3, category);
    }
    
    public void saveCategory(final QuestCategory category) {
        category.title = NoppesStringUtils.cleanFileName(category.title);
        if (this.categories.containsKey(category.id)) {
            final QuestCategory currentCategory = this.categories.get(category.id);
            if (!currentCategory.title.equals(category.title)) {
                while (this.containsCategoryName(category)) {
                    category.title += "_";
                }
                final File newdir = new File(this.getDir(), category.title);
                final File olddir = new File(this.getDir(), currentCategory.title);
                if (newdir.exists()) {
                    return;
                }
                if (!olddir.renameTo(newdir)) {
                    return;
                }
            }
            category.quests = currentCategory.quests;
        }
        else {
            if (category.id < 0) {
                ++this.lastUsedCatID;
                category.id = this.lastUsedCatID;
            }
            while (this.containsCategoryName(category)) {
                category.title += "_";
            }
            final File dir = new File(this.getDir(), category.title);
            if (!dir.exists()) {
                dir.mkdirs();
            }
        }
        this.categories.put(category.id, category);
        Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_UPDATE, 3, category.writeNBT(new NBTTagCompound()));
    }
    
    public boolean containsCategoryName(final QuestCategory category) {
        for (final QuestCategory cat : this.categories.values()) {
            if (cat.id != category.id && cat.title.equalsIgnoreCase(category.title)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean containsQuestName(final QuestCategory category, final Quest quest) {
        for (final Quest q : category.quests.values()) {
            if (q.id != quest.id && q.title.equalsIgnoreCase(quest.title)) {
                return true;
            }
        }
        return false;
    }
    
    public void saveQuest(final QuestCategory category, final Quest quest) {
        if (category == null) {
            return;
        }
        while (this.containsQuestName(quest.category, quest)) {
            quest.title += "_";
        }
        if (quest.id < 0) {
            ++this.lastUsedQuestID;
            quest.id = this.lastUsedQuestID;
        }
        this.quests.put(quest.id, quest);
        category.quests.put(quest.id, quest);
        final File dir = new File(this.getDir(), category.title);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        final File file = new File(dir, quest.id + ".json_new");
        final File file2 = new File(dir, quest.id + ".json");
        try {
            NBTJsonUtil.SaveFile(file, quest.writeToNBTPartial(new NBTTagCompound()));
            if (file2.exists()) {
                file2.delete();
            }
            file.renameTo(file2);
            Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_UPDATE, 2, quest.writeToNBT(new NBTTagCompound()), category.id);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void removeQuest(final Quest quest) {
        final File file = new File(new File(this.getDir(), quest.category.title), quest.id + ".json");
        if (!file.delete()) {
            return;
        }
        this.quests.remove(quest.id);
        quest.category.quests.remove(quest.id);
        Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_REMOVE, 2, quest.id);
    }
    
    private File getDir() {
        return new File(CustomNpcs.getWorldSaveDirectory(), "quests");
    }
    
    @Override
    public List<IQuestCategory> categories() {
        return new ArrayList<IQuestCategory>(this.categories.values());
    }
    
    @Override
    public IQuest get(final int id) {
        return this.quests.get(id);
    }
    
    static {
        QuestController.instance = new QuestController();
    }
}
