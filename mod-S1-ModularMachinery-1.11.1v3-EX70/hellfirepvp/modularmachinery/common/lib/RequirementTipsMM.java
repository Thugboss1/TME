// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.lib;

import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import net.minecraft.util.ResourceLocation;

public class RequirementTipsMM
{
    public static ResourceLocation TIP_ENERGY_INPUT_NAME;
    public static ResourceLocation TIP_ENERGY_OUTPUT_NAME;
    public static ResourceLocation TIP_FUEL_INPUT_NAME;
    public static RequirementTip TIP_ENERGY_INPUT;
    public static RequirementTip TIP_ENERGY_OUTPUT;
    public static RequirementTip TIP_FUEL_INPUT;
    
    private RequirementTipsMM() {
    }
    
    static {
        RequirementTipsMM.TIP_ENERGY_INPUT_NAME = new ResourceLocation("modularmachinery", "energyin");
        RequirementTipsMM.TIP_ENERGY_OUTPUT_NAME = new ResourceLocation("modularmachinery", "energyout");
        RequirementTipsMM.TIP_FUEL_INPUT_NAME = new ResourceLocation("modularmachinery", "fuelin");
    }
}
