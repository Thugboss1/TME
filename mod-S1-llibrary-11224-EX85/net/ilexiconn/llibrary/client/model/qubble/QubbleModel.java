// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import javax.vecmath.Vector3d;
import javax.vecmath.Matrix4d;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.ilexiconn.llibrary.LLibrary;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleModel implements INBTSerializable<NBTTagCompound>
{
    private String name;
    private String author;
    private int version;
    private int textureWidth;
    private int textureHeight;
    private List<QubbleCuboid> cuboids;
    private List<QubbleAnimation> animations;
    private transient String fileName;
    private Map<String, String> textures;
    
    private QubbleModel() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.cuboids = new ArrayList<QubbleCuboid>();
        this.animations = new ArrayList<QubbleAnimation>();
        this.textures = new LinkedHashMap<String, String>();
    }
    
    public static QubbleModel create(final String name, final String author, final int textureWidth, final int textureHeight) {
        final QubbleModel model = new QubbleModel();
        model.setName((name == null) ? "Unknown" : name);
        model.setAuthor((author == null) ? "Unknown" : author);
        model.setTextureWidth(textureWidth);
        model.setTextureHeight(textureHeight);
        model.setVersion(LLibrary.QUBBLE_VERSION);
        return model;
    }
    
    public static QubbleModel deserialize(final NBTTagCompound compound) {
        final QubbleModel model = new QubbleModel();
        model.deserializeNBT(compound);
        return model;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("name", this.name);
        compound.func_74778_a("author", this.author);
        compound.func_74768_a("version", this.version);
        if (this.textureWidth != 64 || this.textureHeight != 32) {
            final NBTTagCompound textureTag = new NBTTagCompound();
            textureTag.func_74768_a("width", this.textureWidth);
            textureTag.func_74768_a("height", this.textureHeight);
            compound.func_74782_a("texture", (NBTBase)textureTag);
        }
        final NBTTagList cuboidTag = new NBTTagList();
        for (final QubbleCuboid cuboid : this.cuboids) {
            cuboidTag.func_74742_a((NBTBase)cuboid.serializeNBT());
        }
        compound.func_74782_a("cuboids", (NBTBase)cuboidTag);
        final NBTTagList animationsTag = new NBTTagList();
        for (final QubbleAnimation animation : this.animations) {
            animationsTag.func_74742_a((NBTBase)animation.serializeNBT());
        }
        compound.func_74782_a("animations", (NBTBase)animationsTag);
        final NBTTagList textures = new NBTTagList();
        for (final Map.Entry<String, String> entry : this.textures.entrySet()) {
            final NBTTagCompound texture = new NBTTagCompound();
            texture.func_74778_a("key", (String)entry.getKey());
            texture.func_74778_a("value", (String)entry.getValue());
            textures.func_74742_a((NBTBase)texture);
        }
        compound.func_74782_a("textures", (NBTBase)textures);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.name = compound.func_74779_i("name");
        this.author = compound.func_74779_i("author");
        this.version = compound.func_74762_e("version");
        if (compound.func_74764_b("texture")) {
            final NBTTagCompound textureTag = compound.func_74775_l("texture");
            this.textureWidth = textureTag.func_74762_e("width");
            this.textureHeight = textureTag.func_74762_e("height");
        }
        this.cuboids = new ArrayList<QubbleCuboid>();
        final NBTTagList cuboidTag = compound.func_150295_c("cuboids", 10);
        for (int i = 0; i < cuboidTag.func_74745_c(); ++i) {
            this.cuboids.add(QubbleCuboid.deserialize(cuboidTag.func_150305_b(i)));
        }
        final NBTTagList animationsTag = compound.func_150295_c("animations", 10);
        for (int j = 0; j < animationsTag.func_74745_c(); ++j) {
            this.animations.add(QubbleAnimation.deserialize(animationsTag.func_150305_b(j)));
        }
        if (compound.func_74764_b("textures")) {
            final NBTTagList textures = compound.func_150295_c("textures", 10);
            for (int k = 0; k < textures.func_74745_c(); ++k) {
                final NBTTagCompound texture = textures.func_150305_b(k);
                if (texture.func_74764_b("key") && texture.func_74764_b("value")) {
                    this.textures.put(texture.func_74779_i("key"), texture.func_74779_i("value"));
                }
            }
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    public String getAuthor() {
        return this.author;
    }
    
    public void setAuthor(final String author) {
        this.author = author;
    }
    
    public int getVersion() {
        return this.version;
    }
    
    public void setVersion(final int version) {
        this.version = version;
    }
    
    public int getTextureWidth() {
        return this.textureWidth;
    }
    
    public void setTextureWidth(final int textureWidth) {
        this.textureWidth = textureWidth;
    }
    
    public int getTextureHeight() {
        return this.textureHeight;
    }
    
    public void setTextureHeight(final int textureHeight) {
        this.textureHeight = textureHeight;
    }
    
    public List<QubbleCuboid> getCuboids() {
        return this.cuboids;
    }
    
    public List<QubbleAnimation> getAnimations() {
        return this.animations;
    }
    
    public String getTexture(final String key) {
        return this.textures.get(key);
    }
    
    public void setTexture(final String key, final String value) {
        if (value == null) {
            this.textures.remove(key);
        }
        else {
            this.textures.put(key, value);
        }
    }
    
    public Map<String, String> getTextures() {
        return this.textures;
    }
    
    public void setTexture(final int width, final int height) {
        this.textureWidth = width;
        this.textureHeight = height;
    }
    
    public void removeCuboid(final QubbleCuboid cuboid) {
        for (final QubbleCuboid currentCuboid : this.getCuboids()) {
            this.removeChildCuboid(currentCuboid, cuboid);
        }
    }
    
    private boolean removeChildCuboid(final QubbleCuboid parent, final QubbleCuboid cuboid) {
        boolean isChild = false;
        for (final QubbleCuboid currentCuboid : parent.getChildren()) {
            if (currentCuboid.equals(cuboid)) {
                isChild = true;
                break;
            }
            if (this.removeChildCuboid(currentCuboid, cuboid)) {
                return true;
            }
        }
        if (isChild) {
            parent.getChildren().remove(cuboid);
            return true;
        }
        return false;
    }
    
    public QubbleCuboid getParent(final QubbleCuboid cuboid) {
        for (final QubbleCuboid currentCuboid : this.getCuboids()) {
            final QubbleCuboid foundParent = this.getParent(currentCuboid, cuboid);
            if (foundParent != null) {
                return foundParent;
            }
        }
        return null;
    }
    
    private QubbleCuboid getParent(final QubbleCuboid parent, final QubbleCuboid cuboid) {
        if (parent.getChildren().contains(cuboid)) {
            return parent;
        }
        for (final QubbleCuboid child : parent.getChildren()) {
            final QubbleCuboid foundParent = this.getParent(child, cuboid);
            if (foundParent != null) {
                return foundParent;
            }
        }
        return null;
    }
    
    public QubbleModel unparent() {
        final List<QubbleCuboid> unparentedCuboids = new ArrayList<QubbleCuboid>();
        for (final QubbleCuboid cuboid : this.cuboids) {
            final List<QubbleCuboid> parentCuboids = new ArrayList<QubbleCuboid>();
            parentCuboids.add(cuboid);
            unparentedCuboids.add(cuboid);
            this.unparentCuboids(new ArrayList<QubbleCuboid>(cuboid.getChildren()), unparentedCuboids, parentCuboids);
        }
        this.cuboids.clear();
        this.cuboids.addAll(unparentedCuboids);
        return this;
    }
    
    private void unparentCuboids(final List<QubbleCuboid> cuboids, final List<QubbleCuboid> childCuboids, final List<QubbleCuboid> parentCuboids) {
        for (final QubbleCuboid cuboid : cuboids) {
            final List<QubbleCuboid> newParentCuboids = new ArrayList<QubbleCuboid>(parentCuboids);
            newParentCuboids.add(cuboid);
            final float[][] transformation = this.getParentTransformation(newParentCuboids);
            final List<QubbleCuboid> children = new ArrayList<QubbleCuboid>(cuboid.getChildren());
            final QubbleCuboid newCube = QubbleCuboid.create(cuboid.getName());
            newCube.setName(cuboid.getName());
            newCube.setDimensions(cuboid.getDimensionX(), cuboid.getDimensionY(), cuboid.getDimensionZ());
            newCube.setPosition(transformation[0][0], transformation[0][1], transformation[0][2]);
            newCube.setOffset(cuboid.getOffsetX(), cuboid.getOffsetY(), cuboid.getOffsetZ());
            newCube.setRotation(transformation[1][0], transformation[1][1], transformation[1][2]);
            newCube.setScale(cuboid.getScaleX(), cuboid.getScaleY(), cuboid.getScaleZ());
            newCube.setTexture(cuboid.getTextureX(), cuboid.getTextureY());
            newCube.setTextureMirrored(cuboid.isTextureMirrored());
            newCube.setOpacity(cuboid.getOpacity());
            childCuboids.add(newCube);
            this.unparentCuboids(children, childCuboids, new ArrayList<QubbleCuboid>(newParentCuboids));
        }
    }
    
    private float[][] getParentTransformation(final List<QubbleCuboid> parentCuboids) {
        final Matrix4d matrix = new Matrix4d();
        matrix.setIdentity();
        final Matrix4d transform = new Matrix4d();
        for (final QubbleCuboid cuboid : parentCuboids) {
            transform.setIdentity();
            transform.setTranslation(new Vector3d((double)cuboid.getPositionX(), (double)cuboid.getPositionY(), (double)cuboid.getPositionZ()));
            matrix.mul(transform);
            transform.rotZ(cuboid.getRotationZ() / 180.0f * 3.141592653589793);
            matrix.mul(transform);
            transform.rotY(cuboid.getRotationY() / 180.0f * 3.141592653589793);
            matrix.mul(transform);
            transform.rotX(cuboid.getRotationX() / 180.0f * 3.141592653589793);
            matrix.mul(transform);
        }
        final double sinRotationAngleY = -matrix.m20;
        final double cosRotationAngleY = Math.sqrt(1.0 - sinRotationAngleY * sinRotationAngleY);
        double sinRotationAngleX;
        double cosRotationAngleX;
        double sinRotationAngleZ;
        double cosRotationAngleZ;
        if (Math.abs(cosRotationAngleY) > 1.0E-4) {
            sinRotationAngleX = matrix.m21 / cosRotationAngleY;
            cosRotationAngleX = matrix.m22 / cosRotationAngleY;
            sinRotationAngleZ = matrix.m10 / cosRotationAngleY;
            cosRotationAngleZ = matrix.m00 / cosRotationAngleY;
        }
        else {
            sinRotationAngleX = -matrix.m12;
            cosRotationAngleX = matrix.m11;
            sinRotationAngleZ = 0.0;
            cosRotationAngleZ = 1.0;
        }
        final float rotationAngleX = (float)(this.epsilon((float)Math.atan2(sinRotationAngleX, cosRotationAngleX)) / 3.141592653589793 * 180.0);
        final float rotationAngleY = (float)(this.epsilon((float)Math.atan2(sinRotationAngleY, cosRotationAngleY)) / 3.141592653589793 * 180.0);
        final float rotationAngleZ = (float)(this.epsilon((float)Math.atan2(sinRotationAngleZ, cosRotationAngleZ)) / 3.141592653589793 * 180.0);
        return new float[][] { { this.epsilon((float)matrix.m03), this.epsilon((float)matrix.m13), this.epsilon((float)matrix.m23) }, { rotationAngleX, rotationAngleY, rotationAngleZ } };
    }
    
    private float epsilon(final float x) {
        return (x < 0.0f) ? ((x > -1.0E-4f) ? 0.0f : x) : ((x < 1.0E-4f) ? 0.0f : x);
    }
    
    public QubbleModel copy() {
        final QubbleModel model = create(this.getName(), this.getAuthor(), this.getTextureWidth(), this.getTextureHeight());
        model.getCuboids().addAll(this.getCuboids().stream().map((Function<? super Object, ?>)QubbleCuboid::copy).collect((Collector<? super Object, ?, Collection<? extends QubbleCuboid>>)Collectors.toList()));
        model.getAnimations().addAll(this.getAnimations().stream().map((Function<? super Object, ?>)QubbleAnimation::copy).collect((Collector<? super Object, ?, Collection<? extends QubbleAnimation>>)Collectors.toList()));
        model.setFileName(this.getFileName());
        model.getTextures().putAll(this.getTextures());
        return model;
    }
}
