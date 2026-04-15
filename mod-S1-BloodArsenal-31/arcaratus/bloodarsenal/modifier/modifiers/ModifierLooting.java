// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierLooting extends Modifier
{
    public ModifierLooting() {
        super("looting", Constants.Modifiers.LOOTING_COUNTER.length, EnumModifierType.CORE);
    }
    
    @Override
    public void writeSpecialNBT(final ItemStack itemStack, final ItemStack extra, final int level) {
        BloodArsenalUtils.writeNBTEnchantment(itemStack, Enchantments.field_185304_p, level + 1);
    }
    
    @Override
    public void removeSpecialNBT(final ItemStack itemStack) {
        BloodArsenalUtils.removeNBTEnchantment(itemStack, Enchantments.field_185304_p);
    }
}
