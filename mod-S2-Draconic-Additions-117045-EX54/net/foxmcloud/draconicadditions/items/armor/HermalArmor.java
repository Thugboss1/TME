// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.foxmcloud.draconicadditions.DAConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.foxmcloud.draconicadditions.client.model.ModelPotatoArmor;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemArmor;

public class HermalArmor extends ChaoticArmor
{
    private static ItemArmor.ArmorMaterial hermalMaterial;
    @SideOnly(Side.CLIENT)
    public ModelBiped model;
    
    public HermalArmor(final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(HermalArmor.hermalMaterial, renderIndexIn, equipmentSlotIn);
    }
    
    public HermalArmor(final ItemArmor.ArmorMaterial materialIn, final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (RecipeManager.isEnabled((Object)DAFeatures.hermal) && this.func_194125_a(tab)) {
            final ItemStack stack = new ItemStack((Item)this);
            this.setChaosStable(stack, true);
            this.modifyEnergy(stack, this.getCapacity(stack));
            subItems.add((Object)stack);
            if (this.getMaxUpgradeLevel(stack, "") > 0) {
                final ItemStack uberStack = new ItemStack((Item)this);
                this.setChaosStable(uberStack, true);
                for (final String upgrade : this.getValidUpgrades(uberStack)) {
                    UpgradeHelper.setUpgradeLevel(uberStack, upgrade, this.getMaxUpgradeLevel(uberStack, upgrade));
                }
                this.modifyEnergy(uberStack, this.getCapacity(uberStack));
                subItems.add((Object)uberStack);
            }
        }
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return ArmorStats.HERMAL_UPGRADE_LEVEL;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        if (ToolConfigHelper.getBooleanField("hideArmor", itemStack)) {
            if (this.model_invisible == null) {
                this.model_invisible = new ModelBiped() {
                    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
                    }
                };
            }
            return this.model_invisible;
        }
        if (DEConfig.disable3DModels) {
            return super.getArmorModel(entityLiving, itemStack, armorSlot, _default);
        }
        if (this.model == null) {
            if (this.field_77881_a == EntityEquipmentSlot.HEAD) {
                this.model = new ModelPotatoArmor(0.5f, true, false, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
                this.model = new ModelPotatoArmor(1.5f, false, true, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
                this.model = new ModelPotatoArmor(1.5f, false, false, true, false);
            }
            else {
                this.model = new ModelPotatoArmor(1.0f, false, false, false, true);
            }
            this.model.field_78116_c.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
            this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
            this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        }
        if (entityLiving == null) {
            return this.model;
        }
        this.model.field_78117_n = entityLiving.func_70093_af();
        this.model.field_78093_q = entityLiving.func_184218_aH();
        this.model.field_78091_s = entityLiving.func_70631_g_();
        this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
        this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
        this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
        this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
        this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        return this.model;
    }
    
    @Override
    public float getProtectionPoints(final ItemStack stack) {
        final float points = ArmorStats.HERMAL_BASE_SHIELD_CAPACITY * this.getProtectionShare();
        return points;
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!stack.func_190926_b()) {
            if (!this.isChaosStable(stack)) {
                this.setChaosStable(stack, true);
            }
            final HermalArmor armor = (HermalArmor)stack.func_77973_b();
            armor.modifyEnergy(stack, DAConfig.HERMAL_RF);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(I18n.func_135052_a("item.draconicadditions:hermal.lore", new Object[0]));
        tooltip.add(I18n.func_135052_a("item.draconicadditions:hermal.lore2", new Object[0]));
        super.func_77624_a(stack, playerIn, tooltip, advanced);
    }
    
    @Override
    public float getRecoveryRate(final ItemStack stack) {
        return (float)ArmorStats.HERMAL_SHIELD_RECOVERY;
    }
    
    @Override
    public int getEnergyPerProtectionPoint() {
        return ArmorStats.HERMAL_SHIELD_RECHARGE_COST;
    }
    
    @Override
    protected int getCapacity(final ItemStack stack) {
        return ArmorStats.HERMAL_BASE_CAPACITY;
    }
    
    @Override
    protected int getMaxReceive(final ItemStack stack) {
        return ArmorStats.HERMAL_MAX_RECIEVE;
    }
    
    static {
        HermalArmor.hermalMaterial = EnumHelper.addArmorMaterial("hermalArmor", "draconicadditions:hermal_armor", -1, new int[] { 8, 14, 20, 8 }, 0, SoundEvents.field_187728_s, 0.0f);
    }
}
