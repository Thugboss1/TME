// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.manaweave;

import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.item.IManaProficiencyArmor;
import vazkii.botania.api.mana.IManaDiscountArmor;

public class ItemManaweaveHelm extends ItemManaweaveArmor implements IManaDiscountArmor, IManaProficiencyArmor
{
    private static final int MANA_PER_DAMAGE = 30;
    
    public ItemManaweaveHelm() {
        super(EntityEquipmentSlot.HEAD, "manaweaveHelm");
    }
    
    @Override
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.35f : 0.0f;
    }
    
    @Override
    public boolean shouldGiveProficiency(final ItemStack stack, final EntityEquipmentSlot slot, final EntityPlayer player) {
        return this.hasArmorSet(player);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!world.field_72995_K && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExact(stack, player, 60, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    @Override
    public void damageArmor(final EntityLivingBase entity, @Nonnull final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        ToolCommons.damageItem(stack, damage, entity, 30);
    }
}
