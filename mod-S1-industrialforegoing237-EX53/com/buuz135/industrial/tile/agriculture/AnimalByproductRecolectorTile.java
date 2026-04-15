// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import com.buuz135.industrial.tile.block.AnimalByproductRecolectorBlock;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.entity.EntityAgeable;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class AnimalByproductRecolectorTile extends WorkingAreaElectricMachine
{
    private IFluidTank tank;
    
    public AnimalByproductRecolectorTile() {
        super(AnimalByproductRecolectorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addFluidTank((Fluid)FluidsRegistry.SEWAGE, 8000, EnumDyeColor.BROWN, "Sewage tank", new BoundingRectangle(50, 25, 18, 54));
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final AxisAlignedBB area = this.getWorkingArea();
        final List<EntityAgeable> animals = this.field_145850_b.func_72872_a((Class)EntityAgeable.class, area);
        int totalFluidAdded = 0;
        for (final EntityAgeable animal : animals) {
            final int toFill = animal.func_70631_g_() ? BlockRegistry.animalByproductRecolectorBlock.getSewageBaby() : BlockRegistry.animalByproductRecolectorBlock.getSewageAdult();
            this.tank.fill(new FluidStack((Fluid)FluidsRegistry.SEWAGE, toFill), true);
            totalFluidAdded += toFill;
            if (totalFluidAdded > ((AnimalByproductRecolectorBlock)this.func_145838_q()).getMaxSludgeOperation()) {
                break;
            }
        }
        if (totalFluidAdded > 0) {
            return 1.0f;
        }
        return 0.0f;
    }
    
    @Override
    public AxisAlignedBB getWorkingArea() {
        return new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1)).func_186670_a(new BlockPos(0, 1, 0)).func_72314_b((double)this.getRadius(), 0.0, (double)this.getRadius());
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.tank);
    }
}
