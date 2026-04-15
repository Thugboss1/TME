// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;
import java.util.Iterator;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatBase;
import net.minecraft.util.ResourceLocation;

public class KillTask extends Task
{
    public static final ResourceLocation ZOMBIE;
    public ResourceLocation entity;
    public long value;
    
    public static StatBase get(final String id) {
        for (final StatBase base : StatList.field_188094_c) {
            if (base.field_75975_e.equals(id)) {
                return base;
            }
        }
        return StatList.field_188070_B;
    }
    
    public KillTask(final Quest quest) {
        super(quest);
        this.entity = KillTask.ZOMBIE;
        this.value = 100L;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.KILL;
    }
    
    @Override
    public long getMaxProgress() {
        return this.value;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("entity", this.entity.toString());
        nbt.func_74772_a("value", this.value);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.entity = new ResourceLocation(nbt.func_74779_i("entity"));
        this.value = nbt.func_74762_e("value");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.entity.toString());
        data.writeVarLong(this.value);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.entity = new ResourceLocation(data.readString());
        this.value = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        final List<ResourceLocation> ids = new ArrayList<ResourceLocation>();
        for (final EntityEntry entry : ForgeRegistries.ENTITIES) {
            if (EntityLivingBase.class.isAssignableFrom(entry.getEntityClass())) {
                ids.add(entry.getRegistryName());
            }
        }
        config.addEnum("entity", () -> this.entity, v -> this.entity = v, NameMap.createWithTranslation((Object)KillTask.ZOMBIE, (sender, s) -> "entity." + EntityList.func_191302_a(s) + ".name", (Object[])ids.toArray(new ResourceLocation[0])));
        config.addLong("value", () -> this.value, v -> this.value = v, 100L, 1L, Long.MAX_VALUE);
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.task.ftbquests.kill.title", new Object[] { this.getMaxProgressString(), I18n.func_135052_a("entity." + EntityList.func_191302_a(this.entity) + ".name", new Object[0]) });
    }
    
    @Override
    public Icon getAltIcon() {
        if (EntityList.field_75627_a.containsKey(this.entity)) {
            final ItemStack stack = new ItemStack(Items.field_151063_bx);
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74778_a("id", this.entity.toString());
            stack.func_77983_a("EntityTag", (NBTBase)nbt);
            return ItemIcon.getItemIcon(stack);
        }
        return super.getAltIcon();
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
    }
    
    static {
        ZOMBIE = new ResourceLocation("minecraft:zombie");
    }
    
    public static class Data extends TaskData<KillTask>
    {
        private Data(final KillTask task, final QuestData data) {
            super(task, data);
        }
        
        public void kill(final EntityLivingBase entity) {
            if (!this.isComplete() && ((KillTask)this.task).entity.equals((Object)EntityList.func_191301_a((Entity)entity))) {
                this.addProgress(1L);
            }
        }
    }
}
