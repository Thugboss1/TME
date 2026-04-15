// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import java.util.UUID;
import java.util.Collections;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import java.io.File;
import com.feed_the_beast.ftblib.lib.util.ListUtils;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.icon.IconAnimation;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.net.MessageDisplayCompletionToast;
import com.feed_the_beast.ftbquests.events.ObjectCompletedEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.util.SNBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.List;

public final class Chapter extends QuestObject
{
    public final QuestFile file;
    public final List<Quest> quests;
    public final List<String> subtitle;
    public boolean alwaysInvisible;
    public Chapter group;
    public String defaultQuestShape;
    public final List<ChapterImage> images;
    
    public Chapter(final QuestFile f) {
        this.file = f;
        this.quests = new ArrayList<Quest>();
        this.subtitle = new ArrayList<String>(0);
        this.alwaysInvisible = false;
        this.group = null;
        this.defaultQuestShape = "";
        this.images = new ArrayList<ChapterImage>();
    }
    
    @Override
    public QuestObjectType getObjectType() {
        return QuestObjectType.CHAPTER;
    }
    
    @Override
    public QuestFile getQuestFile() {
        return this.file;
    }
    
    @Override
    public Chapter getQuestChapter() {
        return this;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        if (!this.subtitle.isEmpty()) {
            final NBTTagList list = new NBTTagList();
            for (final String v : this.subtitle) {
                list.func_74742_a((NBTBase)new NBTTagString(v));
            }
            nbt.func_74782_a("description", (NBTBase)list);
        }
        nbt.func_74757_a("always_invisible", this.alwaysInvisible);
        nbt.func_74768_a("group", (this.group != null && !this.group.invalid) ? this.group.id : 0);
        nbt.func_74778_a("default_quest_shape", this.defaultQuestShape);
        if (!this.images.isEmpty()) {
            final NBTTagList list = new NBTTagList();
            for (final ChapterImage image : this.images) {
                final NBTTagCompound nbt2 = new SNBTTagCompound();
                image.writeData(nbt2);
                list.func_74742_a((NBTBase)nbt2);
            }
            nbt.func_74782_a("images", (NBTBase)list);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.subtitle.clear();
        final NBTTagList desc = nbt.func_150295_c("description", 8);
        for (int i = 0; i < desc.func_74745_c(); ++i) {
            this.subtitle.add(desc.func_150307_f(i));
        }
        this.alwaysInvisible = nbt.func_74767_n("always_invisible");
        this.group = this.file.getChapter(nbt.func_74762_e("group"));
        this.defaultQuestShape = nbt.func_74779_i("default_quest_shape");
        if (this.defaultQuestShape.equals("default")) {
            this.defaultQuestShape = "";
        }
        final NBTTagList imgs = nbt.func_150295_c("images", 10);
        this.images.clear();
        for (int j = 0; j < imgs.func_74745_c(); ++j) {
            final ChapterImage image = new ChapterImage(this);
            image.readData(imgs.func_150305_b(j));
            this.images.add(image);
        }
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeCollection((Collection)this.subtitle, DataOut.STRING);
        data.writeBoolean(this.alwaysInvisible);
        data.writeInt((this.group == null || this.group.invalid) ? 0 : this.group.id);
        data.writeString(this.defaultQuestShape);
        data.writeCollection((Collection)this.images, (d, object) -> object.writeNetData(d));
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        data.readCollection((Collection)this.subtitle, DataIn.STRING);
        this.alwaysInvisible = data.readBoolean();
        this.group = this.file.getChapter(data.readInt());
        this.defaultQuestShape = data.readString();
        data.readCollection((Collection)this.images, d -> {
            final ChapterImage image = new ChapterImage(this);
            image.readNetData(d);
            return image;
        });
    }
    
    public int getIndex() {
        return this.file.chapters.indexOf(this);
    }
    
    @Override
    public int getRelativeProgressFromChildren(final QuestData data) {
        if (this.alwaysInvisible) {
            return 100;
        }
        final List<Chapter> children = this.getChildren();
        if (this.quests.isEmpty() && children.isEmpty()) {
            return 100;
        }
        int progress = 0;
        int count = 0;
        for (final Quest quest : this.quests) {
            if (!quest.isProgressionIgnored()) {
                progress += quest.getRelativeProgress(data);
                ++count;
            }
        }
        for (final Chapter chapter : this.getChildren()) {
            progress += chapter.getRelativeProgressFromChildren(data);
            ++count;
        }
        if (count <= 0) {
            return 100;
        }
        return QuestObject.getRelativeProgressFromChildren(progress, count);
    }
    
    @Override
    public void onCompleted(final QuestData data, final List<EntityPlayerMP> onlineMembers, final List<EntityPlayerMP> notifiedPlayers) {
        super.onCompleted(data, onlineMembers, notifiedPlayers);
        new ObjectCompletedEvent.ChapterEvent(data, this, onlineMembers, notifiedPlayers).post();
        if (!this.disableToast) {
            for (final EntityPlayerMP player : notifiedPlayers) {
                new MessageDisplayCompletionToast(this.id).sendTo(player);
            }
        }
        for (final Chapter chapter : this.file.chapters) {
            for (final Quest quest : chapter.quests) {
                if (quest.dependencies.contains(this)) {
                    data.checkAutoCompletion(quest);
                }
            }
        }
        if (this.file.isComplete(data)) {
            this.file.onCompleted(data, onlineMembers, notifiedPlayers);
        }
    }
    
    @Override
    public void changeProgress(final QuestData data, final ChangeProgress type) {
        for (final Quest quest : this.quests) {
            quest.changeProgress(data, type);
        }
        for (final Chapter chapter : this.getChildren()) {
            chapter.changeProgress(data, type);
        }
    }
    
    @Override
    public Icon getAltIcon() {
        final List<Icon> list = new ArrayList<Icon>();
        for (final Quest quest : this.quests) {
            list.add(quest.getIcon());
        }
        for (final Chapter child : this.getChildren()) {
            list.add(child.getIcon());
        }
        return IconAnimation.fromList((List)list, false);
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.unnamed", new Object[0]);
    }
    
    @Override
    public void deleteSelf() {
        super.deleteSelf();
        this.file.chapters.remove(this);
    }
    
    @Override
    public void deleteChildren() {
        for (final Quest quest : this.quests) {
            quest.deleteChildren();
            quest.invalid = true;
        }
        this.quests.clear();
    }
    
    @Override
    public void onCreated() {
        this.file.chapters.add(this);
        if (!this.quests.isEmpty()) {
            for (final Quest quest : ListUtils.clearAndCopy((List)this.quests)) {
                quest.onCreated();
            }
        }
    }
    
    @Override
    public File getFile() {
        return new File(this.file.getFolder(), "chapters/" + QuestObjectBase.getCodeString(this));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addList("subtitle", (Collection)this.subtitle, (ConfigValue)new ConfigString(""), (Function)ConfigString::new, (Function)ConfigString::getString);
        config.addBool("always_invisible", () -> this.alwaysInvisible, v -> this.alwaysInvisible = v, false);
        final Predicate<QuestObjectBase> predicate = object -> object == null || (object instanceof Chapter && object != this && ((Chapter)object).group == null);
        config.add("group", (ConfigValue)new ConfigQuestObject(this.file, QuestObjectBase.getID(this.group), predicate) {
            @Override
            public int getObject() {
                return QuestObjectBase.getID(Chapter.this.group);
            }
            
            @Override
            public void setObject(final int v) {
                Chapter.this.group = this.file.getChapter(v);
            }
        }, (ConfigValue)new ConfigQuestObject(this.file, 0, predicate));
        config.addEnum("default_quest_shape", () -> this.defaultQuestShape.isEmpty() ? "default" : this.defaultQuestShape, v -> this.defaultQuestShape = (v.equals("default") ? "" : v), (NameMap)QuestShape.idMapWithDefault);
    }
    
    @Override
    public boolean isVisible(final QuestData data) {
        if (this.alwaysInvisible) {
            return false;
        }
        for (final Quest quest : this.quests) {
            if (quest.isVisible(data)) {
                return true;
            }
        }
        for (final Chapter child : this.getChildren()) {
            if (child.isVisible(data)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void clearCachedData() {
        super.clearCachedData();
        for (final Quest quest : this.quests) {
            quest.clearCachedData();
        }
        for (final Chapter chapter : this.getChildren()) {
            chapter.clearCachedData();
        }
    }
    
    public boolean hasChildren() {
        if (this.group != null) {
            return false;
        }
        for (final Chapter chapter : this.file.chapters) {
            if (chapter.group == this) {
                return true;
            }
        }
        return false;
    }
    
    public List<Chapter> getChildren() {
        List<Chapter> list = Collections.emptyList();
        if (this.group != null) {
            return list;
        }
        for (final Chapter chapter : this.file.chapters) {
            if (chapter.group == this) {
                if (list.isEmpty()) {
                    list = new ArrayList<Chapter>(3);
                }
                list.add(chapter);
            }
        }
        return list;
    }
    
    public boolean hasUnclaimedRewards(final UUID player, final QuestData data, final boolean showExcluded) {
        for (final Quest quest : this.quests) {
            if (quest.hasUnclaimedRewards(player, data, showExcluded)) {
                return true;
            }
        }
        for (final Chapter chapter : this.getChildren()) {
            if (chapter.hasUnclaimedRewards(player, data, showExcluded)) {
                return true;
            }
        }
        return false;
    }
    
    public int getUnclaimedRewards(final UUID player, final QuestData data, final boolean showExcluded) {
        int r = 0;
        for (final Quest quest : this.quests) {
            r += quest.getUnclaimedRewards(player, data, showExcluded);
        }
        for (final Chapter chapter : this.getChildren()) {
            r += chapter.getUnclaimedRewards(player, data, showExcluded);
        }
        return r;
    }
    
    public boolean verifyDependenciesInternal(final QuestObject original, final boolean firstLoop) {
        if (this == original && !firstLoop) {
            return false;
        }
        for (final Quest quest : this.quests) {
            if (!quest.verifyDependenciesInternal(original, false)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean hasGroup() {
        return this.group != null && !this.group.invalid;
    }
    
    public String getDefaultQuestShape() {
        return this.defaultQuestShape.isEmpty() ? this.file.getDefaultQuestShape() : this.defaultQuestShape;
    }
}
