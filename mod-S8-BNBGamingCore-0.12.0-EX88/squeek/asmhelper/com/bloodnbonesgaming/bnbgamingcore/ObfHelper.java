// 
// Decompiled by Procyon v0.6.0
// 

package squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;
import java.io.IOException;
import net.minecraft.launchwrapper.LaunchClassLoader;

public class ObfHelper
{
    private static Boolean obfuscated;
    private static Boolean runsAfterDeobfRemapper;
    
    public static void setObfuscated(final boolean obfuscated) {
        ObfHelper.obfuscated = obfuscated;
    }
    
    public static void setRunsAfterDeobfRemapper(final boolean runsAfterDeobfRemapper) {
        ObfHelper.runsAfterDeobfRemapper = runsAfterDeobfRemapper;
    }
    
    public static boolean runsAfterDeobfRemapper() {
        if (ObfHelper.runsAfterDeobfRemapper == null) {
            try {
                final byte[] bytes = ((LaunchClassLoader)ObfHelper.class.getClassLoader()).getClassBytes("net.minecraft.world.World");
                setRunsAfterDeobfRemapper(bytes != null);
            }
            catch (final IOException e) {
                ObfHelper.runsAfterDeobfRemapper = false;
            }
        }
        return ObfHelper.runsAfterDeobfRemapper;
    }
    
    public static boolean isObfuscated() {
        if (ObfHelper.obfuscated == null) {
            try {
                final byte[] bytes = ((LaunchClassLoader)ObfHelper.class.getClassLoader()).getClassBytes("net.minecraft.world.World");
                setObfuscated(bytes == null);
            }
            catch (final IOException e) {
                ObfHelper.obfuscated = true;
            }
        }
        return ObfHelper.obfuscated;
    }
    
    public static String toDeobfClassName(final String obfClassName) {
        if (isObfuscated() && !runsAfterDeobfRemapper()) {
            return forceToDeobfClassName(obfClassName);
        }
        return obfClassName;
    }
    
    public static String forceToDeobfClassName(final String obfClassName) {
        return FMLDeobfuscatingRemapper.INSTANCE.map(obfClassName.replace('.', '/')).replace('/', '.');
    }
    
    public static String toObfClassName(final String deobfClassName) {
        if (isObfuscated() && !runsAfterDeobfRemapper()) {
            return forceToObfClassName(deobfClassName);
        }
        return deobfClassName;
    }
    
    public static String forceToObfClassName(final String deobfClassName) {
        return FMLDeobfuscatingRemapper.INSTANCE.unmap(deobfClassName.replace('.', '/')).replace('/', '.');
    }
    
    public static String getInternalClassName(final String className) {
        return toObfClassName(className).replace('.', '/');
    }
    
    public static String getDescriptor(final String className) {
        return "L" + getInternalClassName(className) + ";";
    }
    
    public static String desc(final String deobfDesc) {
        if (isObfuscated()) {
            final Matcher classNameMatcher = Pattern.compile("L([^;]+);").matcher(deobfDesc);
            final StringBuffer obfDescBuffer = new StringBuffer(deobfDesc.length());
            while (classNameMatcher.find()) {
                classNameMatcher.appendReplacement(obfDescBuffer, getDescriptor(classNameMatcher.group(1).replace('/', '.')));
            }
            classNameMatcher.appendTail(obfDescBuffer);
            return obfDescBuffer.toString();
        }
        return deobfDesc;
    }
    
    static {
        ObfHelper.obfuscated = null;
        ObfHelper.runsAfterDeobfRemapper = null;
    }
}
