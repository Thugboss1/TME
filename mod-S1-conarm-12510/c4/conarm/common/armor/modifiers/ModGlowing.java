// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import slimeknights.tconstruct.shared.TinkerCommons;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModGlowing extends ArmorModifierTrait
{
    public ModGlowing() {
        super("glowing", 16777130);
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (!world.field_72995_K) {
            final BlockPos pos = player.func_180425_c();
            if (world.func_175671_l(pos) < 8) {
                for (final BlockPos candidate : new BlockPos[] { pos, pos.func_177984_a(), pos.func_177978_c(), pos.func_177974_f(), pos.func_177968_d(), pos.func_177976_e(), pos.func_177977_b() }) {
                    if (TinkerCommons.blockGlow.addGlow(world, candidate, EnumFacing.values()[ModGlowing.random.nextInt(6)])) {
                        ArmorHelper.damageArmor(armor, DamageSource.func_76365_a(player), 1, player);
                        return;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.FEET && super.canApplyCustom(stack);
    }
}
