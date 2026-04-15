// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.UUID;
import net.minecraft.entity.monster.EntitySkeleton;

public class EntityBabySkeleton extends EntitySkeleton
{
    private static final UUID babySpeedBoostUUID;
    private static final AttributeModifier babySpeedBoostModifier;
    private static final DataParameter<Boolean> IS_CHILD;
    
    public EntityBabySkeleton(final World world) {
        super(world);
        this.field_70180_af.func_187214_a((DataParameter)EntityBabySkeleton.IS_CHILD, (Object)false);
        this.setChild(true);
    }
    
    public boolean func_70631_g_() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityBabySkeleton.IS_CHILD);
    }
    
    public void setChild(final boolean child) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBabySkeleton.IS_CHILD, (Object)child);
        if (this.field_70170_p != null && !this.field_70170_p.field_72995_K) {
            final IAttributeInstance iattributeinstance = this.func_110148_a(SharedMonsterAttributes.field_111263_d);
            iattributeinstance.func_111124_b(EntityBabySkeleton.babySpeedBoostModifier);
            if (child) {
                iattributeinstance.func_111121_a(EntityBabySkeleton.babySpeedBoostModifier);
            }
        }
        this.updateChildSize(child);
    }
    
    protected int func_70693_a(final EntityPlayer p_70693_1_) {
        if (this.func_70631_g_()) {
            this.field_70728_aV *= (int)2.5f;
        }
        return super.func_70693_a(p_70693_1_);
    }
    
    public void updateChildSize(final boolean child) {
        this.updateSize(child ? 0.5f : 1.0f);
    }
    
    protected final void updateSize(final float size) {
        super.func_70105_a(size, size + 0.4f);
    }
    
    public float func_70047_e() {
        return this.field_70131_O * 0.85f;
    }
    
    static {
        babySpeedBoostUUID = UUID.fromString("B9766B59-9566-4402-BC1F-2EE2A276D836");
        babySpeedBoostModifier = new AttributeModifier(EntityBabySkeleton.babySpeedBoostUUID, "Baby speed boost", 0.5, 1);
        IS_CHILD = EntityDataManager.func_187226_a((Class)EntityBabySkeleton.class, DataSerializers.field_187198_h);
    }
}
