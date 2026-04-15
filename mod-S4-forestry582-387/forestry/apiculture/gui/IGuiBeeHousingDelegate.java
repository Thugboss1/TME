// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.core.tiles.IClimatised;
import forestry.core.owner.IOwnedTile;
import forestry.api.core.IErrorLogicSource;
import forestry.core.tiles.ITitled;

public interface IGuiBeeHousingDelegate extends ITitled, IErrorLogicSource, IOwnedTile, IClimatised
{
    int getHealthScaled(final int p0);
    
    String getHintKey();
}
