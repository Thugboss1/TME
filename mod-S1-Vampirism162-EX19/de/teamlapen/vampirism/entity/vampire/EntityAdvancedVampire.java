// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.vampire;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import de.teamlapen.vampirism.entity.hunter.EntityHunterBase;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.ai.EntityAIWatchClosestVisible;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.entity.ai.EntityAIAttackMeleeNoSun;
import de.teamlapen.vampirism.entity.ai.VampireAIFleeGarlic;
import de.teamlapen.vampirism.entity.ai.VampireAIFleeSun;
import de.teamlapen.vampirism.entity.ai.VampireAIRestrictSun;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBreakDoor;
import net.minecraft.world.EnumDifficulty;
import de.teamlapen.vampirism.world.loot.LootHandler;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.util.SupporterManager;
import de.teamlapen.vampirism.api.difficulty.Difficulty;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.util.PlayerSkinHelper;
import net.minecraft.client.Minecraft;
import java.util.UUID;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.entity.action.EntityActionHandler;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.mojang.authlib.GameProfile;
import net.minecraft.network.datasync.DataParameter;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import de.teamlapen.vampirism.util.IPlayerFace;
import de.teamlapen.vampirism.api.entity.vampire.IAdvancedVampire;

public class EntityAdvancedVampire extends EntityVampireBase implements IAdvancedVampire, IPlayerFace, IEntityActionUser
{
    private static final DataParameter<Integer> LEVEL;
    private static final DataParameter<Integer> TYPE;
    private static final DataParameter<String> NAME;
    private static final DataParameter<String> TEXTURE;
    private final int MAX_LEVEL = 1;
    private int followingEntities;
    @SideOnly(Side.CLIENT)
    @Nullable
    private GameProfile facePlayerProfile;
    
    public EntityAdvancedVampire(final World world) {
        super(world, true);
        this.followingEntities = 0;
        this.func_70105_a(0.6f, 1.95f);
        this.canSuckBloodFromPlayer = true;
        this.setSpawnRestriction(SpawnRestriction.SPECIAL);
        this.setDontDropEquipment();
        this.entitytier = EntityActionTier.High;
        this.entityActionHandler = new EntityActionHandler<Object>(this);
    }
    
    @Override
    public boolean func_70097_a(final DamageSource damageSource, final float amount) {
        final boolean flag = super.func_70097_a(damageSource, amount);
        if (flag && damageSource.func_76346_g() instanceof EntityPlayer && this.field_70146_Z.nextInt(4) == 0) {
            this.func_70690_d(new PotionEffect(ModPotions.sunscreen, 150, 2));
        }
        return flag;
    }
    
    @Override
    public void decreaseFollowerCount() {
        this.followingEntities = Math.max(0, this.followingEntities - 1);
    }
    
    public boolean func_94059_bO() {
        return true;
    }
    
