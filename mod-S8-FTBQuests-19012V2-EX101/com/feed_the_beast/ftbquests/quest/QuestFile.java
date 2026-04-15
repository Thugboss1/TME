// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import java.util.Collections;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import java.util.Random;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftbquests.events.ClearFileCacheEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.config.ConfigTimer;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigItemStack;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.icon.IconAnimation;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraftforge.registries.ForgeRegistry;
import com.feed_the_beast.ftblib.FTBLibConfig;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftbquests.events.CustomTaskEvent;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftbquests.quest.reward.CustomReward;
import com.feed_the_beast.ftbquests.quest.task.CustomTask;
import com.feed_the_beast.ftbquests.util.SNBT;
import net.minecraft.nbt.NBTTagString;
import com.feed_the_beast.ftbquests.util.SNBTTagCompound;
import net.minecraft.nbt.NBTBase;
import com.latmod.mods.itemfilters.item.ItemMissing;
import net.minecraft.nbt.NBTTagList;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.task.Task;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.net.MessageDisplayCompletionToast;
import com.feed_the_beast.ftbquests.events.ObjectCompletedEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import java.io.File;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.loot.EntityWeight;
import com.feed_the_beast.ftbquests.quest.reward.RewardAutoClaim;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import java.util.List;

public abstract class QuestFile extends QuestObject
{
    public static final int VERSION = 9;
    public final List<Chapter> chapters;
    public final List<RewardTable> rewardTables;
    private final Int2ObjectOpenHashMap<QuestObjectBase> map;
    public final List<ItemStack> emergencyItems;
    public Ticks emergencyItemsCooldown;
    public int fileVersion;
    public boolean defaultRewardTeam;
    public boolean defaultTeamConsumeItems;
    public RewardAutoClaim defaultRewardAutoClaim;
    public String defaultQuestShape;
    public boolean defaultQuestDisableJEI;
    public boolean dropLootCrates;
    public final EntityWeight lootCrateNoDrop;
    public boolean disableGui;
    public String folderName;
    public double gridScale;
    
    public QuestFile() {
        this.id = 1;
        this.fileVersion = 0;
        this.chapters = new ArrayList<Chapter>();
        this.rewardTables = new ArrayList<RewardTable>();
        this.map = (Int2ObjectOpenHashMap<QuestObjectBase>)new Int2ObjectOpenHashMap();
        this.emergencyItems = new ArrayList<ItemStack>();
        this.emergencyItemsCooldown = Ticks.MINUTE.x(5L);
        this.defaultRewardTeam = false;
        this.defaultTeamConsumeItems = false;
        this.defaultRewardAutoClaim = RewardAutoClaim.DISABLED;
        this.defaultQuestShape = "circle";
        this.defaultQuestDisableJEI = false;
        this.dropLootCrates = false;
        this.lootCrateNoDrop = new EntityWeight();
        this.lootCrateNoDrop.passive = 4000;
        this.lootCrateNoDrop.monster = 600;
        this.lootCrateNoDrop.boss = 0;
        this.disableGui = false;
        this.folderName = "";
        this.gridScale = 0.5;
    }
    
    public abstract boolean isClient();
    
    @Override
    public QuestFile getQuestFile() {
        return this;
    }
    
    @Override
    public QuestObjectType getObjectType() {
        return QuestObjectType.FILE;
    }
    
    public boolean isLoading() {
        return false;
    }
    
    public boolean canEdit() {
        return false;
    }
    
    public File getFolder() {
        throw new IllegalStateException("This quest file doesn't have a folder!");
    }
    
    @Override
    public int getRelativeProgressFromChildren(final QuestData data) {
        int progress = 0;
        for (final Chapter chapter : this.chapters) {
            progress += chapter.getRelativeProgress(data);
        }
        return QuestObject.getRelativeProgressFromChildren(progress, this.chapters.size());
    }
    
    @Override
    public void onCompleted(final QuestData data, final List<EntityPlayerMP> onlineMembers, final List<EntityPlayerMP> notifiedPlayers) {
        super.onCompleted(data, onlineMembers, notifiedPlayers);
        new ObjectCompletedEvent.FileEvent(data, this, onlineMembers, notifiedPlayers).post();
        if (!this.disableToast) {
            for (final EntityPlayerMP player : notifiedPlayers) {
                new MessageDisplayCompletionToast(this.id).sendTo(player);
            }
        }
    }
    
