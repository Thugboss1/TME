// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.consumer;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import codechicken.lib.colour.Colour;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCRenderState;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;

public class CCRSConsumer implements IVertexConsumer
{
    private final CCRenderState ccrs;
    private Vector3 offset;
    
    public CCRSConsumer(final CCRenderState ccrs) {
        this.offset = Vector3.zero;
        this.ccrs = ccrs;
    }
    
    public VertexFormat getVertexFormat() {
        return this.ccrs.getVertexFormat();
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.ccrs.sprite = texture;
    }
    
    public void put(final int e, final float... data) {
        final VertexFormat format = this.getVertexFormat();
        final VertexFormatElement fmte = format.func_177348_c(e);
        switch (fmte.func_177375_c()) {
            case POSITION: {
                this.ccrs.vert.vec.set(data).add(this.offset);
                break;
            }
            case UV: {
                if (fmte.func_177369_e() == 0) {
                    this.ccrs.vert.uv.set(data[0], data[1]);
                    break;
                }
                this.ccrs.brightness = ((int)(data[1] * 65535.0f / 2.0f) << 16 | (int)(data[0] * 65535.0f / 2.0f));
                break;
            }
            case COLOR: {
                this.ccrs.colour = Colour.packRGBA(data);
                break;
            }
            case NORMAL: {
                this.ccrs.normal.set(data);
                break;
            }
            case PADDING: {
                break;
            }
            default: {
                throw new UnsupportedOperationException("Generic vertex format element");
            }
        }
        if (e == format.func_177345_h() - 1) {
            this.ccrs.writeVert();
        }
    }
    
    public void setOffset(final Vector3 offset) {
        this.offset = offset;
    }
    
    public void setOffset(final BlockPos offset) {
        this.offset = Vector3.fromBlockPos(offset);
    }
    
    public void setQuadTint(final int tint) {
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
    }
}
