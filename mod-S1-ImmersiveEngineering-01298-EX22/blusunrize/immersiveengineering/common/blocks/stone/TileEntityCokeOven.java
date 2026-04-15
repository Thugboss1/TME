// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;

public class TileEntityCokeOven extends TileEntityMultiblockPart<TileEntityCokeOven> implements IIEInventory, IEBlockInterfaces.IActiveState, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.IProcessTile
{
    public FluidTank tank;
    NonNullList<ItemStack> inventory;
    public int process;
    public int processMax;
    public boolean active;
    private static final int[] size;
    IItemHandler invHandler;
    
    public TileEntityCokeOven() {
        super(TileEntityCokeOven.size);
        this.tank = new FluidTank(12000);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        this.process = 0;
        this.processMax = 0;
        this.active = false;
        this.invHandler = (IItemHandler)new IEInventoryHandler(4, this, 0, new boolean[] { true, false, true, false }, new boolean[] { false, true, false, true });
    }
    
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return (inf == IEBlockInterfaces.IActiveState.class) ? IEProperties.BOOLEANS[0] : null;
    }
    
    @Override
    public boolean getIsActive() {
        return this.active;
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed;
    }
    
    @Override
    public int getGuiID() {
        return 0;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
    
    public float[] getBlockBounds() {
        return null;
    }
    
    @Override
    public ItemStack getOriginalBlock() {
        return new ItemStack((Block)IEContent.blockStoneDecoration, 1, 0);
    }
    
    @Override
    public boolean isDummy() {
        return this.offset[0] != 0 || this.offset[1] != 0 || this.offset[2] != 0;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (!this.field_145850_b.field_72995_K && this.formed && !this.isDummy()) {
            final boolean a = this.active;
            boolean b = false;
            if (this.process > 0) {
                if (((ItemStack)this.inventory.get(0)).func_190926_b()) {
                    this.process = 0;
                    this.processMax = 0;
                }
                else {
                    final CokeOvenRecipe recipe = this.getRecipe();
                    if (recipe == null || recipe.time != this.processMax) {
                        this.process = 0;
                        this.processMax = 0;
                        this.active = false;
                    }
                    else {
                        --this.process;
                    }
                }
                this.markContainingBlockForUpdate(null);
            }
            else {
                if (this.active) {
                    final CokeOvenRecipe recipe = this.getRecipe();
                    if (recipe != null) {
                        Utils.modifyInvStackSize(this.inventory, 0, -1);
                        if (!((ItemStack)this.inventory.get(1)).func_190926_b()) {
                            ((ItemStack)this.inventory.get(1)).func_190917_f(recipe.output.func_77946_l().func_190916_E());
                        }
                        else if (((ItemStack)this.inventory.get(1)).func_190926_b()) {
                            this.inventory.set(1, (Object)recipe.output.func_77946_l());
                        }
                        this.tank.fill(new FluidStack(IEContent.fluidCreosote, recipe.creosoteOutput), true);
                    }
                    this.processMax = 0;
                    this.active = false;
                }
                final CokeOvenRecipe recipe = this.getRecipe();
                if (recipe != null) {
                    this.process = recipe.time;
                    this.processMax = this.process;
                    this.active = true;
                }
            }
            if (this.tank.getFluidAmount() > 0 && this.tank.getFluid() != null && (((ItemStack)this.inventory.get(3)).func_190926_b() || ((ItemStack)this.inventory.get(3)).func_190916_E() + 1 <= ((ItemStack)this.inventory.get(3)).func_77976_d())) {
                final ItemStack filledContainer = Utils.fillFluidContainer((IFluidHandler)this.tank, (ItemStack)this.inventory.get(2), (ItemStack)this.inventory.get(3), null);
                if (!filledContainer.func_190926_b()) {
                    if (((ItemStack)this.inventory.get(2)).func_190916_E() == 1 && !Utils.isFluidContainerFull(filledContainer)) {
                        this.inventory.set(2, (Object)filledContainer.func_77946_l());
                        b = true;
                    }
                    else {
                        if (!((ItemStack)this.inventory.get(3)).func_190926_b() && OreDictionary.itemMatches((ItemStack)this.inventory.get(3), filledContainer, true)) {
                            ((ItemStack)this.inventory.get(3)).func_190917_f(filledContainer.func_190916_E());
                        }
                        else if (((ItemStack)this.inventory.get(3)).func_190926_b()) {
                            this.inventory.set(3, (Object)filledContainer.func_77946_l());
                        }
                        Utils.modifyInvStackSize(this.inventory, 2, -filledContainer.func_190916_E());
                        b = true;
                    }
                }
            }
            if (a != this.active || b) {
                this.func_70296_d();
                for (int yy = -1; yy <= 1; ++yy) {
                    for (int xx = -1; xx <= 1; ++xx) {
                        for (int zz = -1; zz <= 1; ++zz) {
                            final TileEntity tileEntity = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177982_a(xx, yy, zz));
                            if (tileEntity != null) {
                                tileEntity.func_70296_d();
                            }
                            this.markBlockForUpdate(this.func_174877_v().func_177982_a(xx, yy, zz), null);
                            this.field_145850_b.func_175641_c(this.func_174877_v().func_177982_a(xx, yy, zz), (Block)IEContent.blockStoneDevice, 1, (int)(this.active ? 1 : 0));
                        }
                    }
                }
            }
        }
    }
    
    public CokeOvenRecipe getRecipe() {
        final CokeOvenRecipe recipe = CokeOvenRecipe.findRecipe((ItemStack)this.inventory.get(0));
        if (recipe == null) {
            return null;
        }
        if ((((ItemStack)this.inventory.get(1)).func_190926_b() || (OreDictionary.itemMatches((ItemStack)this.inventory.get(1), recipe.output, false) && ((ItemStack)this.inventory.get(1)).func_190916_E() + recipe.output.func_190916_E() <= this.getSlotLimit(1))) && this.tank.getFluidAmount() + recipe.creosoteOutput <= this.tank.getCapacity()) {
            return recipe;
        }
        return null;
    }
    
    @Override
    public int[] getCurrentProcessesStep() {
        final TileEntityCokeOven master = this.master();
        if (master != this && master != null) {
            return master.getCurrentProcessesStep();
        }
        return new int[] { this.processMax - this.process };
    }
    
    @Override
    public int[] getCurrentProcessesMax() {
        final TileEntityCokeOven master = this.master();
        if (master != this && master != null) {
            return master.getCurrentProcessesMax();
        }
        return new int[] { this.processMax };
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.formed = (arg == 1);
        }
        else if (id == 1) {
            this.active = (arg == 1);
        }
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
        return true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.process = nbt.func_74762_e("process");
        this.processMax = nbt.func_74762_e("processMax");
        this.active = nbt.func_74767_n("active");
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 4);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("process", this.process);
        nbt.func_74768_a("processMax", this.processMax);
        nbt.func_74757_a("active", this.active);
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
    }
    
    @Override
    public BlockPos getOrigin() {
        return this.func_174877_v().func_177982_a(-this.offset[0], -this.offset[1] - 1, -this.offset[2]).func_177972_a(this.facing.func_176734_d()).func_177972_a(this.facing.func_176735_f());
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityCokeOven master = this.master();
        if (master != null) {
            return (IFluidTank[])new FluidTank[] { master.tank };
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return true;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        final TileEntityCokeOven master = this.master();
        if (master != null && master.formed && this.formed) {
            return master.inventory;
        }
        return this.inventory;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (slot == 0) {
            return CokeOvenRecipe.findRecipe(stack) != null;
        }
        return slot == 2 && Utils.isFluidRelatedItemStack(stack);
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityCokeOven master = this.master();
        if (master == null) {
            return null;
        }
        return (T)master.invHandler;
    }
    
    static {
        size = new int[] { 3, 3, 3 };
    }
}
