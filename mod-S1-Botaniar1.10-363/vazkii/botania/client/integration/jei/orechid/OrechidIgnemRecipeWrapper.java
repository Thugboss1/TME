// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.orechid;

import vazkii.botania.api.BotaniaAPI;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class OrechidIgnemRecipeWrapper extends OrechidRecipeWrapper
{
    public OrechidIgnemRecipeWrapper(final Map.Entry<String, Integer> entry) {
        super(entry);
    }
    
    @Override
    protected ItemStack getInputStack() {
        return new ItemStack(Blocks.field_150424_aL, 64);
    }
    
    @Override
    public Map<String, Integer> getOreWeights() {
        return BotaniaAPI.oreWeightsNether;
    }
}
