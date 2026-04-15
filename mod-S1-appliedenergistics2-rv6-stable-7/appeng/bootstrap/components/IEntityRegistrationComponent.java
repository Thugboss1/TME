// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.registries.IForgeRegistry;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IEntityRegistrationComponent extends IBootstrapComponent
{
    void entityRegistration(final IForgeRegistry<EntityEntry> p0);
}
