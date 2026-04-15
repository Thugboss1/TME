// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.modifiers.ArmorModifiers;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.util.DamageSource;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockFire;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitAutoforge extends AbstractArmorTrait
{
    public TraitAutoforge() {
        super("autoforge", 16777215);
    }
    
    public void onArmorTick(final ItemStack tool, final World world, final EntityPlayer player) {
        if (player.field_70173_aa % 20 == 0) {
            final IBlockState state = player.field_70170_p.func_180495_p(player.func_180425_c());
            if (player.func_180799_ab()) {
                ArmorHelper.healArmor(tool, 3, player, EntityLiving.func_184640_d(tool).func_188454_b());
            }
            else if (player.func_70027_ad() || state.func_177230_c() instanceof BlockFire) {
                ArmorHelper.healArmor(tool, 1, player, EntityLiving.func_184640_d(tool).func_188454_b());
            }
        }
    }
    
    @Override
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, final int newDamage, final EntityPlayer player, final int slot) {
        if (source.func_76347_k()) {
            return 0;
        }
        return super.onArmorDamage(armor, source, damage, newDamage, player, slot);
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return !otherModifier.getIdentifier().equals(ArmorModifiers.modWaterwalk.getIdentifier()) && super.canApplyTogether(otherModifier);
    }
}
