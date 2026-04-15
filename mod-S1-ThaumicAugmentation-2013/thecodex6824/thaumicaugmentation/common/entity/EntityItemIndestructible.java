// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityItemIndestructible extends EntityItem
{
    public EntityItemIndestructible(final World world) {
        super(world);
    }
    
    public EntityItemIndestructible(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    public EntityItemIndestructible(final World world, final double x, final double y, final double z, final ItemStack stack) {
        super(world, x, y, z, stack);
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        return source.func_76357_e() && super.func_70097_a(source, amount);
    }
}
