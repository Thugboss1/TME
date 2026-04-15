// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.event;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class DrawerPopulatedEvent extends Event
{
    public final IDrawer drawer;
    
    public DrawerPopulatedEvent(final IDrawer drawer) {
        this.drawer = drawer;
    }
}
