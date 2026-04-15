// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IPreInitComponent extends IBootstrapComponent
{
    void preInitialize(final Side p0);
}
