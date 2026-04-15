// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.inscriber;

import appeng.api.features.InscriberProcessType;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.Collection;

public class InscriberInscribeRecipe extends InscriberRecipe
{
    InscriberInscribeRecipe(@Nonnull final Collection<ItemStack> inputs, @Nonnull final ItemStack output, @Nullable final ItemStack top, @Nullable final ItemStack bot) {
        super(inputs, output, top, bot, InscriberProcessType.INSCRIBE);
    }
}
