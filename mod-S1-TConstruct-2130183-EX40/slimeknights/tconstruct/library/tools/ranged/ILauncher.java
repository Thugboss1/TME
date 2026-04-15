// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools.ranged;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;

public interface ILauncher
{
    void modifyProjectileAttributes(final Multimap<String, AttributeModifier> p0, @Nullable final ItemStack p1, final ItemStack p2, final float p3);
}
