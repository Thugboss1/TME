// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.IWidget;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TileTrashCanFluids extends XUTile implements IDynamicHandler
{
    private static final int FAKE_CAPACITY = 1000000;
    static IFluidTankProperties[] properties;
    SingleStackHandlerFilter.FluidFilter FILTER;
    IFluidHandler ABSORB_HANDLER;
    
    public TileTrashCanFluids() {
        this.FILTER = this.registerNBT("filter", new SingleStackHandlerFilter.FluidFilter());
        this.ABSORB_HANDLER = (IFluidHandler)new IFluidHandler() {
            public IFluidTankProperties[] getTankProperties() {
                return TileTrashCanFluids.properties;
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                return (resource != null) ? resource.amount : 0;
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return null;
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return null;
            }
        };
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.FILTER);
    }
    
    @Nullable
    @Override
    public IFluidHandler getFluidHandler(final EnumFacing facing) {
        return this.ABSORB_HANDLER;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerTrashCan(player);
    }
    
    static {
        TileTrashCanFluids.properties = new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 1000000, true, false), (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 1000000, true, false), (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 1000000, true, false), (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 1000000, true, false) };
    }
    
    public class ContainerTrashCan extends DynamicContainerTile
    {
        public ContainerTrashCan(final EntityPlayer player) {
            super(TileTrashCanFluids.this, 16, 64);
            this.addTitle(Lang.getItemName(TileTrashCanFluids.this.getXUBlock()), false);
            this.addWidget(TileTrashCanFluids.this.FILTER.newSlot(76, 40));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
