// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.potions.IPotionEffect;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityTippedArrow;
import crafttweaker.api.entity.IEntityArrowTipped;

public class MCEntityArrowTipped extends MCEntityArrow implements IEntityArrowTipped
{
    private final EntityTippedArrow entityArrowTipped;
    
    public MCEntityArrowTipped(final EntityTippedArrow entityArrowTipped) {
        super((EntityArrow)entityArrowTipped);
        this.entityArrowTipped = entityArrowTipped;
    }
    
    @Override
    public void setPotionEffect(final IItemStack stack) {
        this.entityArrowTipped.func_184555_a(CraftTweakerMC.getItemStack(stack));
    }
    
    @Override
    public void addPotionEffect(final IPotionEffect effect) {
        this.entityArrowTipped.func_184558_a(CraftTweakerMC.getPotionEffect(effect));
    }
}
