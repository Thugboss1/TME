// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import net.minecraft.nbt.NBTTagCompound;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileBloodyEnchantress extends SubTileGenerating
{
    private static final String TAG_BURN_TIME = "burnTime";
    private static final int RANGE = 1;
    private static final int START_BURN_EVENT = 0;
    private int burnTime;
    
    public SubTileBloodyEnchantress() {
        this.burnTime = 0;
    }
    
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        if (this.burnTime > 0) {
            --this.burnTime;
        }
        if (this.getWorld().field_72995_K) {
            if (this.burnTime > 0 && this.supertile.func_145831_w().field_73012_v.nextInt(10) == 0) {
                final Vec3d offset = this.getWorld().func_180495_p(this.getPos()).func_191059_e((IBlockAccess)this.getWorld(), this.getPos()).func_72441_c(0.4, 0.7, 0.4);
                this.supertile.func_145831_w().func_175688_a(EnumParticleTypes.FLAME, this.supertile.func_174877_v().func_177958_n() + offset.field_72450_a + Math.random() * 0.2, this.supertile.func_174877_v().func_177956_o() + offset.field_72448_b, this.supertile.func_174877_v().func_177952_p() + offset.field_72449_c + Math.random() * 0.2, 0.0, 0.0, 0.0, new int[0]);
            }
            return;
        }
        int ampall = 0;
        for (final EntityLivingBase living : this.supertile.func_145831_w().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)))) {
            if (living.func_70089_S()) {
                final int amp = living.func_70644_a(ModPotions.bloodtemptation) ? living.func_70660_b(ModPotions.bloodtemptation).func_76458_c() : 0;
                ampall += amp;
            }
        }
        if (ampall > 35) {
            return;
        }
        if (this.linkedCollector != null && this.burnTime == 0 && this.mana < this.getMaxMana()) {
            for (final EntityLivingBase living : this.supertile.func_145831_w().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)))) {
                if (living.func_70089_S()) {
                    final int amp = living.func_70644_a(ModPotions.bloodtemptation) ? living.func_70660_b(ModPotions.bloodtemptation).func_76458_c() : 0;
                    if (amp > 4 && Math.random() > 0.5) {
                        continue;
                    }
                    if (amp < 10) {
                        this.mana += (int)(ConfigHandler.EFF_BLOODYENCHANTRESS * 12.0f * (1.0f - 0.04f * amp - 0.02f * ampall));
                        ExtraBotanyAPI.addPotionEffect(living, ModPotions.bloodtemptation, 100, 10, true);
                        if (living instanceof EntityPlayer) {
                            ExtraBotanyAPI.unlockAdvancement((EntityPlayer)living, "bloodyenchantressUse");
                            ExtraBotanyAPI.dealTrueDamage(living, living, 3.0f);
                        }
                        else {
                            living.func_70606_j(living.func_110143_aJ() - 3.0f);
                        }
                        living.func_70097_a(DamageSource.field_76376_m, 0.01f);
                        this.burnTime += ConfigHandler.BLOOD_BURNTIME;
                        return;
                    }
                    break;
                }
            }
        }
    }
    
    public boolean receiveClientEvent(final int event, final int param) {
        if (event == 0) {
            final Entity e = this.getWorld().func_73045_a(param);
            if (e != null) {
                e.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_LARGE, e.field_70165_t, e.field_70163_u + 0.1, e.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
                e.field_70170_p.func_175688_a(EnumParticleTypes.FLAME, e.field_70165_t, e.field_70163_u, e.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
            }
            return true;
        }
        return super.receiveClientEvent(event, param);
    }
    
    public int getMaxMana() {
        return 800;
    }
    
    public int getValueForPassiveGeneration() {
        return ConfigHandler.EFF_BLOODYENCHANTRESS;
    }
    
    public int getColor() {
        return 9109504;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.bloodyenchantress;
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("burnTime", this.burnTime);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.burnTime = cmp.func_74762_e("burnTime");
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 2;
    }
}
