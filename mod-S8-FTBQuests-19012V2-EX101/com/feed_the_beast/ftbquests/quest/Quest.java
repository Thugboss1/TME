// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import java.util.UUID;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftbquests.client.FTBQuestsClient;
import com.feed_the_beast.ftbquests.net.edit.MessageMoveQuest;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import java.io.File;
import com.feed_the_beast.ftblib.lib.util.ListUtils;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.icon.IconAnimation;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.events.ObjectCompletedEvent;
import com.feed_the_beast.ftbquests.net.MessageDisplayCompletionToast;
import net.minecraft.entity.player.EntityPlayerMP;
import it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.Bits;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagIntArray;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.config.EnumTristate;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.task.Task;
import java.util.Set;
import java.util.List;

public final class Quest extends QuestObject implements Movable
{
    public Chapter chapter;
    public String subtitle;
    public double x;
    public double y;
    public boolean hide;
    public String shape;
    public final List<String> description;
    public final Set<QuestObject> dependencies;
    public boolean canRepeat;
    public final List<Task> tasks;
    public final List<Reward> rewards;
    public DependencyRequirement dependencyRequirement;
    public String guidePage;
    public String customClick;
    public boolean hideDependencyLines;
    public int minRequiredDependencies;
    public boolean hideTextUntilComplete;
    public EnumTristate disableJEI;
    public double size;
    public boolean optional;
    public int minWidth;
    public boolean orTasks;
    private String cachedDescription;
    private String[] cachedText;
    
    public Quest(final Chapter c) {
        this.cachedDescription = null;
        this.cachedText = null;
        this.chapter = c;
        this.subtitle = "";
        this.x = 0.0;
        this.y = 0.0;
        this.shape = "";
        this.description = new ArrayList<String>();
        this.canRepeat = false;
        this.dependencies = new HashSet<QuestObject>(0);
        this.tasks = new ArrayList<Task>(1);
        this.rewards = new ArrayList<Reward>(1);
        this.guidePage = "";
        this.customClick = "";
        this.hideDependencyLines = false;
        this.hide = false;
        this.dependencyRequirement = DependencyRequirement.ALL_COMPLETED;
        this.minRequiredDependencies = 0;
        this.hideTextUntilComplete = false;
        this.disableJEI = EnumTristate.DEFAULT;
        this.size = 1.0;
        this.optional = false;
        this.minWidth = 0;
        this.orTasks = false;
    }
    
    @Override
    public QuestObjectType getObjectType() {
        return QuestObjectType.QUEST;
    }
    
    @Override
    public QuestFile getQuestFile() {
        return this.chapter.file;
    }
    
    @Override
    public Chapter getQuestChapter() {
        return this.chapter;
    }
    
