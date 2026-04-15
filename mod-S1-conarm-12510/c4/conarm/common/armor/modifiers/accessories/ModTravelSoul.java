// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import c4.conarm.ConstructsArmory;
import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import c4.conarm.common.armor.traits.TraitUtils;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.DamageSource;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ModTravelSoul extends AbstractTravelGoggles
{
    public ModTravelSoul() {
        super(VisionType.SOUL);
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
            final int radius = 20;
            final BlockPos pos = player.func_180425_c();
            final List<Entity> entities = player.field_70170_p.func_175674_a((Entity)player, new AxisAlignedBB((double)(pos.func_177958_n() - radius), (double)(pos.func_177956_o() - radius), (double)(pos.func_177952_p() - radius), (double)(pos.func_177958_n() + radius), (double)(pos.func_177956_o() + radius), (double)(pos.func_177952_p() + radius)), (Predicate)TraitUtils.IS_LIVING);
            for (final Entity entity : entities) {
                ConstructsArmory.proxy.generateParticle(entity);
            }
            if (!world.field_72995_K && player.field_70173_aa % 100 == 0) {
                ArmorHelper.damageArmor(armor, DamageSource.field_76377_j, 1, player, EntityEquipmentSlot.HEAD.func_188454_b());
            }
        }
    }
}
