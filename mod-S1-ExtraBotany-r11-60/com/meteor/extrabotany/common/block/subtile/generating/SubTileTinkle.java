// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import com.meteor.extrabotany.api.subtile.SubTileGeneratingNature;

public class SubTileTinkle extends SubTileGeneratingNature
{
    private static final int RANGE = 8;
    private static final String TAG_TIME = "time";
    private int time;
    
    public SubTileTinkle() {
        this.time = 0;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.tinkle;
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        final World world = this.supertile.func_145831_w();
        if (!world.field_72995_K && world.func_82737_E() % 20L == 0L) {
            final NBTTagCompound tag = this.supertile.getTileData();
            final int prevTime;
            int time = prevTime = tag.func_74771_c("time");
            for (final EntityPlayer player : this.supertile.func_145831_w().func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-8, -8, -8), this.supertile.func_174877_v().func_177982_a(9, 9, 9)))) {
                final double vx = player.field_70165_t - player.field_71094_bP;
                final double vy = player.field_70163_u - player.field_71095_bQ;
                final double vz = player.field_70161_v - player.field_71085_bR;
                double vel = Math.sqrt(vx * vx + vy * vy + vz * vz);
                if (player.func_70644_a(MobEffects.field_76424_c)) {
                    vel *= 1.2;
                }
                time += MathHelper.func_76125_a((int)(vel * 10.0), 0, 8);
                final int limit = 10;
                final int buff = ConfigHandler.LP_BELLFLOWER ? (this.isEnabled() ? 15 : 0) : 0;
                if (time >= 10) {
                    if (this.mana < this.getMaxMana()) {
                        this.mana += Math.min(ConfigHandler.EFF_TINKLE + buff, this.getMaxMana() - this.mana);
                    }
                    ExtraBotanyAPI.unlockAdvancement(player, "tinkleUse");
                    player.func_71020_j(0.02f);
                    time %= 10;
                }
                if (time != prevTime) {
                    tag.func_74774_a("time", (byte)time);
                }
            }
        }
    }
    
    @Override
    public int getRate() {
        return 8;
    }
    
    @Override
    public boolean willConsume() {
        return true;
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("time", this.time);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.time = cmp.func_74762_e("time");
    }
    
    public int getMaxMana() {
        return 1000;
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 2;
    }
    
    public int getColor() {
        return 13434624;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 8);
    }
}
