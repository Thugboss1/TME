// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging.modules.baubles;

import com.zeitheron.hammercore.utils.charging.IPlayerInventoryLister;
import java.util.List;
import com.zeitheron.hammercore.mod.ModuleLoader;
import com.zeitheron.hammercore.utils.charging.modules.IChargeModule;

@ModuleLoader(requiredModid = "baubles")
public class ChargeModuleBaubles implements IChargeModule
{
    @Override
    public void registerListers(final List<IPlayerInventoryLister> listers) {
        listers.add(new BaubleInvLister());
    }
}
