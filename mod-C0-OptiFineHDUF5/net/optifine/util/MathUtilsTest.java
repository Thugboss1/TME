// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

public class MathUtilsTest
{
    public static void main(final String[] args) throws Exception {
        final OPER[] values = OPER.values();
        for (int i = 0; i < values.length; ++i) {
            final OPER oper = values[i];
            dbg("******** " + oper + " ***********");
            test(oper, false);
        }
    }
    
    private static void test(final OPER oper, final boolean fast) {
        rk.fastMath = fast;
        double min = 0.0;
        double max = 0.0;
        switch (oper) {
            case SIN:
            case COS: {
                min = -rk.PI;
                max = rk.PI;
                break;
            }
            case ASIN:
            case ACOS: {
                min = -1.0;
                max = 1.0;
                break;
            }
            default: {
                return;
            }
        }
        for (int count = 10, i = 0; i <= count; ++i) {
            final double val = min + i * (max - min) / count;
            float res1 = 0.0f;
            float res2 = 0.0f;
            switch (oper) {
                case SIN: {
                    res1 = (float)Math.sin(val);
                    res2 = rk.a((float)val);
                    break;
                }
                case COS: {
                    res1 = (float)Math.cos(val);
                    res2 = rk.b((float)val);
                    break;
                }
                case ASIN: {
                    res1 = (float)Math.asin(val);
                    res2 = MathUtils.asin((float)val);
                    break;
                }
                case ACOS: {
                    res1 = (float)Math.acos(val);
                    res2 = MathUtils.acos((float)val);
                    break;
                }
                default: {
                    return;
                }
            }
            dbg(String.format("%.2f, Math: %f, Helper: %f, diff: %f", val, res1, res2, Math.abs(res1 - res2)));
        }
    }
    
    public static void dbg(final String str) {
        System.out.println(str);
    }
    
    private enum OPER
    {
        SIN, 
        COS, 
        ASIN, 
        ACOS;
    }
}
