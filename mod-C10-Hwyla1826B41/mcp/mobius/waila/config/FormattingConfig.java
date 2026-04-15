// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.config;

public class FormattingConfig
{
    public static String modNameFormat;
    public static String blockFormat;
    public static String fluidFormat;
    public static String entityFormat;
    public static String metaFormat;
    
    static {
        FormattingConfig.modNameFormat = "§9§o%s";
        FormattingConfig.blockFormat = "§f%s";
        FormattingConfig.fluidFormat = "§f%s";
        FormattingConfig.entityFormat = "§f%s";
        FormattingConfig.metaFormat = "§7[%s@%d]";
    }
}
