// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.world.World;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.DamageSource;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ModTravelNight extends AbstractTravelGoggles
{
    public ModTravelNight() {
        super(VisionType.NIGHT_VISION);
    }
    
    @Override
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
        final GogglesData data = (GogglesData)modtag.getTagData((Class)GogglesData.class);
        if (!data.goggles) {
            ArmorHelper.damageArmor(armor, DamageSource.field_76377_j, 3, player, EntityEquipmentSlot.HEAD.func_188454_b());
        }
        super.onKeybinding(armor, player);
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
        final GogglesData data = (GogglesData)modtag.getTagData((Class)GogglesData.class);
        if (data.goggles) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 300, -44, false, false));
            if (!world.field_72995_K && player.field_70173_aa % 100 == 0) {
                ArmorHelper.damageArmor(armor, DamageSource.field_76377_j, 1, player, EntityEquipmentSlot.HEAD.func_188454_b());
            }
        }
    }
    
    @Override
    public void onArmorRemoved(final ItemStack armor, final EntityPlayer player, final int slot) {
        if (player.func_70644_a(MobEffects.field_76439_r)) {
            final PotionEffect effect = player.func_70660_b(MobEffects.field_76439_r);
            if (effect != null && effect.func_76458_c() == -44) {
                player.func_184589_d(MobEffects.field_76439_r);
            }
        }
    }
}
