// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import net.minecraft.block.Block;

public class BlockStackSrc implements IStackSrc
{
    private final Block block;
    private final int damage;
    private final boolean enabled;
    
    public BlockStackSrc(final Block block, final int damage, final ActivityState state) {
        Preconditions.checkNotNull((Object)block);
        Preconditions.checkArgument(damage >= 0);
        Preconditions.checkNotNull((Object)state);
        Preconditions.checkArgument(state == ActivityState.Enabled || state == ActivityState.Disabled);
        this.block = block;
        this.damage = damage;
        this.enabled = (state == ActivityState.Enabled);
    }
    
    @Nullable
    @Override
    public ItemStack stack(final int i) {
        return new ItemStack(this.block, i, this.damage);
    }
    
    @Override
    public Item getItem() {
        return null;
    }
    
    @Override
    public int getDamage() {
        return this.damage;
    }
    
    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
