// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitSubterranean extends AbstractArmorTrait
{
    public TraitSubterranean() {
        super("subterranean", TextFormatting.DARK_GRAY);
    }
    
    @Override
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, final int newDamage, final EntityPlayer player, final int slot) {
        final World world = player.func_130014_f_();
        final double belowSea = world.func_181545_F() - player.field_70163_u;
        if (belowSea <= 0.0) {
            return super.onArmorDamage(armor, source, damage, newDamage, player, slot);
        }
        if (TraitSubterranean.random.nextFloat() < belowSea / 100.0) {
            return 0;
        }
        return newDamage;
    }
}
