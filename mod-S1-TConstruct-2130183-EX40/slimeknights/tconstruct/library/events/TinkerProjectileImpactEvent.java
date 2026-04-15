// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.events;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.ProjectileImpactEvent;

public class TinkerProjectileImpactEvent extends ProjectileImpactEvent
{
    @Nonnull
    private final ItemStack tool;
    
    public TinkerProjectileImpactEvent(final Entity entity, final RayTraceResult ray, @Nonnull final ItemStack tool) {
        super(entity, ray);
        this.tool = tool.func_77946_l();
    }
    
    @Nonnull
    public ItemStack getTool() {
        return this.tool;
    }
}
