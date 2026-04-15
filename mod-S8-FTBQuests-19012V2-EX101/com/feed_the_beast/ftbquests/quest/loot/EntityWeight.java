// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.loot;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.Entity;

public class EntityWeight
{
    public int passive;
    public int monster;
    public int boss;
    
    public EntityWeight() {
        this.passive = 0;
        this.monster = 0;
        this.boss = 0;
    }
    
    public int getWeight(final Entity entity) {
        if (!entity.func_184222_aU()) {
            return this.boss;
        }
        if (entity instanceof IMob) {
            return this.monster;
        }
        return this.passive;
    }
    
    public void writeData(final NBTTagCompound nbt) {
        nbt.func_74768_a("passive", this.passive);
        nbt.func_74768_a("monster", this.monster);
        nbt.func_74768_a("boss", this.boss);
    }
    
    public void readData(final NBTTagCompound nbt) {
        this.passive = nbt.func_74762_e("passive");
        if (this.passive == 0) {
            this.passive = nbt.func_74762_e("#passive");
        }
        this.monster = nbt.func_74762_e("monster");
        if (this.monster == 0) {
            this.monster = nbt.func_74762_e("#monster");
        }
        this.boss = nbt.func_74762_e("boss");
        if (this.boss == 0) {
            this.boss = nbt.func_74762_e("#boss");
        }
    }
    
    public void writeNetData(final DataOut data) {
        data.writeVarInt(this.passive);
        data.writeVarInt(this.monster);
        data.writeVarInt(this.boss);
    }
    
    public void readNetData(final DataIn data) {
        this.passive = data.readVarInt();
        this.monster = data.readVarInt();
        this.boss = data.readVarInt();
    }
}
