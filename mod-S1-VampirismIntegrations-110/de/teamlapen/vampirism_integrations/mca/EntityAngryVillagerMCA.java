// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import mca.actions.ActionSleep;
import net.minecraft.util.EnumHand;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import javax.annotation.Nullable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import mca.enums.EnumProfessionSkinGroup;
import mca.entity.EntityVillagerMCA;
import net.minecraft.entity.Entity;
import mca.actions.AbstractAction;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.entity.IAggressiveVillager;

public class EntityAngryVillagerMCA extends EntityVillagerVampirismMCA implements IAggressiveVillager
{
    private ItemStack pitchforkStack;
    private AxisAlignedBB area;
    
    public EntityAngryVillagerMCA(final World world) {
        super(world);
        this.getBehaviors().addAction((AbstractAction)new ActionDefendAgainstVampire(this));
        this.pitchforkStack = new ItemStack(MCACompatREFERENCE.pitchfork);
    }
    
    @Override
    public boolean func_70652_k(final Entity entity) {
        this.func_184609_a(this.func_184600_cs());
        return super.func_70652_k(entity);
    }
    
    @Nullable
    public static EntityAngryVillagerMCA makeAngry(final EntityVillagerMCA villager) {
        if (villager.attributes.getProfessionSkinGroup() == EnumProfessionSkinGroup.Guard || villager.attributes.getIsInfected()) {
            return null;
        }
        final EntityAngryVillagerMCA angry = new EntityAngryVillagerMCA(villager.func_130014_f_());
        final NBTTagCompound tag = new NBTTagCompound();
        villager.func_189511_e(tag);
        angry.func_70020_e(tag);
        angry.func_184221_a(MathHelper.func_180182_a(villager.func_70681_au()));
        return angry;
    }
    
    public void attackVillage(final AxisAlignedBB area) {
    }
    
    public void defendVillage(final AxisAlignedBB area) {
        this.area = area;
    }
    
    @Nullable
    public IVampirismVillage getCurrentFriendlyVillage() {
        return (this.vampirismVillage != null) ? ((this.vampirismVillage.getControllingFaction() == VReference.HUNTER_FACTION) ? this.vampirismVillage : null) : null;
    }
    
    @Nullable
    public AxisAlignedBB getTargetVillageArea() {
        return this.area;
    }
    
    public boolean isAttackingVillage() {
        return false;
    }
    
    public void stopVillageAttackDefense() {
        final EntityVillagerMCA mca = new EntityVillagerMCA(this.func_130014_f_());
        final NBTTagCompound nbt = new NBTTagCompound();
        this.func_189511_e(nbt);
        mca.func_70020_e(nbt);
        this.field_70170_p.func_72838_d((Entity)mca);
        this.func_70106_y();
    }
    
    public ItemStack func_184586_b(final EnumHand hand) {
        return ((ActionSleep)this.getBehavior((Class)ActionSleep.class)).getIsSleeping() ? ItemStack.field_190927_a : this.pitchforkStack;
    }
    
    public IFaction getFaction() {
        return (IFaction)VReference.HUNTER_FACTION;
    }
    
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
    }
}
