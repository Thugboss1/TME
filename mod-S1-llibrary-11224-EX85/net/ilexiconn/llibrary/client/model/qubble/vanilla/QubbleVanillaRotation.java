// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble.vanilla;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleVanillaRotation implements INBTSerializable<NBTTagCompound>
{
    private EnumFacing.Axis axis;
    private float originX;
    private float originY;
    private float originZ;
    private float angle;
    
    private QubbleVanillaRotation() {
        this.originX = 8.0f;
        this.originY = 8.0f;
        this.originZ = 8.0f;
    }
    
    public static QubbleVanillaRotation create(final EnumFacing.Axis axis, final float originX, final float originY, final float originZ, final float angle) {
        final QubbleVanillaRotation rotation = new QubbleVanillaRotation();
        rotation.setAxis(axis);
        rotation.setOrigin(originX, originY, originZ);
        rotation.setAngle(angle);
        return rotation;
    }
    
    public static QubbleVanillaRotation deserialize(final NBTTagCompound compound) {
        final QubbleVanillaRotation rotation = new QubbleVanillaRotation();
        rotation.deserializeNBT(compound);
        return rotation;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74774_a("axis", (byte)this.axis.ordinal());
        compound.func_74776_a("originX", this.originX);
        compound.func_74776_a("originY", this.originY);
        compound.func_74776_a("originZ", this.originZ);
        compound.func_74776_a("angle", this.angle);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.setAxis(EnumFacing.Axis.values()[compound.func_74771_c("axis")]);
        this.setOrigin(compound.func_74760_g("originX"), compound.func_74760_g("originY"), compound.func_74760_g("originZ"));
        this.setAngle(compound.func_74760_g("angle"));
    }
    
    public void setAxis(final EnumFacing.Axis axis) {
        this.axis = axis;
    }
    
    public void setOriginX(final float originX) {
        this.originX = originX;
    }
    
    public void setOriginY(final float originY) {
        this.originY = originY;
    }
    
    public void setOriginZ(final float originZ) {
        this.originZ = originZ;
    }
    
    public void setOrigin(final float originX, final float originY, final float originZ) {
        this.originX = originX;
        this.originY = originY;
        this.originZ = originZ;
    }
    
    public void setAngle(final float angle) {
        this.angle = this.limitAngle(angle);
    }
    
    protected float limitAngle(final float angle) {
        return MathHelper.func_76128_c(angle / 22.5) * 22.5f;
    }
    
    public EnumFacing.Axis getAxis() {
        return this.axis;
    }
    
    public float getAngle() {
        return this.angle;
    }
    
    public float getOriginX() {
        return this.originX;
    }
    
    public float getOriginY() {
        return this.originY;
    }
    
    public float getOriginZ() {
        return this.originZ;
    }
    
    public QubbleVanillaRotation copy() {
        return create(this.axis, this.originX, this.originY, this.originZ, this.angle);
    }
}
