// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.gardening;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IBlockSoil
{
    EnumAcidity getPH(final World p0, final BlockPos p1);
    
    EnumMoisture getMoisture(final World p0, final BlockPos p1);
    
    EnumSoilType getType(final World p0, final BlockPos p1);
    
    boolean fertilise(final World p0, final BlockPos p1, final EnumSoilType p2);
    
    boolean degrade(final World p0, final BlockPos p1, final EnumSoilType p2);
    
    boolean setPH(final World p0, final BlockPos p1, final EnumAcidity p2);
    
    boolean setMoisture(final World p0, final BlockPos p1, final EnumMoisture p2);
    
    boolean resistsWeeds(final World p0, final BlockPos p1);
}
