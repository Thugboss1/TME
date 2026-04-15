// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import com.buuz135.industrial.item.addon.AdultFilterAddonItem;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.proxy.BlockRegistry;
import com.buuz135.industrial.proxy.CommonProxy;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import com.buuz135.industrial.utils.WorkUtils;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.api.IAcceptsAdultFilter;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class MobSlaughterFactoryTile extends WorkingAreaElectricMachine implements IAcceptsAdultFilter
{
    private IFluidTank outMeat;
    private IFluidTank outPink;
    
    public MobSlaughterFactoryTile() {
        super(MobSlaughterFactoryTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.outMeat = this.addFluidTank((Fluid)FluidsRegistry.MEAT, 8000, EnumDyeColor.BROWN, "Meat tank", new BoundingRectangle(46, 25, 18, 54));
        this.outPink = this.addSimpleFluidTank(8000, "Pink Slime Tank", EnumDyeColor.PINK, 66, 25, FluidTankType.OUTPUT, fluidStack -> false, fluidStack -> true);
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final AxisAlignedBB area = this.getWorkingArea();
        final List<EntityLiving> mobs = this.func_145831_w().func_72872_a((Class)EntityLiving.class, area);
        mobs.removeIf(entityLiving -> entityLiving.field_70128_L);
        if (this.hasAddon()) {
            mobs.removeIf(entityLiving -> entityLiving instanceof EntityAgeable && entityLiving.func_70631_g_());
        }
        if (mobs.size() == 0) {
            return 0.0f;
        }
        final EntityLiving mob = mobs.get(this.func_145831_w().field_73012_v.nextInt(mobs.size()));
        double health = mob.func_110143_aJ();
        mob.func_70097_a(CommonProxy.custom, (float)BlockRegistry.mobSlaughterFactoryBlock.getDamage());
        health -= mob.func_110143_aJ();
        if (health > 0.0) {
            mob.func_184174_b(false);
            this.outMeat.fill(new FluidStack((Fluid)FluidsRegistry.MEAT, (int)(health * BlockRegistry.mobSlaughterFactoryBlock.getMeatValue())), true);
            this.outPink.fill(new FluidStack((Fluid)FluidsRegistry.PINK_SLIME, (int)health * ((mob instanceof EntityAnimal) ? 8 : 1)), true);
            return 1.0f;
        }
        return 0.0f;
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.outMeat);
    }
    
    @Override
    public boolean hasAddon() {
        return this.hasAddon((Class)AdultFilterAddonItem.class);
    }
}
