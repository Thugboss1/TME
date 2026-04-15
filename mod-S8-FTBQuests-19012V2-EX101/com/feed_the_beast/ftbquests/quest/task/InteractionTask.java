// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Consumer;
import java.util.function.Supplier;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.util.RayMatcher;

public class InteractionTask extends Task
{
    public final RayMatcher matcher;
    
    public InteractionTask(final Quest quest) {
        super(quest);
        this.matcher = new RayMatcher();
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.INTERACTION;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        this.matcher.writeData(nbt);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.matcher.readData(nbt);
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        this.matcher.writeNetData(data);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.matcher.readNetData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addEnum("type", () -> this.matcher.type, v -> this.matcher.type = v, (NameMap)RayMatcher.Type.NAME_MAP);
        config.addString("match", () -> this.matcher.match, v -> this.matcher.match = v, "");
        config.addString("properties", (Supplier)this.matcher::getPropertyString, (Consumer)this.matcher::setPropertyString, "");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new BooleanTaskData(this, data);
    }
}
