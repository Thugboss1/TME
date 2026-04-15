// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.plugins;

import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionType;
import net.minecraftforge.fml.common.Loader;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.core.util.PluginCore;

public abstract class PluginTFBase extends PluginCore
{
    public PluginTFBase(final String modId, final String modName) {
        super(modId, modName);
    }
    
    public boolean preInit() {
        final String category = "Plugins";
        final String comment = "If TRUE, support for " + this.modName + " is enabled.";
        if (!(this.enable = (ThermalFoundation.CONFIG.getConfiguration().getBoolean(this.modName, category, true, comment) && Loader.isModLoaded(this.modId)))) {
            return false;
        }
        this.initializeDelegate();
        return !this.error;
    }
    
    public boolean initialize() {
        if (!this.enable) {
            return false;
        }
        try {
            this.registerDelegate();
        }
        catch (final Throwable t) {
            ThermalFoundation.LOG.error("Thermal Foundation: " + this.modName + " Plugin encountered an error:", t);
            this.error = true;
        }
        if (!this.error) {
            ThermalFoundation.LOG.info("Thermal Foundation: " + this.modName + " Plugin Enabled.");
        }
        return !this.error;
    }
    
    public void initializeDelegate() {
    }
    
    public void registerDelegate() {
    }
    
    public PotionType getPotionType(final String baseName, final String qualifier) {
        if (qualifier.isEmpty()) {
            return PotionType.func_185168_a(this.modId + ":" + baseName);
        }
        PotionType ret = PotionType.func_185168_a(this.modId + ":" + baseName + "_" + qualifier);
        if (ret == PotionTypes.field_185229_a) {
            ret = PotionType.func_185168_a(this.modId + ":" + qualifier + "_" + baseName);
        }
        return ret;
    }
}
