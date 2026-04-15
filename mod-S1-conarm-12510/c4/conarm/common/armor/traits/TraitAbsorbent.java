// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitAbsorbent extends AbstractArmorTrait
{
    private static final float TOUGH_PER_LEVEL = 2.0f;
    private static final int[] ARMOR_VALUES;
    
    public TraitAbsorbent() {
        super("absorbent", TextFormatting.YELLOW);
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (player.func_70090_H() || player.func_130014_f_().func_175727_C(player.func_180425_c())) {
            mods.addArmor((float)TraitAbsorbent.ARMOR_VALUES[slot]);
            mods.addToughness(2.0f);
        }
        return super.getModifications(player, mods, armor, source, damage, slot);
    }
    
    static {
        ARMOR_VALUES = new int[] { 2, 3, 4, 2 };
    }
}
