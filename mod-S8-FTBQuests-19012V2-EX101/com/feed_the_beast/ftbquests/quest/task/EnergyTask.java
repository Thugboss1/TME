// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.config.ConfigLong;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public abstract class EnergyTask extends Task implements ISingleLongValueTask
{
    public long value;
    public long maxInput;
    
    public EnergyTask(final Quest quest) {
        super(quest);
        this.value = 1000L;
        this.maxInput = 0L;
    }
    
    @Override
    public long getMaxProgress() {
        return this.value;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74772_a("value", this.value);
        if (this.maxInput > 0L) {
            nbt.func_74772_a("max_input", this.maxInput);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.value = nbt.func_74763_f("value");
        if (this.value < 1L) {
            this.value = 1L;
        }
        this.maxInput = nbt.func_74763_f("max_input");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarLong(this.value);
        data.writeVarLong(this.maxInput);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.value = data.readVarLong();
        this.maxInput = data.readVarLong();
    }
    
    @Override
    public ConfigLong getDefaultValue() {
        return new ConfigLong(this.value, 1L, Long.MAX_VALUE);
    }
    
    @Override
    public void setValue(final long v) {
        this.value = v;
    }
    
    @Override
    public String getAltTitle() {
        return StringUtils.formatDouble((double)this.value, true);
    }
    
    @Override
    public boolean consumesResources() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addLong("value", () -> this.value, v -> this.value = v, 1000L, 1L, Long.MAX_VALUE);
        config.addLong("max_input", () -> this.maxInput, v -> this.maxInput = v, 0L, 0L, 2147483647L).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.task.max_input", new Object[0]));
    }
}
