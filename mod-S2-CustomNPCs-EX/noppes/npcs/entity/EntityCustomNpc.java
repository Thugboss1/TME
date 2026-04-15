// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity;

import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.Entity;
import noppes.npcs.ModelPartData;
import noppes.npcs.client.EntityUtil;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.constants.EnumParts;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.CustomNpcs;
import net.minecraft.world.World;
import noppes.npcs.ModelData;

public class EntityCustomNpc extends EntityNPCFlying
{
    public ModelData modelData;
    
    public EntityCustomNpc(final World world) {
        super(world);
        this.modelData = new ModelData();
        if (!CustomNpcs.EnableDefaultEyes) {
            this.modelData.eyes.type = -1;
        }
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound compound) {
        if (compound.func_74764_b("NpcModelData")) {
            this.modelData.readFromNBT(compound.func_74775_l("NpcModelData"));
        }
        super.func_70037_a(compound);
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74782_a("NpcModelData", (NBTBase)this.modelData.writeToNBT());
    }
    
    public boolean func_70039_c(final NBTTagCompound compound) {
        final boolean bo = super.func_184198_c(compound);
        if (bo) {
            final String s = this.func_70022_Q();
            if (s.equals("minecraft:customnpcs.customnpc")) {
                compound.func_74778_a("id", "customnpcs:customnpc");
            }
        }
        return bo;
    }
    
    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.isRemote()) {
            final ModelPartData particles = this.modelData.getPartData(EnumParts.PARTICLES);
            if (particles != null && !this.isKilled()) {
                CustomNpcs.proxy.spawnParticle((EntityLivingBase)this, "ModelData", this.modelData, particles);
            }
            final EntityLivingBase entity = this.modelData.getEntity(this);
            if (entity != null) {
                try {
                    entity.func_70071_h_();
                }
                catch (final Exception ex) {}
                EntityUtil.Copy((EntityLivingBase)this, entity);
            }
        }
        this.modelData.eyes.update(this);
    }
    
    public boolean func_184205_a(final Entity par1Entity, final boolean force) {
        if (par1Entity instanceof EntityMinecart || par1Entity instanceof EntityBoat) {
            return false;
        }
        final boolean b = super.func_184205_a(par1Entity, force);
        this.updateHitbox();
        return b;
    }
    
    @Override
    public void updateHitbox() {
        final Entity entity = (Entity)this.modelData.getEntity(this);
        if (this.modelData != null && entity != null) {
            if (entity instanceof EntityNPCInterface) {
                ((EntityNPCInterface)entity).updateHitbox();
            }
            this.field_70130_N = entity.field_70130_N / 5.0f * this.display.getSize();
            this.field_70131_O = entity.field_70131_O / 5.0f * this.display.getSize();
            if (this.field_70130_N < 0.1f) {
                this.field_70130_N = 0.1f;
            }
            if (this.field_70131_O < 0.1f) {
                this.field_70131_O = 0.1f;
            }
            if (!this.display.getHasHitbox() || (this.isKilled() && this.stats.hideKilledBody)) {
                this.field_70130_N = 1.0E-5f;
            }
            if (this.field_70130_N / 2.0f > World.MAX_ENTITY_RADIUS) {
                World.MAX_ENTITY_RADIUS = this.field_70130_N / 2.0f;
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
        else {
            this.baseHeight = 1.9f - this.modelData.getBodyY() + (this.modelData.getPartConfig(EnumParts.HEAD).scaleY - 1.0f) / 2.0f;
            super.updateHitbox();
        }
    }
}
