// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemBiomeEssence extends Item
{
    public Biome getBiome(final ItemStack itemStack) {
        if (itemStack.func_77942_o() && itemStack.func_77978_p().func_74764_b("biomeID")) {
            return Biome.func_150568_d(itemStack.func_77978_p().func_74762_e("biomeID"));
        }
        return null;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        final Biome biome = this.getBiome(stack);
        if (biome != null) {
            tooltip.add(biome.func_185359_l());
        }
    }
    
    public boolean func_77636_d(final ItemStack itemStack) {
        return true;
    }
}
