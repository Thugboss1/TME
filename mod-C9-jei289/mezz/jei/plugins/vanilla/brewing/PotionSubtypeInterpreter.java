// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.brewing;

import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public class PotionSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
{
    public static final PotionSubtypeInterpreter INSTANCE;
    
    private PotionSubtypeInterpreter() {
    }
    
    @Override
    public String apply(final ItemStack itemStack) {
        if (!itemStack.func_77942_o()) {
            return "";
        }
        final PotionType potionType = PotionUtils.func_185191_c(itemStack);
        final String potionTypeString = potionType.func_185174_b("");
        final StringBuilder stringBuilder = new StringBuilder(potionTypeString);
        final List<PotionEffect> effects = PotionUtils.func_185189_a(itemStack);
        for (final PotionEffect effect : effects) {
            stringBuilder.append(";").append(effect);
        }
        return stringBuilder.toString();
    }
    
    static {
        INSTANCE = new PotionSubtypeInterpreter();
    }
}
