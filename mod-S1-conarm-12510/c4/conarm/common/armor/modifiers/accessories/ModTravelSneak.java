// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import net.minecraft.entity.EntityLivingBase;
import c4.conarm.common.armor.modifiers.ArmorModifiers;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.entity.EntityLiving;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.common.MinecraftForge;

public class ModTravelSneak extends AbstractToggleAccessoryModifier
{
    public ModTravelSneak() {
        super("travel_sneak", true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onPlayerVisibility(final PlayerEvent.Visibility evt) {
        final EntityPlayer player = evt.getEntityPlayer();
        final ItemStack stack = player.func_184582_a(EntityEquipmentSlot.CHEST);
        if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack) && TinkerUtil.hasModifier(TagUtil.getTagSafe(stack), this.identifier)) {
            evt.modifyVisibility(0.5);
        }
    }
    
    @Override
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (this.getToggleData(armor).toggle) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76441_p, 100, -44, false, false));
        }
        super.onArmorTick(armor, world, player);
    }
    
    @Override
    public void onArmorRemoved(final ItemStack armor, final EntityPlayer player, final int slot) {
        if (player.func_70644_a(MobEffects.field_76441_p)) {
            final PotionEffect effect = player.func_70660_b(MobEffects.field_76441_p);
            if (effect != null && effect.func_76458_c() == -44) {
                player.func_184589_d(MobEffects.field_76441_p);
            }
        }
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.CHEST && super.canApplyCustom(stack);
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return otherModifier != ArmorModifiers.modConcealed;
    }
    
    @Override
    public boolean disableRendering(final ItemStack armor, final EntityLivingBase entityLivingBase) {
        return this.getToggleData(armor).toggle;
    }
}
