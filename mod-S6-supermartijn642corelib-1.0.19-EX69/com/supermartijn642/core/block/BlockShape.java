// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.block;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;

public class BlockShape
{
    private final List<AxisAlignedBB> boxes;
    private final AxisAlignedBB simplified;
    
    public static BlockShape create(final AxisAlignedBB box) {
        return new BlockShape(box);
    }
    
    public static BlockShape create(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        return create(new AxisAlignedBB(x1, y1, z1, x2, y2, z2));
    }
    
    public static BlockShape createBlockShape(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        return create(new AxisAlignedBB(x1 / 16.0, y1 / 16.0, z1 / 16.0, x2 / 16.0, y2 / 16.0, z2 / 16.0));
    }
    
    public static BlockShape or(final BlockShape shape, final BlockShape... shapes) {
        final LinkedList<AxisAlignedBB> boxes = new LinkedList<AxisAlignedBB>(shape.boxes);
        Arrays.stream(shapes).forEach(box -> boxes.addAll(box.boxes));
        return new BlockShape(boxes);
    }
    
    public static BlockShape fullCube() {
        return new BlockShape(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    public static BlockShape empty() {
        return new BlockShape();
    }
    
    public static boolean intersects(final BlockShape shape1, final BlockShape shape2) {
        return shape1.intersects(shape2);
    }
    
    public BlockShape(List<AxisAlignedBB> shapes) {
        if (shapes == null) {
            shapes = Collections.emptyList();
        }
        final List<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>(shapes.size());
    Label_0352:
        for (int i = 0; i < shapes.size(); ++i) {
            final AxisAlignedBB shape1 = shapes.get(i);
            if (shape1.field_72336_d - shape1.field_72340_a != 0.0 && shape1.field_72337_e - shape1.field_72338_b != 0.0) {
                if (shape1.field_72334_f - shape1.field_72339_c != 0.0) {
                    for (final AxisAlignedBB shape2 : boxes) {
                        if (shape1.field_72340_a >= shape2.field_72340_a && shape1.field_72338_b >= shape2.field_72338_b && shape1.field_72339_c >= shape2.field_72339_c && shape1.field_72336_d <= shape2.field_72336_d && shape1.field_72337_e <= shape2.field_72337_e && shape1.field_72334_f <= shape2.field_72334_f) {
                            continue Label_0352;
                        }
                    }
                    for (int j = i + 1; j < shapes.size(); ++j) {
                        final AxisAlignedBB shape2 = shapes.get(j);
                        if (shape1.field_72340_a >= shape2.field_72340_a && shape1.field_72338_b >= shape2.field_72338_b && shape1.field_72339_c >= shape2.field_72339_c && shape1.field_72336_d <= shape2.field_72336_d && shape1.field_72337_e <= shape2.field_72337_e && shape1.field_72334_f <= shape2.field_72334_f) {
                            continue Label_0352;
                        }
                    }
                    boxes.add(shape1);
                }
            }
        }
        this.boxes = Collections.unmodifiableList((List<? extends AxisAlignedBB>)boxes);
        if (this.boxes.isEmpty()) {
            this.simplified = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }
        else {
            double minX = 2.147483647E9;
            double minY = 2.147483647E9;
            double minZ = 2.147483647E9;
            double maxX = -2.147483648E9;
            double maxY = -2.147483648E9;
            double maxZ = -2.147483648E9;
            for (final AxisAlignedBB box : this.boxes) {
                if (box.field_72340_a < minX) {
                    minX = box.field_72340_a;
                }
                if (box.field_72338_b < minY) {
                    minY = box.field_72338_b;
                }
                if (box.field_72339_c < minZ) {
                    minZ = box.field_72339_c;
                }
                if (box.field_72336_d > maxX) {
                    maxX = box.field_72336_d;
                }
                if (box.field_72337_e > maxY) {
                    maxY = box.field_72337_e;
                }
                if (box.field_72334_f > maxZ) {
                    maxZ = box.field_72334_f;
                }
            }
            this.simplified = new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ);
        }
    }
    
    public BlockShape(final AxisAlignedBB shape) {
        this(Collections.singletonList(shape));
    }
    
    public BlockShape() {
        this((List<AxisAlignedBB>)null);
    }
    
    public List<AxisAlignedBB> toBoxes() {
        return this.boxes;
    }
    
    public void forEachBox(final Consumer<AxisAlignedBB> action) {
        this.boxes.forEach(action);
    }
    
    public void forEachEdge(final LineConsumer action) {
        this.forEachBox(box -> {
            action.apply(box.field_72340_a, box.field_72338_b, box.field_72339_c, box.field_72336_d, box.field_72338_b, box.field_72339_c);
            action.apply(box.field_72336_d, box.field_72338_b, box.field_72339_c, box.field_72336_d, box.field_72338_b, box.field_72334_f);
            action.apply(box.field_72336_d, box.field_72338_b, box.field_72334_f, box.field_72340_a, box.field_72338_b, box.field_72334_f);
            action.apply(box.field_72340_a, box.field_72338_b, box.field_72334_f, box.field_72340_a, box.field_72338_b, box.field_72339_c);
            action.apply(box.field_72340_a, box.field_72337_e, box.field_72339_c, box.field_72336_d, box.field_72337_e, box.field_72339_c);
            action.apply(box.field_72336_d, box.field_72337_e, box.field_72339_c, box.field_72336_d, box.field_72337_e, box.field_72334_f);
            action.apply(box.field_72336_d, box.field_72337_e, box.field_72334_f, box.field_72340_a, box.field_72337_e, box.field_72334_f);
            action.apply(box.field_72340_a, box.field_72337_e, box.field_72334_f, box.field_72340_a, box.field_72337_e, box.field_72339_c);
            action.apply(box.field_72340_a, box.field_72338_b, box.field_72339_c, box.field_72340_a, box.field_72337_e, box.field_72339_c);
            action.apply(box.field_72336_d, box.field_72338_b, box.field_72339_c, box.field_72336_d, box.field_72337_e, box.field_72339_c);
            action.apply(box.field_72336_d, box.field_72338_b, box.field_72334_f, box.field_72336_d, box.field_72337_e, box.field_72334_f);
            action.apply(box.field_72340_a, box.field_72338_b, box.field_72334_f, box.field_72340_a, box.field_72337_e, box.field_72334_f);
        });
    }
    
    public void forEachCorner(final PointConsumer action) {
        this.forEachBox(box -> {
            action.apply(box.field_72340_a, box.field_72338_b, box.field_72339_c);
            action.apply(box.field_72336_d, box.field_72338_b, box.field_72339_c);
            action.apply(box.field_72340_a, box.field_72338_b, box.field_72334_f);
            action.apply(box.field_72336_d, box.field_72338_b, box.field_72334_f);
            action.apply(box.field_72340_a, box.field_72337_e, box.field_72339_c);
            action.apply(box.field_72336_d, box.field_72337_e, box.field_72339_c);
            action.apply(box.field_72340_a, box.field_72337_e, box.field_72334_f);
            action.apply(box.field_72336_d, box.field_72337_e, box.field_72334_f);
        });
    }
    
    public AxisAlignedBB simplify() {
        return this.simplified;
    }
    
    public double getStart(final EnumFacing.Axis axis) {
        return (axis == EnumFacing.Axis.X) ? this.minX() : ((axis == EnumFacing.Axis.Y) ? this.minY() : ((axis == EnumFacing.Axis.Z) ? this.minZ() : 0.0));
    }
    
    public double getEnd(final EnumFacing.Axis axis) {
        return (axis == EnumFacing.Axis.X) ? this.minX() : ((axis == EnumFacing.Axis.Y) ? this.minY() : ((axis == EnumFacing.Axis.Z) ? this.minZ() : 0.0));
    }
    
    public double minX() {
        return this.simplified.field_72340_a;
    }
    
    public double minY() {
        return this.simplified.field_72338_b;
    }
    
    public double minZ() {
        return this.simplified.field_72339_c;
    }
    
    public double maxX() {
        return this.simplified.field_72336_d;
    }
    
    public double maxY() {
        return this.simplified.field_72337_e;
    }
    
    public double maxZ() {
        return this.simplified.field_72334_f;
    }
    
    public boolean isEmpty() {
        return this.boxes.isEmpty();
    }
    
    public BlockShape offset(final double x, final double y, final double z) {
        return this.transformBoxes(box -> box.func_72317_d(x, y, z));
    }
    
    public BlockShape offset(final BlockPos pos) {
        return this.transformBoxes(box -> box.func_186670_a(pos));
    }
    
    public BlockShape offset(final EnumFacing facing) {
        return this.offset(facing.func_82601_c(), facing.func_96559_d(), facing.func_82599_e());
    }
    
    public boolean intersects(final BlockShape shape) {
        return !this.isEmpty() && !shape.isEmpty() && this.maxX() > shape.minX() && this.minX() < shape.maxX() && this.maxY() > shape.minY() && this.minY() < shape.maxY() && this.maxZ() > shape.minZ() && this.minZ() < shape.maxZ();
    }
    
    public BlockShape grow(final double amount) {
        return this.transformBoxes(box -> box.func_186662_g(amount));
    }
    
    public BlockShape shrink(final double amount) {
        return this.transformBoxes(box -> box.func_186664_h(amount));
    }
    
    public BlockShape flip(final EnumFacing.Axis axis) {
        return this.transformBoxes(box -> {
            new AxisAlignedBB((axis == EnumFacing.Axis.X) ? (1.0 - box.field_72340_a) : box.field_72340_a, (axis == EnumFacing.Axis.Y) ? (1.0 - box.field_72338_b) : box.field_72338_b, (axis == EnumFacing.Axis.Z) ? (1.0 - box.field_72339_c) : box.field_72339_c, (axis == EnumFacing.Axis.X) ? (1.0 - box.field_72336_d) : box.field_72336_d, (axis == EnumFacing.Axis.Y) ? (1.0 - box.field_72337_e) : box.field_72337_e, (axis == EnumFacing.Axis.Z) ? (1.0 - box.field_72334_f) : box.field_72334_f);
            return;
        });
    }
    
    public BlockShape rotate(final EnumFacing.Axis axis) {
        if (axis == null) {
            throw new IllegalArgumentException("axis must not be null!");
        }
        if (axis == EnumFacing.Axis.X) {
            return this.transformBoxes(box -> new AxisAlignedBB(box.field_72340_a, box.field_72339_c, -box.field_72338_b + 1.0, box.field_72336_d, box.field_72334_f, -box.field_72337_e + 1.0));
        }
        if (axis == EnumFacing.Axis.Y) {
            return this.transformBoxes(box -> new AxisAlignedBB(-box.field_72339_c + 1.0, box.field_72338_b, box.field_72340_a, -box.field_72334_f + 1.0, box.field_72337_e, box.field_72336_d));
        }
        if (axis == EnumFacing.Axis.Z) {
            return this.transformBoxes(box -> new AxisAlignedBB(box.field_72338_b, -box.field_72340_a + 1.0, box.field_72339_c, box.field_72337_e, -box.field_72336_d + 1.0, box.field_72334_f));
        }
        return null;
    }
    
    private BlockShape transformBoxes(final Function<AxisAlignedBB, AxisAlignedBB> transformer) {
        return new BlockShape((List<AxisAlignedBB>)this.toBoxes().stream().map((Function<? super Object, ?>)transformer::apply).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public interface PointConsumer
    {
        void apply(final double p0, final double p1, final double p2);
    }
    
    public interface LineConsumer
    {
        void apply(final double p0, final double p1, final double p2, final double p3, final double p4, final double p5);
    }
}
