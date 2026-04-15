// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.inventory;

import java.util.Iterator;
import java.util.Stack;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import forestry.api.farming.IFarmable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import forestry.core.fluids.TankManager;
import forestry.api.core.ForestryAPI;
import forestry.api.farming.IFarmLogic;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.InventoryUtil;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import forestry.core.utils.SlotUtil;
import net.minecraft.item.ItemStack;
import forestry.core.inventory.wrappers.InventoryMapper;
import net.minecraft.inventory.IInventory;
import forestry.cultivation.tiles.TilePlanter;
import forestry.farming.multiblock.IFarmInventoryInternal;
import forestry.core.inventory.InventoryAdapterRestricted;

public class InventoryPlanter extends InventoryAdapterRestricted implements IFarmInventoryInternal
{
    public static final int SLOT_RESOURCES_1 = 0;
    public static final int SLOT_RESOURCES_COUNT = 4;
    public static final int SLOT_GERMLINGS_1 = 4;
    public static final int SLOT_GERMLINGS_COUNT = 4;
    public static final int SLOT_PRODUCTION_1 = 8;
    public static final int SLOT_PRODUCTION_COUNT = 4;
    public static final int SLOT_FERTILIZER = 12;
    public static final int SLOT_FERTILIZER_COUNT = 1;
    public static final int SLOT_CAN = 13;
    public static final int SLOT_CAN_COUNT = 1;
    public static final int SLOT_COUNT = 14;
    private static final int FERTILIZER_MODIFIER;
    private final TilePlanter housing;
    private final IInventory resourcesInventory;
    private final IInventory germlingsInventory;
    private final IInventory productInventory;
    private final IInventory fertilizerInventory;
    
    public InventoryPlanter(final TilePlanter housing) {
        super(14, "Items");
        this.housing = housing;
        this.resourcesInventory = (IInventory)new InventoryMapper((IInventory)this, 0, 4);
        this.germlingsInventory = (IInventory)new InventoryMapper((IInventory)this, 4, 4);
        this.productInventory = (IInventory)new InventoryMapper((IInventory)this, 8, 4);
        this.fertilizerInventory = (IInventory)new InventoryMapper((IInventory)this, 12, 1);
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (SlotUtil.isSlotInRange(slotIndex, 12, 1)) {
            return this.acceptsAsFertilizer(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 4, 4)) {
            return this.acceptsAsGermling(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 0, 4)) {
            return this.acceptsAsResource(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 13, 1)) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && this.housing.getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slotIndex, 8, 4);
    }
    
    @Override
    public boolean hasResources(final NonNullList<ItemStack> resources) {
        return InventoryUtil.contains(this.resourcesInventory, resources);
    }
    
    @Override
    public void removeResources(final NonNullList<ItemStack> resources) {
        InventoryUtil.removeSets(this.resourcesInventory, 1, resources, null, false, true, false, true);
    }
    
    @Override
    public boolean acceptsAsGermling(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        final IFarmLogic logic = this.housing.getFarmLogic();
        return logic.isAcceptedGermling(itemstack);
    }
    
    @Override
    public boolean acceptsAsResource(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        final IFarmLogic logic = this.housing.getFarmLogic();
        return logic.isAcceptedResource(itemstack);
    }
    
    @Override
    public boolean acceptsAsFertilizer(final ItemStack itemstack) {
        return !itemstack.func_190926_b() && ForestryAPI.farmRegistry.getFertilizeValue(itemstack) > 0;
    }
    
    @Override
    public IInventory getProductInventory() {
        return this.productInventory;
    }
    
    @Override
    public IInventory getGermlingsInventory() {
        return this.germlingsInventory;
    }
    
    @Override
    public IInventory getResourcesInventory() {
        return this.resourcesInventory;
    }
    
    @Override
    public IInventory getFertilizerInventory() {
        return this.fertilizerInventory;
    }
    
    public void drainCan(final TankManager tankManager) {
        FluidHelper.drainContainers((IFluidHandler)tankManager, (IInventory)this, 13);
    }
    
    public boolean plantGermling(final IFarmable germling, final EntityPlayer player, final BlockPos pos) {
        for (final FarmDirection direction : FarmDirection.values()) {
            if (this.plantGermling(germling, player, pos, direction)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean plantGermling(final IFarmable germling, final EntityPlayer player, final BlockPos pos, final FarmDirection direction) {
        final int index = direction.ordinal();
        final ItemStack germlingStack = this.germlingsInventory.func_70301_a(index);
        if (germlingStack.func_190926_b() || !germling.isGermling(germlingStack)) {
            return false;
        }
        if (germling.plantSaplingAt(player, germlingStack, player.field_70170_p, pos)) {
            this.germlingsInventory.func_70298_a(index, 1);
            return true;
        }
        return false;
    }
    
    public void addProduce(final ItemStack produce) {
        final int added = InventoryUtil.addStack(this.productInventory, produce, true);
        produce.func_190918_g(added);
    }
    
    public void stowHarvest(final Iterable<ItemStack> harvested, final Stack<ItemStack> pendingProduce) {
        for (final ItemStack harvest : harvested) {
            final int added = InventoryUtil.addStack(this.productInventory, harvest, true);
            harvest.func_190918_g(added);
            if (!harvest.func_190926_b()) {
                pendingProduce.push(harvest);
            }
        }
    }
    
    public boolean tryAddPendingProduce(final Stack<ItemStack> pendingProduce) {
        final IInventory productInventory = this.getProductInventory();
        final ItemStack next = pendingProduce.peek();
        final boolean added = InventoryUtil.tryAddStack(productInventory, next, true, true);
        if (added) {
            pendingProduce.pop();
        }
        return added;
    }
    
    @Override
    public int getFertilizerValue() {
        final ItemStack fertilizerStack = this.func_70301_a(12);
        if (fertilizerStack.func_190926_b()) {
            return 0;
        }
        final int fertilizerValue = ForestryAPI.farmRegistry.getFertilizeValue(fertilizerStack);
        if (fertilizerValue > 0) {
            return fertilizerValue * InventoryPlanter.FERTILIZER_MODIFIER;
        }
        return 0;
    }
    
    @Override
    public boolean useFertilizer() {
        final ItemStack fertilizer = this.func_70301_a(12);
        if (this.acceptsAsFertilizer(fertilizer)) {
            this.func_70298_a(12, 1);
            return true;
        }
        return false;
    }
    
    static {
        FERTILIZER_MODIFIER = ForestryAPI.activeMode.getIntegerSetting("farms.fertilizer.modifier");
    }
}
