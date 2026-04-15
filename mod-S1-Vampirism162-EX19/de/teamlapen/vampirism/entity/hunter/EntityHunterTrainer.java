// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.hunter;

import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.player.hunter.HunterLevelingConf;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;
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
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.inventory.HunterTrainerContainer;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.ai.HunterAILookAtTrainee;

public class EntityHunterTrainer extends EntityHunterBase implements HunterAILookAtTrainee.ITrainer
{
    private final int MOVE_TO_RESTRICT_PRIO = 3;
    private EntityPlayer trainee;
    
    public EntityHunterTrainer(final World world) {
        super(world, false);
        this.saveHome = true;
        this.hasArms = true;
        ((PathNavigateGround)this.func_70661_as()).func_179691_c(true);
        this.func_70105_a(0.6f, 1.95f);
        this.setDontDropEquipment();
    }
    
    public boolean func_94059_bO() {
        return true;
    }
    
    @Override
    public EntityPlayer getTrainee() {
        return this.trainee;
    }
    
    @Override
    public void func_70636_d() {
        super.func_70636_d();
        if (this.trainee != null && !(this.trainee.field_71070_bA instanceof HunterTrainerContainer)) {
            this.trainee = null;
        }
    }
    
    @Override
    public void setHome(final AxisAlignedBB box) {
        super.setHome(box);
        this.setMoveTowardsRestriction(3, true);
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(300.0);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(19.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.17);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(5.0);
    }
    
    protected boolean func_70692_ba() {
        return !this.func_110175_bO() && super.func_70692_ba();
    }
    
    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIOpenDoor((EntityLiving)this, true));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, false));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new HunterAILookAtTrainee((EntityLiving)this));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.7));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 13.0f));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityVampireBase.class, 17.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, false, false, false, null)));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCreature.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, null)));
    }
    
    protected boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final boolean flag = !stack.func_190926_b() && stack.func_77973_b() == Items.field_151063_bx;
        if (!flag && this.func_70089_S() && !player.func_70093_af()) {
            if (!this.field_70170_p.field_72995_K) {
                boolean wearingHat = false;
                for (final ItemStack s : player.func_184193_aE()) {
                    if (ModItems.hunter_hat0_head.equals(s.func_77973_b()) || ModItems.hunter_hat1_head.equals(s.func_77973_b())) {
                        wearingHat = true;
                    }
                }
                final int targetLevel = FactionPlayerHandler.get(player).getCurrentLevel(VReference.HUNTER_FACTION) + 1;
                if (HunterLevelingConf.instance().isLevelValidForTrainer(targetLevel) && (targetLevel != 15 || wearingHat)) {
                    if (this.trainee == null) {
                        (this.trainee = player).openGui((Object)VampirismMod.instance, 4, player.func_130014_f_(), this.func_180425_c().func_177958_n(), this.func_180425_c().func_177956_o(), this.func_180425_c().func_177952_p());
                    }
                    else {
                        player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.i_am_busy_right_now", new Object[0]));
                    }
                }
                else {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.trainer_level_wrong", new Object[0]));
                }
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }
}
