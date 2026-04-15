// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.mcworld;

import net.minecraft.world.DimensionType;
import net.minecraft.client.multiplayer.WorldClient;

public class MinimapClientWorldData
{
    public Integer serverLevelId;
    public float shadowR;
    public float shadowG;
    public float shadowB;
    
    public MinimapClientWorldData(final WorldClient world) {
        this.shadowR = 1.0f;
        this.shadowG = 1.0f;
        this.shadowB = 1.0f;
        if (world.field_73011_w.func_186058_p() == DimensionType.OVERWORLD) {
            this.shadowR = 0.518f;
            this.shadowG = 0.678f;
            this.shadowB = 1.0f;
        }
        else if (world.field_73011_w.func_186058_p() == DimensionType.NETHER) {
            this.shadowR = 1.0f;
            this.shadowG = 0.0f;
            this.shadowB = 0.0f;
        }
    }
}
