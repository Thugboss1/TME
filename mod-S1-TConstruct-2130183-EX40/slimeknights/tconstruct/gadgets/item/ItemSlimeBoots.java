// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.item;

import net.minecraftforge.common.util.EnumHelper;
import slimeknights.tconstruct.library.Util;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.SlimeBounceHandler;
import net.minecraft.init.SoundEvents;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import slimeknights.tconstruct.tools.common.network.BouncedPacket;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import javax.annotation.Nonnull;
import slimeknights.mantle.util.LocUtils;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import slimeknights.tconstruct.shared.block.BlockSlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import slimeknights.mantle.item.ItemArmorTooltip;

public class ItemSlimeBoots extends ItemArmorTooltip
{
    public static ItemArmor.ArmorMaterial SLIME_MATERIAL;
    
    public ItemSlimeBoots() {
        super(ItemSlimeBoots.SLIME_MATERIAL, 0, EntityEquipmentSlot.FEET);
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabGadgets);
        this.func_77625_d(1);
        this.func_77656_e(200);
    }
    
    public boolean isValidArmor(final ItemStack stack, final EntityEquipmentSlot armorType, final Entity entity) {
        return armorType == EntityEquipmentSlot.FEET;
    }
    
    public ItemStack onItemRightClick(final ItemStack stack, final World world, final EntityPlayer player) {
        final ItemStack itemstack = player.func_184582_a(EntityEquipmentSlot.FEET);
        if (itemstack.func_190926_b()) {
            player.func_184201_a(EntityEquipmentSlot.FEET, stack.func_77946_l());
            stack.func_190918_g(1);
        }
        return stack;
    }
    
    public boolean func_82816_b_(final ItemStack stack) {
        return true;
    }
    
    public int func_82814_b(final ItemStack stack) {
        final BlockSlime.SlimeType type = BlockSlime.SlimeType.fromMeta(stack.func_77960_j());
        return type.getBallColor();
    }
    
    public boolean hasOverlay(final ItemStack stack) {
        return true;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + LocUtils.makeLocString(BlockSlime.SlimeType.values()[0].name());
    }
    
    @SubscribeEvent
    public void onFall(final LivingFallEvent event) {
        final EntityLivingBase entity = event.getEntityLiving();
        if (entity == null) {
            return;
        }
        final ItemStack feet = entity.func_184582_a(EntityEquipmentSlot.FEET);
        if (feet.func_77973_b() != this) {
            return;
        }
        if (event.getDistance() >= 10.0f) {
            feet.func_77972_a(1, entity);
        }
        final boolean isClient = entity.func_130014_f_().field_72995_K;
        if (!entity.func_70093_af() && event.getDistance() > 2.0f) {
            event.setDamageMultiplier(0.0f);
            entity.field_70143_R = 0.0f;
            if (isClient) {
                final EntityLivingBase entityLivingBase = entity;
                entityLivingBase.field_70181_x *= -0.9;
                entity.field_70160_al = true;
                entity.field_70122_E = false;
                final double f = 0.9500000000000001;
                final EntityLivingBase entityLivingBase2 = entity;
                entityLivingBase2.field_70159_w /= f;
                final EntityLivingBase entityLivingBase3 = entity;
                entityLivingBase3.field_70179_y /= f;
                TinkerNetwork.sendToServer((AbstractPacket)new BouncedPacket());
            }
            else {
                event.setCanceled(true);
            }
            entity.func_184185_a(SoundEvents.field_187886_fs, 1.0f, 1.0f);
            SlimeBounceHandler.addBounceHandler(entity, entity.field_70181_x);
        }
        else if (!isClient && entity.func_70093_af()) {
            event.setDamageMultiplier(0.2f);
        }
    }
    
    static {
        ItemSlimeBoots.SLIME_MATERIAL = EnumHelper.addArmorMaterial("SLIME", Util.resource("slime"), 0, new int[] { 0, 0, 0, 0 }, 0, SoundEvents.field_187884_fr, 0.0f);
    }
}
