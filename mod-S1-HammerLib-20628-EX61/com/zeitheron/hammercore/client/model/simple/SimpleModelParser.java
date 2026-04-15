// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.simple;

import java.util.List;
import com.zeitheron.hammercore.utils.math.ExpressionEvaluator;
import com.zeitheron.hammercore.utils.math.functions.ExpressionFunction;
import net.minecraft.util.EnumFacing;
import org.apache.commons.lang3.ArrayUtils;
import com.zeitheron.hammercore.utils.NPEUtils;
import java.util.Arrays;
import java.util.ArrayList;
import com.zeitheron.hammercore.utils.UnmodifiableList;
import java.nio.ByteBuffer;

public class SimpleModelParser
{
    public static final ThreadLocal<ByteBuffer> buf;
    
    public static UnmodifiableList<int[]> toOpcodes(String model) {
        int[] node = null;
        final List<int[]> nodes = new ArrayList<int[]>();
        model = model.replaceAll("\r", "");
        final String[] split;
        final String[] lines = split = model.split("\n");
        for (final String s : split) {
            if (s.equals("{")) {
                if (node != null) {
                    throw new RuntimeException("unterminated node " + Arrays.toString(node));
                }
                node = new int[0];
            }
            else if (s.equals("}")) {
                NPEUtils.checkNotNull(node, "node");
                nodes.add(node);
                node = null;
            }
            else if (s.startsWith("name ")) {
                NPEUtils.checkNotNull(node, "node");
                final String name = s.substring(5);
                final byte[] bt = name.getBytes();
                final int[] ir = new int[bt.length + 2];
                ir[0] = 8;
                ir[1] = bt.length;
                for (int i = 0; i < bt.length; ++i) {
                    ir[i + 2] = bt[i];
                }
                node = ArrayUtils.addAll(node, ir);
            }
            else if (s.startsWith("texture ")) {
                NPEUtils.checkNotNull(node, "node");
                final String dir = s.substring(8, 10);
                int op = 0;
                if (dir.equals("x-")) {
                    op = EnumFacing.WEST.ordinal();
                }
                else if (dir.equals("x+")) {
                    op = EnumFacing.EAST.ordinal();
                }
                else if (dir.equals("y-")) {
                    op = EnumFacing.DOWN.ordinal();
                }
                else if (dir.equals("y+")) {
                    op = EnumFacing.UP.ordinal();
                }
                else if (dir.equals("z-")) {
                    op = EnumFacing.NORTH.ordinal();
                }
                else if (dir.equals("z+")) {
                    op = EnumFacing.SOUTH.ordinal();
                }
                else {
                    NPEUtils.checkNotNull((Object)null, "unknown orientation: " + dir);
                }
                final byte[] bt2 = s.substring(11).getBytes();
                final int[] ir2 = new int[bt2.length + 3];
                ir2[0] = 7;
                ir2[1] = bt2.length;
                ir2[2] = op;
                for (int j = 0; j < bt2.length; ++j) {
                    ir2[j + 3] = bt2[j];
                }
                node = ArrayUtils.addAll(node, ir2);
            }
            else if (s.startsWith("textures ")) {
                NPEUtils.checkNotNull(node, "node");
                for (final EnumFacing face : EnumFacing.field_82609_l) {
                    final byte[] bt3 = s.substring(9).getBytes();
                    final int[] ir3 = new int[bt3.length + 3];
                    ir3[0] = 7;
                    ir3[1] = bt3.length;
                    ir3[2] = face.ordinal();
                    for (int k = 0; k < bt3.length; ++k) {
                        ir3[k + 3] = bt3[k];
                    }
                    node = ArrayUtils.addAll(node, ir3);
                }
            }
            else if (s.startsWith("disable face ")) {
                NPEUtils.checkNotNull(node, "node");
                final String dir = s.substring(13, 15);
                int op = 0;
                if (dir.equals("x-")) {
                    op = EnumFacing.WEST.ordinal();
                }
                else if (dir.equals("x+")) {
                    op = EnumFacing.EAST.ordinal();
                }
                else if (dir.equals("y-")) {
                    op = EnumFacing.DOWN.ordinal();
                }
                else if (dir.equals("y+")) {
                    op = EnumFacing.UP.ordinal();
                }
                else if (dir.equals("z-")) {
                    op = EnumFacing.NORTH.ordinal();
                }
                else if (dir.equals("z+")) {
                    op = EnumFacing.SOUTH.ordinal();
                }
                else {
                    NPEUtils.checkNotNull((Object)null, "unknown orientation: " + dir);
                }
                node = ArrayUtils.addAll(node, new int[] { 0, op });
            }
            else if (s.equals("disable faces")) {
                NPEUtils.checkNotNull(node, "node");
                node = ArrayUtils.add(node, 5);
            }
            else if (s.startsWith("enable face ")) {
                NPEUtils.checkNotNull(node, "node");
                final String dir = s.substring(12, 14);
                int op = 0;
                if (dir.equals("x-")) {
                    op = EnumFacing.WEST.ordinal();
                }
                else if (dir.equals("x+")) {
                    op = EnumFacing.EAST.ordinal();
                }
                else if (dir.equals("y-")) {
                    op = EnumFacing.DOWN.ordinal();
                }
                else if (dir.equals("y+")) {
                    op = EnumFacing.UP.ordinal();
                }
                else if (dir.equals("z-")) {
                    op = EnumFacing.NORTH.ordinal();
                }
                else if (dir.equals("z+")) {
                    op = EnumFacing.SOUTH.ordinal();
                }
                else {
                    NPEUtils.checkNotNull((Object)null, "unknown orientation: " + dir);
                }
                node = ArrayUtils.addAll(node, new int[] { 1, op });
            }
            else if (s.equals("enable faces")) {
                NPEUtils.checkNotNull(node, "node");
                node = ArrayUtils.add(node, 6);
            }
            else if (s.startsWith("color ")) {
                NPEUtils.checkNotNull(node, "node");
                final String[] c = s.substring(6).split(" ");
                node = ArrayUtils.addAll(node, new int[] { 2, Integer.parseInt(c[0]), Integer.parseInt(c[1]), Integer.parseInt(c[2]), (c.length == 3) ? 255 : Integer.parseInt(c[3]) });
            }
            else if (s.startsWith("bounds ")) {
                NPEUtils.checkNotNull(node, "node");
                final String[] bds = s.substring(7).split(" ");
                node = ArrayUtils.add(node, 3);
                node = addDouble(node, ExpressionEvaluator.evaluateDouble(bds[0], new ExpressionFunction[0]));
                node = addDouble(node, ExpressionEvaluator.evaluateDouble(bds[1], new ExpressionFunction[0]));
                node = addDouble(node, ExpressionEvaluator.evaluateDouble(bds[2], new ExpressionFunction[0]));
                node = addDouble(node, ExpressionEvaluator.evaluateDouble(bds[3], new ExpressionFunction[0]));
                node = addDouble(node, ExpressionEvaluator.evaluateDouble(bds[4], new ExpressionFunction[0]));
                node = addDouble(node, ExpressionEvaluator.evaluateDouble(bds[5], new ExpressionFunction[0]));
            }
            else if (s.equals("draw")) {
                NPEUtils.checkNotNull(node, "node");
                node = ArrayUtils.addAll(node, new int[] { 4 });
            }
        }
        return new UnmodifiableList<int[]>(nodes);
    }
    
    public static int[] addDouble(final int[] array, final double d) {
        final ByteBuffer b = SimpleModelParser.buf.get();
        b.position(0);
        b.putDouble(d);
        b.position(0);
        final int int1 = b.getInt();
        final int int2 = b.getInt();
        return ArrayUtils.addAll(array, new int[] { int1, int2 });
    }
    
    public static double getDouble(final int[] array, final int pos) {
        final ByteBuffer b = SimpleModelParser.buf.get();
        b.position(0);
        b.putInt(array[pos]);
        b.putInt(array[pos + 1]);
        b.position(0);
        return b.getDouble();
    }
    
    static {
        buf = ThreadLocal.withInitial(() -> ByteBuffer.allocate(8));
    }
}
