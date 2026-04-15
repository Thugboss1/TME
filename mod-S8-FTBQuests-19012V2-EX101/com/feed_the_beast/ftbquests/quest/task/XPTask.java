// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.config.ConfigLong;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class XPTask extends Task implements ISingleLongValueTask
{
    public long value;
    public boolean points;
    
    public XPTask(final Quest quest) {
        super(quest);
        this.value = 1L;
        this.points = false;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.XP;
    }
    
    @Override
    public long getMaxProgress() {
        return this.value;
    }
    
    @Override
    public String getMaxProgressString() {
        return Long.toUnsignedString((this.points && this.value <= 2147483647L) ? ((long)getLevelForExperience((int)this.value)) : this.value);
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74772_a("value", this.value);
        nbt.func_74757_a("points", this.points);
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.value = nbt.func_74763_f("value");
        this.points = nbt.func_74767_n("points");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarLong(this.value);
        data.writeBoolean(this.points);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.value = data.readVarLong();
        this.points = data.readBoolean();
    }
    
    @Override
    public ConfigLong getDefaultValue() {
        return new ConfigLong(this.value, 1L, Long.MAX_VALUE);
    }
    
    @Override
    public void setValue(final long v) {
        this.value = v;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addLong("value", () -> this.value, v -> this.value = v, 1L, 1L, Long.MAX_VALUE);
        config.addBool("points", () -> this.points, v -> this.points = v, false);
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.reward.ftbquests.xp_levels", new Object[0]) + ": " + TextFormatting.RED + this.getMaxProgressString();
    }
    
    @Override
    public boolean consumesResources() {
        return true;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static int getPlayerXP(final EntityPlayer player) {
        return (int)(getExperienceForLevel(player.field_71068_ca) + player.field_71106_cc * player.func_71050_bK());
    }
    
    public static void addPlayerXP(final EntityPlayer player, final int amount) {
        final int experience = getPlayerXP(player) + amount;
        player.field_71067_cb = experience;
        player.field_71068_ca = getLevelForExperience(experience);
        final int expForLevel = getExperienceForLevel(player.field_71068_ca);
        player.field_71106_cc = (experience - expForLevel) / (float)player.func_71050_bK();
    }
    
    public static int xpBarCap(final int level) {
        if (level >= 30) {
            return 112 + (level - 30) * 9;
        }
        if (level >= 15) {
            return 37 + (level - 15) * 5;
        }
        return 7 + level * 2;
    }
    
    private static int sum(final int n, final int a0, final int d) {
        return n * (2 * a0 + (n - 1) * d) / 2;
    }
    
    public static int getExperienceForLevel(final int level) {
        if (level == 0) {
            return 0;
        }
        if (level <= 15) {
            return sum(level, 7, 2);
        }
        if (level <= 30) {
            return 315 + sum(level - 15, 37, 5);
        }
        return 1395 + sum(level - 30, 112, 9);
    }
    
    public static int getLevelForExperience(int targetXp) {
        int level = 0;
        while (true) {
            final int xpToNextLevel = xpBarCap(level);
            if (targetXp < xpToNextLevel) {
                break;
            }
            ++level;
            targetXp -= xpToNextLevel;
        }
        return level;
    }
    
    public static class Data extends TaskData<XPTask>
    {
        private Data(final XPTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public String getProgressString() {
            return Long.toUnsignedString((((XPTask)this.task).points && ((XPTask)this.task).value <= 2147483647L) ? ((long)XPTask.getLevelForExperience((int)this.progress)) : this.progress);
        }
        
        @Override
        public void submitTask(final EntityPlayerMP player, final ItemStack item) {
            final int add = (int)Math.min(((XPTask)this.task).points ? ((long)XPTask.getPlayerXP((EntityPlayer)player)) : ((long)player.field_71068_ca), Math.min(((XPTask)this.task).value - this.progress, 2147483647L));
            if (add <= 0) {
                return;
            }
            if (((XPTask)this.task).points) {
                XPTask.addPlayerXP((EntityPlayer)player, -add);
                player.func_82242_a(0);
            }
            else {
                player.func_82242_a(-add);
            }
            this.addProgress(add);
        }
    }
}
