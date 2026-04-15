// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import javax.annotation.Nonnull;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.entity.Entity;

public class RenderSnowballStack<T extends Entity> extends RenderSnowball<T>
{
    private final Function<T, ItemStack> stackGetter;
    
    public RenderSnowballStack(final RenderManager renderManagerIn, final Item item, final RenderItem render, final Function<T, ItemStack> stackGetter) {
        super(renderManagerIn, item, render);
        this.stackGetter = stackGetter;
    }
    
    @Nonnull
    public ItemStack func_177082_d(final T entity) {
        return this.stackGetter.apply(entity);
    }
}
