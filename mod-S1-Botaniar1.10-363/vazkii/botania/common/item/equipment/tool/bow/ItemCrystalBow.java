// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.bow;

import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemCrystalBow extends ItemLivingwoodBow
{
    private final int ARROW_COST = 200;
    
    public ItemCrystalBow() {
        super("crystalBow");
    }
    
    @Override
    float chargeVelocityMultiplier() {
        return 2.0f;
    }
    
    @Override
    boolean canFire(final ItemStack stack, final EntityPlayer player) {
        final int infinity = EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, stack);
        return player.field_71075_bZ.field_75098_d || ManaItemHandler.requestManaExactForTool(stack, player, 200 / (infinity + 1), false);
    }
    
    @Override
    void onFire(final ItemStack stack, final EntityLivingBase living, final boolean infinity, final EntityArrow arrow) {
        arrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
        if (living instanceof EntityPlayer) {
            ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)living, 200 / (infinity ? 2 : 1), true);
        }
    }
}
