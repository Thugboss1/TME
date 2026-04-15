// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.dispenser;

import crafttweaker.api.entity.IEntity;
import net.minecraft.util.EnumFacing;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.entity.IProjectile;
import crafttweaker.api.util.Position3f;
import crafttweaker.mc1120.util.MCPosition3f;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.dispenser.IBlockSource;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.api.dispenser.IDispenserBehavior;

public class ShootingProjectileBehavior implements IDispenserBehavior
{
    private final IEntityDefinition projectile;
    private final float inaccuracy;
    private final float velocity;
    
    public ShootingProjectileBehavior(final IEntityDefinition projectile, final float inaccuracy, final float velocity) {
        this.projectile = projectile;
        this.inaccuracy = inaccuracy;
        this.velocity = velocity;
    }
    
    @Override
    public IItemStack apply(final IBlockSource source, final IItemStack stack) {
        stack.mutable().shrink(1);
        final EnumFacing facing = CraftTweakerMC.getFacing(source.getFacing());
        final float x = (float)(source.getX() + 0.7f * facing.func_82601_c());
        final float y = (float)(source.getY() + 0.7f * facing.func_96559_d());
        final float z = (float)(source.getZ() + 0.7f * facing.func_82599_e());
        final IEntity entity = this.projectile.createEntity(source.getWorld());
        entity.setPosition3f(new MCPosition3f(x, y, z));
        if (entity instanceof IProjectile) {
            ((IProjectile)entity).shoot(facing.func_82601_c(), facing.func_96559_d() + 0.1, facing.func_82599_e(), this.velocity, this.inaccuracy);
        }
        else {
            CraftTweakerAPI.logError(this.projectile.getId() + " is not a projectile.");
        }
        source.getWorld().spawnEntity(entity);
        return stack;
    }
}
