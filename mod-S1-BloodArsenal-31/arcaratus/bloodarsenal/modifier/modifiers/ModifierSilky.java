// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierSilky extends Modifier
{
    public ModifierSilky() {
        super("silky", 1, EnumModifierType.CORE);
    }
    
    @Override
    public void writeSpecialNBT(final ItemStack itemStack, final ItemStack extra, final int level) {
        BloodArsenalUtils.writeNBTEnchantment(itemStack, Enchantments.field_185306_r, Enchantments.field_185306_r.func_77325_b());
    }
    
    @Override
    public void removeSpecialNBT(final ItemStack itemStack) {
        BloodArsenalUtils.removeNBTEnchantment(itemStack, Enchantments.field_185306_r);
    }
}
