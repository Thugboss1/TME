// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.data;

import hellfirepvp.modularmachinery.ModularMachinery;
import hellfirepvp.modularmachinery.client.util.EnergyDisplayUtil;
import hellfirepvp.modularmachinery.common.block.prop.EnergyHatchSize;
import hellfirepvp.modularmachinery.common.block.prop.FluidHatchSize;
import net.minecraftforge.common.config.Configuration;
import java.io.File;

public class Config
{
    private static File lastReadFile;
    private static Configuration lastReadConfig;
    public static int machineColor;
    
    public static void loadFrom(final File file) {
        Config.lastReadFile = file;
        Config.lastReadConfig = new Configuration(file);
        load();
        if (Config.lastReadConfig.hasChanged()) {
            Config.lastReadConfig.save();
        }
    }
    
    private static void load() {
        FluidHatchSize.loadFromConfig(Config.lastReadConfig);
        EnergyHatchSize.loadFromConfig(Config.lastReadConfig);
        EnergyDisplayUtil.loadFromConfig(Config.lastReadConfig);
        final String strColor = Config.lastReadConfig.getString("general-casing-color", "general", "FF4900", "Defines the _default_ color for machine casings as items or blocks. (Hex color without alpha) Has to be defined both server and clientside!");
        int col = 16749086;
        try {
            col = Integer.parseInt(strColor, 16);
        }
        catch (final Exception exc) {
            ModularMachinery.log.error("Machine-Casing color defined in the config is not a hex color: " + strColor);
            ModularMachinery.log.error("Using default color instead...");
        }
        Config.machineColor = col;
    }
}
