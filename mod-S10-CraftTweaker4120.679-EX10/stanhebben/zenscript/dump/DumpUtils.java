// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump;

public class DumpUtils
{
    public static String getClassNameFromPath(final String path) {
        int lastChar = path.lastIndexOf(46);
        if (lastChar < 0) {
            lastChar = path.lastIndexOf(92);
        }
        if (lastChar < 0) {
            lastChar = path.lastIndexOf(47);
        }
        if (lastChar < 0) {
            return path;
        }
        return path.substring(lastChar + 1, path.length());
    }
}
