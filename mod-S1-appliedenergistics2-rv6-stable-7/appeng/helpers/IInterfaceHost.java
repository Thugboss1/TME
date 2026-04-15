// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.implementations.IUpgradeableHost;
import appeng.api.networking.crafting.ICraftingProvider;

public interface IInterfaceHost extends ICraftingProvider, IUpgradeableHost, ICraftingRequester
{
    DualityInterface getInterfaceDuality();
    
    EnumSet<EnumFacing> getTargets();
    
    TileEntity getTileEntity();
    
    void saveChanges();
}
