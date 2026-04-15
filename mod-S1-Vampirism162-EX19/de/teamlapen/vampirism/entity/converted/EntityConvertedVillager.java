// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.converted;

import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.MathHelper;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import de.teamlapen.vampirism.entity.ai.VampireAIMoveToBiteable;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMob;
import de.teamlapen.vampirism.entity.ai.VampireAIBiteNearbyEntity;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import de.teamlapen.vampirism.entity.ai.VampireAIFleeSun;
import de.teamlapen.vampirism.entity.ai.EntityAIMoveIndoorsDay;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIRestrictSun;
import net.minecraft.entity.ai.EntityAIFollowGolem;
import net.minecraft.entity.ai.EntityAIVillagerMate;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.entity.DamageHandler;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.EnumStrength;
import net.minecraft.entity.passive.EntityVillager;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import de.teamlapen.vampirism.entity.EntityVillagerVampirism;

public class EntityConvertedVillager extends EntityVillagerVampirism implements IConvertedCreature<EntityVillager>
{
    private EnumStrength garlicCache;
    private boolean sundamageCache;
    private int bloodTimer;
    
    public EntityConvertedVillager(final World worldIn) {
        super(worldIn);
        this.garlicCache = EnumStrength.NONE;
        this.bloodTimer = 0;
    }
    
    @Override
    public boolean func_70652_k(final Entity entity) {
        if (!this.field_70170_p.field_72995_K && entity instanceof EntityPlayer && !UtilLib.canReallySee((EntityLivingBase)entity, (EntityLivingBase)this, true) && this.field_70146_Z.nextInt(Balance.mobProps.VAMPIRE_BITE_ATTACK_CHANCE) == 0) {
            final int amt = VampirePlayer.get((EntityPlayer)entity).onBite(this);
            this.drinkBlood(amt, 0.7f);
            return true;
        }
        return super.func_70652_k(entity);
    }
    
    public boolean doesResistGarlic(final EnumStrength strength) {
        return false;
    }
    
    public void drinkBlood(final int amt, final float saturationMod, final boolean useRemaining) {
        this.func_70690_d(new PotionEffect(MobEffects.field_76428_l, amt * 20));
        this.bloodTimer = -1200 - this.field_70146_Z.nextInt(1200);
    }
    
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    @Nonnull
    public EnumStrength isGettingGarlicDamage(final boolean forceRefresh) {
        if (forceRefresh) {
            this.garlicCache = Helper.getGarlicStrength((Entity)this);
        }
        return this.garlicCache;
    }
    
    public boolean isGettingSundamage(final boolean forceRefresh) {
        if (!forceRefresh) {
            return this.sundamageCache;
        }
        return this.sundamageCache = Helper.gettingSundamge((EntityLivingBase)this);
    }
    
    public boolean isIgnoringSundamage() {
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
                DamageHandler.affectVampireGarlicAmbient(this, this.isGettingGarlicDamage(), this.field_70173_aa);
            }
        }
        ++this.bloodTimer;
        super.func_70636_d();
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
    }
    
    public boolean useBlood(final int amt, final boolean allowPartial) {
        this.func_70690_d(new PotionEffect(MobEffects.field_76437_t, amt * 20));
        this.bloodTimer = 0;
        return true;
    }
    
    public boolean wantsBlood() {
        return this.bloodTimer > 0;
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
    }
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.field_75782_a.removeIf(entry -> entry.field_75733_a instanceof EntityAIMoveIndoors || entry.field_75733_a instanceof EntityAIVillagerMate || entry.field_75733_a instanceof EntityAIFollowGolem);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAIRestrictSun((EntityCreature)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, (Class)EntityCreature.class, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, true, false, false, VReference.HUNTER_FACTION), 10.0f, 0.44999998807907104, 0.550000011920929));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMoveIndoorsDay((EntityCreature)this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new VampireAIFleeSun<Object>(this, 0.6000000238418579, true));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 0.6000000238418579, false));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new VampireAIBiteNearbyEntity(this));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new VampireAIMoveToBiteable(this, 0.550000011920929));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
    }
    
    private void addAdditionalRecipes(final MerchantRecipeList list) {
        if (list.size() > 0) {
            list.remove(this.field_70146_Z.nextInt(list.size()));
        }
        this.addRecipe(list, new ItemStack((Item)ModItems.human_heart, 9), 2, this.func_70681_au(), 0.5f);
        this.addRecipe(list, 3, new ItemStack((Item)ModItems.human_heart, 9), this.func_70681_au(), 0.5f);
        this.addRecipe(list, 1, new ItemStack((Item)ModItems.blood_bottle, 3, 9), this.field_70146_Z, 0.9f);
    }
    
    private void addRecipe(final MerchantRecipeList list, final int emeralds, final ItemStack stack, final Random rnd, final float prop) {
        if (rnd.nextFloat() < prop) {
            list.add((Object)new MerchantRecipe(new ItemStack(Items.field_151166_bC, emeralds), stack));
        }
    }
    
    private void addRecipe(final MerchantRecipeList list, final ItemStack stack, final int emeralds, final Random rnd, final float prop) {
        if (rnd.nextFloat() < prop) {
            list.add((Object)new MerchantRecipe(new ItemStack(Items.field_151166_bC, emeralds), stack));
        }
    }
    
    static /* synthetic */ void access$200(final EntityConvertedVillager x0) {
        x0.func_175554_cu();
    }
    
    public static class ConvertingHandler implements IConvertingHandler<EntityVillager>
    {
        @Override
        public IConvertedCreature<EntityVillager> createFrom(final EntityVillager entity) {
            final NBTTagCompound nbt = new NBTTagCompound();
            entity.func_189511_e(nbt);
            final EntityConvertedVillager converted = new EntityConvertedVillager(entity.field_70170_p);
            converted.func_70020_e(nbt);
            converted.func_184221_a(MathHelper.func_180182_a(converted.field_70146_Z));
            if (converted.field_70963_i == null) {
                EntityConvertedVillager.access$200(converted);
            }
            converted.addAdditionalRecipes(converted.field_70963_i);
            Collections.shuffle((List<?>)converted.field_70963_i);
            return converted;
        }
    }
}
