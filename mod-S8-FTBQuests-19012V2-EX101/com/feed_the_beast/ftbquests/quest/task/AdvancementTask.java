// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.advancements.CriterionProgress;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.advancements.Advancement;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class AdvancementTask extends Task
{
    public String advancement;
    public String criterion;
    
    public AdvancementTask(final Quest quest) {
        super(quest);
        this.advancement = "";
        this.criterion = "";
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.ADVANCEMENT;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("advancement", this.advancement);
        nbt.func_74778_a("criterion", this.criterion);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.advancement = nbt.func_74779_i("advancement");
        this.criterion = nbt.func_74779_i("criterion");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.advancement);
        data.writeString(this.criterion);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.advancement = data.readString();
        this.criterion = data.readString();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("advancement", () -> this.advancement, v -> this.advancement = v, "").setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.task.ftbquests.advancement", new Object[0]));
        config.addString("criterion", () -> this.criterion, v -> this.criterion = v, "");
    }
    
    @Override
    public String getAltTitle() {
        final Advancement a = Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f().func_194229_a().func_192084_a(new ResourceLocation(this.advancement));
        if (a != null && a.func_192068_c() != null) {
            return I18n.func_135052_a("ftbquests.task.ftbquests.advancement", new Object[0]) + ": " + TextFormatting.YELLOW + a.func_192068_c().func_192297_a().func_150254_d();
        }
        return super.getAltTitle();
    }
    
    @Override
    public Icon getAltIcon() {
        final Advancement a = Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f().func_194229_a().func_192084_a(new ResourceLocation(this.advancement));
        return (a == null || a.func_192068_c() == null) ? super.getAltIcon() : ItemIcon.getItemIcon(a.func_192068_c().func_192298_b());
    }
    
    @Override
    public int autoSubmitOnPlayerTick() {
        return 5;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<AdvancementTask>
    {
        private Data(final AdvancementTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            if (((AdvancementTask)this.task).advancement.isEmpty()) {
                return false;
            }
            final Advancement a = player.field_71133_b.func_191949_aK().func_192778_a(new ResourceLocation(((AdvancementTask)this.task).advancement));
            if (a == null) {
                return false;
            }
            final AdvancementProgress progress = player.func_192039_O().func_192747_a(a);
            if (((AdvancementTask)this.task).criterion.isEmpty()) {
                return progress.func_192105_a();
            }
            final CriterionProgress criterionProgress = progress.func_192106_c(((AdvancementTask)this.task).criterion);
            return criterionProgress != null && criterionProgress.func_192151_a();
        }
    }
}
