// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.traits;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import net.minecraft.util.text.TextFormatting;

public abstract class AbstractProjectileTrait extends AbstractTrait implements IProjectileTrait
{
    public AbstractProjectileTrait(final String identifier, final TextFormatting color) {
        super(identifier, color);
    }
    
    public AbstractProjectileTrait(final String identifier, final int color) {
        super(identifier, color);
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
