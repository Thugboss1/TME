// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.consumer;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;

public class UnpackingVertexConsumer implements IVertexConsumer
{
    public int tintIndex;
    public EnumFacing face;
    public VertexFormat format;
    public boolean applyDiffuesLight;
    public TextureAtlasSprite sprite;
    public float[][][] unpackedData;
    private int vertices;
    
    public UnpackingVertexConsumer(final VertexFormat format) {
        this.vertices = 0;
        this.format = format;
        this.unpackedData = new float[4][format.func_177345_h()][4];
    }
    
    public VertexFormat getVertexFormat() {
        return this.format;
    }
    
    public void setQuadTint(final int tint) {
        this.tintIndex = tint;
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
        this.face = orientation;
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
        this.applyDiffuesLight = diffuse;
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.sprite = texture;
    }
    
    public void put(final int element, final float... data) {
        System.arraycopy(data, 0, this.unpackedData[this.vertices][element], 0, data.length);
        if (element == this.getVertexFormat().func_177345_h() - 1) {
            ++this.vertices;
        }
    }
    
    public float[][][] getUnpackedData() {
        return this.unpackedData;
    }
}
