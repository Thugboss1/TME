// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftbquests.gui.GuiSelectQuestObject;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.config.ConfigValueInstance;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import java.util.Iterator;
import it.unimi.dsi.fastutil.ints.IntSets;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;

public class ConfigQuestObject extends ConfigValue
{
    public static final String ID = "ftbquests_object";
    public final QuestFile file;
    private final IntSet validObjects;
    private int object;
    
    public ConfigQuestObject(final QuestFile f, final int o, final IntSet t) {
        this.file = f;
        this.object = o;
        this.validObjects = (IntSet)new IntOpenHashSet((IntCollection)t);
    }
    
    public ConfigQuestObject(final QuestFile f, final int o, final Predicate<QuestObjectBase> t) {
        this(f, o, (IntSet)IntSets.EMPTY_SET);
        if (t.test(null)) {
            this.validObjects.add(0);
        }
        for (final QuestObjectBase objectBase : f.getAllObjects()) {
            if (t.test(objectBase)) {
                this.validObjects.add(objectBase.id);
            }
        }
    }
    
    public boolean isValid(final int id) {
        return this.validObjects.contains(id);
    }
    
    public boolean isValid(@Nullable final QuestObjectBase object) {
        return this.isValid((object == null) ? 0 : object.id);
    }
    
    public String getId() {
        return "ftbquests_object";
    }
    
    public void setObject(final int v) {
        this.object = v;
    }
    
    public int getObject() {
        return this.object;
    }
    
    public String getString() {
        final QuestObjectBase o = this.file.getBase(this.object);
        return (o == null) ? "" : o.toString();
    }
    
    public boolean getBoolean() {
        return this.file.getBase(this.object) != null;
    }
    
    public int getInt() {
        return this.object;
    }
    
    public ConfigQuestObject copy() {
        return new ConfigQuestObject(this.file, this.object, this.validObjects);
    }
    
    public ITextComponent getStringForGUI() {
        final QuestObjectBase o = this.file.getBase(this.object);
        if (o == null) {
            return (ITextComponent)new TextComponentString("");
        }
        return (ITextComponent)new TextComponentString(o.getUnformattedTitle());
    }
    
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        if (inst.getCanEdit()) {
            new GuiSelectQuestObject(this, gui, callback).openGui();
        }
    }
    
    public void writeData(final DataOut data) {
        data.writeIntList((IntCollection)this.validObjects);
        data.writeInt(this.getInt());
    }
    
    public void readData(final DataIn data) {
        this.validObjects.clear();
        this.validObjects.addAll((IntCollection)data.readIntList());
        final int o = data.readInt();
        if (this.isValid(o)) {
            this.setObject(o);
        }
    }
    
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        final int o = this.file.getID(string);
        if (this.isValid(o)) {
            if (!simulate) {
                this.setObject(o);
            }
            return true;
        }
        return false;
    }
    
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        if (inst.getCanEdit() && !inst.getDefaultValue().isNull()) {
            list.add(TextFormatting.AQUA + "Default: " + TextFormatting.RESET + inst.getDefaultValue().getStringForGUI().func_150254_d());
        }
        final QuestObjectBase o = this.file.getBase(this.object);
        if (o != null) {
            list.add(TextFormatting.AQUA + "ID: " + TextFormatting.RESET + o);
        }
    }
    
    public void setValueFromOtherValue(final ConfigValue value) {
        if (value instanceof ConfigQuestObject) {
            this.validObjects.clear();
            this.validObjects.addAll((IntCollection)((ConfigQuestObject)value).validObjects);
        }
        final int o = value.getInt();
        if (this.isValid(o)) {
            this.setObject(o);
        }
    }
    
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74768_a(key, this.getObject());
    }
    
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        final int o = nbt.func_74762_e(key);
        if (this.isValid(o)) {
            this.setObject(o);
        }
    }
}
