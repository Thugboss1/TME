// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftbquests.quest.QuestData;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import net.minecraft.entity.Entity;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.task.CustomTask;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.ITickable;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TilePlayerDetector extends TileBase implements IHasConfig, ITickable
{
    public int task;
    public boolean notifications;
    public double radius;
    public double offsetY;
    public double height;
    private AxisAlignedBB cachedAABB;
    
    public TilePlayerDetector() {
        this.task = 0;
        this.notifications = true;
        this.radius = 1.49;
        this.offsetY = 1.01;
        this.height = 2.98;
    }
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        nbt.func_74768_a("task", this.task);
        nbt.func_74757_a("notifications", this.notifications);
        nbt.func_74780_a("radius", this.radius);
        nbt.func_74780_a("offset_y", this.offsetY);
        nbt.func_74780_a("height", this.height);
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        this.task = nbt.func_74762_e("task");
        this.notifications = nbt.func_74767_n("notifications");
        this.radius = nbt.func_74769_h("radius");
        this.offsetY = nbt.func_74769_h("offset_y");
        this.height = nbt.func_74769_h("height");
    }
    
    public void editConfig(final EntityPlayerMP player, final boolean editor) {
        if (!editor) {
            return;
        }
        final ConfigGroup group0 = ConfigGroup.newGroup("tile");
        group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.detector.player.name", new Object[0]));
        final ConfigGroup config = group0.getGroup("ftbquests.detector.player");
        config.add("task", (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, this.task, CustomTask.PREDICATE) {
            @Override
            public void setObject(final int v) {
                TilePlayerDetector.this.task = v;
            }
        }, (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, 0, CustomTask.PREDICATE)).setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.detector.task", new Object[0]));
        config.addBool("notifications", () -> this.notifications, v -> this.notifications = v, true).setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.detector.notifications", new Object[0]));
        config.addDouble("radius", () -> this.radius, v -> this.radius = v, 1.49, 0.25, 100.0);
        config.addDouble("offset_y", () -> this.offsetY, v -> this.offsetY = v, 0.01, -1000.0, 1000.0);
        config.addDouble("height", () -> this.height, v -> this.height = v, 2.98, 0.1, 1000.0);
        FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K || this.field_145850_b.func_82737_E() % 5L != 0L) {
            return;
        }
        final Task t = ServerQuestFile.INSTANCE.getTask(this.task);
        if (t == null) {
            return;
        }
        final AxisAlignedBB aabb = this.getAABB();
        for (final EntityPlayerMP player : this.field_145850_b.func_72872_a((Class)EntityPlayerMP.class, aabb)) {
            if (!player.field_71075_bZ.field_75098_d) {
                final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)player);
                if (data == null || t.isComplete(data) || !t.quest.canStartTasks(data)) {
                    continue;
                }
                t.forceProgress(data, ChangeProgress.COMPLETE, this.notifications);
            }
        }
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.func_70296_d();
        this.func_145836_u();
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.cachedAABB = null;
    }
    
    public AxisAlignedBB getAABB() {
        if (this.cachedAABB == null) {
            final double x = this.field_174879_c.func_177958_n() + 0.5;
            final double y = this.field_174879_c.func_177956_o() + this.offsetY;
            final double z = this.field_174879_c.func_177952_p() + 0.5;
            this.cachedAABB = new AxisAlignedBB(x - this.radius, y, z - this.radius, x + this.radius, y + this.height, z + this.radius);
        }
        return this.cachedAABB;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return this.getAABB();
    }
}
