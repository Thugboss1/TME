// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging.modules;

import com.zeitheron.hammercore.utils.charging.IPlayerInventoryLister;
import java.util.List;
import com.zeitheron.hammercore.mod.ILoadModule;

public interface IChargeModule extends ILoadModule
{
    void registerListers(final List<IPlayerInventoryLister> p0);
}
