// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.item.addon.FortuneAddonItem;
import net.minecraftforge.common.util.FakePlayer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import com.buuz135.industrial.IndustrialForegoing;
import com.robrit.moofluids.common.entity.EntityFluidCow;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraftforge.common.IShearable;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.entity.passive.EntityAnimal;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.api.IAcceptsFortuneAddon;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class AnimalResourceHarvesterTile extends WorkingAreaElectricMachine implements IAcceptsFortuneAddon
{
    private ItemStackHandler outItems;
    private IFluidTank tank;
    
    public AnimalResourceHarvesterTile() {
        super(AnimalResourceHarvesterTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addSimpleFluidTank(8000, "tank", EnumDyeColor.WHITE, 50, 25, FluidTankType.OUTPUT, fluidStack -> false, fluidStack -> true);
        this.outItems = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                AnimalResourceHarvesterTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outItems, EnumDyeColor.ORANGE, "Output Items", 93, 25, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outItems, "outItems");
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final List<EntityAnimal> animals = this.field_145850_b.func_72872_a((Class)EntityAnimal.class, this.getWorkingArea());
        boolean hasWorked = false;
        final int fortune = this.getFortuneLevel();
        for (final EntityAnimal living : animals) {
            if (!ItemStackUtils.isInventoryFull(this.outItems) && living instanceof IShearable && ((IShearable)living).isShearable(new ItemStack((Item)Items.field_151097_aZ), (IBlockAccess)this.field_145850_b, living.func_180425_c())) {
                final List<ItemStack> stacks = ((IShearable)living).onSheared(new ItemStack((Item)Items.field_151097_aZ), (IBlockAccess)this.field_145850_b, (BlockPos)null, fortune);
                for (final ItemStack stack : stacks) {
                    ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, false);
                }
                hasWorked = true;
            }
            if (this.tank.getFluidAmount() <= 7000 && (!Loader.isModLoaded("moofluids") || this.tank.getFluidAmount() <= 0 || !(living instanceof EntityFluidCow) || ((EntityFluidCow)living).getEntityFluid() == this.tank.getFluid().getFluid())) {
                final FakePlayer player = IndustrialForegoing.getFakePlayer(this.field_145850_b);
                player.func_70107_b(living.field_70165_t, living.field_70163_u, living.field_70161_v);
                player.func_184611_a(EnumHand.MAIN_HAND, new ItemStack(Items.field_151133_ar));
                if (!living.func_184645_a((EntityPlayer)player, EnumHand.MAIN_HAND)) {
                    continue;
                }
                final ItemStack stack2 = player.func_184586_b(EnumHand.MAIN_HAND);
                if (!stack2.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                    continue;
                }
                final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)stack2.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                this.tank.fill(fluidHandlerItem.drain(Integer.MAX_VALUE, true), true);
                hasWorked = true;
            }
        }
        for (final EntitySquid animal : this.field_145850_b.func_72872_a((Class)EntitySquid.class, this.getWorkingArea())) {
            if (!ItemStackUtils.isInventoryFull(this.outItems) && this.field_145850_b.field_73012_v.nextBoolean() && this.field_145850_b.field_73012_v.nextBoolean() && this.field_145850_b.field_73012_v.nextBoolean() && this.field_145850_b.field_73012_v.nextBoolean()) {
                ItemHandlerHelper.insertItem((IItemHandler)this.outItems, new ItemStack(Items.field_151100_aR), false);
                hasWorked = true;
            }
        }
        return hasWorked ? 1.0f : 0.0f;
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.tank);
    }
    
    @Override
    public int getFortuneLevel() {
        return this.hasAddon((Class)FortuneAddonItem.class) ? ((FortuneAddonItem)this.getAddon((Class)FortuneAddonItem.class)).getLevel(this.getAddonStack((Class)FortuneAddonItem.class)) : 0;
    }
}
