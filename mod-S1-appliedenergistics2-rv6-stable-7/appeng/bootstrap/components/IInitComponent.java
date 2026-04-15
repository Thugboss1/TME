// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IInitComponent extends IBootstrapComponent
{
    void initialize(final Side p0);
}
