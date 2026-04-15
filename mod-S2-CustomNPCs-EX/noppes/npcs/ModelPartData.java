// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class ModelPartData
{
    private static Map<String, ResourceLocation> resources;
    public int color;
    public int colorPattern;
    public byte type;
    public byte pattern;
    public boolean playerTexture;
    public String name;
    private ResourceLocation location;
    
    public ModelPartData(final String name) {
        this.color = 16777215;
        this.colorPattern = 16777215;
        this.type = 0;
        this.pattern = 0;
        this.playerTexture = false;
        this.name = name;
    }
    
    public NBTTagCompound writeToNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74774_a("Type", this.type);
        compound.func_74768_a("Color", this.color);
        compound.func_74757_a("PlayerTexture", this.playerTexture);
        compound.func_74774_a("Pattern", this.pattern);
        return compound;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        if (!compound.func_74764_b("Type")) {
            this.type = -1;
            return;
        }
        this.type = compound.func_74771_c("Type");
        this.color = compound.func_74762_e("Color");
        this.playerTexture = compound.func_74767_n("PlayerTexture");
        this.pattern = compound.func_74771_c("Pattern");
        this.location = null;
    }
    
    public ResourceLocation getResource() {
        if (this.location != null) {
            return this.location;
        }
        final String texture = this.name + "/" + this.type;
        if ((this.location = ModelPartData.resources.get(texture)) != null) {
            return this.location;
        }
        this.location = new ResourceLocation("moreplayermodels:textures/" + texture + ".png");
        ModelPartData.resources.put(texture, this.location);
        return this.location;
    }
    
    public void setType(final int type) {
        this.type = (byte)type;
        this.location = null;
    }
    
    @Override
    public String toString() {
        return "Color: " + this.color + " Type: " + this.type;
    }
    
    public String getColor() {
        String str;
        for (str = Integer.toHexString(this.color); str.length() < 6; str = "0" + str) {}
        return str;
    }
    
    static {
        ModelPartData.resources = new HashMap<String, ResourceLocation>();
    }
}
