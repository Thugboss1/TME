// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.ItemDataUtils;
import mekanism.api.gas.Gas;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.LangUtils;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import mekanism.api.gas.GasStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import mekanism.api.gas.IGasItem;

public class ItemGaugeDropper extends ItemMekanism implements IGasItem
{
    public static final int TRANSFER_RATE = 16;
    public static int CAPACITY;
    
    public ItemGaugeDropper() {
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public ItemStack getEmptyItem() {
        final ItemStack empty = new ItemStack((Item)this);
        this.setGas(empty, null);
        return empty;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tabs)) {
            list.add((Object)this.getEmptyItem());
        }
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final double gasRatio = ((this.getGas(stack) != null) ? this.getGas(stack).amount : 0.0) / ItemGaugeDropper.CAPACITY;
        final double fluidRatio = ((FluidUtil.getFluidContained(stack) != null) ? FluidUtil.getFluidContained(stack).amount : 0.0) / ItemGaugeDropper.CAPACITY;
        return 1.0 - Math.max(gasRatio, fluidRatio);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af() && !world.field_72995_K) {
            this.setGas(stack, null);
            FluidUtil.getFluidHandler(stack).drain(ItemGaugeDropper.CAPACITY, true);
            ((EntityPlayerMP)player).func_71120_a(player.field_71070_bA);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        final GasStack gasStack = this.getGas(itemstack);
        final FluidStack fluidStack = FluidUtil.getFluidContained(itemstack);
        if (gasStack == null && fluidStack == null) {
            list.add(LangUtils.localize("gui.empty") + ".");
        }
        else if (gasStack != null) {
            list.add(LangUtils.localize("tooltip.stored") + " " + gasStack.getGas().getLocalizedName() + ": " + gasStack.amount);
        }
        else {
            list.add(LangUtils.localize("tooltip.stored") + " " + fluidStack.getFluid().getLocalizedName(fluidStack) + ": " + fluidStack.amount);
        }
    }
    
    @Override
    public int getRate(final ItemStack itemstack) {
        return 16;
    }
    
    @Override
    public int addGas(final ItemStack itemstack, final GasStack stack) {
        if (this.getGas(itemstack) != null && this.getGas(itemstack).getGas() != stack.getGas()) {
            return 0;
        }
        final int toUse = Math.min(this.getMaxGas(itemstack) - this.getStored(itemstack), Math.min(this.getRate(itemstack), stack.amount));
        this.setGas(itemstack, new GasStack(stack.getGas(), this.getStored(itemstack) + toUse));
        return toUse;
    }
    
    @Override
    public GasStack removeGas(final ItemStack itemstack, final int amount) {
        if (this.getGas(itemstack) == null) {
            return null;
        }
        final Gas type = this.getGas(itemstack).getGas();
        final int gasToUse = Math.min(this.getStored(itemstack), Math.min(this.getRate(itemstack), amount));
        this.setGas(itemstack, new GasStack(type, this.getStored(itemstack) - gasToUse));
        return new GasStack(type, gasToUse);
    }
    
    private int getStored(final ItemStack itemstack) {
        return (this.getGas(itemstack) != null) ? this.getGas(itemstack).amount : 0;
    }
    
    @Override
    public boolean canReceiveGas(final ItemStack itemstack, final Gas type) {
        return this.getGas(itemstack) == null || this.getGas(itemstack).getGas() == type;
    }
    
    @Override
    public boolean canProvideGas(final ItemStack itemstack, final Gas type) {
        return this.getGas(itemstack) != null && (type == null || this.getGas(itemstack).getGas() == type);
    }
    
    private GasStack getGas_do(final ItemStack itemstack) {
        return GasStack.readFromNBT(ItemDataUtils.getCompound(itemstack, "gasStack"));
    }
    
    @Override
    public GasStack getGas(final ItemStack itemstack) {
        return this.getGas_do(itemstack);
    }
    
    @Override
    public void setGas(final ItemStack itemstack, final GasStack stack) {
        if (stack == null || stack.amount == 0) {
            ItemDataUtils.removeData(itemstack, "gasStack");
        }
        else {
            final int amount = Math.max(0, Math.min(stack.amount, this.getMaxGas(itemstack)));
            final GasStack gasStack = new GasStack(stack.getGas(), amount);
            ItemDataUtils.setCompound(itemstack, "gasStack", gasStack.write(new NBTTagCompound()));
        }
    }
    
    @Override
    public int getMaxGas(final ItemStack itemstack) {
        return ItemGaugeDropper.CAPACITY;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemStack(stack, ItemGaugeDropper.CAPACITY);
    }
    
    static {
        ItemGaugeDropper.CAPACITY = 1000;
    }
}
