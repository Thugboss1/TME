// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import java.util.Arrays;
import com.creativemd.creativecore.common.utils.math.geo.Ray2d;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.math.Vec3d;
import com.creativemd.creativecore.common.utils.math.geo.Ray3d;
import com.creativemd.creativecore.common.utils.math.BooleanUtils;
import java.util.ArrayList;
import com.creativemd.creativecore.common.utils.math.geo.NormalPlane;
import javax.vecmath.Tuple3f;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import com.creativemd.creativecore.client.rendering.model.CreativeBakedQuad;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.creativemd.creativecore.client.rendering.RenderBox;
import javax.vecmath.Vector3f;

public class VectorFan
{
    public static final float EPSILON = 1.0E-5f;
    private Vector3f[] coords;
    
    public VectorFan(final Vector3f[] coords) {
        this.coords = coords;
    }
    
    public Vector3f[] getCoords() {
        return this.coords;
    }
    
    public Vector3f get(final int index) {
        return this.coords[index];
    }
    
    public int count() {
        return this.coords.length;
    }
    
    public void generate(final RenderBox.RenderInformationHolder holder, final List<BakedQuad> quads) {
        int index;
        for (index = 0; index < this.coords.length - 3; index += 2) {
            this.generate(holder, this.coords[0], this.coords[index + 1], this.coords[index + 2], this.coords[index + 3], quads);
        }
        if (index < this.coords.length - 2) {
            this.generate(holder, this.coords[0], this.coords[index + 1], this.coords[index + 2], this.coords[index + 2], quads);
        }
    }
    
