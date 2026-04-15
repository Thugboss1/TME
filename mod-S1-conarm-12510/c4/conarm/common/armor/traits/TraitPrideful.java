// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitPrideful extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.1f;
    
    public TraitPrideful() {
        super("prideful", TextFormatting.DARK_PURPLE);
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (player.func_189748_bU() != null) {
            mods.addEffectiveness(0.1f);
            ArmorHelper.damageArmor(armor, source, 3, player, slot);
        }
        return mods;
    }
}
