// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.stream.StreamSupport;
import java.util.function.Function;
import java.util.Arrays;
import java.util.stream.Stream;
import java.util.Objects;
import java.util.List;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.Vec3d;
import java.util.Random;
import net.minecraft.util.math.AxisAlignedBB;

public class AABBUtils
{
    public static boolean almostEqual(final double a, final double b) {
        return a - b > -1.0E-4 && a - b < 1.0E-4;
    }
    
    public static boolean almostEquals(final double a, final double b, final double precision) {
        return a - b > -precision && a - b < precision;
    }
    
    public static Vec3d randomPosWithin(final AxisAlignedBB aabb, final Random rng) {
        final double x = aabb.field_72340_a + (aabb.field_72336_d - aabb.field_72340_a) * rng.nextDouble();
        final double y = aabb.field_72338_b + (aabb.field_72337_e - aabb.field_72338_b) * rng.nextDouble();
        final double z = aabb.field_72339_c + (aabb.field_72334_f - aabb.field_72339_c) * rng.nextDouble();
        return new Vec3d(x, y, z);
    }
    
    public static AxisAlignedBB rotate(final AxisAlignedBB aabb, final Rotation rotationIn) {
        switch (rotationIn) {
            default: {
                return aabb;
            }
            case CLOCKWISE_90: {
                return new AxisAlignedBB(-aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, -aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f);
            }
            case CLOCKWISE_180: {
                return new AxisAlignedBB(-aabb.field_72340_a, aabb.field_72338_b, -aabb.field_72339_c, -aabb.field_72336_d, aabb.field_72337_e, -aabb.field_72334_f);
            }
            case COUNTERCLOCKWISE_90: {
                return new AxisAlignedBB(aabb.field_72340_a, aabb.field_72338_b, -aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, -aabb.field_72334_f);
            }
        }
    }
    
    public static AxisAlignedBB normalize(final AxisAlignedBB aabb) {
        return aabb.func_72317_d(-aabb.field_72340_a, -aabb.field_72338_b, -aabb.field_72339_c);
    }
    
    public static AxisAlignedBB partial(final AxisAlignedBB prev, final AxisAlignedBB cur, final float partialTicks) {
        final double x1 = prev.field_72340_a + (cur.field_72340_a - prev.field_72340_a) * partialTicks;
        final double y1 = prev.field_72338_b + (cur.field_72338_b - prev.field_72338_b) * partialTicks;
        final double z1 = prev.field_72339_c + (cur.field_72339_c - prev.field_72339_c) * partialTicks;
        final double x2 = prev.field_72336_d + (cur.field_72336_d - prev.field_72336_d) * partialTicks;
        final double y2 = prev.field_72337_e + (cur.field_72337_e - prev.field_72337_e) * partialTicks;
        final double z2 = prev.field_72334_f + (cur.field_72334_f - prev.field_72334_f) * partialTicks;
        return new AxisAlignedBB(x1, y1, z1, x2, y2, z2);
    }
    
    public static AxisAlignedBB extrudeGravity(final AxisAlignedBB aabb, final float ySpeed) {
        final float ay = Math.abs(ySpeed);
        return aabb.func_72314_b(-ay * (aabb.field_72336_d - aabb.field_72340_a) / 2.0, ay * (aabb.field_72337_e - aabb.field_72338_b) / 2.0, -ay * (aabb.field_72334_f - aabb.field_72339_c) / 2.0).func_72317_d(0.0, -ySpeed * (aabb.field_72337_e - aabb.field_72338_b) / 2.0, 0.0);
    }
    
