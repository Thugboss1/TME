// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.MekanismFluids;
import mekanism.common.config.MekanismConfig;
import mekanism.api.gas.Gas;
import mekanism.client.render.ModelCustomArmor;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.api.gas.GasStack;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemArmor;

public class ItemScubaTank extends ItemArmor implements IGasItem
{
    public int TRANSFER_RATE;
    
    public ItemScubaTank() {
        super(EnumHelper.addArmorMaterial("SCUBATANK", "scubatank", 0, new int[] { 0, 0, 0, 0 }, 0, SoundEvents.field_187719_p, 0.0f), 0, EntityEquipmentSlot.CHEST);
        this.TRANSFER_RATE = 16;
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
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
        list.add(EnumColor.GREY + LangUtils.localize("tooltip.flowing") + ": " + (this.getFlowing(itemstack) ? EnumColor.DARK_GREEN : EnumColor.DARK_RED) + this.getFlowingStr(itemstack));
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
    
    public boolean isValidArmor(final ItemStack stack, final EntityEquipmentSlot armorType, final Entity entity) {
        return armorType == EntityEquipmentSlot.CHEST;
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "mekanism:render/NullArmor.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        final ModelCustomArmor model = ModelCustomArmor.INSTANCE;
        model.modelType = ModelCustomArmor.ArmorModel.SCUBATANK;
        return model;
    }
    
    public void useGas(final ItemStack itemstack) {
        final GasStack gas = this.getGas(itemstack);
        if (gas != null) {
            this.setGas(itemstack, new GasStack(gas.getGas(), gas.amount - 1));
        }
    }
    
    public GasStack useGas(final ItemStack itemstack, final int amount) {
        final GasStack gas = this.getGas(itemstack);
        if (gas == null) {
            return null;
        }
        final Gas type = gas.getGas();
        final int gasToUse = Math.min(gas.amount, Math.min(this.getRate(itemstack), amount));
        this.setGas(itemstack, new GasStack(type, gas.amount - gasToUse));
        return new GasStack(type, gasToUse);
    }
    
    public int getMaxGas(final ItemStack itemstack) {
        return MekanismConfig.current().general.maxScubaGas.val();
    }
    
    public int getRate(final ItemStack itemstack) {
        return this.TRANSFER_RATE;
    }
    
    public int addGas(final ItemStack itemstack, final GasStack stack) {
        if (this.getGas(itemstack) != null && this.getGas(itemstack).getGas() != stack.getGas()) {
            return 0;
        }
        if (stack.getGas() != MekanismFluids.Oxygen) {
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
    
    public void toggleFlowing(final ItemStack stack) {
        this.setFlowing(stack, !this.getFlowing(stack));
    }
    
    public boolean getFlowing(final ItemStack stack) {
        return ItemDataUtils.getBoolean(stack, "flowing");
    }
    
    public String getFlowingStr(final ItemStack stack) {
        final boolean flowing = this.getFlowing(stack);
        return LangUtils.localize("tooltip." + (flowing ? "yes" : "no"));
    }
    
    public void setFlowing(final ItemStack stack, final boolean flowing) {
        ItemDataUtils.setBoolean(stack, "flowing", flowing);
    }
    
    public boolean canReceiveGas(final ItemStack itemstack, final Gas type) {
        return type == MekanismFluids.Oxygen;
    }
    
    public boolean canProvideGas(final ItemStack itemstack, final Gas type) {
        return false;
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
        this.setGas(filled, new GasStack(MekanismFluids.Oxygen, ((IGasItem)filled.func_77973_b()).getMaxGas(filled)));
        list.add((Object)filled);
    }
}
