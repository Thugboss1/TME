// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import vazkii.botania.api.subtile.RadiusDescriptor;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileEdelweiss extends SubTileGenerating
{
    private static final String TAG_BURN_TIME = "burnTime";
    int burnTime;
    
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        if (this.burnTime > 0) {
            --this.burnTime;
        }
        final int snowGolem = 1600;
        final float range = 1.0f;
        final AxisAlignedBB axis = new AxisAlignedBB((double)(this.getPos().func_177958_n() - range), (double)(this.getPos().func_177956_o() - range), (double)(this.getPos().func_177952_p() - range), (double)(this.getPos().func_177958_n() + range), (double)(this.getPos().func_177956_o() + range), (double)(this.getPos().func_177952_p() + range));
        final List<EntitySnowman> entities = this.getWorld().func_72872_a((Class)EntitySnowman.class, axis);
        for (final EntitySnowman entity : entities) {
            if (this.mana < this.getMaxMana() && entity instanceof EntitySnowman && entity.func_70089_S() && !entity.field_70128_L) {
                entity.func_70106_y();
                this.mana += (int)(snowGolem * ConfigHandler.EFF_ELDELWEISS);
                this.burnTime += (int)(20.0 * ConfigHandler.EFF_ELDELWEISS);
                break;
            }
        }
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("burnTime", this.burnTime);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.burnTime = cmp.func_74762_e("burnTime");
    }
    
    public boolean canGeneratePassively() {
        return this.burnTime > 0;
    }
    
    public int getColor() {
        return 4286945;
    }
    
    public int getValueForPassiveGeneration() {
        return 0;
    }
    
    public int getMaxMana() {
        return 25000;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.edelweiss;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
}
