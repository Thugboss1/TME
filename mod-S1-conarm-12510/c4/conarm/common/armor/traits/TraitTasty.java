// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.util.FoodStats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitTasty extends AbstractArmorTrait
{
    public static final int EAT_COST = 5;
    
    public TraitTasty() {
        super("tasty", TextFormatting.RED);
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (!player.func_130014_f_().field_72995_K) {
            final FoodStats foodStats = player.func_71024_bL();
            if (!foodStats.func_75121_c()) {
                return;
            }
            float chance = 0.002f;
            if (player.func_110143_aJ() < player.func_110138_aP()) {
                chance += 0.008f;
            }
            if (foodStats.func_75116_a() >= 10) {
                if (TraitTasty.random.nextFloat() < chance) {
                    this.eatToRepair(armor, player);
                }
            }
            else {
                chance += (5 - foodStats.func_75116_a()) * 0.0025f;
                chance -= foodStats.func_75115_e() * 0.005f;
                if (TraitTasty.random.nextFloat() < chance) {
                    this.eatToRepair(armor, player);
                }
            }
        }
    }
    
    private void eatToRepair(final ItemStack armor, final EntityPlayer player) {
        if (!ToolHelper.isBroken(armor) && ToolHelper.getCurrentDurability(armor) >= 5) {
            player.func_71024_bL().func_75122_a(1, 0.0f);
            player.func_130014_f_().func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187537_bA, SoundCategory.PLAYERS, 0.8f, 1.0f);
            ArmorHelper.damageArmor(armor, DamageSource.field_76366_f, 5, player, EntityLiving.func_184640_d(armor).func_188454_b());
        }
    }
}
