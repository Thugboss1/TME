// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IItemTranslator<I extends IIndividual> extends IIndividualTranslator<I, ItemStack>
{
    @Nullable
    I getIndividualFromObject(final ItemStack p0);
}