    @Override
    public void changeProgress(final QuestData data, final ChangeProgress type) {
        for (final Chapter chapter : this.chapters) {
            chapter.changeProgress(data, type);
        }
    }
    
    @Override
    public void deleteSelf() {
        this.invalid = true;
    }
    
    @Override
    public void deleteChildren() {
        for (final Chapter chapter : this.chapters) {
            chapter.deleteChildren();
            chapter.invalid = true;
        }
        this.chapters.clear();
        for (final RewardTable table : this.rewardTables) {
            table.deleteChildren();
            table.invalid = true;
        }
        this.rewardTables.clear();
    }
    
    @Nullable
    public QuestObjectBase getBase(final int id) {
        if (id == 0) {
            return null;
        }
        if (id == 1) {
            return this;
        }
        final QuestObjectBase object = (QuestObjectBase)this.map.get(id);
        return (object == null || object.invalid) ? null : object;
    }
    
    @Nullable
    public QuestObject get(final int id) {
        final QuestObjectBase object = this.getBase(id);
        return (object instanceof QuestObject) ? ((QuestObject)object) : null;
    }
    
    @Nullable
    public QuestObjectBase remove(final int id) {
        final QuestObjectBase object = (QuestObjectBase)this.map.remove(id);
        if (object != null) {
            if (object instanceof QuestObject) {
                final QuestObject o = (QuestObject)object;
                for (final Chapter chapter : this.chapters) {
                    for (final Quest quest : chapter.quests) {
                        quest.dependencies.remove(o);
                    }
                }
            }
            object.invalid = true;
            this.refreshIDMap();
            return object;
        }
        return null;
    }
    
    @Nullable
    public Chapter getChapter(final int id) {
        final QuestObjectBase object = this.getBase(id);
        return (object instanceof Chapter) ? ((Chapter)object) : null;
    }
    
    @Nullable
    public Quest getQuest(final int id) {
        final QuestObjectBase object = this.getBase(id);
        return (object instanceof Quest) ? ((Quest)object) : null;
    }
    
    @Nullable
    public Task getTask(final int id) {
        final QuestObjectBase object = this.getBase(id);
        return (object instanceof Task) ? ((Task)object) : null;
    }
    
    @Nullable
    public Reward getReward(final int id) {
        final QuestObjectBase object = this.getBase(id);
        return (object instanceof Reward) ? ((Reward)object) : null;
    }
    
    @Nullable
    public RewardTable getRewardTable(final int id) {
        final QuestObjectBase object = this.getBase(id);
        return (object instanceof RewardTable) ? ((RewardTable)object) : null;
    }
    
    @Nullable
    public LootCrate getLootCrate(final String id) {
        if (!id.startsWith("#")) {
            for (final RewardTable table : this.rewardTables) {
                if (table.lootCrate != null && table.lootCrate.stringID.equals(id)) {
                    return table.lootCrate;
                }
            }
        }
        final RewardTable table2 = this.getRewardTable(this.getID(id));
        return (table2 == null) ? null : table2.lootCrate;
    }
    
    @Nullable
    public RewardTable getRewardTable(final String id) {
        final LootCrate crate = this.getLootCrate(id);
        return (crate != null) ? crate.table : this.getRewardTable(this.getID(id));
    }
    
    public void refreshIDMap() {
        this.clearCachedData();
        this.map.clear();
        for (final RewardTable table : this.rewardTables) {
            this.map.put(table.id, (Object)table);
        }
        for (final Chapter chapter : this.chapters) {
            this.map.put(chapter.id, (Object)chapter);
            for (final Quest quest : chapter.quests) {
                this.map.put(quest.id, (Object)quest);
                for (final Task task : quest.tasks) {
                    this.map.put(task.id, (Object)task);
                }
                for (final Reward reward : quest.rewards) {
                    this.map.put(reward.id, (Object)reward);
                }
            }
        }
        this.clearCachedData();
    }
    
