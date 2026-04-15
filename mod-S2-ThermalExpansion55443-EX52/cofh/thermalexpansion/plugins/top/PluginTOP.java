// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.top;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginTOP extends PluginTEBase
{
    public static final String MOD_ID = "theoneprobe";
    public static final String MOD_NAME = "The One Probe";
    public static int chestContentsBorderColor;
    
    public PluginTOP() {
        super("theoneprobe", "The One Probe");
    }
    
    @Override
    public void preInitDelegate() {
        FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", CompatibilityTOP.class.getName());
    }
    
    static {
        PluginTOP.chestContentsBorderColor = -16750951;
    }
}
