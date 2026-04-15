// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftbquests.client.FTBQuestsClient;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import java.util.List;
import java.util.Map;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.Bits;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import com.latmod.mods.itemfilters.item.ItemMissing;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.net.edit.MessageChangeProgressResponse;
import com.feed_the_beast.ftblib.lib.config.EnumTristate;
import javax.annotation.Nullable;
import java.util.LinkedHashSet;
import com.feed_the_beast.ftbquests.util.QuestObjectText;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.util.Set;
import net.minecraft.item.ItemStack;
import java.util.regex.Pattern;

public abstract class QuestObjectBase
{
    private static final Pattern TAG_PATTERN;
    public int id;
    public boolean invalid;
    public String title;
    public ItemStack icon;
    private Set<String> tags;
    private Icon cachedIcon;
    private String cachedTitle;
    private QuestObjectText cachedTextFile;
    
    public QuestObjectBase() {
        this.id = 0;
        this.invalid = false;
        this.title = "";
        this.icon = ItemStack.field_190927_a;
        this.tags = new LinkedHashSet<String>(0);
        this.cachedIcon = null;
        this.cachedTitle = null;
        this.cachedTextFile = null;
    }
    
    public static boolean isNull(@Nullable final QuestObjectBase object) {
        return object == null || object.invalid;
    }
    
    public static int getID(@Nullable final QuestObjectBase object) {
        return isNull(object) ? 0 : object.id;
    }
    
    public static String getCodeString(final int id) {
        return String.format("%08x", id);
    }
    
    public static String getCodeString(@Nullable final QuestObjectBase object) {
        return String.format("%08x", getID(object));
    }
    
    public final String getCodeString() {
        return getCodeString(this.id);
    }
    
    @Override
    public final String toString() {
        return this.getCodeString();
    }
    
    @Override
    public final boolean equals(final Object object) {
        return object == this;
    }
    
    @Override
    public final int hashCode() {
        return this.id;
    }
    
    public abstract QuestObjectType getObjectType();
    
    public abstract QuestFile getQuestFile();
    
    public Set<String> getTags() {
        return this.tags;
    }
    
    public boolean hasTag(final String tag) {
        return !this.tags.isEmpty() && this.tags.contains(tag);
    }
    
    public void changeProgress(final QuestData data, final ChangeProgress type) {
    }
    
    public void forceProgress(final QuestData data, final ChangeProgress type, final boolean notifications) {
        ChangeProgress.sendUpdates = false;
        ChangeProgress.sendNotifications = (notifications ? EnumTristate.TRUE : EnumTristate.FALSE);
        this.changeProgress(data, type);
        ChangeProgress.sendUpdates = true;
        ChangeProgress.sendNotifications = EnumTristate.DEFAULT;
        this.getQuestFile().clearCachedProgress();
        if (!this.getQuestFile().isClient()) {
            new MessageChangeProgressResponse(data.getTeamUID(), this.id, type, notifications).sendToAll();
        }
        data.markDirty();
    }
    
    @Nullable
    public Chapter getQuestChapter() {
        return null;
    }
    
    public int getParentID() {
        return 1;
    }
    
    public void writeData(final NBTTagCompound nbt) {
        if (!this.title.isEmpty()) {
            nbt.func_74778_a("title", this.title);
        }
        if (!this.icon.func_190926_b()) {
            nbt.func_74782_a("icon", ItemMissing.write(this.icon, false));
        }
        if (!this.tags.isEmpty()) {
            final NBTTagList tagList = new NBTTagList();
            for (final String s : this.tags) {
                tagList.func_74742_a((NBTBase)new NBTTagString(s));
            }
            nbt.func_74782_a("tags", (NBTBase)tagList);
        }
    }
    
