// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.helper;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.api.implementations.IUpgradeableHost;
import appeng.me.helpers.IGridProxyable;
import appeng.api.networking.security.IActionHost;

public interface IFluidInterfaceHost extends IActionHost, IGridProxyable, IUpgradeableHost
{
    DualityFluidInterface getDualityFluidInterface();
    
    EnumSet<EnumFacing> getTargets();
    
    TileEntity getTileEntity();
    
    void saveChanges();
}
