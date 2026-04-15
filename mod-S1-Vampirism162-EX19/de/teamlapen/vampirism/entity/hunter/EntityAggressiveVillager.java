// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.hunter;

import net.minecraft.entity.ai.EntityAITasks;
import de.teamlapen.vampirism.entity.ai.EntityAIDefendVillage;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import de.teamlapen.vampirism.entity.ai.EntityAIMoveThroughVillageCustom;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIFollowGolem;
import net.minecraft.entity.ai.EntityAIVillagerMate;
import net.minecraft.entity.ai.EntityAILookAtTradePlayer;
import net.minecraft.entity.ai.EntityAITradePlayer;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import de.teamlapen.vampirism.api.entity.IAggressiveVillager;
import de.teamlapen.vampirism.api.entity.hunter.IHunterMob;
import de.teamlapen.vampirism.entity.EntityVillagerVampirism;

public class EntityAggressiveVillager extends EntityVillagerVampirism implements IHunterMob, IAggressiveVillager, IVillageCaptureEntity
{
    private AxisAlignedBB area;
    
    public static EntityAggressiveVillager makeHunter(final EntityVillager villager) {
        final EntityAggressiveVillager hunter = new EntityAggressiveVillager(villager.field_70170_p);
        final NBTTagCompound nbt = new NBTTagCompound();
        villager.func_189511_e(nbt);
        hunter.func_70020_e(nbt);
        hunter.func_184221_a(MathHelper.func_180182_a(hunter.field_70146_Z));
        hunter.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack((Item)ModItems.pitchfork));
        return hunter;
    }
    
    public EntityAggressiveVillager(final World worldIn) {
        super(worldIn);
        ((PathNavigateGround)this.func_70661_as()).func_179691_c(true);
    }
    
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, final IEntityLivingData livingdata) {
        final IEntityLivingData data = super.func_180482_a(difficulty, livingdata);
        this.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack((Item)ModItems.pitchfork));
        return data;
    }
    
    @Override
    public void func_70636_d() {
        super.func_70636_d();
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(Balance.mobProps.HUNTER_VILLAGER_ATTACK_DAMAGE);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(32.0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(Balance.mobProps.HUNTER_VILLAGER_MAX_HEALTH);
    }
    
    @Nullable
    @Override
    public IVampirismVillage getCurrentFriendlyVillage() {
        return (this.cachedVillage != null) ? ((this.cachedVillage.getControllingFaction() == VReference.HUNTER_FACTION) ? this.cachedVillage : null) : null;
    }
    
    @Override
    public void attackVillage(final AxisAlignedBB area) {
        this.area = area;
    }
    
    @Override
    public void defendVillage(final AxisAlignedBB area) {
        this.area = area;
    }
    
    @Override
    public AxisAlignedBB getTargetVillageArea() {
        return this.area;
    }
    
    @Override
    public boolean isAttackingVillage() {
        return false;
    }
    
    @Override
    public void stopVillageAttackDefense() {
        final EntityVillager villager = new EntityVillager(this.field_70170_p);
        final NBTTagCompound nbt = new NBTTagCompound();
        this.func_189511_e(nbt);
        villager.func_70020_e(nbt);
        villager.func_184221_a(MathHelper.func_180182_a(this.field_70146_Z));
        this.field_70170_p.func_72838_d((Entity)villager);
        this.func_70106_y();
    }
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.field_75782_a.removeIf(entry -> entry.field_75733_a instanceof EntityAITradePlayer || entry.field_75733_a instanceof EntityAILookAtTradePlayer || entry.field_75733_a instanceof EntityAIVillagerMate || entry.field_75733_a instanceof EntityAIFollowGolem);
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 0.6, false));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIMoveThroughVillageCustom((EntityCreature)this, 0.55, false, 400));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, false, false, false, null)));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAIDefendVillage((EntityCreature)this));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget<EntityCreature>(this, EntityCreature.class, 5, true, false, VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, null)) {
            protected double func_111175_f() {
                return super.func_111175_f() / 2.0;
            }
        });
    }
}
