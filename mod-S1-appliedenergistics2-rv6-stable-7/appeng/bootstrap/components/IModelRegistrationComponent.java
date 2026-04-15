// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import appeng.bootstrap.IModelRegistry;
import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IModelRegistrationComponent extends IBootstrapComponent
{
    void modelRegistration(final Side p0, final IModelRegistry p1);
}
