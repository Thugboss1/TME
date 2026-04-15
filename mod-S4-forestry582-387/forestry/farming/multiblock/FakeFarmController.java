// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import net.minecraft.inventory.IInventory;
import net.minecraft.util.NonNullList;
import forestry.core.fluids.FakeTankManager;
import forestry.core.fluids.ITankManager;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.inventory.IInventoryAdapter;
import forestry.farming.gui.IFarmLedgerDelegate;
import forestry.api.circuits.CircuitSocketType;
import forestry.api.circuits.ICircuitSocketType;
import net.minecraft.item.ItemStack;
import forestry.farming.FarmRegistry;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.FarmDirection;
import forestry.api.farming.IFarmInventory;
import net.minecraft.world.World;
import forestry.api.farming.IFarmable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import forestry.core.multiblock.FakeMultiblockController;

public class FakeFarmController extends FakeMultiblockController implements IFarmControllerInternal
{
    public static final FakeFarmController instance;
    
    private FakeFarmController() {
    }
    
    @Override
    public BlockPos getCoords() {
        return BlockPos.field_177992_a;
    }
    
    @Override
    public Vec3i getArea() {
        return Vec3i.field_177959_e;
    }
    
    @Override
    public Vec3i getOffset() {
        return Vec3i.field_177959_e;
    }
    
    @Override
    public boolean doWork() {
        return false;
    }
    
    @Override
    public boolean hasLiquid(final FluidStack liquid) {
        return false;
    }
    
    @Override
    public void removeLiquid(final FluidStack liquid) {
    }
    
    @Override
    public boolean plantGermling(final IFarmable farmable, final World world, final BlockPos pos) {
        return false;
    }
    
    @Override
    public IFarmInventory getFarmInventory() {
        return FakeFarmInventory.instance;
    }
    
    @Override
    public void setFarmLogic(final FarmDirection direction, final IFarmLogic logic) {
    }
    
    @Override
    public IFarmLogic getFarmLogic(final FarmDirection direction) {
        return FarmRegistry.getInstance().getProperties("farmArboreal").getLogic(false);
    }
    
    @Override
    public void resetFarmLogic(final FarmDirection direction) {
    }
    
    @Override
    public int getStoredFertilizerScaled(final int scale) {
        return 0;
    }
    
    @Override
    public int getSocketCount() {
        return 0;
    }
    
    @Override
    public ItemStack getSocket(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void setSocket(final int slot, final ItemStack stack) {
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return CircuitSocketType.NONE;
    }
    
    @Override
    public IFarmLedgerDelegate getFarmLedgerDelegate() {
        return FakeFarmLedgerDelegate.instance;
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return FakeInventoryAdapter.instance();
    }
    
    @Override
    public ITankManager getTankManager() {
        return FakeTankManager.instance;
    }
    
    @Override
    public String getUnlocalizedType() {
        return "for.multiblock.farm.type";
    }
    
    @Override
    public boolean isValidPlatform(final World world, final BlockPos pos) {
        return false;
    }
    
    static {
        instance = new FakeFarmController();
    }
    
    private static class FakeFarmInventory implements IFarmInventory
    {
        public static final FakeFarmInventory instance;
        
        @Override
        public boolean hasResources(final NonNullList<ItemStack> resources) {
            return false;
        }
        
        @Override
        public void removeResources(final NonNullList<ItemStack> resources) {
        }
        
        @Override
        public boolean acceptsAsGermling(final ItemStack itemstack) {
            return false;
        }
        
        @Override
        public boolean acceptsAsResource(final ItemStack itemstack) {
            return false;
        }
        
        @Override
        public boolean acceptsAsFertilizer(final ItemStack itemstack) {
            return false;
        }
        
        @Override
        public IInventory getProductInventory() {
            return (IInventory)FakeInventoryAdapter.instance();
        }
        
        @Override
        public IInventory getGermlingsInventory() {
            return (IInventory)FakeInventoryAdapter.instance();
        }
        
        @Override
        public IInventory getResourcesInventory() {
            return (IInventory)FakeInventoryAdapter.instance();
        }
        
        @Override
        public IInventory getFertilizerInventory() {
            return (IInventory)FakeInventoryAdapter.instance();
        }
        
        static {
            instance = new FakeFarmInventory();
        }
    }
    
    private static class FakeFarmLedgerDelegate implements IFarmLedgerDelegate
    {
        public static final FakeFarmLedgerDelegate instance;
        
        @Override
        public float getHydrationModifier() {
            return 0.0f;
        }
        
        @Override
        public float getHydrationTempModifier() {
            return 0.0f;
        }
        
        @Override
        public float getHydrationHumidModifier() {
            return 0.0f;
        }
        
        @Override
        public float getHydrationRainfallModifier() {
            return 0.0f;
        }
        
        @Override
        public double getDrought() {
            return 0.0;
        }
        
        static {
            instance = new FakeFarmLedgerDelegate();
        }
    }
}
