// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.util.asm;

import java.lang.reflect.Field;
import org.objectweb.asm.Opcodes;

public final class ASM
{
    private static int majorVersion;
    private static int minorVersion;
    private static String maxVersion;
    public static final int API_VERSION;
    
    private ASM() {
    }
    
    public static int getApiVersionMajor() {
        return ASM.majorVersion;
    }
    
    public static int getApiVersionMinor() {
        return ASM.minorVersion;
    }
    
    public static String getApiVersionString() {
        return String.format("ASM %d.%d (%s)", ASM.majorVersion, ASM.minorVersion, ASM.maxVersion);
    }
    
    private static int detectVersion() {
        int apiVersion = 262144;
        for (final Field field : Opcodes.class.getDeclaredFields()) {
            if (field.getType() == Integer.TYPE) {
                if (field.getName().startsWith("ASM")) {
                    try {
                        final int version = field.getInt(null);
                        final int minor = version >> 8 & 0xFF;
                        final int major = version >> 16 & 0xFF;
                        final boolean experimental = (version >> 24 & 0xFF) != 0x0;
                        if (major >= ASM.majorVersion) {
                            ASM.maxVersion = field.getName();
                            if (!experimental) {
                                apiVersion = version;
                                ASM.majorVersion = major;
                                ASM.minorVersion = minor;
                            }
                        }
                    }
                    catch (final ReflectiveOperationException ex) {
                        throw new Error(ex);
                    }
                }
            }
        }
        return apiVersion;
    }
    
    static {
        ASM.majorVersion = 5;
        ASM.minorVersion = 0;
        ASM.maxVersion = "FALLBACK";
        API_VERSION = detectVersion();
    }
}
