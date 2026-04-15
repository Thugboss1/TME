// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.corporea;

import vazkii.botania.api.corporea.CorporeaHelper;
import vazkii.botania.api.corporea.ICorporeaSpark;
import vazkii.botania.common.block.tile.TileSimpleInventory;

public abstract class TileCorporeaBase extends TileSimpleInventory
{
    @Override
    public final int getSizeInventory() {
        return 0;
    }
    
    public ICorporeaSpark getSpark() {
        return CorporeaHelper.getSparkForBlock(this.field_145850_b, this.func_174877_v());
    }
}
