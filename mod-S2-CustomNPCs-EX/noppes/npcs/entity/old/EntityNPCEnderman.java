// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.old;

import noppes.npcs.ModelData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityNPCEnderman extends EntityNpcEnderchibi
{
    public EntityNPCEnderman(final World world) {
        super(world);
        this.display.setSkinTexture("customnpcs:textures/entity/enderman/enderman.png");
        this.display.setOverlayTexture("customnpcs:textures/overlays/ender_eyes.png");
        this.field_70130_N = 0.6f;
        this.field_70131_O = 2.9f;
    }
    
    @Override
    public void updateHitbox() {
        if (this.currentAnimation == 2) {
            final float n = 0.2f;
            this.field_70131_O = n;
            this.field_70130_N = n;
        }
        else if (this.currentAnimation == 1) {
            this.field_70130_N = 0.6f;
            this.field_70131_O = 2.3f;
        }
        else {
            this.field_70130_N = 0.6f;
            this.field_70131_O = 2.9f;
        }
        this.field_70130_N = this.field_70130_N / 5.0f * this.display.getSize();
        this.field_70131_O = this.field_70131_O / 5.0f * this.display.getSize();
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
            data.setEntityClass((Class<? extends EntityLivingBase>)EntityEnderman.class);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
}
