// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.hunter;

import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBase;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import de.teamlapen.vampirism.entity.EntityVampirism;

public class EntityHunterTrainerDummy extends EntityVampirism
{
    private final int MOVE_TO_RESTRICT_PRIO = 3;
    
    public EntityHunterTrainerDummy(final World world) {
        super(world);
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
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIOpenDoor((EntityLiving)this, true));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, false));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.7));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 13.0f));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityVampireBase.class, 17.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
    }
    
    protected boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final boolean flag = !stack.func_190926_b() && stack.func_77973_b() == Items.field_151063_bx;
        if (!flag && this.func_70089_S() && !player.func_70093_af()) {
            if (!this.field_70170_p.field_72995_K) {
                if (Helper.isHunter((Entity)player)) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.trainer_disabled_hunter", new Object[0]));
                }
                else {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.trainer_disabled", new Object[0]));
                }
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }
}
