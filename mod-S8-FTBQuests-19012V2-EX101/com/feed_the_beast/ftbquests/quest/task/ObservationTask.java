// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigTimer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import com.feed_the_beast.ftbquests.util.RayMatcher;

public class ObservationTask extends Task
{
    public final RayMatcher matcher;
    public Ticks timer;
    
    public ObservationTask(final Quest quest) {
        super(quest);
        this.matcher = new RayMatcher();
        this.timer = Ticks.NO_TICKS;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.OBSERVATION;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        this.matcher.writeData(nbt);
        nbt.func_74772_a("timer", this.timer.ticks());
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.matcher.readData(nbt);
        this.timer = Ticks.get(nbt.func_74763_f("timer"));
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        this.matcher.writeNetData(data);
        data.writeVarLong(this.timer.ticks());
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.matcher.readNetData(data);
        this.timer = Ticks.get(data.readVarLong());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addEnum("type", () -> this.matcher.type, v -> this.matcher.type = v, (NameMap)RayMatcher.Type.NAME_MAP);
        config.addString("match", () -> this.matcher.match, v -> this.matcher.match = v, "");
        config.addString("properties", (Supplier)this.matcher::getPropertyString, (Consumer)this.matcher::setPropertyString, "");
        config.add("timer", (ConfigValue)new ConfigTimer(this.timer) {
            public Ticks getTimer() {
                return ObservationTask.this.timer;
            }
            
            public void setTimer(final Ticks v) {
                ObservationTask.this.timer = v;
            }
        }, (ConfigValue)new ConfigTimer(Ticks.NO_TICKS));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
        if (ClientQuestFile.INSTANCE.canEdit()) {
            final Minecraft mc = Minecraft.func_71410_x();
            final RayMatcher.Data data = RayMatcher.Data.get((World)mc.field_71441_e, mc.field_71476_x);
            mc.field_71439_g.func_145747_a((ITextComponent)new TextComponentString(data.toString()));
        }
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new BooleanTaskData(this, data);
    }
}
