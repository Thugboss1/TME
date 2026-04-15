// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.simple;

public class Opnode
{
    public static void verify(final int[] opnode) {
        for (int i = 0; i < opnode.length; ++i) {
            final int code = opnode[i];
            if (code == 0) {
                ++i;
                final int face = opnode[i];
                final String sface = ((face < 2) ? "y" : ((face < 4) ? "z" : "x")) + ((face % 2 == 0) ? "-" : "+");
            }
            else if (code == 1) {
                ++i;
                final int face = opnode[i];
                final String sface = ((face < 2) ? "y" : ((face < 4) ? "z" : "x")) + ((face % 2 == 0) ? "-" : "+");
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
            }
            else if (code == 3) {
                final double m1 = SimpleModelParser.getDouble(opnode, i + 1);
                final double m2 = SimpleModelParser.getDouble(opnode, i + 3);
                final double m3 = SimpleModelParser.getDouble(opnode, i + 5);
                final double m4 = SimpleModelParser.getDouble(opnode, i + 7);
                final double m5 = SimpleModelParser.getDouble(opnode, i + 9);
                final double m6 = SimpleModelParser.getDouble(opnode, i + 11);
                i += 12;
            }
            else if (code != 6) {
                if (code != 5) {
                    if (code != 4) {
                        if (code == 8) {
                            i = ++i + opnode[i];
                        }
                        else if (code == 7) {
                            i = ++i + (opnode[i] + 1);
                        }
                    }
                }
            }
        }
    }
    
    public static String stringify(final int[] opnode) {
        String s = "{\n";
        for (int i = 0; i < opnode.length; ++i) {
            final int code = opnode[i];
            if (code == 0) {
                ++i;
                final int face = opnode[i];
                final String sface = ((face < 2) ? "y" : ((face < 4) ? "z" : "x")) + ((face % 2 == 0) ? "-" : "+");
                s = s + "disable face " + sface + "\n";
            }
            else if (code == 1) {
                ++i;
                final int face = opnode[i];
                final String sface = ((face < 2) ? "y" : ((face < 4) ? "z" : "x")) + ((face % 2 == 0) ? "-" : "+");
                s = s + "enable face " + sface + "\n";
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
                s = s + "color " + r + " " + g + " " + b + ((a != 255) ? (" " + a) : "") + "\n";
            }
            else if (code == 3) {
                final double m1 = SimpleModelParser.getDouble(opnode, i + 1);
                final double m2 = SimpleModelParser.getDouble(opnode, i + 3);
                final double m3 = SimpleModelParser.getDouble(opnode, i + 5);
                final double m4 = SimpleModelParser.getDouble(opnode, i + 7);
                final double m5 = SimpleModelParser.getDouble(opnode, i + 9);
                final double m6 = SimpleModelParser.getDouble(opnode, i + 11);
                s = s + "bounds " + m1 + " " + m2 + " " + m3 + " " + m4 + " " + m5 + " " + m6 + "\n";
                i += 12;
            }
            else if (code == 6) {
                s += "enable faces\n";
            }
            else if (code == 5) {
                s += "disable faces\n";
            }
            else if (code == 4) {
                s += "draw\n";
            }
            else if (code == 8) {
                ++i;
                final int len = opnode[i];
                ++i;
                final byte[] buf = new byte[len];
                for (int j = 0; j < len; ++j) {
                    buf[j] = (byte)opnode[i + j];
                }
                i += len - 1;
                s = s + "name " + new String(buf) + "\n";
            }
            else if (code == 7) {
                ++i;
                final int len = opnode[i];
                ++i;
                final int face2 = opnode[i];
                ++i;
                final byte[] buf2 = new byte[len];
                for (int k = 0; k < len; ++k) {
                    buf2[k] = (byte)opnode[i + k];
                }
                i += len - 1;
                final String sface2 = ((face2 < 2) ? "y" : ((face2 < 4) ? "z" : "x")) + ((face2 % 2 == 0) ? "-" : "+");
                s = s + "texture " + sface2 + " " + new String(buf2) + "\n";
            }
        }
        if (s.endsWith("\n")) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "\n}";
    }
}