    public static void cut(final AxisAlignedBB box, final AxisAlignedBB knife, final List<AxisAlignedBB> intoList) {
        if (!box.func_72326_a(knife)) {
            intoList.add(box);
            return;
        }
        final AxisAlignedBB inter = box.func_191500_a(knife);
        if (!almostEqual(box.field_72338_b, inter.field_72338_b)) {
            intoList.add(new AxisAlignedBB(box.field_72340_a, box.field_72338_b, box.field_72339_c, box.field_72336_d, inter.field_72338_b, box.field_72334_f));
        }
        if (!almostEqual(box.field_72337_e, inter.field_72337_e)) {
            intoList.add(new AxisAlignedBB(box.field_72340_a, inter.field_72337_e, box.field_72339_c, box.field_72336_d, box.field_72337_e, box.field_72334_f));
        }
        boolean ea1;
        if (ea1 = !almostEqual(box.field_72336_d, inter.field_72336_d)) {
            intoList.add(new AxisAlignedBB(inter.field_72336_d, inter.field_72338_b, box.field_72339_c, box.field_72336_d, inter.field_72337_e, inter.field_72334_f));
        }
        boolean ea2;
        if (ea2 = !almostEqual(box.field_72334_f, inter.field_72334_f)) {
            intoList.add(new AxisAlignedBB(box.field_72340_a, inter.field_72338_b, inter.field_72334_f, inter.field_72336_d, inter.field_72337_e, box.field_72334_f));
        }
        if (ea1 && ea2) {
            intoList.add(new AxisAlignedBB(inter.field_72336_d, inter.field_72338_b, inter.field_72334_f, box.field_72336_d, inter.field_72337_e, box.field_72334_f));
        }
        if (ea1 = !almostEqual(box.field_72339_c, inter.field_72339_c)) {
            intoList.add(new AxisAlignedBB(inter.field_72340_a, inter.field_72338_b, box.field_72339_c, inter.field_72336_d, inter.field_72337_e, inter.field_72339_c));
        }
        if (ea2 = !almostEqual(box.field_72340_a, inter.field_72340_a)) {
            intoList.add(new AxisAlignedBB(box.field_72340_a, inter.field_72338_b, inter.field_72339_c, inter.field_72340_a, inter.field_72337_e, inter.field_72334_f));
        }
        if (ea1 || ea2) {
            intoList.add(new AxisAlignedBB(box.field_72340_a, inter.field_72338_b, box.field_72339_c, inter.field_72340_a, inter.field_72337_e, inter.field_72339_c));
        }
    }
    
    public static Vec3d getCenter(final AxisAlignedBB aabb) {
        return new Vec3d(aabb.field_72340_a + (aabb.field_72336_d - aabb.field_72340_a) * 0.5, aabb.field_72338_b + (aabb.field_72337_e - aabb.field_72338_b) * 0.5, aabb.field_72339_c + (aabb.field_72334_f - aabb.field_72339_c) * 0.5);
    }
    
    public static class Line implements ILinable
    {
        public static final double SPATIAL_PRECISION = 1.0E-5;
        public final Vec3d a;
        public final Vec3d b;
        
        public Line(final Vec3d a, final Vec3d b) {
            this.a = a;
            this.b = b;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Line line = (Line)o;
            return (almostEquals(this.a, line.a, 1.0E-5) && almostEquals(this.b, line.b, 1.0E-5)) || (almostEquals(this.a, line.b, 1.0E-5) && almostEquals(this.b, line.a, 1.0E-5));
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }
        
        @Override
        public String toString() {
            return "Line{start=" + this.a + ", end=" + this.b + '}';
        }
        
        public static boolean almostEquals(final Vec3d a, final Vec3d b, final double precision) {
            return AABBUtils.almostEquals(a.field_72450_a, b.field_72450_a, precision) && AABBUtils.almostEquals(a.field_72448_b, b.field_72448_b, precision) && AABBUtils.almostEquals(a.field_72449_c, b.field_72449_c, precision);
        }
        
        public Line offset(final double x, final double y, final double z) {
            return new Line(this.a.func_72441_c(x, y, z), this.b.func_72441_c(x, y, z));
        }
        
        public Vec3d center() {
            return new Vec3d((this.a.field_72450_a + this.b.field_72450_a) / 2.0, (this.a.field_72448_b + this.b.field_72448_b) / 2.0, (this.a.field_72449_c + this.b.field_72449_c) / 2.0);
        }
        
        public Line expandFrom(final Vec3d center, final double expand) {
            final Vec3d newA = this.a.func_178788_d(center).func_72432_b().func_186678_a(expand);
            final Vec3d newB = this.b.func_178788_d(center).func_72432_b().func_186678_a(expand);
            return new Line(this.a.func_178787_e(newA), this.b.func_178787_e(newB));
        }
        
        public static Stream<Line> of(final AxisAlignedBB aabb) {
            final Stream.Builder<Line> lines = Stream.builder();
            final Vec3d p1 = new Vec3d(aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c);
            final Vec3d p2 = new Vec3d(aabb.field_72340_a, aabb.field_72338_b, aabb.field_72334_f);
            final Vec3d p3 = new Vec3d(aabb.field_72340_a, aabb.field_72337_e, aabb.field_72339_c);
            final Vec3d p4 = new Vec3d(aabb.field_72340_a, aabb.field_72337_e, aabb.field_72334_f);
            final Vec3d p5 = new Vec3d(aabb.field_72336_d, aabb.field_72338_b, aabb.field_72339_c);
            final Vec3d p6 = new Vec3d(aabb.field_72336_d, aabb.field_72338_b, aabb.field_72334_f);
            final Vec3d p7 = new Vec3d(aabb.field_72336_d, aabb.field_72337_e, aabb.field_72339_c);
            final Vec3d p8 = new Vec3d(aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f);
            lines.add(new Line(p1, p2));
            lines.add(new Line(p1, p3));
            lines.add(new Line(p1, p5));
            lines.add(new Line(p2, p4));
            lines.add(new Line(p2, p6));
            lines.add(new Line(p3, p4));
            lines.add(new Line(p3, p7));
            lines.add(new Line(p5, p6));
            lines.add(new Line(p5, p7));
            lines.add(new Line(p8, p4));
            lines.add(new Line(p8, p6));
            lines.add(new Line(p8, p7));
            return lines.build();
        }
        
