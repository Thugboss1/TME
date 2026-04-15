// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.proxy;

import me.bob302.modulardecorations.common.event.RegistrationEvent;
import net.minecraftforge.common.MinecraftForge;
import me.bob302.modulardecorations.common.crafting.requirment.ModularDecorationRequirements;
import me.bob302.modulardecorations.common.crafting.component.ModularDecorationsComponents;

public class CommonProxy
{
    public void preInit() {
        ModularDecorationsComponents.initComponents();
        ModularDecorationRequirements.initRequirements();
        MinecraftForge.EVENT_BUS.register((Object)new RegistrationEvent());
    }
    
    public void init() {
    }
    
    public void postInit() {
    }
}
