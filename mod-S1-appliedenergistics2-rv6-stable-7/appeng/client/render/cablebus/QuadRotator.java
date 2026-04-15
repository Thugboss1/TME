// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.vecmath.Matrix4f;
import appeng.core.AELog;
import javax.vecmath.Vector3f;
import javax.vecmath.Point3f;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import appeng.client.render.FacingToRotation;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;

public class QuadRotator
{
    public List<BakedQuad> rotateQuads(final List<BakedQuad> quads, final EnumFacing newForward, final EnumFacing newUp) {
        if (newForward == EnumFacing.NORTH && newUp == EnumFacing.UP) {
            return quads;
        }
        final List<BakedQuad> result = new ArrayList<BakedQuad>(quads.size());
        for (final BakedQuad quad : quads) {
            result.add(this.rotateQuad(quad, newForward, newUp));
        }
        return result;
    }
    
    private BakedQuad rotateQuad(final BakedQuad quad, final EnumFacing forward, EnumFacing up) {
        if (forward.func_176740_k() == up.func_176740_k()) {
            if (up.func_176740_k() == EnumFacing.Axis.Y) {
                up = EnumFacing.NORTH;
            }
            else {
                up = EnumFacing.UP;
            }
        }
        final FacingToRotation rotation = FacingToRotation.get(forward, up);
        final Matrix4f mat = rotation.getMat();
        final int[] newData = quad.func_178209_a().clone();
        final VertexFormat format = quad.getFormat();
        final int posIdx = this.findPositionOffset(format) / 4;
        final int stride = format.func_177338_f() / 4;
        final int normalIdx = format.func_177342_c();
        VertexFormatElement.EnumType normalType = null;
        if (normalIdx != -1) {
            for (int i = 0; i < format.func_177343_g().size(); ++i) {
                final VertexFormatElement element = format.func_177348_c(i);
                if (element.func_177375_c() == VertexFormatElement.EnumUsage.NORMAL) {
                    normalType = element.func_177367_b();
                }
            }
        }
        for (int i = 0; i < 4; ++i) {
            final Point3f pos = new Point3f(Float.intBitsToFloat(newData[i * stride + posIdx]) - 0.5f, Float.intBitsToFloat(newData[i * stride + posIdx + 1]) - 0.5f, Float.intBitsToFloat(newData[i * stride + posIdx + 2]) - 0.5f);
            mat.transform(pos);
            newData[i * stride + posIdx] = Float.floatToIntBits(pos.getX() + 0.5f);
            newData[i * stride + posIdx + 1] = Float.floatToIntBits(pos.getY() + 0.5f);
            newData[i * stride + posIdx + 2] = Float.floatToIntBits(pos.getZ() + 0.5f);
            if (normalIdx != -1) {
                if (normalType == VertexFormatElement.EnumType.FLOAT) {
                    final Vector3f normal = new Vector3f(Float.intBitsToFloat(newData[i * stride + normalIdx]), Float.intBitsToFloat(newData[i * stride + normalIdx + 1]), Float.intBitsToFloat(newData[i * stride + normalIdx + 2]));
                    mat.transform(normal);
                    newData[i * stride + normalIdx] = Float.floatToIntBits(normal.getX());
                    newData[i * stride + normalIdx + 1] = Float.floatToIntBits(normal.getY());
                    newData[i * stride + normalIdx + 2] = Float.floatToIntBits(normal.getZ());
                }
                else if (normalType == VertexFormatElement.EnumType.BYTE) {
                    final int idx = i * stride * 4 + normalIdx;
                    final Vector3f normal2 = new Vector3f(getByte(newData, idx) / 127.0f, getByte(newData, idx + 1) / 127.0f, getByte(newData, idx + 2) / 127.0f);
                    mat.transform(normal2);
                    setByte(newData, idx, (int)(normal2.getX() * 127.0f));
                    setByte(newData, idx + 1, (int)(normal2.getY() * 127.0f));
                    setByte(newData, idx + 2, (int)(normal2.getZ() * 127.0f));
                }
                else {
                    AELog.warn("Unsupported normal format: {}", normalType);
                }
            }
        }
        final EnumFacing newFace = rotation.rotate(quad.func_178210_d());
        return new BakedQuad(newData, quad.func_178211_c(), newFace, quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
    }
    
    private static int getByte(final int[] data, final int offset) {
        final int idx = offset / 4;
        final int subOffset = offset % 4;
        return (byte)(data[idx] >> subOffset * 8);
    }
    
    private static void setByte(final int[] data, final int offset, final int value) {
        final int idx = offset / 4;
        final int subOffset = offset % 4;
        final int mask = 255 << subOffset * 8;
        data[idx] = ((data[idx] & ~mask) | (value & 0xFF) << subOffset * 8);
    }
    
    private int findPositionOffset(final VertexFormat format) {
        final List<VertexFormatElement> elements = format.func_177343_g();
        int i = 0;
        while (i < elements.size()) {
            final VertexFormatElement e = elements.get(i);
            if (e.func_177374_g()) {
                if (e.func_177367_b() != VertexFormatElement.EnumType.FLOAT) {
                    throw new IllegalArgumentException("Only floating point positions are supported");
                }
                return i;
            }
            else {
                ++i;
            }
        }
        throw new IllegalArgumentException("Vertex format " + format + " has no position attribute!");
    }
}
