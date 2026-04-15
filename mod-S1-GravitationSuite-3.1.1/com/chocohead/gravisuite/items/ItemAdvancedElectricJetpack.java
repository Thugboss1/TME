// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import ic2.core.IC2;
import ic2.api.item.ElectricItem;
import com.chocohead.gravisuite.Gravisuite;
import ic2.core.init.Localization;
import net.minecraft.util.text.TextFormatting;
import com.chocohead.gravisuite.GraviKeys;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.util.StackUtil;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.CaseFormat;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import ic2.core.ref.ItemName;
import net.minecraft.inventory.EntityEquipmentSlot;
import ic2.core.item.armor.jetpack.IBoostingJetpack;
import ic2.core.item.armor.ItemArmorElectric;

public class ItemAdvancedElectricJetpack extends ItemArmorElectric implements IBoostingJetpack
{
    protected final String name;
    
    public ItemAdvancedElectricJetpack() {
        this("advancedJetpack");
    }
    
    protected ItemAdvancedElectricJetpack(final String name) {
        this(name, 3000000.0, 30000.0, 3);
    }
    
    protected ItemAdvancedElectricJetpack(final String name, final double maxCharge, final double transferLimit, final int tier) {
        super((ItemName)null, (String)null, EntityEquipmentSlot.CHEST, maxCharge, transferLimit, tier);
        ((ItemAdvancedElectricJetpack)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", this.name = name))).func_77655_b(name);
        this.func_77656_e(27);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("gravisuite:" + CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, this.name), (String)null));
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "gravisuite:textures/armour/" + this.name + ".png";
    }
    
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(4);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public static boolean isJetpackOn(final ItemStack stack) {
        return StackUtil.getOrCreateNbtData(stack).func_74767_n("isFlyActive");
    }
    
    public static boolean isHovering(final ItemStack stack) {
        return StackUtil.getOrCreateNbtData(stack).func_74767_n("hoverMode");
    }
    
    public static boolean switchJetpack(final ItemStack stack) {
        final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(stack);
        final boolean newMode;
        nbt.func_74757_a("isFlyActive", newMode = !nbt.func_74767_n("isFlyActive"));
        return newMode;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(stack);
        byte toggleTimer = nbt.func_74771_c("toggleTimer");
        if (GraviKeys.isFlyKeyDown(player) && toggleTimer == 0) {
            nbt.func_74774_a("toggleTimer", toggleTimer = 10);
            if (!world.field_72995_K) {
                String mode;
                if (switchJetpack(stack)) {
                    mode = TextFormatting.DARK_GREEN + Localization.translate("gravisuite.message.on");
                }
                else {
                    mode = TextFormatting.DARK_RED + Localization.translate("gravisuite.message.off");
                }
                Gravisuite.messagePlayer(player, "gravisuite.message.jetpackSwitch", TextFormatting.YELLOW, mode);
            }
        }
        if (toggleTimer > 0 && !isJetpackOn(stack)) {
            final NBTTagCompound nbtTagCompound = nbt;
            final String s = "toggleTimer";
            --toggleTimer;
            nbtTagCompound.func_74774_a(s, toggleTimer);
        }
    }
    
    public boolean isJetpackActive(final ItemStack stack) {
        return isJetpackOn(stack);
    }
    
    public double getChargeLevel(final ItemStack stack) {
        return ElectricItem.manager.getCharge(stack) / this.getMaxCharge(stack);
    }
    
    public float getPower(final ItemStack stack) {
        return 1.0f;
    }
    
    public float getDropPercentage(final ItemStack stack) {
        return 0.05f;
    }
    
    public float getBaseThrust(final ItemStack stack, final boolean hover) {
        return hover ? 0.65f : 0.3f;
    }
    
    public float getBoostThrust(final EntityPlayer player, final ItemStack stack, final boolean hover) {
        return (IC2.keyboard.isBoostKeyDown(player) && ElectricItem.manager.getCharge(stack) >= 60.0) ? (hover ? 0.07f : 0.09f) : 0.0f;
    }
    
    public boolean useBoostPower(final ItemStack stack, final float boostAmount) {
        return ElectricItem.manager.discharge(stack, 60.0, Integer.MAX_VALUE, true, false, false) > 0.0;
    }
    
    public float getWorldHeightDivisor(final ItemStack stack) {
        return 1.0f;
    }
    
    public float getHoverMultiplier(final ItemStack stack, final boolean upwards) {
        return 0.2f;
    }
    
    public float getHoverBoost(final EntityPlayer player, final ItemStack stack, final boolean up) {
        if (IC2.keyboard.isBoostKeyDown(player) && ElectricItem.manager.getCharge(stack) >= 60.0) {
            if (!player.field_70122_E) {
                ElectricItem.manager.discharge(stack, 60.0, Integer.MAX_VALUE, true, false, false);
            }
            return 2.0f;
        }
        return 1.0f;
    }
    
    public boolean drainEnergy(final ItemStack pack, final int amount) {
        return ElectricItem.manager.discharge(pack, (double)(amount * 6), Integer.MAX_VALUE, true, false, false) > 0.0;
    }
    
    public boolean canProvideEnergy(final ItemStack stack) {
        return true;
    }
    
    public int getEnergyPerDamage() {
        return 0;
    }
    
    public double getDamageAbsorptionRatio() {
        return 0.0;
    }
}
