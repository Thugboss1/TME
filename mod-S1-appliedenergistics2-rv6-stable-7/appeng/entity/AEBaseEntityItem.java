// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public abstract class AEBaseEntityItem extends EntityItem
{
    public AEBaseEntityItem(final World world) {
        super(world);
    }
    
    public AEBaseEntityItem(final World world, final double x, final double y, final double z, final ItemStack stack) {
        super(world, x, y, z, stack);
    }
    
    protected List<Entity> getCheckedEntitiesWithinAABBExcludingEntity(final AxisAlignedBB region) {
        return this.field_70170_p.func_72839_b((Entity)this, region);
    }
}
