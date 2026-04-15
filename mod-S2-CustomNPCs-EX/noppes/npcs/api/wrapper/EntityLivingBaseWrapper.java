// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.controllers.data.MarkData;
import noppes.npcs.api.entity.data.IMark;
import net.minecraft.inventory.EntityEquipmentSlot;
import noppes.npcs.api.CustomNPCsException;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.util.EnumHand;
import noppes.npcs.api.entity.IEntity;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import noppes.npcs.api.entity.IEntityLivingBase;
import net.minecraft.entity.EntityLivingBase;

public class EntityLivingBaseWrapper<T extends EntityLivingBase> extends EntityWrapper<T> implements IEntityLivingBase
{
    public EntityLivingBaseWrapper(final T entity) {
        super((Entity)entity);
    }
    
    @Override
    public float getHealth() {
        return this.entity.func_110143_aJ();
    }
    
    @Override
    public void setHealth(final float health) {
        this.entity.func_70606_j(health);
    }
    
    @Override
    public float getMaxHealth() {
        return this.entity.func_110138_aP();
    }
    
    @Override
    public void setMaxHealth(final float health) {
        if (health < 0.0f) {
            return;
        }
        this.entity.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)health);
    }
    
    @Override
    public boolean isAttacking() {
        return this.entity.func_70643_av() != null;
    }
    
    @Override
    public void setAttackTarget(final IEntityLivingBase living) {
        if (living == null) {
            this.entity.func_70604_c((EntityLivingBase)null);
        }
        else {
            this.entity.func_70604_c(living.getMCEntity());
        }
    }
    
    @Override
    public IEntityLivingBase getAttackTarget() {
        return (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)this.entity.func_70643_av());
    }
    
    @Override
    public IEntityLivingBase getLastAttacked() {
        return (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)this.entity.func_110144_aD());
    }
    
    @Override
    public int getLastAttackedTime() {
        return this.entity.func_142013_aG();
    }
    
    @Override
    public boolean canSeeEntity(final IEntity entity) {
        return this.entity.func_70685_l(entity.getMCEntity());
    }
    
    @Override
    public void swingMainhand() {
        this.entity.func_184609_a(EnumHand.MAIN_HAND);
    }
    
    @Override
    public void swingOffhand() {
        this.entity.func_184609_a(EnumHand.OFF_HAND);
    }
    
    @Override
    public void addPotionEffect(final int effect, int duration, int strength, final boolean hideParticles) {
        final Potion p = Potion.func_188412_a(effect);
        if (p == null) {
            return;
        }
        if (strength < 0) {
            strength = 0;
        }
        else if (strength > 255) {
            strength = 255;
        }
        if (duration < 0) {
            duration = 0;
        }
        else if (duration > 1000000) {
            duration = 1000000;
        }
        if (!p.func_76403_b()) {
            duration *= 20;
        }
        if (duration == 0) {
            this.entity.func_184589_d(p);
        }
        else {
            this.entity.func_70690_d(new PotionEffect(p, duration, strength, false, hideParticles));
        }
    }
    
    @Override
    public void clearPotionEffects() {
        this.entity.func_70674_bp();
    }
    
    @Override
    public int getPotionEffect(final int effect) {
        final PotionEffect pf = this.entity.func_70660_b(Potion.func_188412_a(effect));
        if (pf == null) {
            return -1;
        }
        return pf.func_76458_c();
    }
    
    @Override
    public IItemStack getMainhandItem() {
        return NpcAPI.Instance().getIItemStack(this.entity.func_184614_ca());
    }
    
    @Override
    public void setMainhandItem(final IItemStack item) {
        this.entity.func_184611_a(EnumHand.MAIN_HAND, (item == null) ? ItemStack.field_190927_a : item.getMCItemStack());
    }
    
    @Override
    public IItemStack getOffhandItem() {
        return NpcAPI.Instance().getIItemStack(this.entity.func_184592_cb());
    }
    
    @Override
    public void setOffhandItem(final IItemStack item) {
        this.entity.func_184611_a(EnumHand.OFF_HAND, (item == null) ? ItemStack.field_190927_a : item.getMCItemStack());
    }
    
    @Override
    public IItemStack getArmor(final int slot) {
        if (slot < 0 || slot > 3) {
            throw new CustomNPCsException("Wrong slot id:" + slot, new Object[0]);
        }
        return NpcAPI.Instance().getIItemStack(this.entity.func_184582_a(this.getSlot(slot)));
    }
    
    @Override
    public void setArmor(final int slot, final IItemStack item) {
        if (slot < 0 || slot > 3) {
            throw new CustomNPCsException("Wrong slot id:" + slot, new Object[0]);
        }
        this.entity.func_184201_a(this.getSlot(slot), (item == null) ? ItemStack.field_190927_a : item.getMCItemStack());
    }
    
    private EntityEquipmentSlot getSlot(final int slot) {
        if (slot == 3) {
            return EntityEquipmentSlot.HEAD;
        }
        if (slot == 2) {
            return EntityEquipmentSlot.CHEST;
        }
        if (slot == 1) {
            return EntityEquipmentSlot.LEGS;
        }
        if (slot == 0) {
            return EntityEquipmentSlot.FEET;
        }
        return null;
    }
    
    @Override
    public float getRotation() {
        return this.entity.field_70761_aq;
    }
    
    @Override
    public void setRotation(final float rotation) {
        this.entity.field_70761_aq = rotation;
    }
    
    @Override
    public int getType() {
        return 5;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 5 || super.typeOf(type);
    }
    
    @Override
    public boolean isChild() {
        return this.entity.func_70631_g_();
    }
    
    @Override
    public IMark addMark(final int type) {
        final MarkData data = MarkData.get(this.entity);
        return data.addMark(type);
    }
    
    @Override
    public void removeMark(final IMark mark) {
        final MarkData data = MarkData.get(this.entity);
        data.marks.remove(mark);
        data.syncClients();
    }
    
    @Override
    public IMark[] getMarks() {
        final MarkData data = MarkData.get(this.entity);
        return data.marks.toArray(new IMark[data.marks.size()]);
    }
    
    @Override
    public float getMoveForward() {
        return this.entity.field_191988_bg;
    }
    
    @Override
    public void setMoveForward(final float move) {
        this.entity.field_191988_bg = move;
    }
    
    @Override
    public float getMoveStrafing() {
        return this.entity.field_70702_br;
    }
    
    @Override
    public void setMoveStrafing(final float move) {
        this.entity.field_70702_br = move;
    }
    
    @Override
    public float getMoveVertical() {
        return this.entity.field_70701_bs;
    }
    
    @Override
    public void setMoveVertical(final float move) {
        this.entity.field_70701_bs = move;
    }
}
