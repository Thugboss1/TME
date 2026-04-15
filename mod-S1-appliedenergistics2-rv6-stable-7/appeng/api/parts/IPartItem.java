// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IPartItem<P extends IPart>
{
    @Nullable
    P createPartFromItemStack(final ItemStack p0);
}
