// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.world.DimensionType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class DimensionTask extends Task
{
    public int dimension;
    
    public DimensionTask(final Quest quest) {
        super(quest);
        this.dimension = -1;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.DIMENSION;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74768_a("dim", this.dimension);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.dimension = nbt.func_74762_e("dim");
        if (this.dimension == 0 && nbt.func_150297_b("dim", 8)) {
            try {
                this.dimension = DimensionType.func_193417_a(nbt.func_74779_i("dim")).func_186068_a();
            }
            catch (final Exception ex) {
                this.dimension = -1;
            }
        }
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.dimension);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.dimension = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("dim", () -> this.dimension, v -> this.dimension = v, 0, Integer.MIN_VALUE, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.task.ftbquests.dimension", new Object[0]));
    }
    
    public static String getDimensionName(final int dim) {
        switch (dim) {
            case 0: {
                return I18n.func_135052_a("createWorld.customize.preset.overworld", new Object[0]);
            }
            case -1: {
                return I18n.func_135052_a("advancements.nether.root.title", new Object[0]);
            }
            case 1: {
                return I18n.func_135052_a("advancements.end.root.title", new Object[0]);
            }
            default: {
                for (final DimensionType type : DimensionType.values()) {
                    if (type.func_186068_a() == dim) {
                        return type.func_186065_b();
                    }
                }
                return "dim_" + dim;
            }
        }
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.task.ftbquests.dimension", new Object[0]) + ": " + TextFormatting.DARK_GREEN + getDimensionName(this.dimension);
    }
    
    @Override
    public int autoSubmitOnPlayerTick() {
        return 20;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<DimensionTask>
    {
        private Data(final DimensionTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            return player.field_71093_bK == ((DimensionTask)this.task).dimension && !player.func_175149_v();
        }
    }
}
