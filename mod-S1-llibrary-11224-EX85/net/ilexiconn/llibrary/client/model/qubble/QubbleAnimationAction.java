// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleAnimationAction implements INBTSerializable<NBTTagCompound>
{
    private String cuboid;
    private Action action;
    private float valueX;
    private float valueY;
    private float valueZ;
    
    private QubbleAnimationAction() {
    }
    
    public static QubbleAnimationAction create(final String cuboid, final Action action) {
        final QubbleAnimationAction animation = new QubbleAnimationAction();
        animation.setCuboid(cuboid);
        animation.setAction(action);
        return animation;
    }
    
    public static QubbleAnimationAction deserialize(final NBTTagCompound compound) {
        final QubbleAnimationAction animation = new QubbleAnimationAction();
        animation.deserializeNBT(compound);
        return animation;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("cuboid", this.cuboid);
        compound.func_74778_a("action", this.action.name());
        final NBTTagCompound valueTag = new NBTTagCompound();
        valueTag.func_74776_a("x", this.valueX);
        valueTag.func_74776_a("y", this.valueY);
        valueTag.func_74776_a("z", this.valueZ);
        compound.func_74782_a("value", (NBTBase)valueTag);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.cuboid = compound.func_74779_i("cuboid");
        this.action = Action.valueOf(compound.func_74779_i("action"));
        final NBTTagCompound valueTag = compound.func_74775_l("value");
        this.valueX = valueTag.func_74760_g("x");
        this.valueY = valueTag.func_74760_g("y");
        this.valueZ = valueTag.func_74760_g("z");
    }
    
    public String getCuboid() {
        return this.cuboid;
    }
    
    public void setCuboid(final String cuboid) {
        this.cuboid = cuboid;
    }
    
    public Action getAction() {
        return this.action;
    }
    
    public void setAction(final Action action) {
        this.action = action;
    }
    
    public float getValueX() {
        return this.valueX;
    }
    
    public float getValueY() {
        return this.valueY;
    }
    
    public float getValueZ() {
        return this.valueZ;
    }
    
    public void setValue(final float x, final float y, final float z) {
        this.valueX = x;
        this.valueY = y;
        this.valueZ = z;
    }
    
    public QubbleAnimationAction copy() {
        final QubbleAnimationAction animation = create(this.getCuboid(), this.getAction());
        animation.setValue(this.getValueX(), this.getValueY(), this.getValueZ());
        return animation;
    }
    
    public enum Action
    {
        ROTATE, 
        MOVE;
    }
}
