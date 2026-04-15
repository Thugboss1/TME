// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble.vanilla;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleVanillaCuboid implements INBTSerializable<NBTTagCompound>
{
    private String name;
    private float fromX;
    private float fromY;
    private float fromZ;
    private float toX;
    private float toY;
    private float toZ;
    private QubbleVanillaRotation rotation;
    private QubbleVanillaFace[] faces;
    private boolean shade;
    
    private QubbleVanillaCuboid(final String name, final String texture) {
        this.faces = new QubbleVanillaFace[EnumFacing.values().length];
        this.shade = true;
        this.name = name;
        for (int i = 0; i < this.faces.length; ++i) {
            this.faces[i] = QubbleVanillaFace.create(EnumFacing.values()[i], texture, 0.0f, 0.0f, 1.0f, 1.0f);
        }
    }
    
    private QubbleVanillaCuboid() {
        this.faces = new QubbleVanillaFace[EnumFacing.values().length];
        this.shade = true;
    }
    
    public static QubbleVanillaCuboid create(final String name, final String texture, final float fromX, final float fromY, final float fromZ, final float toX, final float toY, final float toZ) {
        final QubbleVanillaCuboid cuboid = new QubbleVanillaCuboid(name, texture);
        cuboid.setFrom(fromX, fromY, fromZ);
        cuboid.setTo(toX, toY, toZ);
        return cuboid;
    }
    
    public static QubbleVanillaCuboid deserialize(final NBTTagCompound compound) {
        final QubbleVanillaCuboid cuboid = new QubbleVanillaCuboid();
        cuboid.deserializeNBT(compound);
        return cuboid;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setFace(final QubbleVanillaFace face) {
        if (face == null) {
            throw new IllegalArgumentException("Face cannot be null!");
        }
        this.faces[face.getFacing().ordinal()] = face;
    }
    
    public void setFromX(final float fromX) {
        this.fromX = fromX;
    }
    
    public void setFromY(final float fromY) {
        this.fromY = fromY;
    }
    
    public void setFromZ(final float fromZ) {
        this.fromZ = fromZ;
    }
    
    public void setFrom(final float fromX, final float fromY, final float fromZ) {
        this.fromX = fromX;
        this.fromY = fromY;
        this.fromZ = fromZ;
    }
    
    public void setToX(final float toX) {
        this.toX = toX;
    }
    
    public void setToY(final float toY) {
        this.toY = toY;
    }
    
    public void setToZ(final float toZ) {
        this.toZ = toZ;
    }
    
    public void setTo(final float toX, final float toY, final float toZ) {
        this.toX = toX;
        this.toY = toY;
        this.toZ = toZ;
    }
    
    public void setRotation(final QubbleVanillaRotation rotation) {
        this.rotation = rotation;
    }
    
    public void setDimension(final float dimensionX, final float dimensionY, final float dimensionZ) {
        this.toX = this.fromX + dimensionX;
        this.toY = this.fromY + dimensionY;
        this.toZ = this.fromZ + dimensionZ;
    }
    
    public void setShade(final boolean shade) {
        this.shade = shade;
    }
    
    public String getName() {
        return this.name;
    }
    
    public float getFromX() {
        return this.fromX;
    }
    
    public float getFromY() {
        return this.fromY;
    }
    
    public float getFromZ() {
        return this.fromZ;
    }
    
    public float getToX() {
        return this.toX;
    }
    
    public float getToY() {
        return this.toY;
    }
    
    public float getToZ() {
        return this.toZ;
    }
    
    public QubbleVanillaRotation getRotation() {
        return this.rotation;
    }
    
    public QubbleVanillaFace getFace(final EnumFacing facing) {
        return this.faces[facing.ordinal()];
    }
    
    public boolean hasShade() {
        return this.shade;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("name", this.name);
        compound.func_74776_a("fromX", this.fromX);
        compound.func_74776_a("fromY", this.fromY);
        compound.func_74776_a("fromZ", this.fromZ);
        compound.func_74776_a("toX", this.toX);
        compound.func_74776_a("toY", this.toY);
        compound.func_74776_a("toZ", this.toZ);
        compound.func_74757_a("shade", this.shade);
        if (this.rotation != null) {
            compound.func_74782_a("rotation", (NBTBase)this.rotation.serializeNBT());
        }
        final NBTTagList faces = new NBTTagList();
        for (final QubbleVanillaFace face : this.faces) {
            faces.func_74742_a((NBTBase)face.serializeNBT());
        }
        compound.func_74782_a("faces", (NBTBase)faces);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.name = compound.func_74779_i("name");
        this.setFrom(compound.func_74760_g("fromX"), compound.func_74760_g("fromY"), compound.func_74760_g("fromZ"));
        this.setTo(compound.func_74760_g("toX"), compound.func_74760_g("toY"), compound.func_74760_g("toZ"));
        if (compound.func_74764_b("rotation")) {
            this.rotation = QubbleVanillaRotation.deserialize(compound.func_74775_l("rotation"));
        }
        if (compound.func_74764_b("shade")) {
            this.shade = compound.func_74767_n("shade");
        }
        final NBTTagList faces = compound.func_150295_c("faces", 10);
        for (int i = 0; i < faces.func_74745_c(); ++i) {
            this.setFace(QubbleVanillaFace.deserialize(faces.func_150305_b(i)));
        }
    }
    
    public QubbleVanillaCuboid copy() {
        final QubbleVanillaCuboid cuboid = create(this.name, "none", this.fromX, this.fromY, this.fromZ, this.toX, this.toY, this.toZ);
        if (this.rotation != null) {
            cuboid.setRotation(this.rotation.copy());
        }
        for (final QubbleVanillaFace face : this.faces) {
            cuboid.setFace(face.copy());
        }
        cuboid.setShade(this.shade);
        return cuboid;
    }
}
