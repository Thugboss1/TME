// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import net.minecraft.block.Block;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.world.loot.LootHandler;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import net.minecraft.entity.monster.IMob;

public class EntityGhost extends EntityVampirism implements IMob
{
    public EntityGhost(final World p_i1595_1_) {
        super(p_i1595_1_);
        ((PathNavigateGround)this.func_70661_as()).func_179693_d(true);
        this.func_70105_a(0.8f, 1.95f);
        this.field_70728_aV = 8;
    }
    
    public boolean func_70097_a(final DamageSource damageSource, final float par2) {
        if (!super.func_70097_a(damageSource, par2)) {
            return false;
        }
        if (damageSource.func_76346_g() != null && !this.equals(damageSource.func_76346_g())) {
            this.func_70690_d(new PotionEffect(MobEffects.field_76441_p, 100, 1));
        }
        return true;
    }
    
    public float func_180484_a(final BlockPos pos) {
        return 0.1f;
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(Balance.mobProps.GHOST_ATTACK_DAMAGE);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)Balance.mobProps.GHOST_FOLLOW_RANGE);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(Balance.mobProps.GHOST_SPEED);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)Balance.mobProps.GHOST_HEALTH);
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return LootHandler.GHOST;
    }
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, true));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.8999999761581421));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 16.0f));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 0, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(VReference.VAMPIRE_FACTION, true, false, true, false, null)));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[0]));
    }
    
    protected void func_180429_a(final BlockPos p_180429_1_, final Block p_180429_2_) {
    }
}
