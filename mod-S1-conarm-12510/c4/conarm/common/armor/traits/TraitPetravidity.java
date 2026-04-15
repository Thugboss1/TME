// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitPetravidity extends AbstractArmorTrait
{
    public TraitPetravidity() {
        super("petravidity", TextFormatting.RED);
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        final BlockPos pos = player.func_180425_c();
        for (final BlockPos candidate : new BlockPos[] { pos, pos.func_177984_a(), pos.func_177978_c(), pos.func_177974_f(), pos.func_177968_d(), pos.func_177976_e(), pos.func_177977_b() }) {
            if (player.field_70170_p.func_180495_p(candidate).func_185904_a() == Material.field_151576_e) {
                mods.addEffectiveness(0.2f);
                if (TraitPetravidity.random.nextFloat() < 0.1f && ToolHelper.getCurrentDurability(armor) < ToolHelper.getMaxDurability(armor)) {
                    ArmorHelper.healArmor(armor, 3, player, EntityLiving.func_184640_d(armor).func_188454_b());
                }
                return mods;
            }
        }
        return mods;
    }
}