    public QuestObjectBase create(final QuestObjectType type, final int parent, final NBTTagCompound extra) {
        switch (type) {
            case CHAPTER: {
                return new Chapter(this);
            }
            case QUEST: {
                final Chapter chapter = this.getChapter(parent);
                if (chapter != null) {
                    return new Quest(chapter);
                }
                throw new IllegalArgumentException("Parent chapter not found!");
            }
            case TASK: {
                final Quest quest = this.getQuest(parent);
                if (quest == null) {
                    throw new IllegalArgumentException("Parent quest not found!");
                }
                final Task task = TaskType.createTask(quest, extra.func_74779_i("type"));
                if (task != null) {
                    return task;
                }
                throw new IllegalArgumentException("Unknown task type!");
            }
            case REWARD: {
                final Quest quest = this.getQuest(parent);
                if (quest == null) {
                    throw new IllegalArgumentException("Parent quest not found!");
                }
                final Reward reward = RewardType.createReward(quest, extra.func_74779_i("type"));
                if (reward != null) {
                    return reward;
                }
                throw new IllegalArgumentException("Unknown reward type!");
            }
            case REWARD_TABLE: {
                return new RewardTable(this);
            }
            default: {
                throw new IllegalArgumentException("Unknown type: " + type);
            }
        }
    }
    
    @Override
    public final void writeData(final NBTTagCompound nbt) {
        nbt.func_74768_a("version", 9);
        super.writeData(nbt);
        nbt.func_74757_a("default_reward_team", this.defaultRewardTeam);
        nbt.func_74757_a("default_consume_items", this.defaultTeamConsumeItems);
        nbt.func_74778_a("default_autoclaim_rewards", this.defaultRewardAutoClaim.getId());
        nbt.func_74778_a("default_quest_shape", this.defaultQuestShape);
        nbt.func_74757_a("default_quest_disable_jei", this.defaultQuestDisableJEI);
        if (!this.emergencyItems.isEmpty()) {
            final NBTTagList list = new NBTTagList();
            for (final ItemStack stack : this.emergencyItems) {
                list.func_74742_a(ItemMissing.write(stack, true));
            }
            nbt.func_74782_a("emergency_items", (NBTBase)list);
        }
        nbt.func_74778_a("emergency_items_cooldown", this.emergencyItemsCooldown.toString());
        nbt.func_74757_a("drop_loot_crates", this.dropLootCrates);
        final NBTTagCompound nbt2 = new SNBTTagCompound();
        this.lootCrateNoDrop.writeData(nbt2);
        nbt.func_74782_a("loot_crate_no_drop", (NBTBase)nbt2);
        nbt.func_74757_a("disable_gui", this.disableGui);
        nbt.func_74780_a("grid_scale", this.gridScale);
    }
    