    public void readData(final NBTTagCompound nbt) {
        this.title = nbt.func_74779_i("title");
        this.icon = ItemMissing.read(nbt.func_74781_a("icon"));
        final NBTTagList tagsList = nbt.func_150295_c("tags", 8);
        this.tags = new LinkedHashSet<String>(tagsList.func_74745_c());
        for (int i = 0; i < tagsList.func_74745_c(); ++i) {
            this.tags.add(tagsList.func_150307_f(i));
        }
        if (nbt.func_74764_b("custom_id")) {
            this.tags.add(nbt.func_74779_i("custom_id"));
        }
    }
    
    public void writeNetData(final DataOut data) {
        int flags = 0;
        flags = Bits.setFlag(flags, 1, !this.title.isEmpty());
        flags = Bits.setFlag(flags, 2, !this.icon.func_190926_b());
        flags = Bits.setFlag(flags, 4, !this.tags.isEmpty());
        data.writeVarInt(flags);
        if (!this.title.isEmpty()) {
            data.writeString(this.title);
        }
        if (!this.icon.func_190926_b()) {
            data.writeItemStack(this.icon);
        }
        if (!this.tags.isEmpty()) {
            data.writeCollection((Collection)this.tags, DataOut.STRING);
        }
    }
    
    public void readNetData(final DataIn data) {
        final int flags = data.readVarInt();
        this.title = (Bits.getFlag(flags, 1) ? data.readString() : "");
        this.icon = (Bits.getFlag(flags, 2) ? data.readItemStack() : ItemStack.field_190927_a);
        this.tags = new LinkedHashSet<String>(0);
        if (Bits.getFlag(flags, 4)) {
            data.readCollection((Collection)this.tags, DataIn.STRING);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void getConfig(final ConfigGroup config) {
        config.addString("title", () -> this.title, v -> this.title = v, "").setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.title", new Object[0])).setOrder(-127);
        config.add("icon", (ConfigValue)new ConfigItemStack.SimpleStack(() -> this.icon, v -> this.icon = v), (ConfigValue)new ConfigItemStack(ItemStack.field_190927_a)).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.icon", new Object[0])).setOrder(-126);
        config.addList("tags", (Collection)this.tags, (ConfigValue)new ConfigString("", QuestObjectBase.TAG_PATTERN), value -> new ConfigString(value, QuestObjectBase.TAG_PATTERN), (Function)ConfigString::getString).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.tags", new Object[0])).setOrder(-125);
    }
    
    public QuestObjectText loadText() {
        if (this.invalid || this.id == 0) {
            return QuestObjectText.NONE;
        }
        if (this.cachedTextFile == null) {
            this.cachedTextFile = QuestObjectText.NONE;
            final File file = new File(Loader.instance().getConfigDir(), "ftbquests/" + this.getQuestFile().folderName + "/text/en_us/" + getCodeString(this) + ".txt");
            final Map<String, String[]> text = new HashMap<String, String[]>();
            if (file.exists()) {
                String currentKey = "";
                final List<String> currentText = new ArrayList<String>();
                for (final String s : DataReader.get(file).safeStringList()) {
                    if (s.indexOf(91) == 0 && s.indexOf(93) == s.length() - 1) {
                        this.loadTextAdd(text, currentKey, currentText);
                        currentKey = s.substring(1, s.length() - 1);
                    }
                    else {
                        currentText.add(s);
                    }
                }
                this.loadTextAdd(text, currentKey, currentText);
            }
            final String langCode = FTBQuests.PROXY.getLanguageCode();
            if (!langCode.equals("en_us")) {
                final File fileLang = new File(Loader.instance().getConfigDir(), "ftbquests/" + this.getQuestFile().folderName + "/text/" + langCode + "/" + getCodeString(this) + ".txt");
                if (fileLang.exists()) {
                    String currentKey2 = "";
                    final List<String> currentText2 = new ArrayList<String>();
                    for (final String s2 : DataReader.get(fileLang).safeStringList()) {
                        if (s2.indexOf(91) == 0 && s2.indexOf(93) == s2.length() - 1) {
                            this.loadTextAdd(text, currentKey2, currentText2);
                            currentKey2 = s2.substring(1, s2.length() - 1);
                        }
                        else {
                            currentText2.add(s2);
                        }
                    }
                    this.loadTextAdd(text, currentKey2, currentText2);
                }
            }
            this.cachedTextFile = (text.isEmpty() ? QuestObjectText.NONE : new QuestObjectText(text));
        }
        return this.cachedTextFile;
    }
    
    private void loadTextAdd(final Map<String, String[]> text, final String currentKey, final List<String> currentText) {
        while (!currentText.isEmpty() && currentText.get(0).isEmpty()) {
            currentText.remove(0);
        }
        while (!currentText.isEmpty() && currentText.get(currentText.size() - 1).isEmpty()) {
            currentText.remove(currentText.size() - 1);
        }
        if (!currentText.isEmpty()) {
            text.put(currentKey, currentText.toArray(new String[0]));
            currentText.clear();
        }
    }
    
    public abstract Icon getAltIcon();
    
    public abstract String getAltTitle();
    
    public final Icon getIcon() {
        if (this.cachedIcon != null) {
            return this.cachedIcon;
        }
        if (!this.icon.func_190926_b()) {
            if (this.icon.func_77973_b() == FTBQuestsItems.CUSTOM_ICON && this.icon.func_77942_o()) {
                this.cachedIcon = Icon.getIcon(this.icon.func_77978_p().func_74779_i("icon"));
            }
            else {
                this.cachedIcon = ItemIcon.getItemIcon(this.icon);
            }
        }
        if (this.cachedIcon == null || this.cachedIcon.isEmpty()) {
            this.cachedIcon = ThemeProperties.ICON.get(this);
        }
        if (this.cachedIcon.isEmpty()) {
            this.cachedIcon = this.getAltIcon();
        }
        return this.cachedIcon;
    }
    
    public final String getTitle() {
        if (this.cachedTitle != null) {
            return this.cachedTitle;
        }
        final String textTitle = this.loadText().getString("title");
        if (!textTitle.isEmpty()) {
            return this.cachedTitle = textTitle;
        }
        final String key = String.format("quests.%08x.title", this.id);
        final String t = FTBQuestsClient.addI18nAndColors(I18n.func_135052_a(key, new Object[0]));
        if (t.isEmpty() || key.equals(t)) {
            if (!this.title.isEmpty()) {
                this.cachedTitle = FTBQuestsClient.addI18nAndColors(this.title);
            }
            else {
                this.cachedTitle = this.getAltTitle().trim();
            }
        }
        else {
            this.cachedTitle = t;
        }
        return this.cachedTitle;
    }
    
    public final String getUnformattedTitle() {
        return StringUtils.unformatted(this.getTitle());
    }
    
    public final String getYellowDisplayName() {
        return TextFormatting.YELLOW + this.getTitle();
    }
    
    public void deleteSelf() {
        this.getQuestFile().remove(this.id);
    }
    
    public void deleteChildren() {
    }
    
    @SideOnly(Side.CLIENT)
    public void editedFromGUI() {
        ClientQuestFile.INSTANCE.refreshGui();
    }
    
    public void onCreated() {
    }
    
    @Nullable
    public File getFile() {
        return null;
    }
    
    public void clearCachedData() {
        this.cachedIcon = null;
        this.cachedTitle = null;
        this.cachedTextFile = null;
    }
    
    public ConfigGroup createSubGroup(final ConfigGroup group) {
        return group.getGroup(this.getObjectType().getId());
    }
    
    @SideOnly(Side.CLIENT)
    public void onEditButtonClicked() {
        final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
        this.getConfig(this.createSubGroup(group));
        new GuiEditConfig(group, (group1, sender) -> new MessageEditObject(this).sendToServer()).openGui();
    }
    
    public int refreshJEI() {
        return 0;
    }
    
    static {
        TAG_PATTERN = Pattern.compile("^[a-z0-9_]*$");
    }
}
