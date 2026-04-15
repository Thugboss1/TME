// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import appeng.items.materials.MaterialType;

public class MaterialStackSrc implements IStackSrc
{
    private final MaterialType src;
    private final boolean enabled;
    
    public MaterialStackSrc(final MaterialType src, final boolean enabled) {
        Preconditions.checkNotNull((Object)src);
        this.src = src;
        this.enabled = enabled;
    }
    
    @Override
    public ItemStack stack(final int stackSize) {
        return this.src.stack(stackSize);
    }
    
    @Override
    public Item getItem() {
        return this.src.getItemInstance();
    }
    
    @Override
    public int getDamage() {
        return this.src.getDamageValue();
    }
    
    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
