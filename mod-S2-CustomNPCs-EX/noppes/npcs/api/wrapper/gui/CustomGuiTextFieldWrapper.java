// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.gui.ITextField;

public class CustomGuiTextFieldWrapper extends CustomGuiComponentWrapper implements ITextField
{
    int width;
    int height;
    String defaultText;
    
    public CustomGuiTextFieldWrapper() {
    }
    
    public CustomGuiTextFieldWrapper(final int id, final int x, final int y, final int width, final int height) {
        this.setID(id);
        this.setPos(x, y);
        this.setSize(width, height);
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
    public ITextField setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
        return this;
    }
    
    @Override
    public String getText() {
        return this.defaultText;
    }
    
    @Override
    public ITextField setText(final String defaultText) {
        this.defaultText = defaultText;
        return this;
    }
    
    @Override
    public int getType() {
        return 3;
    }
    
    @Override
    public NBTTagCompound toNBT(final NBTTagCompound nbt) {
        super.toNBT(nbt);
        nbt.func_74783_a("size", new int[] { this.width, this.height });
        if (this.defaultText != null && !this.defaultText.isEmpty()) {
            nbt.func_74778_a("default", this.defaultText);
        }
        return nbt;
    }
    
    @Override
    public CustomGuiComponentWrapper fromNBT(final NBTTagCompound nbt) {
        super.fromNBT(nbt);
        this.setSize(nbt.func_74759_k("size")[0], nbt.func_74759_k("size")[1]);
        if (nbt.func_74764_b("default")) {
            this.setText(nbt.func_74779_i("default"));
        }
        return this;
    }
}
