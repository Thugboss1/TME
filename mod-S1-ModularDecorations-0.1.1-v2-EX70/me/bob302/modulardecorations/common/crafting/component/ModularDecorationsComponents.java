// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.crafting.component;

import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import java.util.ArrayList;

public class ModularDecorationsComponents
{
    public static ArrayList<ComponentType> COMPONENTS;
    public static final ResourceLocation KEY_COMPONENT_ANIMATION;
    
    public static void initComponents() {
        registerComponent(new ComponentAnimation(), ModularDecorationsComponents.KEY_COMPONENT_ANIMATION);
    }
    
    public static void registerComponent(final ComponentType component, final ResourceLocation name) {
        component.setRegistryName(name);
        ModularDecorationsComponents.COMPONENTS.add(component);
    }
    
    static {
        ModularDecorationsComponents.COMPONENTS = new ArrayList<ComponentType>();
        KEY_COMPONENT_ANIMATION = new ResourceLocation("modulardecorations", "animation");
    }
}
