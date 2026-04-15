// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.old;

import noppes.npcs.ModelData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntitySkeleton;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import noppes.npcs.entity.EntityNPCInterface;

public class EntityNpcSkeleton extends EntityNPCInterface
{
    public EntityNpcSkeleton(final World world) {
        super(world);
        this.display.setSkinTexture("customnpcs:textures/entity/skeleton/Skeleton.png");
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
            data.setEntityClass((Class<? extends EntityLivingBase>)EntitySkeleton.class);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
}
