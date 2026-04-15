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

public class EntityNPCDwarfFemale extends EntityNPCInterface
{
    public EntityNPCDwarfFemale(final World world) {
        super(world);
        final float n = 0.75f;
        this.scaleZ = n;
        this.scaleX = n;
        this.scaleY = 0.6275f;
        this.display.setSkinTexture("customnpcs:textures/entity/dwarffemale/Simone.png");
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
            data.getOrCreatePart(EnumParts.BREASTS).type = 2;
            data.getPartConfig(EnumParts.LEG_LEFT).setScale(0.9f, 0.65f);
            data.getPartConfig(EnumParts.ARM_LEFT).setScale(0.9f, 0.65f);
            data.getPartConfig(EnumParts.BODY).setScale(1.0f, 0.65f, 1.1f);
            data.getPartConfig(EnumParts.HEAD).setScale(0.85f, 0.85f);
            this.field_70170_p.func_72838_d((Entity)npc);
        }
        super.func_70071_h_();
    }
}
