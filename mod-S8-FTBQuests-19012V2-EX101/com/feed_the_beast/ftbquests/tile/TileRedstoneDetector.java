// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.task.CustomTask;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;

public class TileRedstoneDetector extends TileWithTeam implements IHasConfig
{
    public int task;
    public int requiredRedstone;
    public int currentRedstone;
    public boolean notifications;
    
    public TileRedstoneDetector() {
        this.task = 0;
        this.requiredRedstone = 1;
        this.currentRedstone = 0;
        this.notifications = true;
    }
    
    @Override
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        super.writeData(nbt, type);
        nbt.func_74768_a("task", this.task);
        nbt.func_74774_a("required_redstone", (byte)this.requiredRedstone);
        nbt.func_74774_a("current_redstone", (byte)this.currentRedstone);
        nbt.func_74757_a("notifications", this.notifications);
    }
    
    @Override
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        super.readData(nbt, type);
        this.task = nbt.func_74762_e("task");
        this.requiredRedstone = nbt.func_74771_c("required_redstone");
        this.currentRedstone = nbt.func_74771_c("current_redstone");
        this.notifications = nbt.func_74767_n("notifications");
    }
    
    public void checkRedstone() {
        final int prev = this.currentRedstone;
        this.currentRedstone = this.field_145850_b.func_175687_A(this.field_174879_c);
        if (prev != this.currentRedstone && this.currentRedstone >= this.requiredRedstone && !this.field_145850_b.field_72995_K) {
            final Task t = ServerQuestFile.INSTANCE.getTask(this.task);
            if (t != null) {
                final QuestFile file = FTBQuests.PROXY.getQuestFile(this.field_145850_b);
                final QuestData data = (file == null) ? null : file.getData(this.team);
                if (data != null && !t.isComplete(data) && t.quest.canStartTasks(data)) {
                    t.forceProgress(data, ChangeProgress.COMPLETE, this.notifications);
                }
            }
        }
    }
    
    @Override
    public void editConfig(final EntityPlayerMP player, final boolean editor) {
        if (!editor) {
            return;
        }
        final ConfigGroup group0 = ConfigGroup.newGroup("tile");
        group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.detector.redstone.name", new Object[0]));
        final ConfigGroup config = group0.getGroup("ftbquests.detector.redstone");
        config.add("team", (ConfigValue)this.createTeamConfig(), (ConfigValue)ConfigNull.INSTANCE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.team", new Object[0]));
        config.add("task", (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, this.task, CustomTask.PREDICATE) {
            @Override
            public void setObject(final int v) {
                TileRedstoneDetector.this.task = v;
            }
        }, (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, 0, CustomTask.PREDICATE)).setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.detector.task", new Object[0]));
        config.addInt("required_redstone", () -> this.requiredRedstone, v -> this.requiredRedstone = v, 1, 1, 15);
        config.addBool("notifications", () -> this.notifications, v -> this.notifications = v, true).setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.detector.notifications", new Object[0]));
        FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.func_70296_d();
    }
    
    @Override
    public void setIDFromPlacer(final EntityLivingBase placer) {
        super.setIDFromPlacer(placer);
        this.checkRedstone();
    }
}
