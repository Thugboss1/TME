// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import artifacts.common.init.ModCompat;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import baubles.api.BaubleType;

public class BaubleTinyShirt extends AttributeModifierBauble
{
    public BaubleTinyShirt() {
        super("tiny_shirt", BaubleType.BODY, new ExtendedAttributeModifier[] { ExtendedAttributeModifier.SHRINKING });
    }
    
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, tooltip, flagIn);
        if (!ModCompat.isArtemisLibLoaded) {
            tooltip.add(TextFormatting.DARK_RED + I18n.func_74838_a("tooltip.artifacts.artemislibinfo.name"));
        }
    }
}