    @Override
    public final void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.defaultRewardTeam = nbt.func_74767_n("default_reward_team");
        this.defaultTeamConsumeItems = nbt.func_74767_n("default_consume_items");
        this.defaultRewardAutoClaim = (RewardAutoClaim)RewardAutoClaim.NAME_MAP_NO_DEFAULT.get(nbt.func_74779_i("default_autoclaim_rewards"));
        this.defaultQuestShape = nbt.func_74779_i("default_quest_shape");
        if (this.defaultQuestShape.equals("default")) {
            this.defaultQuestShape = "";
        }
        this.defaultQuestDisableJEI = nbt.func_74767_n("default_quest_disable_jei");
        this.emergencyItems.clear();
        final NBTTagList list = nbt.func_150295_c("emergency_items", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ItemStack stack = ItemMissing.read((NBTBase)list.func_150305_b(i));
            if (!stack.func_190926_b()) {
                this.emergencyItems.add(stack);
            }
        }
        final Ticks t = Ticks.get(nbt.func_74779_i("emergency_items_cooldown"));
        this.emergencyItemsCooldown = (t.hasTicks() ? t : Ticks.MINUTE.x(5L));
        this.dropLootCrates = nbt.func_74767_n("drop_loot_crates");
        if (nbt.func_74764_b("loot_crate_no_drop")) {
            this.lootCrateNoDrop.readData(nbt.func_74775_l("loot_crate_no_drop"));
        }
        this.disableGui = nbt.func_74767_n("disable_gui");
        this.gridScale = nbt.func_74769_h("grid_scale");
        if (this.gridScale == 0.0) {
            this.gridScale = 0.5;
        }
    }
    
    private NBTTagCompound createIndex(final Iterable<? extends QuestObjectBase> list) {
        final NBTTagList index = new NBTTagList();
        for (final QuestObjectBase o : list) {
            index.func_74742_a((NBTBase)new NBTTagString(QuestObjectBase.getCodeString(o.id)));
        }
        final NBTTagCompound nbt = new SNBTTagCompound();
        nbt.func_74782_a("index", (NBTBase)index);
        return nbt;
    }
    
    public int[] readIndex(final File dir, final String name) {
        final NBTTagCompound nbt = SNBT.readOrTransform(dir, name);
        if (nbt == null) {
            return new int[0];
        }
        int[] ai = nbt.func_74759_k("index");
        if (ai.length > 0) {
            if (this instanceof ServerQuestFile) {
                ((ServerQuestFile)this).save();
            }
            return ai;
        }
        final NBTTagList list = nbt.func_150295_c("index", 8);
        ai = new int[list.func_74745_c()];
        for (int i = 0; i < ai.length; ++i) {
            ai[i] = this.getID(list.func_150307_f(i));
        }
        return ai;
    }
    
    public final void writeDataFull(final File folder) {
        NBTTagCompound out = new SNBTTagCompound();
        this.writeData(out);
        SNBT.write(new File(folder, "file.snbt"), out);
        SNBT.write(new File(folder, "chapters/index.snbt"), this.createIndex(this.chapters));
        SNBT.write(new File(folder, "reward_tables/index.snbt"), this.createIndex(this.rewardTables));
        for (final Chapter chapter : this.chapters) {
            out = new SNBTTagCompound();
            chapter.writeData(out);
            final String chapterPath = "chapters/" + QuestObjectBase.getCodeString(chapter) + "/";
            SNBT.write(new File(folder, chapterPath + "chapter.snbt"), out);
            if (!chapter.quests.isEmpty()) {
                for (final Quest quest : chapter.quests) {
                    if (quest.invalid) {
                        continue;
                    }
                    out = new SNBTTagCompound();
                    quest.writeData(out);
                    if (!quest.tasks.isEmpty()) {
                        final NBTTagList t = new NBTTagList();
                        for (final Task task : quest.tasks) {
                            final TaskType type = task.getType();
                            final NBTTagCompound nbt3 = new SNBTTagCompound();
                            nbt3.func_74778_a("uid", task.getCodeString());
                            nbt3.func_74778_a("type", type.getTypeForNBT());
                            task.writeData(nbt3);
                            t.func_74742_a((NBTBase)nbt3);
                        }
                        if (!t.func_82582_d()) {
                            out.func_74782_a("tasks", (NBTBase)t);
                        }
                    }
                    if (!quest.rewards.isEmpty()) {
                        final NBTTagList r = new NBTTagList();
                        for (final Reward reward : quest.rewards) {
                            final RewardType type2 = reward.getType();
                            final NBTTagCompound nbt3 = new SNBTTagCompound();
                            nbt3.func_74778_a("uid", reward.getCodeString());
                            nbt3.func_74778_a("type", type2.getTypeForNBT());
                            reward.writeData(nbt3);
                            r.func_74742_a((NBTBase)nbt3);
                        }
                        if (!r.func_82582_d()) {
                            out.func_74782_a("rewards", (NBTBase)r);
                        }
                    }
                    SNBT.write(new File(folder, chapterPath + QuestObjectBase.getCodeString(quest) + ".snbt"), out);
                }
            }
        }
        for (final RewardTable table : this.rewardTables) {
            out = new SNBTTagCompound();
            table.writeData(out);
            SNBT.write(new File(folder, "reward_tables/" + QuestObjectBase.getCodeString(table) + ".snbt"), out);
        }
    }
    
    public final void readDataFull(final File folder) {
        NBTTagCompound nbt = SNBT.readOrTransform(folder, "file");
        if (nbt != null) {
            this.fileVersion = nbt.func_74762_e("version");
            this.readData(nbt);
        }
        this.chapters.clear();
        this.rewardTables.clear();
        final Int2ObjectOpenHashMap<NBTTagCompound> questFileCache = (Int2ObjectOpenHashMap<NBTTagCompound>)new Int2ObjectOpenHashMap();
        for (final int i : this.readIndex(folder, "chapters/index")) {
            final Chapter chapter = new Chapter(this);
            chapter.id = i;
            this.chapters.add(chapter);
            final File[] files = new File(folder, "chapters/" + QuestObjectBase.getCodeString(chapter)).listFiles();
            if (files != null && files.length > 0) {
                for (final File f : files) {
                    if (!f.getName().equals("chapter.snbt") && !f.getName().equals("chapter.nbt")) {
                        try {
                            final Quest quest = new Quest(chapter);
                            quest.id = Long.decode("#" + f.getName().replace(".nbt", "").replace(".snbt", "")).intValue();
                            nbt = SNBT.readOrTransform(chapter.file.getFolder(), "chapters/" + QuestObjectBase.getCodeString(chapter) + "/" + QuestObjectBase.getCodeString(quest));
                            if (nbt != null) {
                                questFileCache.put(quest.id, (Object)nbt);
                                final NBTTagList t = nbt.func_150295_c("tasks", 10);
                                for (int k = 0; k < t.func_74745_c(); ++k) {
                                    final NBTTagCompound tt = t.func_150305_b(k);
                                    Task task = TaskType.createTask(quest, tt.func_74779_i("type"));
                                    if (task == null) {
                                        task = new CustomTask(quest);
                                        task.title = "Unknown type: " + tt.func_74779_i("type");
                                    }
                                    task.id = tt.func_74762_e("uid");
                                    if (task.id == 0) {
                                        task.id = this.getID(tt.func_74779_i("uid"));
                                    }
                                    quest.tasks.add(task);
                                }
                                final NBTTagList r = nbt.func_150295_c("rewards", 10);
                                for (int j = 0; j < r.func_74745_c(); ++j) {
                                    final NBTTagCompound rt = r.func_150305_b(j);
                                    Reward reward = RewardType.createReward(quest, rt.func_74779_i("type"));
                                    if (reward == null) {
                                        reward = new CustomReward(quest);
                                        reward.title = "Unknown type: " + rt.func_74779_i("type");
                                    }
                                    reward.id = rt.func_74762_e("uid");
                                    if (reward.id == 0) {
                                        reward.id = this.getID(rt.func_74779_i("uid"));
                                    }
                                    quest.rewards.add(reward);
                                }
                                chapter.quests.add(quest);
                            }
                        }
                        catch (final Exception ex) {
                            FTBQuests.LOGGER.warn("Failed to read quest ID " + f.getName());
                        }
                    }
                }
            }
        }
        for (final int i : this.readIndex(folder, "reward_tables/index")) {
            final RewardTable table = new RewardTable(this);
            table.id = i;
            this.rewardTables.add(table);
        }
        this.refreshIDMap();
        for (final Chapter chapter2 : this.chapters) {
            nbt = SNBT.readOrTransform(folder, "chapters/" + QuestObjectBase.getCodeString(chapter2) + "/chapter");
            if (nbt != null) {
                chapter2.readData(nbt);
            }
            for (final Quest quest2 : chapter2.quests) {
                nbt = (NBTTagCompound)questFileCache.get(quest2.id);
                if (nbt == null) {
                    continue;
                }
                quest2.readData(nbt);
                final NBTTagList t2 = nbt.func_150295_c("tasks", 10);
                for (int l = 0; l < t2.func_74745_c(); ++l) {
                    quest2.tasks.get(l).readData(t2.func_150305_b(l));
                }
                final NBTTagList r2 = nbt.func_150295_c("rewards", 10);
                for (int m = 0; m < r2.func_74745_c(); ++m) {
                    quest2.rewards.get(m).readData(r2.func_150305_b(m));
                }
            }
        }
        for (final RewardTable table2 : this.rewardTables) {
            nbt = SNBT.readOrTransform(folder, "reward_tables/" + QuestObjectBase.getCodeString(table2));
            if (nbt != null) {
                table2.readData(nbt);
            }
        }
        for (final Chapter chapter2 : this.chapters) {
            for (final Quest quest2 : chapter2.quests) {
                quest2.verifyDependencies(true);
            }
        }
        for (final QuestObjectBase object : this.getAllObjects()) {
            if (object instanceof CustomTask) {
                new CustomTaskEvent((CustomTask)object).post();
            }
        }
    }
    
    @Override
    public final void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeCollection((Collection)this.emergencyItems, DataOut.ITEM_STACK);
        data.writeVarLong(this.emergencyItemsCooldown.ticks());
        data.writeBoolean(this.defaultRewardTeam);
        data.writeBoolean(this.defaultTeamConsumeItems);
        RewardAutoClaim.NAME_MAP_NO_DEFAULT.write(data, (Object)this.defaultRewardAutoClaim);
        data.writeString(this.defaultQuestShape);
        data.writeBoolean(this.defaultQuestDisableJEI);
        data.writeBoolean(this.dropLootCrates);
        this.lootCrateNoDrop.writeNetData(data);
        data.writeBoolean(this.disableGui);
        data.writeString(this.folderName);
        data.writeDouble(this.gridScale);
    }
    
    @Override
    public final void readNetData(final DataIn data) {
        super.readNetData(data);
        data.readCollection((Collection)this.emergencyItems, DataIn.ITEM_STACK);
        this.emergencyItemsCooldown = Ticks.get(data.readVarLong());
        this.defaultRewardTeam = data.readBoolean();
        this.defaultTeamConsumeItems = data.readBoolean();
        this.defaultRewardAutoClaim = (RewardAutoClaim)RewardAutoClaim.NAME_MAP_NO_DEFAULT.read(data);
        this.defaultQuestShape = data.readString();
        this.defaultQuestDisableJEI = data.readBoolean();
        this.dropLootCrates = data.readBoolean();
        this.lootCrateNoDrop.readNetData(data);
        this.disableGui = data.readBoolean();
        this.folderName = data.readString();
        this.gridScale = data.readDouble();
    }
    
    public final void writeNetDataFull(final DataOut data) {
        final int pos = data.getPosition();
        this.writeNetData(data);
        data.writeVarInt(this.rewardTables.size());
        for (final RewardTable table : this.rewardTables) {
            data.writeInt(table.id);
        }
        data.writeVarInt(this.chapters.size());
        final ForgeRegistry<TaskType> taskTypes = TaskType.getRegistry();
        final ForgeRegistry<RewardType> rewardTypes = RewardType.getRegistry();
        for (final Chapter chapter : this.chapters) {
            data.writeInt(chapter.id);
            data.writeVarInt(chapter.quests.size());
            for (final Quest quest : chapter.quests) {
                data.writeInt(quest.id);
                data.writeVarInt(quest.tasks.size());
                for (final Task task : quest.tasks) {
                    data.writeVarInt(taskTypes.getID((IForgeRegistryEntry)task.getType()));
                    data.writeInt(task.id);
                }
                data.writeVarInt(quest.rewards.size());
                for (final Reward reward : quest.rewards) {
                    data.writeVarInt(rewardTypes.getID((IForgeRegistryEntry)reward.getType()));
                    data.writeInt(reward.id);
                }
            }
        }
        for (final RewardTable table2 : this.rewardTables) {
            table2.writeNetData(data);
        }
        for (final Chapter chapter : this.chapters) {
            chapter.writeNetData(data);
            for (final Quest quest : chapter.quests) {
                quest.writeNetData(data);
                for (final Task task : quest.tasks) {
                    task.writeNetData(data);
                }
                for (final Reward reward : quest.rewards) {
                    reward.writeNetData(data);
                }
            }
        }
        if (FTBLibConfig.debugging.print_more_info) {
            FTBQuests.LOGGER.info("Wrote " + (data.getPosition() - pos) + " bytes");
        }
    }
    
    public final void readNetDataFull(final DataIn data) {
        final int pos = data.getPosition();
        this.readNetData(data);
        this.chapters.clear();
        this.rewardTables.clear();
        for (int rtl = data.readVarInt(), i = 0; i < rtl; ++i) {
            final RewardTable table = new RewardTable(this);
            table.id = data.readInt();
            this.rewardTables.add(table);
        }
        final ForgeRegistry<TaskType> taskTypes = TaskType.getRegistry();
        final ForgeRegistry<RewardType> rewardTypes = RewardType.getRegistry();
        for (int c = data.readVarInt(), j = 0; j < c; ++j) {
            final Chapter chapter = new Chapter(this);
            chapter.id = data.readInt();
            this.chapters.add(chapter);
            for (int q = data.readVarInt(), k = 0; k < q; ++k) {
                final Quest quest = new Quest(chapter);
                quest.id = data.readInt();
                chapter.quests.add(quest);
                for (int t = data.readVarInt(), l = 0; l < t; ++l) {
                    final TaskType type = (TaskType)taskTypes.getValue(data.readVarInt());
                    final Task task = type.provider.create(quest);
                    task.id = data.readInt();
                    quest.tasks.add(task);
                }
                for (int r = data.readVarInt(), m = 0; m < r; ++m) {
                    final RewardType type2 = (RewardType)rewardTypes.getValue(data.readVarInt());
                    final Reward reward = type2.provider.create(quest);
                    reward.id = data.readInt();
                    quest.rewards.add(reward);
                }
            }
        }
        this.refreshIDMap();
        for (final RewardTable table2 : this.rewardTables) {
            table2.readNetData(data);
        }
        final Iterator<Chapter> iterator2 = this.chapters.iterator();
        while (iterator2.hasNext()) {
            final Chapter chapter = iterator2.next();
            chapter.readNetData(data);
            for (final Quest quest2 : chapter.quests) {
                quest2.readNetData(data);
                for (final Task task2 : quest2.tasks) {
                    task2.readNetData(data);
                }
                for (final Reward reward2 : quest2.rewards) {
                    reward2.readNetData(data);
                }
            }
        }
        for (final QuestObjectBase object : this.getAllObjects()) {
            if (object instanceof CustomTask) {
                new CustomTaskEvent((CustomTask)object).post();
            }
        }
        if (FTBLibConfig.debugging.print_more_info) {
            FTBQuests.LOGGER.info("Read " + (data.getPosition() - pos) + " bytes");
        }
    }
    
    @Override
    public int getParentID() {
        return 0;
    }
    
    @Nullable
    public abstract QuestData getData(final short p0);
    
    @Nullable
    public abstract QuestData getData(final String p0);
    
    @Nullable
    public final QuestData getData(final Entity player) {
        return this.getData(player.func_110124_au());
    }
    
    @Nullable
    public abstract QuestData getData(final UUID p0);
    
    public abstract Collection<? extends QuestData> getAllData();
    
    public abstract void deleteObject(final int p0);
    
    @Override
    public Icon getAltIcon() {
        final List<Icon> list = new ArrayList<Icon>();
        for (final Chapter chapter : this.chapters) {
            list.add(chapter.getIcon());
        }
        return IconAnimation.fromList((List)list, false);
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.file", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addList("emergency_items", (Collection)this.emergencyItems, (ConfigValue)new ConfigItemStack(ItemStack.field_190927_a), (Function)ConfigItemStack::new, (Function)ConfigItemStack::getStack);
        config.add("emergency_items_cooldown", (ConfigValue)new ConfigTimer(Ticks.NO_TICKS) {
            public Ticks getTimer() {
                return QuestFile.this.emergencyItemsCooldown;
            }
            
            public void setTimer(final Ticks t) {
                QuestFile.this.emergencyItemsCooldown = t;
            }
        }, (ConfigValue)new ConfigTimer(Ticks.MINUTE.x(5L)));
        config.addBool("drop_loot_crates", () -> this.dropLootCrates, v -> this.dropLootCrates = v, false);
        config.addBool("disable_gui", () -> this.disableGui, v -> this.disableGui = v, false);
        config.addDouble("grid_scale", () -> this.gridScale, v -> this.gridScale = v, 0.5, 0.03125, 8.0);
        final ConfigGroup defaultsGroup = config.getGroup("defaults");
        defaultsGroup.addBool("reward_team", () -> this.defaultRewardTeam, v -> this.defaultRewardTeam = v, false);
        defaultsGroup.addBool("consume_items", () -> this.defaultTeamConsumeItems, v -> this.defaultTeamConsumeItems = v, false);
        defaultsGroup.addEnum("autoclaim_rewards", () -> this.defaultRewardAutoClaim, v -> this.defaultRewardAutoClaim = v, (NameMap)RewardAutoClaim.NAME_MAP_NO_DEFAULT);
        defaultsGroup.addEnum("quest_shape", () -> this.defaultQuestShape, v -> this.defaultQuestShape = v, (NameMap)QuestShape.idMap);
        defaultsGroup.addBool("quest_disable_jei", () -> this.defaultQuestDisableJEI, v -> this.defaultQuestDisableJEI = v, false);
        final ConfigGroup d = config.getGroup("loot_crate_no_drop");
        d.addInt("passive", () -> this.lootCrateNoDrop.passive, v -> this.lootCrateNoDrop.passive = v, 0, 0, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitytype.passive", new Object[0]));
        d.addInt("monster", () -> this.lootCrateNoDrop.monster, v -> this.lootCrateNoDrop.monster = v, 0, 0, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitytype.monster", new Object[0]));
        d.addInt("boss", () -> this.lootCrateNoDrop.boss, v -> this.lootCrateNoDrop.boss = v, 0, 0, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitytype.boss", new Object[0]));
    }
    
    @Override
    public void clearCachedData() {
        super.clearCachedData();
        for (final Chapter chapter : this.chapters) {
            chapter.clearCachedData();
        }
        this.clearCachedProgress();
        new ClearFileCacheEvent(this).post();
    }
    
    public void clearCachedProgress() {
        for (final QuestData data : this.getAllData()) {
            data.progressCache = null;
            data.areDependenciesCompleteCache = null;
        }
    }
    
    public int newID() {
        return this.readID(0);
    }
    
    public int readID(int id) {
        while (id == 0 || id == 1 || this.map.get(id) != null) {
            id = MathUtils.RAND.nextInt();
        }
        return id;
    }
    
    public int getID(@Nullable final Object o) {
        if (o == null) {
            return 0;
        }
        if (o instanceof Number) {
            return ((Number)o).intValue();
        }
        final String id = o.toString();
        if (id.isEmpty()) {
            return 0;
        }
        if (id.charAt(0) == '*') {
            return 1;
        }
        try {
            return Long.valueOf((id.charAt(0) == '#') ? id.substring(1) : id, 16).intValue();
        }
        catch (final Exception ex) {
            for (final QuestObjectBase b : this.map.values()) {
                if (b.hasTag(id)) {
                    return b.id;
                }
            }
            return 0;
        }
    }
    
    @Nullable
    public LootCrate getRandomLootCrate(final Entity entity, final Random random) {
        int totalWeight = this.lootCrateNoDrop.getWeight(entity);
        for (final RewardTable table : this.rewardTables) {
            if (table.lootCrate != null) {
                totalWeight += table.lootCrate.drops.getWeight(entity);
            }
        }
        if (totalWeight <= 0) {
            return null;
        }
        final int number = random.nextInt(totalWeight) + 1;
        int currentWeight = this.lootCrateNoDrop.getWeight(entity);
        if (currentWeight < number) {
            for (final RewardTable table2 : this.rewardTables) {
                if (table2.lootCrate != null) {
                    currentWeight += table2.lootCrate.drops.getWeight(entity);
                    if (currentWeight >= number) {
                        return table2.lootCrate;
                    }
                    continue;
                }
            }
        }
        return null;
    }
    
    @Override
    public final int refreshJEI() {
        return FTBQuestsJEIHelper.QUESTS | FTBQuestsJEIHelper.LOOTCRATES;
    }
    
    public final Collection<QuestObjectBase> getAllObjects() {
        return (Collection<QuestObjectBase>)this.map.values();
    }
    
    public int getUnclaimedRewards(final UUID player, final QuestData data, final boolean showExcluded) {
        int r = 0;
        for (final Chapter chapter : this.chapters) {
            for (final Quest quest : chapter.quests) {
                r += quest.getUnclaimedRewards(player, data, showExcluded);
            }
        }
        return r;
    }
    
    @Override
    public boolean isVisible(final QuestData data) {
        for (final Chapter chapter : this.chapters) {
            if (chapter.isVisible(data)) {
                return true;
            }
        }
        return false;
    }
    
    public List<Chapter> getVisibleChapters(final QuestData data, final boolean excludeEmpty) {
        final List<Chapter> list = new ArrayList<Chapter>();
        for (final Chapter chapter : this.chapters) {
            if ((!excludeEmpty || !chapter.quests.isEmpty()) && chapter.isVisible(data)) {
                list.add(chapter);
            }
        }
        return list;
    }
    
    public <T extends QuestObjectBase> List<T> collect(final Class<T> clazz, final Predicate<QuestObjectBase> filter) {
        final List<T> list = new ArrayList<T>();
        for (final QuestObjectBase base : this.getAllObjects()) {
            if (filter.test(base)) {
                list.add((T)base);
            }
        }
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        if (list.size() == 1) {
            return Collections.singletonList(list.get(0));
        }
        return list;
    }
    
    public <T extends QuestObjectBase> List<T> collect(final Class<T> clazz) {
        return this.collect(clazz, o -> clazz.isAssignableFrom(o.getClass()));
    }
    
    public String getDefaultQuestShape() {
        return this.defaultQuestShape;
    }
}
