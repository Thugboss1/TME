// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.modifiers;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import slimeknights.tconstruct.library.traits.IProjectileTrait;

public abstract class ProjectileModifierTrait extends ModifierTrait implements IProjectileTrait
{
    public ProjectileModifierTrait(final String identifier, final int color) {
        super(identifier, color);
    }
    
    public ProjectileModifierTrait(final String identifier, final int color, final int maxLevel, final int countPerLevel) {
        super(identifier, color, maxLevel, countPerLevel);
    }
    
    @Override
    public void onLaunch(final EntityProjectileBase projectileBase, final World world, @Nullable final EntityLivingBase shooter) {
    }
    
    @Override
    public void onProjectileUpdate(final EntityProjectileBase projectile, final World world, final ItemStack toolStack) {
    }
    
    @Override
    public void onMovement(final EntityProjectileBase projectile, final World world, final double slowdown) {
    }
    
    @Override
    public void afterHit(final EntityProjectileBase projectile, final World world, final ItemStack ammoStack, final EntityLivingBase attacker, final Entity target, final double impactSpeed) {
    }
}
