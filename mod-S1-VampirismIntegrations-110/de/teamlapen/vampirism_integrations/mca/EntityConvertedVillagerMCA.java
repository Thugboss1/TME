// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import net.minecraft.util.math.MathHelper;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import java.util.Random;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.entity.DamageHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import com.google.common.base.Predicates;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIRestrictSun;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import mca.actions.AbstractAction;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.EnumStrength;
import mca.entity.EntityVillagerMCA;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;

public class EntityConvertedVillagerMCA extends EntityVillagerVampirismMCA implements IConvertedCreature<EntityVillagerMCA>
{
    private EnumStrength garlicCache;
    private boolean sundamageCache;
    private int bloodTimer;
    
    public EntityConvertedVillagerMCA(final World world) {
        super(world);
        this.bloodTimer = 0;
        this.garlicCache = EnumStrength.NONE;
    }
    
    public void addAI() {
        super.addAI();
        this.getBehaviors().addAction((AbstractAction)new ActionSuckBlood(this));
        this.field_70714_bg.field_75782_a.removeIf(task -> task.field_75733_a instanceof EntityAIMoveIndoors);
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIRestrictSun((EntityCreature)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, (Class)EntityLivingBase.class, Predicates.and(VampirismAPI.factionRegistry().getPredicate((IFaction)VReference.VAMPIRE_FACTION, true, true, false, false, (IFaction)VReference.HUNTER_FACTION), entity -> entity != null && !this.attributes.getSpouseUUID().equals(entity.func_110124_au())), 10.0f, 0.7, 0.9));
    }
    
    public void drinkBlood(final int amt, final float saturationMod, final boolean useRemaining) {
        this.func_70690_d(new PotionEffect(MobEffects.field_76428_l, amt * 20));
        this.bloodTimer = -1200 - this.field_70146_Z.nextInt(1200);
    }
    
    public boolean doesResistGarlic(final EnumStrength strength) {
        return false;
    }
    
    @Override
    public void func_70636_d() {
        if (this.field_70173_aa % 40 == 1) {
            this.isGettingGarlicDamage(true);
        }
        if (this.field_70173_aa % 8 == 2) {
            this.isGettingSundamage(true);
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.isGettingSundamage() && this.field_70173_aa % 40 == 11) {
                this.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 42));
            }
            if (this.isGettingGarlicDamage() != EnumStrength.NONE) {
                DamageHandler.affectVampireGarlicAmbient((IVampire)this, this.isGettingGarlicDamage(), this.field_70173_aa);
            }
        }
        super.func_70636_d();
        ++this.bloodTimer;
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.bloodTimer = (nbt.func_74764_b("vamp_converted_bloodtimer") ? nbt.func_74762_e("vamp_converted_bloodtimer") : 0);
    }
    
    @Nonnull
    public EnumStrength isGettingGarlicDamage(final boolean forceRefresh) {
        if (forceRefresh) {
            this.garlicCache = Helper.getGarlicStrength((Entity)this);
        }
        return this.garlicCache;
    }
    
    @Nonnull
    public boolean isGettingSundamage(final boolean forceRefresh) {
        if (!forceRefresh) {
            return this.sundamageCache;
        }
        return this.sundamageCache = Helper.gettingSundamge((EntityLivingBase)this);
    }
    
    public boolean isIgnoringSundamage() {
        return false;
    }
    
    public boolean useBlood(final int amt, final boolean allowPartial) {
        return false;
    }
    
    public IFaction getFaction() {
        return (IFaction)VReference.VAMPIRE_FACTION;
    }
    
    public boolean wantsBlood() {
        return this.bloodTimer > 0;
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("vamp_converted_bloodtimer", this.bloodTimer);
    }
    
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    public static class ConvertingHandler implements IConvertingHandler<EntityVillagerMCA>
    {
        public IConvertedCreature<EntityVillagerMCA> createFrom(final EntityVillagerMCA entity) {
            final NBTTagCompound nbt = new NBTTagCompound();
            entity.func_189511_e(nbt);
            final EntityConvertedVillagerMCA converted = new EntityConvertedVillagerMCA(entity.field_70170_p);
            converted.func_70020_e(nbt);
            converted.func_184221_a(MathHelper.func_180182_a(converted.field_70146_Z));
            return (IConvertedCreature<EntityVillagerMCA>)converted;
        }
    }
}
