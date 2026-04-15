// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.controllers.ScriptContainer;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.api.entity.IEntity;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.entity.IProjectile;
import noppes.npcs.entity.EntityProjectile;

public class ProjectileWrapper<T extends EntityProjectile> extends ThrowableWrapper<T> implements IProjectile
{
    public ProjectileWrapper(final T entity) {
        super(entity);
    }
    
    @Override
    public IItemStack getItem() {
        return NpcAPI.Instance().getIItemStack(this.entity.getItemDisplay());
    }
    
    @Override
    public void setItem(final IItemStack item) {
        if (item == null) {
            this.entity.setThrownItem(ItemStack.field_190927_a);
        }
        else {
            this.entity.setThrownItem(item.getMCItemStack());
        }
    }
    
    @Override
    public boolean getHasGravity() {
        return this.entity.hasGravity();
    }
    
    @Override
    public void setHasGravity(final boolean bo) {
        this.entity.setHasGravity(bo);
    }
    
    @Override
    public int getAccuracy() {
        return this.entity.accuracy;
    }
    
    @Override
    public void setAccuracy(final int accuracy) {
        this.entity.accuracy = accuracy;
    }
    
    @Override
    public void setHeading(final IEntity entity) {
        this.setHeading(entity.getX(), entity.getMCEntity().func_174813_aQ().field_72338_b + entity.getHeight() / 2.0f, entity.getZ());
    }
    
    @Override
    public void setHeading(double x, double y, double z) {
        x -= this.entity.field_70165_t;
        y -= this.entity.field_70163_u;
        z -= this.entity.field_70161_v;
        final float varF = this.entity.hasGravity() ? MathHelper.func_76133_a(x * x + z * z) : 0.0f;
        final float angle = this.entity.getAngleForXYZ(x, y, z, varF, false);
        final float acc = 20.0f - MathHelper.func_76141_d(this.entity.accuracy / 5.0f);
        this.entity.func_70186_c(x, y, z, angle, acc);
    }
    
    @Override
    public void setHeading(final float yaw, final float pitch) {
        final EntityProjectile entityProjectile = this.entity;
        this.entity.field_70177_z = yaw;
        entityProjectile.field_70126_B = yaw;
        final EntityProjectile entityProjectile2 = this.entity;
        this.entity.field_70125_A = pitch;
        entityProjectile2.field_70127_C = pitch;
        final double varX = -MathHelper.func_76126_a(yaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(pitch / 180.0f * 3.1415927f);
        final double varZ = MathHelper.func_76134_b(yaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(pitch / 180.0f * 3.1415927f);
        final double varY = -MathHelper.func_76126_a(pitch / 180.0f * 3.1415927f);
        final float acc = 20.0f - MathHelper.func_76141_d(this.entity.accuracy / 5.0f);
        this.entity.func_70186_c(varX, varY, varZ, -pitch, acc);
    }
    
    @Override
    public int getType() {
        return 7;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 7 || super.typeOf(type);
    }
    
    @Override
    public void enableEvents() {
        if (ScriptContainer.Current == null) {
            throw new CustomNPCsException("Can only be called during scripts", new Object[0]);
        }
        if (!this.entity.scripts.contains(ScriptContainer.Current)) {
            this.entity.scripts.add(ScriptContainer.Current);
        }
    }
}
