// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import java.util.Iterator;
import java.util.Stack;
import net.minecraft.util.math.BlockPos;
import forestry.api.farming.IFarmable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import forestry.core.fluids.TankManager;
import forestry.api.core.ForestryAPI;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.FarmDirection;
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
import forestry.core.inventory.InventoryAdapterRestricted;

public class InventoryFarm extends InventoryAdapterRestricted implements IFarmInventoryInternal
{
    public static final int SLOT_RESOURCES_1 = 0;
    public static final int SLOT_RESOURCES_COUNT = 6;
    public static final int SLOT_GERMLINGS_1 = 6;
    public static final int SLOT_GERMLINGS_COUNT = 6;
    public static final int SLOT_PRODUCTION_1 = 12;
    public static final int SLOT_PRODUCTION_COUNT = 8;
    public static final int SLOT_FERTILIZER = 20;
    public static final int SLOT_FERTILIZER_COUNT = 1;
    public static final int SLOT_CAN = 21;
    public static final int SLOT_CAN_COUNT = 1;
    public static final int SLOT_COUNT = 22;
    private static final int FERTILIZER_MODIFIER;
    private final FarmController farmController;
    private final IInventory resourcesInventory;
    private final IInventory germlingsInventory;
    private final IInventory productInventory;
    private final IInventory fertilizerInventory;
    
    public InventoryFarm(final FarmController farmController) {
        super(22, "Items");
        this.farmController = farmController;
        this.resourcesInventory = (IInventory)new InventoryMapper((IInventory)this, 0, 6);
        this.germlingsInventory = (IInventory)new InventoryMapper((IInventory)this, 6, 6);
        this.productInventory = (IInventory)new InventoryMapper((IInventory)this, 12, 8);
        this.fertilizerInventory = (IInventory)new InventoryMapper((IInventory)this, 20, 1);
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (SlotUtil.isSlotInRange(slotIndex, 20, 1)) {
            return this.acceptsAsFertilizer(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 6, 6)) {
            return this.acceptsAsGermling(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 0, 6)) {
            return this.acceptsAsResource(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 21, 1)) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && this.farmController.getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slotIndex, 12, 8);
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
        for (final FarmDirection farmDirection : FarmDirection.values()) {
            final IFarmLogic logic = this.farmController.getFarmLogic(farmDirection);
            if (logic.isAcceptedGermling(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean acceptsAsResource(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        for (final FarmDirection farmDirection : FarmDirection.values()) {
            final IFarmLogic logic = this.farmController.getFarmLogic(farmDirection);
            if (logic.isAcceptedResource(itemstack)) {
                return true;
            }
        }
        return false;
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
        FluidHelper.drainContainers((IFluidHandler)tankManager, (IInventory)this, 21);
    }
    
    public boolean plantGermling(final IFarmable germling, final EntityPlayer player, final BlockPos pos) {
        for (int i = 0; i < this.germlingsInventory.func_70302_i_(); ++i) {
            final ItemStack germlingStack = this.germlingsInventory.func_70301_a(i);
            if (!germlingStack.func_190926_b()) {
                if (germling.isGermling(germlingStack)) {
                    if (germling.plantSaplingAt(player, germlingStack, player.field_70170_p, pos)) {
                        this.germlingsInventory.func_70298_a(i, 1);
                        return true;
                    }
                }
            }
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
        final ItemStack fertilizerStack = this.func_70301_a(20);
        if (fertilizerStack.func_190926_b()) {
            return 0;
        }
        final int fertilizerValue = ForestryAPI.farmRegistry.getFertilizeValue(fertilizerStack);
        if (fertilizerValue > 0) {
            return fertilizerValue * InventoryFarm.FERTILIZER_MODIFIER;
        }
        return 0;
    }
    
    @Override
    public boolean useFertilizer() {
        final ItemStack fertilizer = this.func_70301_a(20);
        if (this.acceptsAsFertilizer(fertilizer)) {
            this.func_70298_a(20, 1);
            return true;
        }
        return false;
    }
    
    static {
        FERTILIZER_MODIFIER = ForestryAPI.activeMode.getIntegerSetting("farms.fertilizer.modifier");
    }
}
