// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.botany.api.gardening.IGardeningManager;
import binnie.botany.api.gardening.EnumFertiliserType;
import binnie.botany.api.BotanyAPI;
import net.minecraft.item.ItemStack;
import binnie.genetics.api.acclimatiser.IToleranceType;

public class TolerancePh implements IToleranceType
{
    @Override
    public float getEffect(final ItemStack stack) {
        final IGardeningManager gardening = BotanyAPI.gardening;
        if (gardening.isFertiliser(EnumFertiliserType.ACID, stack)) {
            return -0.5f * gardening.getFertiliserStrength(stack);
        }
        if (gardening.isFertiliser(EnumFertiliserType.ALKALINE, stack)) {
            return 0.5f * gardening.getFertiliserStrength(stack);
        }
        return 0.0f;
    }
}
