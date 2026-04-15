// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import java.lang.reflect.Method;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityList;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import noppes.npcs.controllers.PixelmonHelper;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;

public class ModelData extends ModelDataShared
{
    public EntityLivingBase getEntity(final EntityNPCInterface npc) {
        if (this.entityClass == null) {
            return null;
        }
        if (this.entity == null) {
            try {
                this.entity = (EntityLivingBase)this.entityClass.getConstructor(World.class).newInstance(npc.field_70170_p);
                if (PixelmonHelper.isPixelmon((Entity)this.entity) && npc.field_70170_p.field_72995_K && !this.extra.func_74764_b("Name")) {
                    this.extra.func_74778_a("Name", "Abra");
                }
                try {
                    this.entity.func_70037_a(this.extra);
                }
                catch (final Exception ex) {}
                this.entity.func_184224_h(true);
                this.entity.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)npc.func_110138_aP());
                for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                    this.entity.func_184201_a(slot, npc.func_184582_a(slot));
                }
            }
            catch (final Exception ex2) {}
        }
        return this.entity;
    }
    
    public ModelData copy() {
        final ModelData data = new ModelData();
        data.readFromNBT(this.writeToNBT());
        return data;
    }
    
    public void setExtra(final EntityLivingBase entity, String key, final String value) {
        key = key.toLowerCase();
        if (key.equals("breed") && EntityList.func_75621_b((Entity)entity).equals("tgvstyle.Dog")) {
            try {
                Method method = entity.getClass().getMethod("getBreedID", (Class<?>[])new Class[0]);
                final Enum breed = (Enum)method.invoke(entity, new Object[0]);
                method = entity.getClass().getMethod("setBreedID", breed.getClass());
                method.invoke(entity, ((Enum[])breed.getClass().getEnumConstants())[Integer.parseInt(value)]);
                final NBTTagCompound comp = new NBTTagCompound();
                entity.func_70014_b(comp);
                this.extra.func_74778_a("EntityData21", comp.func_74779_i("EntityData21"));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        if (key.equalsIgnoreCase("name") && PixelmonHelper.isPixelmon((Entity)entity)) {
            this.extra.func_74778_a("Name", value);
        }
        this.clearEntity();
    }
}
