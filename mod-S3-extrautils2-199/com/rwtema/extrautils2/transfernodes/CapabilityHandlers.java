// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import java.util.ArrayList;

public class CapabilityHandlers
{
    public static final ArrayList<Capability<?>> capabilities;
    
    static {
        (capabilities = new ArrayList<Capability<?>>()).add(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY);
    }
}
