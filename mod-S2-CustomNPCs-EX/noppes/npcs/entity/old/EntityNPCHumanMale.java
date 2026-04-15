// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.old;

import net.minecraft.entity.Entity;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import noppes.npcs.entity.EntityNPCInterface;

public class EntityNPCHumanMale extends EntityNPCInterface
{
    public EntityNPCHumanMale(final World world) {
        super(world);
    }
    
    @Override
    public void func_70071_h_() {
        this.func_94061_f(this.field_70128_L = true);
        if (!this.field_70170_p.field_72995_K) {
            final NBTTagCompound compound = new NBTTagCompound();
            this.func_189511_e(compound);
            final EntityCustomNpc npc = new EntityCustomNpc(this.field_70170_p);
            npc.func_70020_e(compound);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
}
