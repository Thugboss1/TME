// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModParasitic extends ArmorModifierTrait
{
    private static final int DELAY = 5;
    
    public ModParasitic() {
        super("parasitic", 6160384);
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (!world.field_72995_K && this.needsRepair(armor) && player.func_71024_bL().func_75116_a() > 1) {
            player.func_71020_j(0.08f);
            if (player.field_70173_aa % 100 == 0) {
                ArmorHelper.healArmor(armor, 1, player, EntityLiving.func_184640_d(armor).func_188454_b());
            }
        }
    }
    
    private boolean needsRepair(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && itemStack.func_77952_i() > 0 && !ToolHelper.isBroken(itemStack);
    }
}
