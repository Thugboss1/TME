// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import javax.vecmath.Vector3f;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import javax.vecmath.Matrix4f;
import net.minecraftforge.client.model.pipeline.QuadGatheringTransformer;

final class MatrixVertexTransformer extends QuadGatheringTransformer
{
    private final Matrix4f transform;
    
    public MatrixVertexTransformer(final Matrix4f transform) {
        this.transform = transform;
    }
    
    protected void processQuad() {
        final VertexFormat format = this.parent.getVertexFormat();
        final int count = format.func_177345_h();
        for (int v = 0; v < 4; ++v) {
            for (int e = 0; e < count; ++e) {
                final VertexFormatElement element = format.func_177348_c(e);
                if (element.func_177375_c() == VertexFormatElement.EnumUsage.POSITION) {
                    this.parent.put(e, this.transform(this.quadData[e][v], element.func_177370_d()));
                }
                else if (element.func_177375_c() == VertexFormatElement.EnumUsage.NORMAL) {
                    this.parent.put(e, this.transformNormal(this.quadData[e][v]));
                }
                else {
                    this.parent.put(e, this.quadData[e][v]);
                }
            }
        }
    }
    
    public void setQuadTint(final int tint) {
        this.parent.setQuadTint(tint);
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
        this.parent.setQuadOrientation(orientation);
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
        this.parent.setApplyDiffuseLighting(diffuse);
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.parent.setTexture(texture);
    }
    
    private float[] transform(final float[] fs, final int elemCount) {
        switch (fs.length) {
            case 3: {
                final Vector3f vector3f;
                final Vector3f vec = vector3f = new Vector3f(fs[0], fs[1], fs[2]);
                vector3f.x -= 0.5f;
                final Vector3f vector3f2 = vec;
                vector3f2.y -= 0.5f;
                final Vector3f vector3f3 = vec;
                vector3f3.z -= 0.5f;
                this.transform.transform(vec);
                final Vector3f vector3f4 = vec;
                vector3f4.x += 0.5f;
                final Vector3f vector3f5 = vec;
                vector3f5.y += 0.5f;
                final Vector3f vector3f6 = vec;
                vector3f6.z += 0.5f;
                return new float[] { vec.x, vec.y, vec.z };
            }
            case 4: {
                final Vector4f vecc = new Vector4f(fs[0], fs[1], fs[2], fs[3]);
                if (elemCount == 3) {
                    vecc.w = 1.0f;
                }
                final Vector4f vector4f = vecc;
                vector4f.x -= 0.5f;
                final Vector4f vector4f2 = vecc;
                vector4f2.y -= 0.5f;
                final Vector4f vector4f3 = vecc;
                vector4f3.z -= 0.5f;
                this.transform.transform((Tuple4f)vecc);
                final Vector4f vector4f4 = vecc;
                vector4f4.x += 0.5f;
                final Vector4f vector4f5 = vecc;
                vector4f5.y += 0.5f;
                final Vector4f vector4f6 = vecc;
                vector4f6.z += 0.5f;
                return new float[] { vecc.x, vecc.y, vecc.z, vecc.w };
            }
            default: {
                return fs;
            }
        }
    }
    
    private float[] transformNormal(final float[] fs) {
        switch (fs.length) {
            case 3: {
                final Vector4f normal = new Vector4f(fs[0], fs[1], fs[2], 0.0f);
                this.transform.transform((Tuple4f)normal);
                normal.normalize();
                return new float[] { normal.x, normal.y, normal.z };
            }
            case 4: {
                final Vector4f normal = new Vector4f(fs[0], fs[1], fs[2], fs[3]);
                this.transform.transform((Tuple4f)normal);
                normal.normalize();
                return new float[] { normal.x, normal.y, normal.z, normal.w };
            }
            default: {
                return fs;
            }
        }
    }
}
