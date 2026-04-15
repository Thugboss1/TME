// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import net.minecraft.item.ItemStack;

public class RainSubstrate
{
    private final ItemStack item;
    private final int duration;
    private final float speed;
    private final boolean reverse;
    
    public RainSubstrate(final ItemStack item, final float speed) {
        this(item, 0, speed, true);
    }
    
    public RainSubstrate(final ItemStack item, final int duration, final float speed) {
        this(item, duration, speed, false);
    }
    
    public RainSubstrate(final ItemStack item, final int duration, final float speed, final boolean reverse) {
        this.item = item;
        this.duration = duration;
        this.speed = speed;
        this.reverse = reverse;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    public float getSpeed() {
        return this.speed;
    }
    
    public boolean isReverse() {
        return this.reverse;
    }
}
