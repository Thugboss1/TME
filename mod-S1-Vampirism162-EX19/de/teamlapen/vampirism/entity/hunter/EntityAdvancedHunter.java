// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.hunter;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBase;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import de.teamlapen.vampirism.world.loot.LootHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.util.SupporterManager;
import de.teamlapen.vampirism.api.difficulty.Difficulty;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.util.PlayerSkinHelper;
import net.minecraft.client.Minecraft;
import java.util.UUID;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.action.EntityActionHandler;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.mojang.authlib.GameProfile;
import net.minecraft.network.datasync.DataParameter;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import de.teamlapen.vampirism.util.IPlayerFace;
import de.teamlapen.vampirism.api.entity.hunter.IAdvancedHunter;

public class EntityAdvancedHunter extends EntityHunterBase implements IAdvancedHunter, IPlayerFace, IEntityActionUser
{
    private static final DataParameter<Integer> LEVEL;
    private static final DataParameter<Integer> TYPE;
    private static final DataParameter<String> NAME;
    private static final DataParameter<String> TEXTURE;
    private final int MAX_LEVEL = 1;
    private final int MOVE_TO_RESTRICT_PRIO = 3;
    @SideOnly(Side.CLIENT)
    @Nullable
    private GameProfile facePlayerProfile;
    
    public EntityAdvancedHunter(final World world) {
        super(world, true);
        this.saveHome = true;
        ((PathNavigateGround)this.func_70661_as()).func_179691_c(true);
        this.func_70105_a(0.6f, 1.95f);
        this.setDontDropEquipment();
        this.entitytier = EntityActionTier.High;
        this.entityActionHandler = new EntityActionHandler<Object>(this);
    }
    
    @Override
    public boolean func_70652_k(final Entity entity) {
        final boolean flag = super.func_70652_k(entity);
        if (flag && this.func_184614_ca().func_190926_b()) {
            this.func_184609_a(EnumHand.MAIN_HAND);
        }
        return flag;
    }
    
    public boolean func_94059_bO() {
        return true;
    }
    
    @Override
    public int getHunterType() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedHunter.TYPE);
    }
    
    @Override
    public int getLevel() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedHunter.LEVEL);
    }
    
    @Override
    public void setLevel(final int level) {
        if (level >= 0) {
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedHunter.LEVEL, (Object)level);
            this.updateEntityAttributes();
            if (level == 1) {
                this.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 1000000, 1));
            }
        }
    }
    
    @Override
    public int getMaxLevel() {
        return 1;
    }
    
    public String func_70005_c_() {
        final String senderName = (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedHunter.NAME);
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
        final String texture = (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedHunter.TEXTURE);
        return "none".equals(texture) ? null : texture;
    }
    
    @Override
    public boolean isLookingForHome() {
        return !this.func_110175_bO();
    }
    
    public void func_70020_e(final NBTTagCompound tagCompund) {
        super.func_70020_e(tagCompund);
        if (tagCompund.func_74764_b("level")) {
            this.setLevel(tagCompund.func_74762_e("level"));
        }
        if (tagCompund.func_74764_b("type")) {
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedHunter.TYPE, (Object)tagCompund.func_74762_e("type"));
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedHunter.NAME, (Object)tagCompund.func_74779_i("name"));
            this.func_184212_Q().func_187227_b((DataParameter)EntityAdvancedHunter.TEXTURE, (Object)tagCompund.func_74779_i("texture"));
        }
    }
    
    @Override
    public void setCampArea(final AxisAlignedBB box) {
        super.setHome(box);
        this.setMoveTowardsRestriction(3, true);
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
        nbt.func_74768_a("type", this.getHunterType());
        nbt.func_74778_a("texture", (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedHunter.TEXTURE));
        nbt.func_74778_a("name", (String)this.func_184212_Q().func_187225_a((DataParameter)EntityAdvancedHunter.NAME));
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.updateEntityAttributes();
    }
    
    protected boolean func_70692_ba() {
        return this.isLookingForHome() && super.func_70692_ba();
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        final SupporterManager.Supporter supporter = SupporterManager.getInstance().getRandomHunter(this.field_70146_Z);
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedHunter.LEVEL, (Object)(-1));
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedHunter.TYPE, (Object)supporter.typeId);
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedHunter.NAME, (Object)((supporter.senderName == null) ? "none" : supporter.senderName));
        this.func_184212_Q().func_187214_a((DataParameter)EntityAdvancedHunter.TEXTURE, (Object)((supporter.textureName == null) ? "none" : supporter.textureName));
    }
    
    protected int func_70693_a(final EntityPlayer player) {
        return 10 * (1 + this.getLevel());
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return LootHandler.ADVANCED_HUNTER;
    }
    
    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIOpenDoor((EntityLiving)this, true));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, false));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.7, 50));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 13.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityVampireBase.class, 17.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, false, false, false, null)));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCreature.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, null)));
    }
    
    protected void updateEntityAttributes() {
        final int l = Math.max(this.getLevel(), 0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(Balance.mobProps.ADVANCED_HUNTER_MAX_HEALTH + Balance.mobProps.ADVANCED_HUNTER_MAX_HEALTH_PL * l);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(Balance.mobProps.ADVANCED_HUNTER_ATTACK_DAMAGE + Balance.mobProps.ADVANCED_HUNTER_ATTACK_DAMAGE_PL * l);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(Balance.mobProps.ADVANCED_HUNTER_SPEED);
    }
    
    static {
        LEVEL = EntityDataManager.func_187226_a((Class)EntityAdvancedHunter.class, DataSerializers.field_187192_b);
        TYPE = EntityDataManager.func_187226_a((Class)EntityAdvancedHunter.class, DataSerializers.field_187192_b);
        NAME = EntityDataManager.func_187226_a((Class)EntityAdvancedHunter.class, DataSerializers.field_187194_d);
        TEXTURE = EntityDataManager.func_187226_a((Class)EntityAdvancedHunter.class, DataSerializers.field_187194_d);
    }
}