    @Override
    public int getEyeType() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedVampire.TYPE);
    }
    
    @Override
    public int getFollowingCount() {
        return this.followingEntities;
    }
    
    @Override
    public int getLevel() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedVampire.LEVEL);
    }
    
    @Override
    public void setLevel(final int level) {
        if (level >= 0) {
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedVampire.LEVEL, (Object)level);
            this.updateEntityAttributes();
            if (level == 1) {
                this.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 1000000, 0));
            }
        }
    }
    
    @Override
    public int getMaxFollowerCount() {
        return Balance.mobProps.ADVANCED_VAMPIRE_MAX_FOLLOWER;
    }
    
    @Override
    public int getMaxLevel() {
        return 1;
    }
    
    public String func_70005_c_() {
        final String senderName = (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedVampire.NAME);
        return "none".equals(senderName) ? super.func_70005_c_() : senderName;
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    @Override
    public GameProfile getPlayerFaceProfile() {
        if (this.facePlayerProfile == null) {
            final String name = this.getTextureName();
            if (name == null) {
                return null;
            }
            PlayerSkinHelper.updateGameProfileAsync(this.facePlayerProfile = new GameProfile((UUID)null, name), profile -> Minecraft.func_71410_x().func_152343_a(() -> this.facePlayerProfile = profile));
        }
        return this.facePlayerProfile;
    }
    
    @Nullable
    @Override
    public String getTextureName() {
        final String texture = (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedVampire.TEXTURE);
        return "none".equals(texture) ? null : texture;
    }
    
    @Override
    public boolean increaseFollowerCount() {
        if (this.followingEntities < this.getMaxFollowerCount()) {
            ++this.followingEntities;
            return true;
        }
        return false;
    }
    
    public void func_70020_e(final NBTTagCompound tagCompund) {
        super.func_70020_e(tagCompund);
        if (tagCompund.func_74764_b("level")) {
            this.setLevel(tagCompund.func_74762_e("level"));
        }
        if (tagCompund.func_74764_b("type")) {
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedVampire.TYPE, (Object)tagCompund.func_74762_e("type"));
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedVampire.NAME, (Object)tagCompund.func_74779_i("name"));
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedVampire.TEXTURE, (Object)tagCompund.func_74779_i("texture"));
        }
    }
    
    @Override
    public int suggestLevel(final Difficulty d) {
        if (this.field_70146_Z.nextBoolean()) {
            return (int)(d.avgPercLevel * 1 / 100.0f);
        }
        return this.field_70146_Z.nextInt(2);
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("level", this.getLevel());
        nbt.func_74768_a("type", this.getEyeType());
        nbt.func_74778_a("texture", (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedVampire.TEXTURE));
        nbt.func_74778_a("name", (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedVampire.NAME));
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.updateEntityAttributes();
    }
    
    @Override
    protected float calculateFireDamage(final float amount) {
        return (float)(amount * Balance.mobProps.ADVANCED_VAMPIRE_FIRE_VULNERABILITY);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        final SupporterManager.Supporter supporter = SupporterManager.getInstance().getRandomVampire(this.field_70146_Z);
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedVampire.LEVEL, (Object)(-1));
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedVampire.TYPE, (Object)supporter.typeId);
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedVampire.NAME, (Object)((supporter.senderName == null) ? "none" : supporter.senderName));
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedVampire.TEXTURE, (Object)((supporter.textureName == null) ? "none" : supporter.textureName));
    }
    
    protected int func_70693_a(final EntityPlayer player) {
        return 10 * (1 + this.getLevel());
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return LootHandler.ADVANCED_VAMPIRE;
    }
    
    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        if (this.field_70170_p.func_175659_aa() == EnumDifficulty.HARD) {
            this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIBreakDoor((EntityLiving)this));
            ((PathNavigateGround)this.func_70661_as()).func_179688_b(true);
        }
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new VampireAIRestrictSun<Object>(this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new VampireAIFleeSun<Object>(this, 0.9, false));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new VampireAIFleeGarlic(this, 0.9, false));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIAttackMeleeNoSun(this, 1.0, false));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.9, 25));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosestVisible((EntityLiving)this, (Class<? extends Entity>)EntityPlayer.class, 13.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityHunterBase.class, 17.0f));
        this.field_70714_bg.func_75776_a(11, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, false, true, false, null)));
        this.field_70715_bh.func_75776_a(5, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCreature.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, null)));
    }
    
    protected void updateEntityAttributes() {
        final int l = Math.max(this.getLevel(), 0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(Balance.mobProps.ADVANCED_VAMPIRE_MAX_HEALTH + Balance.mobProps.ADVANCED_VAMPIRE_MAX_HEALTH_PL * l);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(Balance.mobProps.ADVANCED_VAMPIRE_ATTACK_DAMAGE + Balance.mobProps.ADVANCED_VAMPIRE_ATTACK_DAMAGE_PL * l);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(Balance.mobProps.ADVANCED_VAMPIRE_SPEED);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(13.0);
    }
    
    static {
        LEVEL = EntityDataManager.func_187226_a((Class)EntityAdvancedVampire.class, DataSerializers.field_187192_b);
        TYPE = EntityDataManager.func_187226_a((Class)EntityAdvancedVampire.class, DataSerializers.field_187192_b);
        NAME = EntityDataManager.func_187226_a((Class)EntityAdvancedVampire.class, DataSerializers.field_187194_d);
        TEXTURE = EntityDataManager.func_187226_a((Class)EntityAdvancedVampire.class, DataSerializers.field_187194_d);
    }
}