    protected void generate(final RenderBox.RenderInformationHolder holder, final Vector3f vec1, final Vector3f vec2, final Vector3f vec3, final Vector3f vec4, final List<BakedQuad> quads) {
        final BakedQuad quad = new CreativeBakedQuad(holder.quad, holder.getBox(), holder.color, holder.shouldOverrideColor, holder.facing);
        final RenderBox box = holder.getBox();
        for (int k = 0; k < 4; ++k) {
            Vector3f vec5;
            if (k == 0) {
                vec5 = vec1;
            }
            else if (k == 1) {
                vec5 = vec2;
            }
            else if (k == 2) {
                vec5 = vec3;
            }
            else {
                vec5 = vec4;
            }
            final int index = k * quad.getFormat().func_181719_f();
            float x;
            float y;
            float z;
            if (holder.scaleAndOffset) {
                x = ((holder.facing.func_176740_k() == EnumFacing.Axis.X || box.allowOverlap) ? (vec5.x * holder.scaleX + holder.offsetX - holder.offset.func_177958_n()) : MathHelper.func_76131_a(vec5.x * holder.scaleX + holder.offsetX - holder.offset.func_177958_n(), holder.minX, holder.maxX));
                y = ((holder.facing.func_176740_k() == EnumFacing.Axis.Y || box.allowOverlap) ? (vec5.y * holder.scaleY + holder.offsetY - holder.offset.func_177956_o()) : MathHelper.func_76131_a(vec5.y * holder.scaleY + holder.offsetY - holder.offset.func_177956_o(), holder.minY, holder.maxY));
                z = ((holder.facing.func_176740_k() == EnumFacing.Axis.Z || box.allowOverlap) ? (vec5.z * holder.scaleZ + holder.offsetZ - holder.offset.func_177952_p()) : MathHelper.func_76131_a(vec5.z * holder.scaleZ + holder.offsetZ - holder.offset.func_177952_p(), holder.minZ, holder.maxZ));
            }
            else {
                x = ((holder.facing.func_176740_k() == EnumFacing.Axis.X || box.allowOverlap) ? (vec5.x - holder.offset.func_177958_n()) : MathHelper.func_76131_a(vec5.x - holder.offset.func_177958_n(), holder.minX, holder.maxX));
                y = ((holder.facing.func_176740_k() == EnumFacing.Axis.Y || box.allowOverlap) ? (vec5.y - holder.offset.func_177956_o()) : MathHelper.func_76131_a(vec5.y - holder.offset.func_177956_o(), holder.minY, holder.maxY));
                z = ((holder.facing.func_176740_k() == EnumFacing.Axis.Z || box.allowOverlap) ? (vec5.z - holder.offset.func_177952_p()) : MathHelper.func_76131_a(vec5.z - holder.offset.func_177952_p(), holder.minZ, holder.maxZ));
            }
            final float oldX = Float.intBitsToFloat(quad.func_178209_a()[index]);
            final float oldY = Float.intBitsToFloat(quad.func_178209_a()[index + 1]);
            final float oldZ = Float.intBitsToFloat(quad.func_178209_a()[index + 2]);
            quad.func_178209_a()[index] = Float.floatToIntBits(x + holder.offset.func_177958_n());
            quad.func_178209_a()[index + 1] = Float.floatToIntBits(y + holder.offset.func_177956_o());
            quad.func_178209_a()[index + 2] = Float.floatToIntBits(z + holder.offset.func_177952_p());
            if (!box.keepVU) {
                final int uvIndex = index + quad.getFormat().func_177344_b(0) / 4;
                float uOffset;
                float vOffset;
                if (holder.uvInverted) {
                    uOffset = (RotationUtils.getVFromFacing(holder.facing, oldX, oldY, oldZ) - RotationUtils.getVFromFacing(holder.facing, x, y, z)) / RotationUtils.getVFromFacing(holder.facing, holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeU;
                    vOffset = (RotationUtils.getUFromFacing(holder.facing, oldX, oldY, oldZ) - RotationUtils.getUFromFacing(holder.facing, x, y, z)) / RotationUtils.getUFromFacing(holder.facing, holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeV;
                }
                else {
                    uOffset = (RotationUtils.getUFromFacing(holder.facing, oldX, oldY, oldZ) - RotationUtils.getUFromFacing(holder.facing, x, y, z)) / RotationUtils.getUFromFacing(holder.facing, holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeU;
                    vOffset = (RotationUtils.getVFromFacing(holder.facing, oldX, oldY, oldZ) - RotationUtils.getVFromFacing(holder.facing, x, y, z)) / RotationUtils.getVFromFacing(holder.facing, holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeV;
                }
                quad.func_178209_a()[uvIndex] = Float.floatToIntBits(Float.intBitsToFloat(quad.func_178209_a()[uvIndex]) - uOffset);
                quad.func_178209_a()[uvIndex + 1] = Float.floatToIntBits(Float.intBitsToFloat(quad.func_178209_a()[uvIndex + 1]) - vOffset);
            }
        }
        quads.add(quad);
    }
    
    public void renderPreview(final int red, final int green, final int blue, final int alpha) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(6, DefaultVertexFormats.field_181706_f);
        for (int i = 0; i < this.coords.length; ++i) {
            final Vector3f vec = this.coords[i];
            bufferbuilder.func_181662_b((double)vec.x, (double)vec.y, (double)vec.z).func_181669_b(red, green, blue, alpha).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    public void renderLines(final int red, final int green, final int blue, final int alpha) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        int index;
        for (index = 0; index < this.coords.length - 3; index += 2) {
            bufferbuilder.func_181668_a(2, DefaultVertexFormats.field_181706_f);
            for (int i = index; i < index + 4; ++i) {
                final Vector3f vec = this.coords[i];
                bufferbuilder.func_181662_b((double)vec.x, (double)vec.y, (double)vec.z).func_181669_b(red, green, blue, alpha).func_181675_d();
            }
            tessellator.func_78381_a();
        }
        if (index < this.coords.length - 2) {
            bufferbuilder.func_181668_a(2, DefaultVertexFormats.field_181706_f);
            for (int i = index; i < index + 3; ++i) {
                final Vector3f vec = this.coords[i];
                bufferbuilder.func_181662_b((double)vec.x, (double)vec.y, (double)vec.z).func_181669_b(red, green, blue, alpha).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
    
    private static boolean isPointBetween(final Vector3f start, final Vector3f end, final Vector3f between) {
        final float x = (end.y - start.y) * (between.z - start.z) - (end.z - start.z) * (between.y - start.y);
        final float y = (between.x - start.x) * (end.z - start.z) - (between.z - start.z) * (end.x - start.x);
        final float z = (end.x - start.x) * (between.y - start.y) - (end.y - start.y) * (between.x - start.x);
        final float test = Math.abs(x) + Math.abs(y) + Math.abs(z);
        return Math.abs(test) < 1.0E-5f;
    }
    
    public void add(final List<Vector3f> list, final Vector3f toAdd) {
        if (!list.isEmpty() && list.get(list.size() - 1).equals((Tuple3f)toAdd)) {
            return;
        }
        if (list.size() > 1 && isPointBetween(list.get(list.size() - 2), toAdd, list.get(list.size() - 1))) {
            list.set(list.size() - 1, toAdd);
        }
        else {
            list.add(toAdd);
        }
    }
    
    public void set(final VectorFan fan) {
        this.set(fan.coords);
    }
    
    public void set(final Vector3f[] coords) {
        this.coords = new Vector3f[coords.length];
        for (int i = 0; i < coords.length; ++i) {
            this.coords[i] = coords[i];
        }
    }
    
    public boolean cutWithoutCopy(final NormalPlane[] planes) {
        for (int i = 0; i < planes.length; ++i) {
            this.cutWithoutCopy(planes[i]);
            if (this.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    public void cutWithoutCopy(final NormalPlane plane) {
        final List<Vector3f> result = this.cutInternal(plane);
        if (result != null) {
            this.coords = result.toArray(new Vector3f[result.size()]);
        }
        else {
            this.coords = null;
        }
    }
    
    public boolean isEmpty() {
        return this.coords == null;
    }
    
    protected List<Vector3f> cutInternal(final NormalPlane plane) {
        final List<Vector3f> result = new ArrayList<Vector3f>();
        boolean inside = false;
        Boolean outsideBefore = null;
        for (int i = 0; i <= this.coords.length; ++i) {
            final boolean last = i == this.coords.length;
            final Vector3f vec = last ? this.coords[0] : this.coords[i];
            final Boolean outside = plane.isInFront(vec);
            if (inside) {
                if (outside == null || !outside) {
                    if (last) {
                        continue;
                    }
                    this.add(result, vec);
                }
                else {
                    if (BooleanUtils.isFalse(outsideBefore)) {
                        this.add(result, plane.intersect(last ? this.coords[this.coords.length - 1] : this.coords[i - 1], vec));
                    }
                    inside = false;
                }
            }
            else if (outside == null) {
                if (!last) {
                    this.add(result, vec);
                }
            }
            else if (!outside) {
                if (BooleanUtils.isTrue(outsideBefore)) {
                    this.add(result, plane.intersect(last ? this.coords[this.coords.length - 1] : this.coords[i - 1], vec));
                }
                if (!last) {
                    this.add(result, vec);
                }
                inside = true;
            }
            outsideBefore = outside;
        }
        if (result.isEmpty() || result.size() < 3) {
            return null;
        }
        if (isPointBetween(result.get(result.size() - 2), result.get(0), result.get(result.size() - 1))) {
            result.remove(result.size() - 1);
        }
        if (result.size() >= 3 && isPointBetween(result.get(result.size() - 1), result.get(1), result.get(0))) {
            result.remove(0);
        }
        if (result.size() >= 3) {
            return result;
        }
        return null;
    }
    
    public VectorFan cut(final NormalPlane plane) {
        final List<Vector3f> result = this.cutInternal(plane);
        if (result != null) {
            return new VectorFan(result.toArray(new Vector3f[result.size()]));
        }
        return null;
    }
    
    public void move(final int x, final int y, final int z) {
        for (int i = 0; i < this.coords.length; ++i) {
            final Vector3f vector3f = this.coords[i];
            vector3f.x += x;
            final Vector3f vector3f2 = this.coords[i];
            vector3f2.y += y;
            final Vector3f vector3f3 = this.coords[i];
            vector3f3.z += z;
        }
    }
    
    public void scale(final float ratio) {
        for (int i = 0; i < this.coords.length; ++i) {
            this.coords[i].scale(ratio);
        }
    }
    
    public void divide(final float ratio) {
        this.scale(1.0f / ratio);
    }
    
    public boolean intersects(final NormalPlane plane1, final NormalPlane plane2) {
        Boolean beforeOne = null;
        Boolean beforeTwo = null;
        Vector3f before = null;
        for (int i = 0; i <= this.coords.length; ++i) {
            final Vector3f vec = (i == this.coords.length) ? this.coords[0] : this.coords[i];
            final Boolean one = plane1.isInFront(vec);
            final Boolean two = plane2.isInFront(vec);
            if (BooleanUtils.isTrue(one) && BooleanUtils.isTrue(two)) {
                return true;
            }
            if (i > 0 && BooleanUtils.isTrue(one) != BooleanUtils.isTrue(beforeOne) && BooleanUtils.isTrue(two) != BooleanUtils.isTrue(beforeTwo)) {
                final Vector3f intersection = plane1.intersect(before, vec);
                if (intersection != null && BooleanUtils.isTrue(plane2.isInFront(intersection))) {
                    return true;
                }
            }
            before = vec;
            beforeOne = one;
            beforeTwo = two;
        }
        return false;
    }
    
    public VectorFan copy() {
        final Vector3f[] coordsCopy = new Vector3f[this.coords.length];
        for (int i = 0; i < coordsCopy.length; ++i) {
            coordsCopy[i] = new Vector3f(this.coords[i]);
        }
        return new VectorFan(coordsCopy);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof VectorFan) {
            final VectorFan other = (VectorFan)obj;
            if (this.coords.length != other.coords.length) {
                return false;
            }
            int start;
            for (start = 0; start < this.coords.length && !this.coords[start].equals((Tuple3f)other.coords[0]); ++start) {}
            if (start < this.coords.length) {
                for (int i = 1; i < other.coords.length; ++i) {
                    start = (start + 1) % this.coords.length;
                    if (!this.coords[start].equals((Tuple3f)other.coords[i])) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    protected static Vec3d calculateIntercept(final Ray3d ray, final Vector3f triangle0, final Vector3f triangle1, final Vector3f triangle2) throws ParallelException {
        final Vector3f edge1 = new Vector3f();
        final Vector3f edge2 = new Vector3f();
        final Vector3f h = new Vector3f();
        final Vector3f s = new Vector3f();
        final Vector3f q = new Vector3f();
        edge1.sub((Tuple3f)triangle1, (Tuple3f)triangle0);
        edge2.sub((Tuple3f)triangle2, (Tuple3f)triangle0);
        h.cross(ray.direction, edge2);
        final double a = edge1.dot(h);
        if (a > -9.999999747378752E-6 && a < 9.999999747378752E-6) {
            throw new ParallelException();
        }
        final double f = 1.0 / a;
        s.sub((Tuple3f)ray.origin, (Tuple3f)triangle0);
        final double u = f * s.dot(h);
        if (u < 0.0 || u > 1.0) {
            return null;
        }
        q.cross(s, edge1);
        final double v = f * ray.direction.dot(q);
        if (v < 0.0 || u + v > 1.0) {
            return null;
        }
        final double t = f * edge2.dot(q);
        return new Vec3d(ray.direction.x * t + ray.origin.x, ray.direction.y * t + ray.origin.y, ray.direction.z * t + ray.origin.z);
    }
    
    public Vec3d calculateIntercept(final Ray3d ray) {
        try {
            final Vector3f origin = this.coords[0];
            for (int i = 0; i < this.coords.length - 2; ++i) {
                final Vec3d result = calculateIntercept(ray, this.coords[0], this.coords[i + 1], this.coords[i + 2]);
                if (result != null) {
                    return result;
                }
            }
        }
        catch (final ParallelException ex) {}
        return null;
    }
    
    public NormalPlane createPlane() {
        final Vector3f a = new Vector3f(this.coords[1]);
        a.sub((Tuple3f)this.coords[0]);
        final Vector3f b = new Vector3f(this.coords[2]);
        b.sub((Tuple3f)this.coords[0]);
        final Vector3f normal = new Vector3f();
        normal.cross(a, b);
        return new NormalPlane(this.coords[0], normal);
    }
    
    public boolean isInside(final List<List<NormalPlane>> shapes) {
        for (int j = 0; j < shapes.size(); ++j) {
            final List<NormalPlane> shape = shapes.get(j);
            Boolean[] firstOutside = null;
            Boolean[] beforeOutside = null;
            Vector3f before = null;
            for (int i = 0; i <= this.coords.length; ++i) {
                final Vector3f vec = (i == this.coords.length) ? this.coords[0] : this.coords[i];
                final Boolean[] outside = new Boolean[shape.size()];
                boolean inside = true;
                for (int k = 0; k < shape.size(); ++k) {
                    final Boolean front = shape.get(k).isInFront(vec);
                    if (!BooleanUtils.isFalse(front)) {
                        inside = false;
                    }
                    outside[k] = front;
                }
                if (inside) {
                    return true;
                }
                if (i > 0) {
                    for (int k = 0; k < shape.size(); ++k) {
                        if (isInside(shape, before, vec, beforeOutside[k], outside[k], k)) {
                            return true;
                        }
                    }
                    if (i < this.coords.length - 1 && i % 2 == 0) {
                        for (int k = 0; k < shape.size(); ++k) {
                            if (isInside(shape, this.coords[0], vec, firstOutside[k], outside[k], k)) {
                                return true;
                            }
                        }
                    }
                }
                else {
                    firstOutside = outside;
                }
                before = vec;
                beforeOutside = outside;
            }
        }
        return false;
    }
    
    public List<VectorFan> cut2d(final List<VectorFan> cutters, final EnumFacing.Axis one, final EnumFacing.Axis two, final boolean inverse, final boolean takeInner) {
        final List<VectorFan> temp = new ArrayList<VectorFan>();
        final List<VectorFan> next = new ArrayList<VectorFan>();
        temp.add(this);
        for (final VectorFan cutter : cutters) {
            for (final VectorFan fan2 : temp) {
                next.addAll(fan2.cut2d(cutter, one, two, inverse, takeInner));
            }
            temp.clear();
            temp.addAll(next);
            next.clear();
        }
        return temp;
    }
    
    public List<VectorFan> cut2d(final VectorFan cutter, final EnumFacing.Axis one, final EnumFacing.Axis two, final boolean inverse, final boolean takeInner) {
        final List<VectorFan> done = new ArrayList<VectorFan>();
        VectorFan toCut = this;
        Vector3f before = cutter.coords[0];
        final Ray2d ray = new Ray2d(one, two, 0.0, 0.0, 0.0, 0.0);
        for (int i = 1; i <= cutter.coords.length; ++i) {
            final boolean last = i == cutter.coords.length;
            final Vector3f vec = last ? cutter.coords[0] : cutter.coords[i];
            ray.originOne = RotationUtils.get(one, (Tuple3f)before);
            ray.originTwo = RotationUtils.get(two, (Tuple3f)before);
            ray.directionOne = RotationUtils.get(one, (Tuple3f)vec) - RotationUtils.get(one, (Tuple3f)before);
            ray.directionTwo = RotationUtils.get(two, (Tuple3f)vec) - RotationUtils.get(two, (Tuple3f)before);
            toCut = toCut.cut2d(ray, one, two, takeInner ? null : done, inverse);
            if (toCut == null) {
                return done;
            }
            before = vec;
        }
        if (takeInner) {
            done.add(toCut);
        }
        return done;
    }
    
    protected VectorFan cut2d(final Ray2d ray, final EnumFacing.Axis one, final EnumFacing.Axis two, final List<VectorFan> done, final boolean inverse) {
        boolean allTheSame = true;
        Boolean allValue = null;
        final Boolean[] cutted = new Boolean[this.coords.length];
        for (int i = 0; i < cutted.length; ++i) {
            cutted[i] = ray.isCoordinateToTheRight(RotationUtils.get(one, (Tuple3f)this.coords[i]), RotationUtils.get(two, (Tuple3f)this.coords[i]));
            if (inverse && cutted[i] != null) {
                cutted[i] = !cutted[i];
            }
            if (allTheSame) {
                if (i == 0) {
                    allValue = cutted[i];
                }
                else if (allValue == null) {
                    allValue = cutted[i];
                }
                else if (allValue != cutted[i] && cutted[i] != null) {
                    allTheSame = false;
                }
            }
        }
        if (allTheSame) {
            if (allValue == null) {
                return null;
            }
            if (allValue) {
                return this;
            }
            if (done != null) {
                done.add(this);
            }
            return null;
        }
        else {
            final float thirdAxisValue = RotationUtils.get(RotationUtils.getDifferentAxis(one, two), (Tuple3f)this.coords[0]);
            final List<Vector3f> left = new ArrayList<Vector3f>();
            final List<Vector3f> right = new ArrayList<Vector3f>();
            Boolean beforeCutted = cutted[cutted.length - 1];
            Vector3f beforeVec = this.coords[this.coords.length - 1];
            for (int j = 0; j < this.coords.length; ++j) {
                final Vector3f vec = this.coords[j];
                if (BooleanUtils.isTrue(cutted[j])) {
                    if (BooleanUtils.isFalse(beforeCutted)) {
                        final Vector3f intersection = ray.intersect(vec, beforeVec, thirdAxisValue);
                        left.add(intersection);
                        right.add(intersection);
                    }
                    right.add(vec);
                }
                else if (BooleanUtils.isFalse(cutted[j])) {
                    if (BooleanUtils.isTrue(beforeCutted)) {
                        final Vector3f intersection = ray.intersect(vec, beforeVec, thirdAxisValue);
                        left.add(intersection);
                        right.add(intersection);
                    }
                    left.add(vec);
                }
                else {
                    left.add(vec);
                    right.add(vec);
                }
                beforeCutted = cutted[j];
                beforeVec = vec;
            }
            if (left.size() >= 3 && done != null) {
                done.add(new VectorFan(left.toArray(new Vector3f[left.size()])));
            }
            if (right.size() < 3) {
                return null;
            }
            return new VectorFan(right.toArray(new Vector3f[right.size()]));
        }
    }
    
    public static boolean isInside(final List<NormalPlane> shape, final Vector3f before, final Vector3f vec, final Boolean beforeOutside, final Boolean outside, final int currentPlane) {
        if (BooleanUtils.isFalse(beforeOutside)) {
            if (outside == null) {
                if (isInside(shape, vec, currentPlane)) {
                    return true;
                }
            }
            else if (outside) {
                final Vector3f intersection = shape.get(currentPlane).intersect(before, vec);
                if (intersection != null && isInside(shape, intersection, currentPlane)) {
                    return true;
                }
            }
        }
        else if (BooleanUtils.isFalse(outside)) {
            if (beforeOutside == null) {
                if (isInside(shape, before, currentPlane)) {
                    return true;
                }
            }
            else if (beforeOutside) {
                final Vector3f intersection = shape.get(currentPlane).intersect(before, vec);
                if (intersection != null && isInside(shape, intersection, currentPlane)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isInside(final List<NormalPlane> shape, final Vector3f vec, final int toSkip) {
        for (int i = 0; i < shape.size(); ++i) {
            if (i != toSkip && !BooleanUtils.isFalse(shape.get(i).isInFront(vec))) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        return Arrays.toString(this.coords);
    }
    
    public static class ParallelException extends Exception
    {
    }
}
