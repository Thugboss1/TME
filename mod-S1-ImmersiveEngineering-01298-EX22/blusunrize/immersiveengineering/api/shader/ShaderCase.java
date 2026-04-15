// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Collection;

public abstract class ShaderCase
{
    protected ShaderLayer[] layers;
    
    protected ShaderCase(final ShaderLayer... layers) {
        this.layers = layers;
    }
    
    protected ShaderCase(final Collection<ShaderLayer> layers) {
        this.layers = layers.toArray(new ShaderLayer[layers.size()]);
    }
    
    public ShaderLayer[] getLayers() {
        return this.layers;
    }
    
    public ShaderCase addLayers(final ShaderLayer... addedLayers) {
        this.addLayers(this.getLayerInsertionIndex(), addedLayers);
        return this;
    }
    
    public ShaderCase addLayers(final int index, final ShaderLayer... addedLayers) {
        final ShaderLayer[] newLayers = new ShaderLayer[this.layers.length + addedLayers.length];
        System.arraycopy(this.layers, 0, newLayers, 0, index);
        System.arraycopy(addedLayers, 0, newLayers, index, addedLayers.length);
        System.arraycopy(this.layers, index, newLayers, index + addedLayers.length, this.layers.length - index);
        this.layers = newLayers;
        return this;
    }
    
    public abstract int getLayerInsertionIndex();
    
    public abstract boolean renderModelPartForPass(final ItemStack p0, final ItemStack p1, final String p2, final int p3);
    
    public abstract String getShaderType();
    
    public boolean stitchIntoSheet() {
        return true;
    }
    
    public ResourceLocation getReplacementSprite(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        return this.getLayers()[pass].getTexture();
    }
    
    public int getARGBColourModifier(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        return this.getLayers()[pass].getColour();
    }
    
    @Deprecated
    public void modifyRender(final ItemStack shader, final ItemStack item, final String modelPart, final int pass, final boolean pre, final boolean inventory) {
    }
    
    public static class ShaderLayer
    {
        private final ResourceLocation texture;
        private final int colour;
        private double[] textureBounds;
        private double[] cutoutBounds;
        
        public ShaderLayer(final ResourceLocation texture, final int colour) {
            this.texture = texture;
            this.colour = colour;
            if (ShaderRegistry.defaultLayerBounds.containsKey(texture)) {
                this.setTextureBounds((double[])ShaderRegistry.defaultLayerBounds.get(texture));
            }
        }
        
        public ShaderLayer setTextureBounds(final double... bounds) {
            if (bounds == null) {
                return this;
            }
            assert bounds.length == 4;
            this.textureBounds = bounds;
            return this;
        }
        
        public double[] getTextureBounds() {
            return this.textureBounds;
        }
        
        public ShaderLayer setCutoutBounds(final double... bounds) {
            if (bounds == null) {
                return this;
            }
            assert bounds.length == 4;
            this.cutoutBounds = bounds;
            return this;
        }
        
        public double[] getCutoutBounds() {
            return this.cutoutBounds;
        }
        
        public ResourceLocation getTexture() {
            return this.texture;
        }
        
        public int getColour() {
            return this.colour;
        }
        
        public boolean isDynamicLayer() {
            return false;
        }
        
        public void modifyRender(final boolean pre, final float partialTick) {
        }
    }
    
    public static class DynamicShaderLayer extends ShaderLayer
    {
        public DynamicShaderLayer(final ResourceLocation texture, final int colour) {
            super(texture, colour);
        }
        
        @Override
        public boolean isDynamicLayer() {
            return true;
        }
    }
}
