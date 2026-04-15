// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionType;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Loader;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.util.PluginCore;

public abstract class PluginTEBase extends PluginCore
{
    public PluginTEBase(final String modId, final String modName) {
        super(modId, modName);
    }
    
    public boolean preInit() {
        final String category = "Plugins";
        final String comment = "If TRUE, support for " + this.modName + " is enabled.";
        if (!(this.enable = (ThermalExpansion.CONFIG.getConfiguration().getBoolean(this.modName, category, true, comment) && Loader.isModLoaded(this.modId)))) {
            return false;
        }
        this.preInitDelegate();
        return !this.error;
    }
    
    public boolean initialize() {
        if (!this.enable) {
            return false;
        }
        try {
            this.initializeDelegate();
        }
        catch (final Throwable t) {
            ThermalExpansion.LOG.error("Thermal Expansion: " + this.modName + " Plugin encountered an error:", t);
            this.error = true;
        }
        if (!this.error) {
            ThermalExpansion.LOG.info("Thermal Expansion: " + this.modName + " Plugin Enabled.");
        }
        return !this.error;
    }
    
    public void preInitDelegate() {
    }
    
    public void initializeDelegate() {
    }
    
    public void addLeafMapping(final Block logBlock, final int logMetadata, final Block leafBlock, final int leafMetadata) {
        final IBlockState logState = logBlock.func_176203_a(logMetadata);
        for (final Boolean check_decay : BlockLeaves.field_176236_b.func_177700_c()) {
            final IBlockState leafState = leafBlock.func_176203_a(leafMetadata).func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)Boolean.TRUE).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)check_decay);
            TapperManager.addLeafMapping(logState, leafState);
        }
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
