// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.lib;

import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import net.minecraft.util.ResourceLocation;

public class ComponentTypesMM
{
    public static final ResourceLocation KEY_COMPONENT_ITEM;
    public static final ResourceLocation KEY_COMPONENT_FLUID;
    public static final ResourceLocation KEY_COMPONENT_GAS;
    public static final ResourceLocation KEY_COMPONENT_ENERGY;
    public static ComponentType COMPONENT_ITEM;
    public static ComponentType COMPONENT_FLUID;
    public static ComponentType COMPONENT_ENERGY;
    public static ComponentType COMPONENT_GAS;
    
    private ComponentTypesMM() {
    }
    
    static {
        KEY_COMPONENT_ITEM = new ResourceLocation("modularmachinery", "item");
        KEY_COMPONENT_FLUID = new ResourceLocation("modularmachinery", "fluid");
        KEY_COMPONENT_GAS = new ResourceLocation("modularmachinery", "gas");
        KEY_COMPONENT_ENERGY = new ResourceLocation("modularmachinery", "energy");
    }
}
