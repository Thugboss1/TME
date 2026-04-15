// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble.vanilla;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.ilexiconn.llibrary.LLibrary;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleVanillaModel implements INBTSerializable<NBTTagCompound>
{
    private String name;
    private String author;
    private int version;
    private boolean ambientOcclusion;
    private Map<String, QubbleVanillaTexture> textures;
    private Set<QubbleVanillaCuboid> cuboids;
    private transient String fileName;
    
    private QubbleVanillaModel() {
        this.ambientOcclusion = true;
        this.textures = new LinkedHashMap<String, QubbleVanillaTexture>();
        this.cuboids = new LinkedHashSet<QubbleVanillaCuboid>();
    }
    
    public static QubbleVanillaModel create(final String name, final String author) {
        final QubbleVanillaModel model = new QubbleVanillaModel();
        model.setName((name == null) ? "Unknown" : name);
        model.setAuthor((author == null) ? "Unknown" : author);
        model.setVersion(LLibrary.QUBBLE_VANILLA_VERSION);
        return model;
    }
    
    public static QubbleVanillaModel deserialize(final NBTTagCompound compound) {
        final QubbleVanillaModel model = new QubbleVanillaModel();
        model.deserializeNBT(compound);
        return model;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("name", this.name);
        compound.func_74778_a("author", this.author);
        compound.func_74774_a("version", (byte)(this.version & 0xFF));
        compound.func_74757_a("ambientOcclusion", this.ambientOcclusion);
        final NBTTagList textures = new NBTTagList();
        for (final Map.Entry<String, QubbleVanillaTexture> entry : this.textures.entrySet()) {
            final NBTTagCompound texture = new NBTTagCompound();
            texture.func_74778_a("key", (String)entry.getKey());
            texture.func_74782_a("value", (NBTBase)entry.getValue().serializeNBT());
            textures.func_74742_a((NBTBase)texture);
        }
        compound.func_74782_a("textures", (NBTBase)textures);
        final NBTTagList cuboids = new NBTTagList();
        for (final QubbleVanillaCuboid cuboid : this.cuboids) {
            cuboids.func_74742_a((NBTBase)cuboid.serializeNBT());
        }
        compound.func_74782_a("cuboids", (NBTBase)cuboids);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.name = compound.func_74779_i("name");
        this.author = compound.func_74779_i("author");
        this.version = (compound.func_74771_c("version") & 0xFF);
        if (compound.func_74764_b("ambientOcclusion")) {
            this.ambientOcclusion = compound.func_74767_n("ambientOcclusion");
        }
        final NBTTagList textures = compound.func_150295_c("textures", 10);
        for (int i = 0; i < textures.func_74745_c(); ++i) {
            final NBTTagCompound texture = textures.func_150305_b(i);
            if (texture.func_74764_b("key") && texture.func_74764_b("value")) {
                this.addTexture(texture.func_74779_i("key"), QubbleVanillaTexture.deserialize(texture.func_74775_l("value")));
            }
        }
        final NBTTagList cuboids = compound.func_150295_c("cuboids", 10);
        for (int j = 0; j < cuboids.func_74745_c(); ++j) {
            this.addCuboid(QubbleVanillaCuboid.deserialize(cuboids.func_150305_b(j)));
        }
    }
    
    public QubbleVanillaModel copy() {
        final QubbleVanillaModel model = create(this.name, this.author);
        model.setFileName(this.fileName);
        model.setAmbientOcclusion(this.ambientOcclusion);
        model.setVersion(this.version);
        for (final QubbleVanillaCuboid cuboid : this.cuboids) {
            model.addCuboid(cuboid.copy());
        }
        for (final Map.Entry<String, QubbleVanillaTexture> texture : this.textures.entrySet()) {
            model.addTexture(texture.getKey(), texture.getValue().copy());
        }
        return model;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    public void setAuthor(final String author) {
        this.author = author;
    }
    
    public void setVersion(final int version) {
        this.version = version;
    }
    
    public void setAmbientOcclusion(final boolean ambientOcclusion) {
        this.ambientOcclusion = ambientOcclusion;
    }
    
    public void addCuboid(final QubbleVanillaCuboid cuboid) {
        if (this.getCuboid(cuboid.getName()) == null) {
            this.cuboids.add(cuboid);
        }
    }
    
    public QubbleVanillaCuboid removeCuboid(final String name) {
        final QubbleVanillaCuboid cuboid = this.getCuboid(name);
        if (cuboid != null) {
            this.cuboids.remove(cuboid);
        }
        return cuboid;
    }
    
    public QubbleVanillaCuboid getCuboid(final String name) {
        for (final QubbleVanillaCuboid cuboid : this.cuboids) {
            if (cuboid.getName().equals(name)) {
                return cuboid;
            }
        }
        return null;
    }
    
    public void addTexture(final String key, final QubbleVanillaTexture texture) {
        this.textures.put(key, texture);
    }
    
    public void removeTexture(final String key) {
        this.textures.remove(key);
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public String getAuthor() {
        return this.author;
    }
    
    public boolean hasAmbientOcclusion() {
        return this.ambientOcclusion;
    }
    
    public Map<String, QubbleVanillaTexture> getTextures() {
        return this.textures;
    }
    
    public Set<QubbleVanillaCuboid> getCuboids() {
        return this.cuboids;
    }
}
