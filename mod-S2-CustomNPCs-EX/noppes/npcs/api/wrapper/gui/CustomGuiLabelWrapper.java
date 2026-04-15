// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.gui.ILabel;

public class CustomGuiLabelWrapper extends CustomGuiComponentWrapper implements ILabel
{
    String label;
    int width;
    int height;
    int color;
    float scale;
    
    public CustomGuiLabelWrapper() {
        this.color = 16777215;
        this.scale = 1.0f;
    }
    
    public CustomGuiLabelWrapper(final int id, final String label, final int x, final int y, final int width, final int height) {
        this.color = 16777215;
        this.scale = 1.0f;
        this.setID(id);
        this.setText(label);
        this.setPos(x, y);
        this.setSize(width, height);
    }
    
    public CustomGuiLabelWrapper(final int id, final String label, final int x, final int y, final int width, final int height, final int color) {
        this(id, label, x, y, width, height);
        this.setColor(color);
    }
    
    @Override
    public String getText() {
        return this.label;
    }
    
    @Override
    public ILabel setText(final String label) {
        this.label = label;
        return this;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public ILabel setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
        return this;
    }
    
    @Override
    public int getColor() {
        return this.color;
    }
    
    @Override
    public ILabel setColor(final int color) {
        this.color = color;
        return this;
    }
    
    @Override
    public float getScale() {
        return this.scale;
    }
    
    @Override
    public ILabel setScale(final float scale) {
        this.scale = scale;
        return this;
    }
    
    @Override
    public int getType() {
        return 1;
    }
    
    @Override
    public NBTTagCompound toNBT(final NBTTagCompound nbt) {
        super.toNBT(nbt);
        nbt.func_74778_a("label", this.label);
        nbt.func_74783_a("size", new int[] { this.width, this.height });
        nbt.func_74768_a("color", this.color);
        nbt.func_74776_a("scale", this.scale);
        return nbt;
    }
    
    @Override
    public CustomGuiComponentWrapper fromNBT(final NBTTagCompound nbt) {
        super.fromNBT(nbt);
        this.setText(nbt.func_74779_i("label"));
        this.setSize(nbt.func_74759_k("size")[0], nbt.func_74759_k("size")[1]);
        this.setColor(nbt.func_74762_e("color"));
        this.setScale(nbt.func_74760_g("scale"));
        return this;
    }
}
