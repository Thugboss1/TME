// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumRarity;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.client.renderers.models.gear.ModelVoidFortressArmor;
import thaumcraft.api.items.IGoggles;
import thaumcraft.api.items.IWarpingGear;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemVoidFortressArmor extends ItemArmor implements ISpecialArmor, IWarpingGear, IGoggles
{
    public static ItemArmor.ArmorMaterial MATERIAL;
    @SideOnly(Side.CLIENT)
    private ModelVoidFortressArmor modelArmor;
    @SideOnly(Side.CLIENT)
    private ModelVoidFortressArmor modelLegs;
    
    public ItemVoidFortressArmor(final String name, final ItemArmor.ArmorMaterial material, final int renderIndex, final EntityEquipmentSlot equipmentSlot) {
        super(material, renderIndex, equipmentSlot);
        this.setRegistryName("thaumicwonders", name);
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entity, final ItemStack itemStack, final EntityEquipmentSlot slot, final ModelBiped _default) {
        final EntityEquipmentSlot type = ((ItemArmor)itemStack.func_77973_b()).field_77881_a;
        final float f = (type == EntityEquipmentSlot.LEGS) ? 0.5f : 1.0f;
        ModelVoidFortressArmor model;
        if (type == EntityEquipmentSlot.LEGS) {
            if (this.modelLegs == null) {
                this.modelLegs = new ModelVoidFortressArmor(f);
            }
            model = this.modelLegs;
        }
        else {
            if (this.modelArmor == null) {
                this.modelArmor = new ModelVoidFortressArmor(f);
            }
            model = this.modelArmor;
        }
        return CustomArmorHelper.getCustomArmorModel(entity, itemStack, slot, (ModelBiped)model);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "thaumicwonders:textures/entities/armor/void_fortress_armor.png";
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return repair.func_77969_a(new ItemStack(ItemsTC.ingots, 1, 1)) || super.func_82789_a(toRepair, repair);
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        super.onArmorTick(world, player, itemStack);
        if (!world.field_72995_K && itemStack.func_77952_i() > 0 && player.field_70173_aa % 20 == 0) {
            itemStack.func_77972_a(-1, (EntityLivingBase)player);
        }
    }
    
    public int getWarp(final ItemStack itemstack, final EntityPlayer player) {
        return 3;
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        int priority = 0;
        double ratio = this.field_77879_b / 25.0;
        if (source.func_82725_o()) {
            priority = 1;
            ratio = this.field_77879_b / 35.0;
        }
        else if (source.func_76347_k() || source.func_94541_c()) {
            priority = 1;
            ratio = this.field_77879_b / 20.0;
        }
        else if (source.func_76363_c()) {
            priority = 0;
            ratio = 0.0;
        }
        final ISpecialArmor.ArmorProperties ap = new ISpecialArmor.ArmorProperties(priority, ratio, armor.func_77958_k() - armor.func_77952_i() + 1);
        final EntityEquipmentSlot[] slots = { EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.HEAD };
        int set = 0;
        for (final EntityEquipmentSlot equipmentSlot : slots) {
            final ItemStack piece = player.func_184582_a(equipmentSlot);
            if (!piece.func_190926_b() && piece.func_77973_b() instanceof ItemVoidFortressArmor) {
                ++set;
            }
        }
        if (set >= 2) {
            final ISpecialArmor.ArmorProperties armorProperties = ap;
            ++armorProperties.Armor;
            final ISpecialArmor.ArmorProperties armorProperties2 = ap;
            ++armorProperties2.Toughness;
        }
        if (set >= 3) {
            final ISpecialArmor.ArmorProperties armorProperties3 = ap;
            ++armorProperties3.Armor;
        }
        if (player instanceof EntityPlayer) {
            final EntityPlayer ep = (EntityPlayer)player;
            final IPlayerWarp warp = ThaumcraftCapabilities.getWarp(ep);
            if (warp != null) {
                final int pw = Math.min(100, warp.get(IPlayerWarp.EnumWarpType.PERMANENT));
                final ISpecialArmor.ArmorProperties armorProperties4 = ap;
                armorProperties4.Toughness += pw / 25.0;
            }
        }
        return ap;
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        final EntityEquipmentSlot[] slots = { EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.HEAD };
        int set = 0;
        int armorRating = 0;
        for (final EntityEquipmentSlot equipmentSlot : slots) {
            final ItemStack piece = player.func_184582_a(equipmentSlot);
            if (!piece.func_190926_b() && piece.func_77973_b() instanceof ItemVoidFortressArmor) {
                ++set;
            }
        }
        if (set >= 2) {
            ++armorRating;
        }
        if (set >= 3) {
            ++armorRating;
        }
        return armorRating;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        if (source != DamageSource.field_76379_h) {
            stack.func_77972_a(damage, entity);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.GOLD + I18n.func_135052_a("enchantment.special.warpshell", new Object[0]));
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public boolean showIngamePopups(final ItemStack itemstack, final EntityLivingBase player) {
        if (itemstack != null && itemstack.func_77973_b() instanceof ItemArmor) {
            final ItemArmor armor = (ItemArmor)itemstack.func_77973_b();
            return armor.field_77881_a == EntityEquipmentSlot.HEAD;
        }
        return false;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.EPIC;
    }
    
    static {
        ItemVoidFortressArmor.MATERIAL = EnumHelper.addArmorMaterial("VOID_FORTRESS", "VOID_FORTRESS", 50, new int[] { 4, 7, 9, 4 }, 15, SoundEvents.field_187725_r, 3.0f);
    }
}
