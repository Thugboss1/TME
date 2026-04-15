// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.factory.gui.ContainerCentrifuge;
import net.minecraft.inventory.Container;
import forestry.factory.gui.GuiCentrifuge;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.circuits.CircuitSocketType;
import forestry.api.circuits.ICircuitSocketType;
import net.minecraftforge.fml.common.Optional;
import forestry.factory.triggers.FactoryTriggers;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerExternal;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import forestry.factory.recipes.CentrifugeRecipeManager;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.api.circuits.ICircuitBoard;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryCentrifuge;
import net.minecraft.item.ItemStack;
import java.util.Stack;
import javax.annotation.Nullable;
import forestry.api.recipes.ICentrifugeRecipe;
import net.minecraft.inventory.InventoryCraftResult;
import forestry.core.inventory.InventoryAdapter;
import forestry.core.tiles.IItemStackDisplay;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.circuits.ISocketable;
import forestry.core.tiles.TilePowered;

public class TileCentrifuge extends TilePowered implements ISocketable, ISidedInventory, IItemStackDisplay
{
    private static final int TICKS_PER_RECIPE_TIME = 1;
    private static final int ENERGY_PER_WORK_CYCLE = 3200;
    private static final int ENERGY_PER_RECIPE_TIME = 160;
    private final InventoryAdapter sockets;
    private final InventoryCraftResult craftPreviewInventory;
    @Nullable
    private ICentrifugeRecipe currentRecipe;
    private final Stack<ItemStack> pendingProducts;
    
    public TileCentrifuge() {
        super(800, 5000);
        this.sockets = new InventoryAdapter(1, "sockets");
        this.pendingProducts = new Stack<ItemStack>();
        this.setInternalInventory(new InventoryCentrifuge(this));
        this.craftPreviewInventory = new InventoryCraftResult();
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.sockets.writeToNBT(nbttagcompound);
        final NBTTagList nbttaglist = new NBTTagList();
        final ItemStack[] offspring = this.pendingProducts.toArray(new ItemStack[this.pendingProducts.size()]);
        for (int i = 0; i < offspring.length; ++i) {
            if (offspring[i] != null) {
                final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
                nbttagcompound2.func_74774_a("Slot", (byte)i);
                offspring[i].func_77955_b(nbttagcompound2);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
            }
        }
        nbttagcompound.func_74782_a("PendingProducts", (NBTBase)nbttaglist);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        final NBTTagList nbttaglist = nbttagcompound.func_150295_c("PendingProducts", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound2 = nbttaglist.func_150305_b(i);
            this.pendingProducts.add(new ItemStack(nbttagcompound2));
        }
        this.sockets.readFromNBT(nbttagcompound);
        final ItemStack chip = this.sockets.func_70301_a(0);
        if (!chip.func_190926_b()) {
            final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(chip);
            if (chipset != null) {
                chipset.onLoad(this);
            }
        }
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        super.writeGuiData(data);
        this.sockets.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        super.readGuiData(data);
        this.sockets.readData(data);
    }
    
    public boolean workCycle() {
        if (this.tryAddPending()) {
            return true;
        }
        if (!this.pendingProducts.isEmpty()) {
            this.craftPreviewInventory.func_70299_a(0, ItemStack.field_190927_a);
            return false;
        }
        if (this.currentRecipe == null) {
            return false;
        }
        final Collection<ItemStack> products = (Collection<ItemStack>)this.currentRecipe.getProducts(this.field_145850_b.field_73012_v);
        this.pendingProducts.addAll((Collection<?>)products);
        final ItemStack previewStack = this.getInternalInventory().func_70301_a(0).func_77946_l();
        previewStack.func_190920_e(1);
        this.craftPreviewInventory.func_70299_a(0, previewStack);
        this.getInternalInventory().func_70298_a(0, 1);
        return true;
    }
    
    private void checkRecipe() {
        final ItemStack resource = this.func_70301_a(0);
        final ICentrifugeRecipe matchingRecipe = CentrifugeRecipeManager.findMatchingRecipe(resource);
        if (this.currentRecipe != matchingRecipe) {
            this.currentRecipe = matchingRecipe;
            if (this.currentRecipe != null) {
                final int recipeTime = this.currentRecipe.getProcessingTime();
                this.setTicksPerWorkCycle(recipeTime * 1);
                this.setEnergyPerWorkCycle(recipeTime * 160);
            }
        }
    }
    
    private boolean tryAddPending() {
        if (this.pendingProducts.isEmpty()) {
            return false;
        }
        final ItemStack next = this.pendingProducts.peek();
        final boolean added = InventoryUtil.tryAddStack((IInventory)this, next, 1, 9, true);
        if (added) {
            this.pendingProducts.pop();
            if (this.pendingProducts.isEmpty()) {
                this.craftPreviewInventory.func_70299_a(0, ItemStack.field_190927_a);
            }
        }
        this.getErrorLogic().setCondition(!added, EnumErrorCode.NO_SPACE_INVENTORY);
        return added;
    }
    
    @Override
    public boolean hasResourcesMin(final float percentage) {
        final IInventoryAdapter inventory = this.getInternalInventory();
        return !inventory.func_70301_a(0).func_190926_b() && inventory.func_70301_a(0).func_190916_E() / (float)inventory.func_70301_a(0).func_77976_d() > percentage;
    }
    
    @Override
    public boolean hasWork() {
        if (!this.pendingProducts.isEmpty()) {
            return true;
        }
        this.checkRecipe();
        final boolean hasResource = !this.func_70301_a(0).func_190926_b();
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!hasResource, EnumErrorCode.NO_RESOURCE);
        return hasResource;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
        triggers.add((ITriggerExternal)FactoryTriggers.lowResource25);
        triggers.add((ITriggerExternal)FactoryTriggers.lowResource10);
    }
    
    @Override
    public int getSocketCount() {
        return this.sockets.func_70302_i_();
    }
    
    @Override
    public ItemStack getSocket(final int slot) {
        return this.sockets.func_70301_a(slot);
    }
    
    @Override
    public void setSocket(final int slot, final ItemStack stack) {
        if (!stack.func_190926_b() && !ChipsetManager.circuitRegistry.isChipset(stack)) {
            return;
        }
        if (!this.sockets.func_70301_a(slot).func_190926_b() && ChipsetManager.circuitRegistry.isChipset(this.sockets.func_70301_a(slot))) {
            final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(this.sockets.func_70301_a(slot));
            if (chipset != null) {
                chipset.onRemoval(this);
            }
        }
        this.sockets.func_70299_a(slot, stack);
        if (stack.func_190926_b()) {
            return;
        }
        final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(stack);
        if (chipset != null) {
            chipset.onInsertion(this);
        }
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return CircuitSocketType.MACHINE;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiCentrifuge(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerCentrifuge(player.field_71071_by, this);
    }
    
    public IInventory getCraftPreviewInventory() {
        return (IInventory)this.craftPreviewInventory;
    }
    
    public void handleItemStackForDisplay(final ItemStack itemStack) {
        this.craftPreviewInventory.func_70299_a(0, itemStack);
    }
}
