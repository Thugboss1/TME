// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.oc;

import li.cil.oc.api.driver.EnvironmentProvider;
import li.cil.oc.api.driver.DriverBlock;
import li.cil.oc.api.Driver;
import io.github.phantamanta44.threng.integration.IntegrationModule;

@Register("opencomputers")
public class ThrEngOc implements IntegrationModule
{
    @Override
    public void init() {
        Driver.add((DriverBlock)new OcDriverLevelMaintainer());
        Driver.add((EnvironmentProvider)new OcDriverLevelMaintainer.EnvProvider());
    }
}