    @Override
    public int getParentID() {
        return this.chapter.id;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74780_a("x", this.x);
        nbt.func_74780_a("y", this.y);
        if (!this.shape.isEmpty()) {
            nbt.func_74778_a("shape", this.shape);
        }
        if (!this.subtitle.isEmpty()) {
            nbt.func_74778_a("description", this.subtitle);
        }
        if (!this.description.isEmpty()) {
            final NBTTagList array = new NBTTagList();
            for (final String value : this.description) {
                array.func_74742_a((NBTBase)new NBTTagString(value));
            }
            nbt.func_74782_a("text", (NBTBase)array);
        }
        if (this.canRepeat) {
            nbt.func_74757_a("can_repeat", true);
        }
        if (!this.guidePage.isEmpty()) {
            nbt.func_74778_a("guide_page", this.guidePage);
        }
        if (!this.customClick.isEmpty()) {
            nbt.func_74778_a("custom_click", this.customClick);
        }
        if (this.hideDependencyLines) {
            nbt.func_74757_a("hide_dependency_lines", true);
        }
        if (this.minRequiredDependencies > 0) {
            nbt.func_74768_a("min_required_dependencies", (int)(byte)this.minRequiredDependencies);
        }
        this.removeInvalidDependencies();
        if (!this.dependencies.isEmpty()) {
            final NBTTagList list = new NBTTagList();
            for (final QuestObject dep : this.dependencies) {
                list.func_74742_a((NBTBase)new NBTTagString(dep.getCodeString()));
            }
            nbt.func_74782_a("dependencies", (NBTBase)list);
        }
        if (this.hide) {
            nbt.func_74757_a("hide", true);
        }
        if (this.dependencyRequirement != DependencyRequirement.ALL_COMPLETED) {
            nbt.func_74778_a("dependency_requirement", this.dependencyRequirement.getId());
        }
        if (this.hideTextUntilComplete) {
            nbt.func_74757_a("hide_text_until_complete", true);
        }
        if (this.size != 1.0) {
            nbt.func_74780_a("size", this.size);
        }
        if (this.optional) {
            nbt.func_74757_a("optional", true);
        }
        if (this.minWidth > 0) {
            nbt.func_74768_a("min_width", this.minWidth);
        }
        if (this.orTasks) {
            nbt.func_74757_a("or_tasks", true);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.subtitle = nbt.func_74779_i("description");
        this.x = nbt.func_74769_h("x");
        this.y = nbt.func_74769_h("y");
        this.shape = nbt.func_74779_i("shape");
        if (this.shape.equals("default")) {
            this.shape = "";
        }
        this.description.clear();
        NBTTagList list = nbt.func_150295_c("text", 8);
        for (int k = 0; k < list.func_74745_c(); ++k) {
            this.description.add(list.func_150307_f(k));
        }
        this.canRepeat = nbt.func_74767_n("can_repeat");
        this.guidePage = nbt.func_74779_i("guide_page");
        this.customClick = nbt.func_74779_i("custom_click");
        this.hideDependencyLines = nbt.func_74767_n("hide_dependency_lines");
        this.minRequiredDependencies = nbt.func_74762_e("min_required_dependencies");
        this.dependencies.clear();
        final NBTBase depsTag = nbt.func_74781_a("dependencies");
        if (depsTag instanceof NBTTagIntArray) {
            for (final int i : nbt.func_74759_k("dependencies")) {
                final QuestObject object = this.chapter.file.get(i);
                if (object != null) {
                    this.dependencies.add(object);
                }
            }
        }
        else if (depsTag instanceof NBTTagList) {
            list = (NBTTagList)depsTag;
            for (int j = 0; j < list.func_74745_c(); ++j) {
                if (list.func_179238_g(j) instanceof NBTTagString) {
                    final QuestObject object2 = this.chapter.file.get(this.chapter.file.getID(list.func_150307_f(j)));
                    if (object2 != null) {
                        this.dependencies.add(object2);
                    }
                }
                else if (list.func_179238_g(j) instanceof NBTTagCompound) {
                    final NBTTagCompound nbt2 = list.func_150305_b(j);
                    final QuestObject object3 = this.chapter.file.get(nbt2.func_74762_e("id"));
                    if (object3 != null) {
                        this.dependencies.add(object3);
                    }
                }
            }
        }
        else {
            final QuestObject object4 = this.chapter.file.get(nbt.func_74762_e("dependency"));
            if (object4 != null) {
                this.dependencies.add(object4);
            }
        }
        this.hide = nbt.func_74767_n("hide");
        this.dependencyRequirement = (DependencyRequirement)DependencyRequirement.NAME_MAP.get(nbt.func_74779_i("dependency_requirement"));
        this.hideTextUntilComplete = nbt.func_74767_n("hide_text_until_complete");
        this.size = (nbt.func_74764_b("size") ? nbt.func_74769_h("size") : 1.0);
        this.optional = nbt.func_74767_n("optional");
        this.minWidth = nbt.func_74762_e("min_width");
        this.orTasks = nbt.func_74767_n("or_tasks");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        int flags = 0;
        flags = Bits.setFlag(flags, 1, this.canRepeat);
        flags = Bits.setFlag(flags, 2, this.hide);
        flags = Bits.setFlag(flags, 4, !this.guidePage.isEmpty());
        flags = Bits.setFlag(flags, 8, !this.subtitle.isEmpty());
        flags = Bits.setFlag(flags, 16, !this.description.isEmpty());
        flags = Bits.setFlag(flags, 32, !this.customClick.isEmpty());
        flags = Bits.setFlag(flags, 64, this.hideDependencyLines);
        flags = Bits.setFlag(flags, 128, this.hideTextUntilComplete);
        flags = Bits.setFlag(flags, 256, this.optional);
        flags = Bits.setFlag(flags, 512, this.minWidth > 0);
        flags = Bits.setFlag(flags, 1024, this.orTasks);
        data.writeVarInt(flags);
        if (!this.subtitle.isEmpty()) {
            data.writeString(this.subtitle);
        }
        data.writeDouble(this.x);
        data.writeDouble(this.y);
        data.writeString(this.shape);
        if (!this.description.isEmpty()) {
            data.writeCollection((Collection)this.description, DataOut.STRING);
        }
        if (!this.guidePage.isEmpty()) {
            data.writeString(this.guidePage);
        }
        if (!this.customClick.isEmpty()) {
            data.writeString(this.customClick);
        }
        data.writeVarInt(this.minRequiredDependencies);
        DependencyRequirement.NAME_MAP.write(data, (Object)this.dependencyRequirement);
        data.writeVarInt(this.dependencies.size());
        for (final QuestObject d : this.dependencies) {
            if (d.invalid) {
                data.writeInt(0);
            }
            else {
                data.writeInt(d.id);
            }
        }
        data.writeDouble(this.size);
        if (this.minWidth > 0) {
            data.writeVarInt(this.minWidth);
        }
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        final int flags = data.readVarInt();
        this.subtitle = (Bits.getFlag(flags, 8) ? data.readString() : "");
        this.x = data.readDouble();
        this.y = data.readDouble();
        this.shape = data.readString();
        if (Bits.getFlag(flags, 16)) {
            data.readCollection((Collection)this.description, DataIn.STRING);
        }
        else {
            this.description.clear();
        }
        this.canRepeat = Bits.getFlag(flags, 1);
        this.hide = Bits.getFlag(flags, 2);
        this.guidePage = (Bits.getFlag(flags, 4) ? data.readString() : "");
        this.customClick = (Bits.getFlag(flags, 32) ? data.readString() : "");
        this.hideDependencyLines = Bits.getFlag(flags, 64);
        this.hideTextUntilComplete = Bits.getFlag(flags, 128);
        this.optional = Bits.getFlag(flags, 256);
        this.minRequiredDependencies = data.readVarInt();
        this.dependencyRequirement = (DependencyRequirement)DependencyRequirement.NAME_MAP.read(data);
        this.dependencies.clear();
        for (int d = data.readVarInt(), i = 0; i < d; ++i) {
            final QuestObject object = this.chapter.file.get(data.readInt());
            if (object != null) {
                this.dependencies.add(object);
            }
        }
        this.size = data.readDouble();
        this.minWidth = (Bits.getFlag(flags, 512) ? data.readVarInt() : 0);
        this.orTasks = Bits.getFlag(flags, 1024);
    }
    
    @Override
    public int getRelativeProgressFromChildren(final QuestData data) {
        if (this.tasks.isEmpty()) {
            return this.areDependenciesComplete(data) ? 100 : 0;
        }
        if (this.orTasks && this.tasks.size() > 1) {
            if (!this.areDependenciesComplete(data)) {
                return 0;
            }
            for (final Task task : this.tasks) {
                if (task.getRelativeProgress(data) >= 100) {
                    return 100;
                }
            }
            return 0;
        }
        else {
            int progress = 0;
            for (final Task task2 : this.tasks) {
                progress += task2.getRelativeProgress(data);
            }
            if (progress > 0 && !this.areDependenciesComplete(data)) {
                return 0;
            }
            return QuestObject.getRelativeProgressFromChildren(progress, this.tasks.size());
        }
    }
    
    public boolean areDependenciesComplete(final QuestData data) {
        if (this.dependencies.isEmpty()) {
            return true;
        }
        if (data.areDependenciesCompleteCache == null) {
            (data.areDependenciesCompleteCache = new Int2ByteOpenHashMap()).defaultReturnValue((byte)(-1));
        }
        byte b = data.areDependenciesCompleteCache.get(this.id);
        if (b == -1) {
            b = (byte)(this.areDependenciesComplete0(data) ? 1 : 0);
            data.areDependenciesCompleteCache.put(this.id, b);
        }
        return b == 1;
    }
    
    private boolean areDependenciesComplete0(final QuestData data) {
        if (this.minRequiredDependencies > 0) {
            int complete = 0;
            for (final QuestObject dependency : this.dependencies) {
                if (!dependency.invalid && dependency.isComplete(data) && ++complete >= this.minRequiredDependencies) {
                    return true;
                }
            }
            return false;
        }
        if (this.dependencyRequirement.one) {
            for (final QuestObject object : this.dependencies) {
                if (!object.invalid) {
                    if (this.dependencyRequirement.completed) {
                        if (!object.isComplete(data)) {
                            continue;
                        }
                    }
                    else if (!object.isStarted(data)) {
                        continue;
                    }
                    return true;
                }
            }
            return false;
        }
        for (final QuestObject object : this.dependencies) {
            if (!object.invalid) {
                if (this.dependencyRequirement.completed) {
                    if (object.isComplete(data)) {
                        continue;
                    }
                }
                else if (object.isStarted(data)) {
                    continue;
                }
                return false;
            }
        }
        return true;
    }
    
    public boolean canStartTasks(final QuestData data) {
        return this.areDependenciesComplete(data);
    }
    
    @Override
    public void onCompleted(final QuestData data, final List<EntityPlayerMP> onlineMembers, final List<EntityPlayerMP> notifiedPlayers) {
        super.onCompleted(data, onlineMembers, notifiedPlayers);
        if (!this.disableToast) {
            for (final EntityPlayerMP player : notifiedPlayers) {
                new MessageDisplayCompletionToast(this.id).sendTo(player);
            }
        }
        data.checkAutoCompletion(this);
        new ObjectCompletedEvent.QuestEvent(data, this, onlineMembers, notifiedPlayers).post();
        for (final Chapter chapter : this.chapter.file.chapters) {
            for (final Quest quest : chapter.quests) {
                if (quest.dependencies.contains(this)) {
                    data.checkAutoCompletion(quest);
                }
            }
        }
        if (this.chapter.isComplete(data)) {
            this.chapter.onCompleted(data, onlineMembers, notifiedPlayers);
        }
    }
    
    @Override
    public void changeProgress(final QuestData data, final ChangeProgress type) {
        if (type.dependencies) {
            for (final QuestObject dependency : this.dependencies) {
                if (!dependency.invalid) {
                    dependency.changeProgress(data, type);
                }
            }
        }
        for (final Task task : this.tasks) {
            task.changeProgress(data, type);
        }
        if (type.reset) {
            data.unclaimRewards(this.rewards);
        }
    }
    
    @Override
    public Icon getAltIcon() {
        final List<Icon> list = new ArrayList<Icon>();
        for (final Task task : this.tasks) {
            list.add(task.getIcon());
        }
        return IconAnimation.fromList((List)list, false);
    }
    
    @Override
    public String getAltTitle() {
        if (!this.tasks.isEmpty()) {
            return this.tasks.get(0).getTitle();
        }
        return I18n.func_135052_a("ftbquests.unnamed", new Object[0]);
    }
    
    @Override
    public void deleteSelf() {
        super.deleteSelf();
        this.chapter.quests.remove(this);
    }
    
    @Override
    public void deleteChildren() {
        for (final Task task : this.tasks) {
            task.deleteChildren();
            task.invalid = true;
        }
        for (final Reward reward : this.rewards) {
            reward.deleteChildren();
            reward.invalid = true;
        }
        this.tasks.clear();
        this.rewards.clear();
    }
    
    @Override
    public void onCreated() {
        this.chapter.quests.add(this);
        if (!this.tasks.isEmpty()) {
            for (final Task task : ListUtils.clearAndCopy((List)this.tasks)) {
                task.onCreated();
            }
        }
    }
    
    @Override
    public File getFile() {
        return new File(this.chapter.file.getFolder(), "chapters/" + QuestObjectBase.getCodeString(this.chapter) + "/" + QuestObjectBase.getCodeString(this) + ".snbt");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("subtitle", () -> this.subtitle, v -> this.subtitle = v, "");
        config.addList("description", (Collection)this.description, (ConfigValue)new ConfigString(""), (Function)ConfigString::new, (Function)ConfigString::getString);
        config.addEnum("shape", () -> this.shape.isEmpty() ? "default" : this.shape, v -> this.shape = (v.equals("default") ? "" : v), (NameMap)QuestShape.idMapWithDefault);
        config.addBool("hide", () -> this.hide, v -> this.hide = v, false);
        config.addBool("can_repeat", () -> this.canRepeat, v -> this.canRepeat = v, false);
        config.addDouble("size", () -> this.size, v -> this.size = v, 1.0, 0.0625, 8.0);
        config.addDouble("x", () -> this.x, v -> this.x = v, 0.0, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
        config.addDouble("y", () -> this.y, v -> this.y = v, 0.0, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
        config.addBool("optional", () -> this.optional, v -> this.optional = v, false);
        config.addInt("min_width", () -> this.minWidth, v -> this.minWidth = v, 0, 0, 3000);
        if (this.tasks.size() > 1) {
            config.addBool("or_tasks", () -> this.orTasks, v -> this.orTasks = v, false);
        }
        final Predicate<QuestObjectBase> depTypes = object -> object != this.chapter.file && object != this.chapter && object instanceof QuestObject;
        config.addList("dependencies", (Collection)this.dependencies, (ConfigValue)new ConfigQuestObject(this.chapter.file, 0, depTypes), questObject -> new ConfigQuestObject(this.chapter.file, questObject.id, depTypes), configQuestObject -> this.chapter.file.get(configQuestObject.getObject())).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.dependencies", new Object[0]));
        config.addEnum("dependency_requirement", () -> this.dependencyRequirement, v -> this.dependencyRequirement = v, (NameMap)DependencyRequirement.NAME_MAP);
        config.addInt("min_required_dependencies", () -> this.minRequiredDependencies, v -> this.minRequiredDependencies = v, 0, 0, Integer.MAX_VALUE);
        config.addBool("hide_dependency_lines", () -> this.hideDependencyLines, v -> this.hideDependencyLines = v, false);
        config.addString("guide_page", () -> this.guidePage, v -> this.guidePage = v, "");
        config.addString("custom_click", () -> this.customClick, v -> this.customClick = v, "");
        config.addBool("hide_text_until_complete", () -> this.hideTextUntilComplete, v -> this.hideTextUntilComplete = v, false);
        config.addEnum("disable_jei", () -> this.disableJEI, v -> this.disableJEI = v, EnumTristate.NAME_MAP);
    }
    
    @Override
    public Chapter getChapter() {
        return this.chapter;
    }
    
    @Override
    public double getX() {
        return this.x;
    }
    
    @Override
    public double getY() {
        return this.y;
    }
    
    @Override
    public double getWidth() {
        return this.size;
    }
    
    @Override
    public double getHeight() {
        return this.size;
    }
    
    @Override
    public String getShape() {
        return this.shape.isEmpty() ? this.chapter.getDefaultQuestShape() : this.shape;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void move(final Chapter to, final double x, final double y) {
        new MessageMoveQuest(this.id, to.id, x, y).sendToServer();
    }
    
    public boolean isProgressionIgnored() {
        return this.canRepeat || this.optional || !this.customClick.isEmpty();
    }
    
    @Override
    public boolean isVisible(final QuestData data) {
        if (this.dependencies.isEmpty()) {
            return true;
        }
        if (this.hide) {
            return this.areDependenciesComplete(data);
        }
        for (final QuestObject object : this.dependencies) {
            if (object.isVisible(data)) {
                return true;
            }
        }
        return false;
    }
    
    public Task getTask(final int index) {
        if (this.tasks.isEmpty()) {
            throw new IllegalStateException("Quest has no tasks!");
        }
        if (index <= 0) {
            return this.tasks.get(0);
        }
        if (index >= this.tasks.size()) {
            return this.tasks.get(this.tasks.size() - 1);
        }
        return this.tasks.get(index);
    }
    
    @Override
    public void clearCachedData() {
        super.clearCachedData();
        this.cachedDescription = null;
        this.cachedText = null;
        for (final Task task : this.tasks) {
            task.clearCachedData();
        }
        for (final Reward reward : this.rewards) {
            reward.clearCachedData();
        }
    }
    
    public String getSubtitle() {
        if (this.cachedDescription != null) {
            return this.cachedDescription;
        }
        final String textDesc = this.loadText().getString("description");
        if (!textDesc.isEmpty()) {
            return this.cachedDescription = textDesc;
        }
        final String key = String.format("quests.%08x.description", this.id);
        final String t = FTBQuestsClient.addI18nAndColors(I18n.func_135052_a(key, new Object[0]));
        if (t.isEmpty() || key.equals(t)) {
            this.cachedDescription = FTBQuestsClient.addI18nAndColors(this.subtitle);
        }
        else {
            this.cachedDescription = t;
        }
        return this.cachedDescription;
    }
    
    public String[] getDescription() {
        if (this.cachedText != null) {
            return this.cachedText;
        }
        this.cachedText = this.loadText().getStringArray("text");
        if (this.cachedText.length > 0) {
            return this.cachedText;
        }
        if (this.description.isEmpty()) {
            return StringUtils.EMPTY_ARRAY;
        }
        this.cachedText = new String[this.description.size()];
        for (int i = 0; i < this.cachedText.length; ++i) {
            this.cachedText[i] = FTBQuestsClient.addI18nAndColors(this.description.get(i));
        }
        return this.cachedText;
    }
    
    public boolean hasDependency(final QuestObject object) {
        if (object.invalid) {
            return false;
        }
        for (final QuestObject dependency : this.dependencies) {
            if (dependency == object) {
                return true;
            }
        }
        return false;
    }
    
    private void removeInvalidDependencies() {
        if (!this.dependencies.isEmpty()) {
            this.dependencies.removeIf(o -> o == null || o.invalid || o == this);
        }
    }
    
    public boolean verifyDependencies(final boolean autofix) {
        try {
            if (this.verifyDependenciesInternal(this, true)) {
                return true;
            }
        }
        catch (final StackOverflowError stackOverflowError) {}
        if (autofix) {
            FTBQuests.LOGGER.error("Looping dependencies found in " + this + "! Deleting all dependencies...");
            this.dependencies.clear();
            if (!this.chapter.file.isClient()) {
                ServerQuestFile.INSTANCE.save();
            }
        }
        else {
            FTBQuests.LOGGER.error("Looping dependencies found in " + this + "!");
        }
        return false;
    }
    
    public boolean verifyDependenciesInternal(final QuestObject original, final boolean firstLoop) {
        if (this == original && !firstLoop) {
            return false;
        }
        this.removeInvalidDependencies();
        for (final QuestObject dependency : this.dependencies) {
            if (!dependency.verifyDependenciesInternal(original, false)) {
                return false;
            }
        }
        return true;
    }
    
    public void checkRepeatableQuests(final QuestData data, final UUID player) {
        if (!this.canRepeat) {
            return;
        }
        for (final Reward reward1 : this.rewards) {
            if (!data.isRewardClaimed(player, reward1)) {
                return;
            }
        }
        this.changeProgress(data, ChangeProgress.RESET);
    }
    
    @Override
    public int refreshJEI() {
        return FTBQuestsJEIHelper.QUESTS;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void editedFromGUI() {
        final GuiQuestTree gui = (GuiQuestTree)ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class);
        if (gui != null) {
            gui.questPanel.refreshWidgets();
            gui.viewQuestPanel.refreshWidgets();
        }
    }
    
    public boolean hasUnclaimedRewards(final UUID player, final QuestData data, final boolean showExcluded) {
        if (this.isComplete(data)) {
            for (final Reward reward : this.rewards) {
                if ((showExcluded || reward.getExcludeFromClaimAll()) && !data.isRewardClaimed(player, reward)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public int getUnclaimedRewards(final UUID player, final QuestData data, final boolean showExcluded) {
        int r = 0;
        if (this.isComplete(data)) {
            for (final Reward reward : this.rewards) {
                if ((showExcluded || !reward.getExcludeFromClaimAll()) && !data.isRewardClaimed(player, reward)) {
                    ++r;
                }
            }
        }
        return r;
    }
    
    public void moved(final double nx, final double ny, final int nc) {
        this.x = nx;
        this.y = ny;
        if (nc != this.chapter.id) {
            final QuestFile f = this.getQuestFile();
            final Chapter c = f.getChapter(nc);
            if (c != null) {
                final File oldFile = f.isClient() ? null : this.getFile();
                this.chapter.quests.remove(this);
                c.quests.add(this);
                this.chapter = c;
                final File newFile = f.isClient() ? null : this.getFile();
                if (oldFile != null && newFile != null && !oldFile.renameTo(newFile)) {
                    FTBQuests.LOGGER.error("Couldn't rename " + oldFile.getPath() + " to " + newFile.getPath());
                }
            }
        }
    }
    
    public List<QuestObject> getDependants() {
        final List<QuestObject> list = new ArrayList<QuestObject>();
        for (final Chapter c : this.chapter.file.chapters) {
            for (final Quest q : c.quests) {
                if (q.dependencies.contains(this)) {
                    list.add(q);
                }
            }
        }
        return list;
    }
}
