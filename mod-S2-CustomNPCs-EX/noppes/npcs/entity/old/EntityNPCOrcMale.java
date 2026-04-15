// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.old;

import noppes.npcs.ModelData;
import net.minecraft.entity.Entity;
import noppes.npcs.constants.EnumParts;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import noppes.npcs.entity.EntityNPCInterface;

public class EntityNPCOrcMale extends EntityNPCInterface
{
    public EntityNPCOrcMale(final World world) {
        super(world);
        this.scaleY = 1.0f;
        final float n = 1.2f;
        this.scaleZ = n;
        this.scaleX = n;
        this.display.setSkinTexture("customnpcs:textures/entity/orcmale/StrandedOrc.png");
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
            data.getPartConfig(EnumParts.LEG_LEFT).setScale(1.2f, 1.05f);
            data.getPartConfig(EnumParts.ARM_LEFT).setScale(1.2f, 1.05f);
            data.getPartConfig(EnumParts.BODY).setScale(1.4f, 1.1f, 1.5f);
            data.getPartConfig(EnumParts.HEAD).setScale(1.2f, 1.1f);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
}
