// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;

public class RecipeMiniFlower extends RecipeManaInfusion
{
    public RecipeMiniFlower(final String flower, final String mini, final int mana) {
        super(BotaniaAPI.internalHandler.getSubTileAsStack(flower), BotaniaAPI.internalHandler.getSubTileAsStack(mini), mana);
        this.setCatalyst(RecipeManaInfusion.alchemyState);
    }
    
    @Override
    public boolean matches(final ItemStack stack) {
        final String key = BotaniaAPI.internalHandler.getStackSubTileKey(stack);
        final String input = (String)((this.getInput() instanceof String) ? this.getInput() : BotaniaAPI.internalHandler.getStackSubTileKey((ItemStack)this.getInput()));
        return key != null && key.equals(input);
    }
}
