// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.nbt.NBTTagCompound;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileReikarLily extends SubTileGenerating
{
    private static final String TAG_BURN_TIME = "burnTime";
    private static final String TAG_COOLDOWN = "cooldown";
    private static final String TAG_CD = "cd";
    private static final int RANGE = 4;
    int burnTime;
    int cooldown;
    int cd;
    
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        final BlockPos pos = this.supertile.func_174877_v();
        if (this.getWorld().func_72896_J() && this.getWorld().func_175678_i(pos) && this.cd == 0) {
            final int baseY = ConfigHandler.RL_BASEY;
            if (this.getWorld().field_73012_v.nextInt(4000 * baseY / pos.func_177956_o()) == 1) {
                final EntityLightningBolt bolt = new EntityLightningBolt(this.getWorld(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), true);
                this.getWorld().func_72942_c((Entity)bolt);
                final EntityLightningBolt bolt2 = new EntityLightningBolt(this.getWorld(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), true);
                if (!this.getWorld().field_72995_K) {
                    this.getWorld().func_72838_d((Entity)bolt2);
                }
                this.cd += ConfigHandler.RL_CD;
            }
        }
        final Iterator iterator = this.supertile.func_145831_w().func_72872_a((Class)EntityLightningBolt.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-4, -4, -4), this.supertile.func_174877_v().func_177982_a(5, 5, 5))).iterator();
        while (iterator.hasNext()) {
            final EntityLightningBolt bolt = (EntityLightningBolt)iterator.next();
            if (bolt.func_70089_S() && this.cooldown == 0) {
                this.burnTime += ConfigHandler.RL_BURNTIME;
                if (this.mana < this.getMaxMana()) {
                    this.mana += Math.min(ConfigHandler.RL_BASEGEN, this.getMaxMana() - this.mana);
                }
                this.cooldown = this.getCooldown();
                bolt.func_70106_y();
            }
        }
        if (this.cooldown > 0) {
            --this.cooldown;
        }
        if (this.cd > 0) {
            --this.cd;
        }
        if (this.burnTime > 0) {
            --this.burnTime;
        }
    }
    
    public int getMaxMana() {
        return 12000;
    }
    
    public int getColor() {
        return 205;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.reikarlily;
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("burnTime", this.burnTime);
        cmp.func_74768_a("cooldown", this.cooldown);
        cmp.func_74768_a("cd", this.cd);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.burnTime = cmp.func_74762_e("burnTime");
        this.cooldown = cmp.func_74762_e("cooldown");
        this.cd = cmp.func_74762_e("cd");
    }
    
    public boolean canGeneratePassively() {
        return this.burnTime > 0;
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 1;
    }
    
    public int getValueForPassiveGeneration() {
        return ConfigHandler.RL_EFF;
    }
    
    public int getCooldown() {
        return ConfigHandler.RL_COOLDOWN;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 4);
    }
}
