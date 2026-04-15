// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.ItemDataUtils;
import mekanism.api.gas.Gas;
import mekanism.common.MekanismFluids;
import mekanism.common.config.MekanismConfig;
import mekanism.common.MekanismItems;
import mekanism.client.render.ModelCustomArmor;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.api.gas.GasStack;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.common.ISpecialArmor;
import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemArmor;

public class ItemJetpack extends ItemArmor implements IGasItem, ISpecialArmor
{
    public int TRANSFER_RATE;
    
    public ItemJetpack() {
        super(EnumHelper.addArmorMaterial("JETPACK", "jetpack", 0, new int[] { 0, 0, 0, 0 }, 0, SoundEvents.field_187719_p, 0.0f), 0, EntityEquipmentSlot.CHEST);
        this.TRANSFER_RATE = 16;
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - ((this.getGas(stack) != null) ? this.getGas(stack).amount : 0.0) / this.getMaxGas(stack);
    }
    
    public int getRGBDurabilityForDisplay(@Nonnull final ItemStack stack) {
        return MathHelper.func_181758_c(Math.max(0.0f, (float)(1.0 - this.getDurabilityForDisplay(stack))) / 3.0f, 1.0f, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        final GasStack gasStack = this.getGas(itemstack);
        if (gasStack == null) {
            list.add(LangUtils.localize("tooltip.noGas") + ".");
        }
        else {
            list.add(LangUtils.localize("tooltip.stored") + " " + gasStack.getGas().getLocalizedName() + ": " + gasStack.amount);
        }
        list.add(EnumColor.GREY + LangUtils.localize("tooltip.mode") + ": " + EnumColor.GREY + this.getMode(itemstack).getName());
    }
    
    public boolean isValidArmor(final ItemStack stack, final EntityEquipmentSlot armorType, final Entity entity) {
        return armorType == EntityEquipmentSlot.CHEST;
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "mekanism:render/NullArmor.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        final ModelCustomArmor model = ModelCustomArmor.INSTANCE;
        if (this == MekanismItems.Jetpack) {
            model.modelType = ModelCustomArmor.ArmorModel.JETPACK;
        }
        else if (this == MekanismItems.ArmoredJetpack) {
            model.modelType = ModelCustomArmor.ArmorModel.ARMOREDJETPACK;
        }
        return model;
    }
    
    public void incrementMode(final ItemStack stack) {
        this.setMode(stack, this.getMode(stack).increment());
    }
    
    public void useGas(final ItemStack stack) {
        final GasStack gas = this.getGas(stack);
        if (gas != null) {
            this.setGas(stack, new GasStack(gas.getGas(), gas.amount - 1));
        }
    }
    
    public int getMaxGas(final ItemStack itemstack) {
        return MekanismConfig.current().general.maxJetpackGas.val();
    }
    
    public int getRate(final ItemStack itemstack) {
        return this.TRANSFER_RATE;
    }
    
    public int addGas(final ItemStack itemstack, final GasStack stack) {
        if (this.getGas(itemstack) != null && this.getGas(itemstack).getGas() != stack.getGas()) {
            return 0;
        }
        if (stack.getGas() != MekanismFluids.Hydrogen) {
            return 0;
        }
        final int toUse = Math.min(this.getMaxGas(itemstack) - this.getStored(itemstack), Math.min(this.getRate(itemstack), stack.amount));
        this.setGas(itemstack, new GasStack(stack.getGas(), this.getStored(itemstack) + toUse));
        return toUse;
    }
    
    public GasStack removeGas(final ItemStack itemstack, final int amount) {
        return null;
    }
    
    public int getStored(final ItemStack itemstack) {
        return (this.getGas(itemstack) != null) ? this.getGas(itemstack).amount : 0;
    }
    
    public boolean canReceiveGas(final ItemStack itemstack, final Gas type) {
        return type == MekanismFluids.Hydrogen;
    }
    
    public boolean canProvideGas(final ItemStack itemstack, final Gas type) {
        return false;
    }
    
    public JetpackMode getMode(final ItemStack stack) {
        return JetpackMode.values()[ItemDataUtils.getInt(stack, "mode")];
    }
    
    public void setMode(final ItemStack stack, final JetpackMode mode) {
        ItemDataUtils.setInt(stack, "mode", mode.ordinal());
    }
    
    public GasStack getGas(final ItemStack itemstack) {
        return GasStack.readFromNBT(ItemDataUtils.getCompound(itemstack, "stored"));
    }
    
    public void setGas(final ItemStack itemstack, final GasStack stack) {
        if (stack == null || stack.amount == 0) {
            ItemDataUtils.removeData(itemstack, "stored");
        }
        else {
            final int amount = Math.max(0, Math.min(stack.amount, this.getMaxGas(itemstack)));
            final GasStack gasStack = new GasStack(stack.getGas(), amount);
            ItemDataUtils.setCompound(itemstack, "stored", gasStack.write(new NBTTagCompound()));
        }
    }
    
    public ItemStack getEmptyItem() {
        final ItemStack empty = new ItemStack((Item)this);
        this.setGas(empty, null);
        return empty;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        final ItemStack empty = new ItemStack((Item)this);
        this.setGas(empty, null);
        list.add((Object)empty);
        final ItemStack filled = new ItemStack((Item)this);
        this.setGas(filled, new GasStack(MekanismFluids.Hydrogen, ((IGasItem)filled.func_77973_b()).getMaxGas(filled)));
        list.add((Object)filled);
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, @Nonnull final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (this == MekanismItems.Jetpack) {
            return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
        }
        if (this == MekanismItems.ArmoredJetpack) {
            return new ISpecialArmor.ArmorProperties(1, MekanismConfig.current().general.armoredJetpackDamageRatio.val(), MekanismConfig.current().general.armoredJetpackDamageMax.val());
        }
        return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
    }
    
    public int getArmorDisplay(final EntityPlayer player, @Nonnull final ItemStack armor, final int slot) {
        if (armor.func_77973_b() == MekanismItems.Jetpack) {
            return 0;
        }
        if (armor.func_77973_b() == MekanismItems.ArmoredJetpack) {
            return 12;
        }
        return 0;
    }
    
    public void damageArmor(final EntityLivingBase entity, @Nonnull final ItemStack stack, final DamageSource source, final int damage, final int slot) {
    }
    
    public enum JetpackMode
    {
        NORMAL("tooltip.jetpack.regular", EnumColor.DARK_GREEN), 
        HOVER("tooltip.jetpack.hover", EnumColor.DARK_AQUA), 
        DISABLED("tooltip.jetpack.disabled", EnumColor.DARK_RED);
        
        private String unlocalized;
        private EnumColor color;
        
        private JetpackMode(final String s, final EnumColor c) {
            this.unlocalized = s;
            this.color = c;
        }
        
        public JetpackMode increment() {
            return (this.ordinal() < values().length - 1) ? values()[this.ordinal() + 1] : values()[0];
        }
        
        public String getName() {
            return this.color + LangUtils.localize(this.unlocalized);
        }
    }
}
