// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.gui.ICustomGuiComponent;
import noppes.npcs.api.gui.IButton;

public class CustomGuiButtonWrapper extends CustomGuiComponentWrapper implements IButton
{
    int width;
    int height;
    String label;
    String texture;
    int textureX;
    int textureY;
    
    public CustomGuiButtonWrapper() {
        this.height = -1;
        this.textureY = -1;
    }
    
    public CustomGuiButtonWrapper(final int id, final String label, final int x, final int y) {
        this.height = -1;
        this.textureY = -1;
        this.setID(id);
        this.setLabel(label);
        this.setPos(x, y);
    }
    
    public CustomGuiButtonWrapper(final int id, final String label, final int x, final int y, final int width, final int height) {
        this(id, label, x, y);
        this.setSize(width, height);
    }
    
    public CustomGuiButtonWrapper(final int id, final String label, final int x, final int y, final int width, final int height, final String texture) {
        this(id, label, x, y, width, height);
        this.setTexture(texture);
    }
    
    public CustomGuiButtonWrapper(final int id, final String label, final int x, final int y, final int width, final int height, final String texture, final int textureX, final int textureY) {
        this(id, label, x, y, width, height, texture);
        this.setTextureOffset(textureX, textureY);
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
    public IButton setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
        return this;
    }
    
    @Override
    public String getLabel() {
        return this.label;
    }
    
    @Override
    public IButton setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    @Override
    public String getTexture() {
        return this.texture;
    }
    
    @Override
    public boolean hasTexture() {
        return this.texture != null;
    }
    
    @Override
    public IButton setTexture(final String texture) {
        this.texture = texture;
        return this;
    }
    
    @Override
    public int getTextureX() {
        return this.textureX;
    }
    
    @Override
    public int getTextureY() {
        return this.textureY;
    }
    
    @Override
    public IButton setTextureOffset(final int textureX, final int textureY) {
        this.textureX = textureX;
        this.textureY = textureY;
        return this;
    }
    
    @Override
    public int getID() {
        return this.id;
    }
    
    @Override
    public ICustomGuiComponent setID(final int id) {
        this.id = id;
        return this;
    }
    
    @Override
    public int getPosX() {
        return this.posX;
    }
    
    @Override
    public int getPosY() {
        return this.posY;
    }
    
    @Override
    public int getType() {
        return 0;
    }
    
    @Override
    public NBTTagCompound toNBT(final NBTTagCompound nbt) {
        super.toNBT(nbt);
        if (this.width > 0 && this.height > 0) {
            nbt.func_74783_a("size", new int[] { this.width, this.height });
        }
        nbt.func_74778_a("label", this.label);
        if (this.hasTexture()) {
            nbt.func_74778_a("texture", this.texture);
        }
        if (this.textureX >= 0 && this.textureY >= 0) {
            nbt.func_74783_a("texPos", new int[] { this.textureX, this.textureY });
        }
        return nbt;
    }
    
    @Override
    public CustomGuiComponentWrapper fromNBT(final NBTTagCompound nbt) {
        super.fromNBT(nbt);
        if (nbt.func_74764_b("size")) {
            this.setSize(nbt.func_74759_k("size")[0], nbt.func_74759_k("size")[1]);
        }
        this.setLabel(nbt.func_74779_i("label"));
        if (nbt.func_74764_b("texture")) {
            this.setTexture(nbt.func_74779_i("texture"));
        }
        if (nbt.func_74764_b("texPos")) {
            this.setTextureOffset(nbt.func_74759_k("texPos")[0], nbt.func_74759_k("texPos")[1]);
        }
        return this;
    }
}
