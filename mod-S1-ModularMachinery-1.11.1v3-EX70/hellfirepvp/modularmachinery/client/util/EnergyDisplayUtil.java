// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.config.Configuration;

public class EnergyDisplayUtil
{
    public static boolean displayFETooltip;
    public static boolean displayIC2EUTooltip;
    public static boolean displayGTEUTooltip;
    public static EnergyType type;
    
    public static void loadFromConfig(final Configuration cfg) {
        EnergyDisplayUtil.displayFETooltip = cfg.getBoolean("FE_RF_Tooltip", "display.energy", EnergyDisplayUtil.displayFETooltip, "Set to true, if the standard 'energy' FE (or RF) should be displayed in the tooltip of the energy hatch along with its transmission rates.");
        EnergyDisplayUtil.displayIC2EUTooltip = cfg.getBoolean("IC2_EU_Tooltip", "display.energy", EnergyDisplayUtil.displayIC2EUTooltip, "Set to true, if IC2's energy EU should be displayed in the tooltip of the energy hatch. Will only have effect if IC2 is installed.");
        EnergyDisplayUtil.displayGTEUTooltip = cfg.getBoolean("GT_EU_Tooltip", "display.energy", EnergyDisplayUtil.displayGTEUTooltip, "Set to true, if GT's energy EU should be displayed in the tooltip of the energy hatch. Will only have effect if GregTech (community edition) is installed.");
        EnergyDisplayUtil.type = EnergyType.getType(cfg.getString("Display_Energy_Type", "display.energy", EnergyDisplayUtil.type.name(), "Available options: 'FE', 'IC2_EU', 'GT_EU' - Default: FE - Set this to one of those 3 types to have GUI, recipe preview and energy be displayed in that type of energy in ALL ModularMachinery things."));
    }
    
    static {
        EnergyDisplayUtil.displayFETooltip = true;
        EnergyDisplayUtil.displayIC2EUTooltip = true;
        EnergyDisplayUtil.displayGTEUTooltip = true;
        EnergyDisplayUtil.type = EnergyType.FE;
    }
    
    public enum EnergyType
    {
        FE(1.0), 
        IC2_EU(0.25), 
        GT_EU(0.25);
        
        private final double multiplier;
        private final String unlocalizedFormat;
        
        private EnergyType(final double multiplier) {
            this.multiplier = multiplier;
            this.unlocalizedFormat = "tooltip.energy.type." + this.name().toLowerCase();
        }
        
        public long formatEnergyForDisplay(final long energy) {
            return MathHelper.func_76124_d(energy * this.multiplier);
        }
        
        public String getUnlocalizedFormat() {
            return this.unlocalizedFormat;
        }
        
        public static EnergyType getType(final String configValue) {
            EnergyType type = EnergyType.FE;
            try {
                type = valueOf(configValue);
            }
            catch (final Exception ex) {}
            return type;
        }
    }
}