        public static List<Line> of(final AxisAlignedBB... aabbs) {
            return of(Arrays.asList(aabbs));
        }
        
        public static <T> List<Line> of(final Function<T, AxisAlignedBB> aabb, final T... aabbs) {
            return of(aabb, Arrays.asList(aabbs));
        }
        
        public static <T> List<Line> of(final Function<T, AxisAlignedBB> aabb, final Iterable<T> aabbs) {
            return dedupe(StreamSupport.stream(aabbs.spliterator(), false).map((Function<? super T, ?>)aabb).flatMap((Function<? super Object, ? extends Stream<? extends Line>>)Line::of));
        }
        
        public static List<Line> of(final Iterable<AxisAlignedBB> aabbs) {
            return dedupe(StreamSupport.stream(aabbs.spliterator(), false).flatMap((Function<? super AxisAlignedBB, ? extends Stream<? extends Line>>)Line::of));
        }
        
        public static List<Line> dedupe(final Iterable<Line> aabbs) {
            return dedupe(StreamSupport.stream(aabbs.spliterator(), false));
        }
        
        public static List<Line> dedupe(final Stream<Line> aabbs) {
            final List<Line> lines = new ArrayList<Line>();
            final List<Line> dna = new ArrayList<Line>();
            StreamSupport.stream(aabbs.spliterator(), false).filter(ln -> !dna.contains(ln)).forEach(ln -> {
                if (!lines.contains(ln)) {
                    lines.add(ln);
                }
                else {
                    dna.add(ln);
                    lines.remove(ln);
                }
                return;
            });
            return lines;
        }
        
        public static List<Line> grow(List<Line> lines, final double expand) {
            final Vec3d center = getCenter(lines);
            lines = new ArrayList<Line>(lines);
            for (int i = 0; i < lines.size(); ++i) {
                final Line origin = lines.get(i);
                lines.set(i, origin.expandFrom(center, expand));
            }
            return lines;
        }
        
        public static Vec3d getCenter(final List<Line> lines) {
            if (lines.isEmpty()) {
                return null;
            }
            double x = 0.0;
            double y = 0.0;
            double z = 0.0;
            for (final Line ln : lines) {
                final Vec3d c = ln.center();
                x += c.field_72450_a;
                y += c.field_72448_b;
                z += c.field_72449_c;
            }
            return new Vec3d(x / lines.size(), y / lines.size(), z / lines.size());
        }
        
        @Override
        public List<Line> asLines() {
            return Collections.singletonList(this);
        }
        
        @SideOnly(Side.CLIENT)
        public static class LineRenderer
        {
            @SideOnly(Side.CLIENT)
            public static void drawBoundingBox(final Stream<Line> lines, final float red, final float green, final float blue, final float alpha) {
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder bufferbuilder = tessellator.func_178180_c();
                bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
                drawBoundingBox(bufferbuilder, lines, red, green, blue, alpha);
                tessellator.func_78381_a();
            }
            
            @SideOnly(Side.CLIENT)
            public static void drawBoundingBox(final BufferBuilder buffer, final Stream<Line> lines, final float red, final float green, final float blue, final float alpha) {
                lines.forEach(ln -> {
                    buffer.func_181662_b(ln.a.field_72450_a, ln.a.field_72448_b, ln.a.field_72449_c).func_181666_a(red, green, blue, 0.0f).func_181675_d();
                    buffer.func_181662_b(ln.a.field_72450_a, ln.a.field_72448_b, ln.a.field_72449_c).func_181666_a(red, green, blue, alpha).func_181675_d();
                    buffer.func_181662_b(ln.b.field_72450_a, ln.b.field_72448_b, ln.b.field_72449_c).func_181666_a(red, green, blue, alpha).func_181675_d();
                });
            }
        }
    }
    
    public interface ILinable
    {
        List<Line> asLines();
    }
}
