// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble.vanilla;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleVanillaTexture implements INBTSerializable<NBTTagCompound>
{
    private String texture;
    private Map<String, String> properties;
    
    private QubbleVanillaTexture() {
        this.properties = new HashMap<String, String>();
    }
    
    public static QubbleVanillaTexture create(final String value) {
        final QubbleVanillaTexture texture = new QubbleVanillaTexture();
        texture.texture = value;
        return texture;
    }
    
    public static QubbleVanillaTexture deserialize(final NBTTagCompound compound) {
        final QubbleVanillaTexture texture = new QubbleVanillaTexture();
        texture.deserializeNBT(compound);
        return texture;
    }
    
    public String getTexture() {
        return this.texture;
    }
    
    public Map<String, String> getProperties() {
        return this.properties;
    }
    
    public String getProperty(final String key) {
        return this.properties.get(key);
    }
    
    public boolean getBoolean(final String key) {
        final String property = this.getProperty(key);
        return property != null && property.equals("true");
    }
    
    public void setProperty(final String key, final String value) {
        this.properties.put(key, value);
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("texture", this.texture);
        final NBTTagList propertyList = new NBTTagList();
        for (final Map.Entry<String, String> entry : this.properties.entrySet()) {
            final NBTTagCompound property = new NBTTagCompound();
            property.func_74778_a("key", (String)entry.getKey());
            property.func_74778_a("value", (String)entry.getValue());
            propertyList.func_74742_a((NBTBase)property);
        }
        compound.func_74782_a("properties", (NBTBase)propertyList);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.texture = compound.func_74779_i("texture");
        final NBTTagList propertyList = compound.func_150295_c("properties", 10);
        for (int i = 0; i < propertyList.func_74745_c(); ++i) {
            final NBTTagCompound property = propertyList.func_150305_b(i);
            if (property.func_74764_b("key") && property.func_74764_b("value")) {
                this.properties.put(property.func_74779_i("key"), property.func_74779_i("value"));
            }
        }
    }
    
    public QubbleVanillaTexture copy() {
        final QubbleVanillaTexture texture = create(this.texture);
        for (final Map.Entry<String, String> entry : this.properties.entrySet()) {
            texture.setProperty(entry.getKey(), entry.getValue());
        }
        return texture;
    }
}
