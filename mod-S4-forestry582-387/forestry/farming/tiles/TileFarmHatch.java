// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.tiles;

import forestry.farming.triggers.FarmingTriggers;
import buildcraft.api.statements.ITriggerExternal;
import javax.annotation.Nonnull;
import buildcraft.api.statements.ITriggerInternalSided;
import buildcraft.api.statements.IStatementContainer;
import buildcraft.api.statements.ITriggerInternal;
import java.util.Collection;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.IItemHandler;
import forestry.core.utils.InventoryUtil;
import net.minecraftforge.items.wrapper.InvWrapper;
import forestry.farming.multiblock.MultiblockLogicFarm;
import net.minecraft.tileentity.TileEntity;
import forestry.core.inventory.AdjacentInventoryCache;
import forestry.core.tiles.AdjacentTileCache;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.statements.ITriggerProvider;
import forestry.api.multiblock.IFarmComponent;
import net.minecraft.inventory.ISidedInventory;

@Optional.Interface(iface = "buildcraft.api.statements.ITriggerProvider", modid = "buildcraftlib")
public class TileFarmHatch extends TileFarm implements ISidedInventory, IFarmComponent.Active, ITriggerProvider
{
    private static final EnumFacing[] dumpDirections;
    private final AdjacentTileCache tileCache;
    private final AdjacentInventoryCache inventoryCache;
    
    public TileFarmHatch() {
        this.tileCache = new AdjacentTileCache(this);
        this.inventoryCache = new AdjacentInventoryCache(this, this.tileCache, tile -> !(tile instanceof TileFarm) && tile.func_174877_v().func_177956_o() < this.func_174877_v().func_177956_o());
    }
    
    public boolean allowsAutomation() {
        return true;
    }
    
    public void updateServer(final int tickCount) {
        if (tickCount % 40 == 0) {
            final IInventory productInventory = this.getMultiblockLogic().getController().getFarmInventory().getProductInventory();
            final IItemHandler productItemHandler = (IItemHandler)new InvWrapper(productInventory);
            if (!InventoryUtil.moveOneItemToPipe(productItemHandler, this.tileCache, TileFarmHatch.dumpDirections)) {
                InventoryUtil.moveItemStack(productItemHandler, this.inventoryCache.getAdjacentInventories());
            }
        }
    }
    
    public void updateClient(final int tickCount) {
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            final SidedInvWrapper sidedInvWrapper = new SidedInvWrapper((ISidedInventory)this, facing);
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)sidedInvWrapper);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalTriggers(final Collection<ITriggerInternal> triggers, final IStatementContainer container) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalSidedTriggers(final Collection<ITriggerInternalSided> triggers, final IStatementContainer container, @Nonnull final EnumFacing side) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        if (this.getMultiblockLogic().isConnected()) {
            triggers.addAll(FarmingTriggers.allExternalTriggers);
        }
    }
    
    static {
        dumpDirections = new EnumFacing[] { EnumFacing.DOWN };
    }
}
