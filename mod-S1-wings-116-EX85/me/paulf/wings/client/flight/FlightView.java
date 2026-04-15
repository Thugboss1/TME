// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight;

import net.minecraft.util.ResourceLocation;
import me.paulf.wings.util.function.FloatConsumer;
import net.minecraft.item.ItemStack;
import java.util.function.Consumer;

public interface FlightView
{
    void ifFormPresent(final Consumer<FormRenderer> p0);
    
    void tick(final ItemStack p0);
    
    void tickEyeHeight(final float p0, final float p1, final FloatConsumer p2);
    
    public interface FormRenderer
    {
        ResourceLocation getTexture();
        
        void render(final float p0, final float p1);
    }
}
