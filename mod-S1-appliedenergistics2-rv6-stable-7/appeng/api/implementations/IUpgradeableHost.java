// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations;

import net.minecraft.tileentity.TileEntity;
import appeng.api.config.Upgrades;
import appeng.api.implementations.tiles.ISegmentedInventory;
import appeng.api.util.IConfigurableObject;

public interface IUpgradeableHost extends IConfigurableObject, ISegmentedInventory
{
    int getInstalledUpgrades(final Upgrades p0);
    
    TileEntity getTile();
}
