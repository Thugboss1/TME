// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IBlockRegistrationComponent extends IBootstrapComponent
{
    void blockRegistration(final Side p0, final IForgeRegistry<Block> p1);
}
