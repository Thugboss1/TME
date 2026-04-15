// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitEcological extends AbstractArmorTrait
{
    private static final int CHANCE = 120;
    
    public TraitEcological() {
        super("ecological", TextFormatting.GREEN);
    }
    
    public void onUpdate(final ItemStack armor, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer && TraitEcological.random.nextInt(2400) == 0) {
            ArmorHelper.healArmor(armor, 1, (EntityPlayer)entity, EntityLiving.func_184640_d(armor).func_188454_b());
        }
    }
}
