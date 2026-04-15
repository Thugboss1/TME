// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class LocationTask extends Task
{
    public int dimension;
    public boolean ignoreDimension;
    public int x;
    public int y;
    public int z;
    public int w;
    public int h;
    public int d;
    
    public LocationTask(final Quest quest) {
        super(quest);
        this.dimension = 0;
        this.ignoreDimension = false;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.w = 1;
        this.h = 1;
        this.d = 1;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.LOCATION;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74783_a("location", new int[] { this.dimension, this.x, this.y, this.z, this.w, this.h, this.d });
        if (this.ignoreDimension) {
            nbt.func_74757_a("ignore_dim", true);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        int[] ai = nbt.func_74759_k("location");
        if (ai.length != 7) {
            ai = new int[7];
        }
        this.dimension = ai[0];
        this.x = ai[1];
        this.y = ai[2];
        this.z = ai[3];
        this.w = ai[4];
        this.h = ai[5];
        this.d = ai[6];
        this.ignoreDimension = nbt.func_74767_n("ignore_dim");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeVarInt(this.dimension);
        data.writeBoolean(this.ignoreDimension);
        data.writeVarInt(this.x);
        data.writeVarInt(this.y);
        data.writeVarInt(this.z);
        data.writeVarInt(this.w);
        data.writeVarInt(this.h);
        data.writeVarInt(this.d);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.dimension = data.readVarInt();
        this.ignoreDimension = data.readBoolean();
        this.x = data.readVarInt();
        this.y = data.readVarInt();
        this.z = data.readVarInt();
        this.w = data.readVarInt();
        this.h = data.readVarInt();
        this.d = data.readVarInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addInt("dim", () -> this.dimension, v -> this.dimension = v, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        config.addBool("ignore_dim", () -> this.ignoreDimension, v -> this.ignoreDimension = v, false);
        config.addInt("x", () -> this.x, v -> this.x = v, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        config.addInt("y", () -> this.y, v -> this.y = v, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        config.addInt("z", () -> this.z, v -> this.z = v, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        config.addInt("w", () -> this.w, v -> this.w = v, 1, 1, Integer.MAX_VALUE);
        config.addInt("h", () -> this.h, v -> this.h = v, 1, 1, Integer.MAX_VALUE);
        config.addInt("d", () -> this.d, v -> this.d = v, 1, 1, Integer.MAX_VALUE);
    }
    
    @Override
    public int autoSubmitOnPlayerTick() {
        return 3;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<LocationTask>
    {
        private Data(final LocationTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public String getProgressString() {
            return (this.progress > 0L) ? "1" : "0";
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            if (((LocationTask)this.task).ignoreDimension || ((LocationTask)this.task).dimension == player.field_71093_bK) {
                final int y = MathHelper.func_76128_c(player.field_70163_u);
                if (y >= ((LocationTask)this.task).y && y < ((LocationTask)this.task).y + ((LocationTask)this.task).h) {
                    final int x = MathHelper.func_76128_c(player.field_70165_t);
                    if (x >= ((LocationTask)this.task).x && x < ((LocationTask)this.task).x + ((LocationTask)this.task).w) {
                        final int z = MathHelper.func_76128_c(player.field_70161_v);
                        return z >= ((LocationTask)this.task).z && z < ((LocationTask)this.task).z + ((LocationTask)this.task).d;
                    }
                }
            }
            return false;
        }
    }
}
