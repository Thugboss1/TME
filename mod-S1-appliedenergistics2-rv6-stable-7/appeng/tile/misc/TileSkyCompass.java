// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.tile.AEBaseTile;

public class TileSkyCompass extends AEBaseTile
{
    @Override
    public boolean requiresTESR() {
        return true;
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
}
