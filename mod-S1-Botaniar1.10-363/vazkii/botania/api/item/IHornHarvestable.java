// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IHornHarvestable
{
    boolean canHornHarvest(final World p0, final BlockPos p1, final ItemStack p2, final EnumHornType p3);
    
    boolean hasSpecialHornHarvest(final World p0, final BlockPos p1, final ItemStack p2, final EnumHornType p3);
    
    void harvestByHorn(final World p0, final BlockPos p1, final ItemStack p2, final EnumHornType p3);
    
    public enum EnumHornType
    {
        WILD, 
        CANOPY, 
        COVERING;
        
        public static EnumHornType getTypeForMeta(final int meta) {
            final EnumHornType[] values = values();
            return values[Math.min(values.length - 1, meta)];
        }
    }
}
