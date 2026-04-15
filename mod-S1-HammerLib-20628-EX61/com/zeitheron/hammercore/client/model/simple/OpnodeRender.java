// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.simple;

import net.minecraft.client.Minecraft;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import java.util.List;
import com.zeitheron.hammercore.client.render.vertex.SimpleBlockRendering;

public class OpnodeRender
{
    public static void renderOpnodes(final SimpleBlockRendering sbr, final List<int[]> nodes, final int bright, final boolean newTessellation) {
        if (newTessellation) {
            sbr.begin();
        }
        for (final int[] node : nodes) {
            renderOpnode(sbr, node, bright, false);
        }
        if (newTessellation) {
            sbr.end();
        }
    }
    
    public static void renderOpnode(final SimpleBlockRendering sbr, final int[] opnode, final int bright, final boolean newTessellation) {
        if (newTessellation) {
            sbr.begin();
        }
        sbr.setBrightness(bright);
        for (int i = 0; i < opnode.length; ++i) {
            final int code = opnode[i];
            if (code == 0) {
                ++i;
                final EnumFacing f = EnumFacing.field_82609_l[opnode[i]];
                sbr.disableFace(f);
            }
            else if (code == 1) {
                ++i;
                final EnumFacing f = EnumFacing.field_82609_l[opnode[i]];
                sbr.enableFace(f);
            }
            else if (code == 2) {
                ++i;
                final int r = opnode[i];
                ++i;
                final int g = opnode[i];
                ++i;
                final int b = opnode[i];
                ++i;
                final int a = opnode[i];
                Arrays.fill(sbr.rgb, r >> 16 | g >> 8 | b);
                sbr.rb.renderAlpha = a / 255.0f;
            }
            else if (code == 3) {
                final double m1 = SimpleModelParser.getDouble(opnode, i + 1);
                final double m2 = SimpleModelParser.getDouble(opnode, i + 3);
                final double m3 = SimpleModelParser.getDouble(opnode, i + 5);
                final double m4 = SimpleModelParser.getDouble(opnode, i + 7);
                final double m5 = SimpleModelParser.getDouble(opnode, i + 9);
                final double m6 = SimpleModelParser.getDouble(opnode, i + 11);
                sbr.setRenderBounds(m1, m2, m3, m4, m5, m6);
                i += 12;
            }
            else if (code == 6) {
                sbr.enableFaces();
            }
            else if (code == 5) {
                sbr.disableFaces();
            }
            else if (code == 4) {
                sbr.drawBlock(0.0, 0.0, 0.0);
            }
            else if (code == 8) {
                i = ++i + opnode[i];
            }
            else if (code == 7) {
                ++i;
                final int len = opnode[i];
                ++i;
                final int face = opnode[i];
                ++i;
                final byte[] buf = new byte[len];
                for (int j = 0; j < len; ++j) {
                    buf[j] = (byte)opnode[i + j];
                }
                i += len - 1;
                sbr.setSpriteForSide(EnumFacing.field_82609_l[face], Minecraft.func_71410_x().func_147117_R().func_110572_b(new String(buf)));
            }
        }
        if (newTessellation) {
            sbr.end();
        }
        Arrays.fill(sbr.rgb, 16777215);
        sbr.rb.renderAlpha = 1.0f;
    }
}
