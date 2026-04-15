// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity;

import noppes.npcs.ModelData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.world.World;

public class EntityNPCGolem extends EntityNPCInterface
{
    public EntityNPCGolem(final World world) {
        super(world);
        this.display.setSkinTexture("customnpcs:textures/entity/golem/Iron Golem.png");
        this.field_70130_N = 1.4f;
        this.field_70131_O = 2.5f;
    }
    
    @Override
    public void updateHitbox() {
        this.currentAnimation = (int)this.field_70180_af.func_187225_a((DataParameter)EntityNPCGolem.Animation);
        if (this.currentAnimation == 2) {
            final float n = 0.5f;
            this.field_70131_O = n;
            this.field_70130_N = n;
        }
        else if (this.currentAnimation == 1) {
            this.field_70130_N = 1.4f;
            this.field_70131_O = 2.0f;
        }
        else {
            this.field_70130_N = 1.4f;
            this.field_70131_O = 2.5f;
        }
    }
    
    @Override
    public void func_70071_h_() {
        this.func_94061_f(this.field_70128_L = true);
        if (!this.field_70170_p.field_72995_K) {
            final NBTTagCompound compound = new NBTTagCompound();
            this.func_189511_e(compound);
            final EntityCustomNpc npc = new EntityCustomNpc(this.field_70170_p);
            npc.func_70020_e(compound);
            final ModelData data = npc.modelData;
            data.setEntityClass((Class<? extends EntityLivingBase>)EntityNPCGolem.class);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
}
