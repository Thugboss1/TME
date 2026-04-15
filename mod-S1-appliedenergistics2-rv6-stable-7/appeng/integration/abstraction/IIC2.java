// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import appeng.integration.modules.ic2.IC2PowerSinkStub;
import appeng.tile.powersink.IExternalPowerSink;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import appeng.integration.IIntegrationModule;

public interface IIC2 extends IIntegrationModule
{
    default void maceratorRecipe(final ItemStack in, final ItemStack out) {
    }
    
    default IC2PowerSink createPowerSink(final TileEntity tileEntity, final IExternalPowerSink externalSink) {
        return IC2PowerSinkStub.INSTANCE;
    }
    
    public static class Stub extends IIntegrationModule.Stub implements IIC2
    {
    }
}
