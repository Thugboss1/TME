// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IItemRegistrationComponent extends IBootstrapComponent
{
    void itemRegistration(final Side p0, final IForgeRegistry<Item> p1);
}
