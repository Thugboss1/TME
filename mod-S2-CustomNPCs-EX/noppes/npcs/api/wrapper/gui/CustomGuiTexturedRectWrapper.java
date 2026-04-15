// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.gui.ITexturedRect;

public class CustomGuiTexturedRectWrapper extends CustomGuiComponentWrapper implements ITexturedRect
{
    int width;
    int height;
    int textureX;
    int textureY;
    float scale;
    String texture;
    
    public CustomGuiTexturedRectWrapper() {
        this.textureY = -1;
        this.scale = 1.0f;
    }
    
    public CustomGuiTexturedRectWrapper(final int id, final String texture, final int x, final int y, final int width, final int height) {
        this.textureY = -1;
        this.scale = 1.0f;
        this.setID(id);
        this.setTexture(texture);
        this.setPos(x, y);
        this.setSize(width, height);
    }
    
    public CustomGuiTexturedRectWrapper(final int id, final String texture, final int x, final int y, final int width, final int height, final int textureX, final int textureY) {
        this(id, texture, x, y, width, height);
        this.setTextureOffset(textureX, textureY);
    }
    
    @Override
    public String getTexture() {
        return this.texture;
    }
    
    @Override
    public ITexturedRect setTexture(final String texture) {
        this.texture = texture;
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
    public ITexturedRect setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
        return this;
    }
    
    @Override
    public float getScale() {
        return this.scale;
    }
    
    @Override
    public ITexturedRect setScale(final float scale) {
        this.scale = scale;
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
    public ITexturedRect setTextureOffset(final int offsetX, final int offsetY) {
        this.textureX = offsetX;
        this.textureY = offsetY;
        return this;
    }
    
    @Override
    public int getType() {
        return 2;
    }
    
    @Override
    public NBTTagCompound toNBT(final NBTTagCompound nbt) {
        super.toNBT(nbt);
        nbt.func_74783_a("size", new int[] { this.width, this.height });
        nbt.func_74776_a("scale", this.scale);
        nbt.func_74778_a("texture", this.texture);
        if (this.textureX >= 0 && this.textureY >= 0) {
            nbt.func_74783_a("texPos", new int[] { this.textureX, this.textureY });
        }
        return nbt;
    }
    
    @Override
    public CustomGuiComponentWrapper fromNBT(final NBTTagCompound nbt) {
        super.fromNBT(nbt);
        this.setSize(nbt.func_74759_k("size")[0], nbt.func_74759_k("size")[1]);
        this.setScale(nbt.func_74760_g("scale"));
        this.setTexture(nbt.func_74779_i("texture"));
        if (nbt.func_74764_b("texPos")) {
            this.setTextureOffset(nbt.func_74759_k("texPos")[0], nbt.func_74759_k("texPos")[1]);
        }
        return this;
    }
}
