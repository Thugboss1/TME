// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.api.crafting.AlloyRecipe;
import net.minecraft.tileentity.TileEntityFurnace;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;

public class TileEntityAlloySmelter extends TileEntityMultiblockPart<TileEntityAlloySmelter> implements IIEInventory, IEBlockInterfaces.IActiveState, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.IProcessTile
{
    NonNullList<ItemStack> inventory;
    public int process;
    public int processMax;
    public boolean active;
    public int burnTime;
    public int lastBurnTime;
    private static final int[] size;
    
    public TileEntityAlloySmelter() {
        super(TileEntityAlloySmelter.size);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        this.process = 0;
        this.processMax = 0;
        this.active = false;
        this.burnTime = 0;
        this.lastBurnTime = 0;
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
        return 1;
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
        return new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta());
    }
    
    @Override
    public boolean isDummy() {
        return this.offset[0] != 0 || this.offset[1] != 0 || this.offset[2] != 0;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (!this.field_145850_b.field_72995_K && this.formed && !this.isDummy()) {
            final boolean a = this.active;
            if (this.burnTime > 0) {
                boolean doneWork = false;
                if (this.process > 0) {
                    if (((ItemStack)this.inventory.get(0)).func_190926_b() || ((ItemStack)this.inventory.get(1)).func_190926_b()) {
                        this.process = 0;
                        this.processMax = 0;
                    }
                    else {
                        final AlloyRecipe recipe = this.getRecipe();
                        if (recipe != null && recipe.time != this.processMax) {
                            this.processMax = 0;
                            this.process = 0;
                            this.active = false;
                        }
                        else {
                            --this.process;
                            doneWork = true;
                            if (!this.active) {
                                this.active = true;
                            }
                        }
                    }
                    this.markContainingBlockForUpdate(null);
                }
                final int burnTime = this.burnTime - 1;
                this.burnTime = burnTime;
                if (burnTime % 10 == 0) {
                    this.markContainingBlockForUpdate(null);
                }
                if (this.process <= 0) {
                    if (this.processMax > 0) {
                        final AlloyRecipe recipe = this.getRecipe();
                        if (recipe != null) {
                            final boolean flip = !recipe.input0.matchesItemStack((ItemStack)this.inventory.get(0));
                            Utils.modifyInvStackSize(this.inventory, flip ? 1 : 0, -recipe.input0.inputSize);
                            Utils.modifyInvStackSize(this.inventory, flip ? 0 : 1, -recipe.input1.inputSize);
                            if (!((ItemStack)this.inventory.get(3)).func_190926_b()) {
                                ((ItemStack)this.inventory.get(3)).func_190917_f(recipe.output.func_77946_l().func_190916_E());
                            }
                            else {
                                this.inventory.set(3, (Object)recipe.output.func_77946_l());
                            }
                        }
                        this.processMax = 0;
                    }
                    final AlloyRecipe recipe = this.getRecipe();
                    if (recipe != null) {
                        this.process = recipe.time;
                        if (!doneWork) {
                            --this.process;
                        }
                        this.processMax = recipe.time;
                        this.active = true;
                    }
                }
            }
            else if (this.active) {
                this.active = false;
            }
            if (this.burnTime <= 10 && this.getRecipe() != null && (this.process > 10 || this.processMax == 0)) {
                final ItemStack fuel = (ItemStack)this.inventory.get(2);
                if (TileEntityFurnace.func_145954_b(fuel)) {
                    this.lastBurnTime = TileEntityFurnace.func_145952_a(fuel);
                    this.burnTime += this.lastBurnTime;
                    final Item itemFuel = fuel.func_77973_b();
                    fuel.func_190918_g(1);
                    if (fuel.func_190926_b()) {
                        this.inventory.set(2, (Object)itemFuel.getContainerItem(fuel));
                    }
                    this.markContainingBlockForUpdate(null);
                }
            }
            if (a != this.active) {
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
    
    @Nullable
    public AlloyRecipe getRecipe() {
        if (((ItemStack)this.inventory.get(0)).func_190926_b() || ((ItemStack)this.inventory.get(1)).func_190926_b()) {
            return null;
        }
        final AlloyRecipe recipe = AlloyRecipe.findRecipe((ItemStack)this.inventory.get(0), (ItemStack)this.inventory.get(1));
        if (recipe == null) {
            return null;
        }
        if (((ItemStack)this.inventory.get(3)).func_190926_b() || (OreDictionary.itemMatches((ItemStack)this.inventory.get(3), recipe.output, true) && ((ItemStack)this.inventory.get(3)).func_190916_E() + recipe.output.func_190916_E() <= this.getSlotLimit(3))) {
            return recipe;
        }
        return null;
    }
    
    @Override
    public int[] getCurrentProcessesStep() {
        final TileEntityAlloySmelter master = this.master();
        if (master != this && master != null) {
            return master.getCurrentProcessesStep();
        }
        return new int[] { this.processMax - this.process };
    }
    
    @Override
    public int[] getCurrentProcessesMax() {
        final TileEntityAlloySmelter master = this.master();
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
        this.burnTime = nbt.func_74762_e("burnTime");
        this.lastBurnTime = nbt.func_74762_e("lastBurnTime");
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
        nbt.func_74768_a("burnTime", this.burnTime);
        nbt.func_74768_a("lastBurnTime", this.lastBurnTime);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return slot == 0 || (slot == 1 && TileEntityFurnace.func_145954_b(stack));
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    @Override
    public BlockPos getOrigin() {
        return this.func_174877_v().func_177982_a(-this.offset[0], -this.offset[1], -this.offset[2]).func_177967_a(this.facing, -1).func_177972_a(this.facing.func_176735_f());
    }
    
    static {
        size = new int[] { 2, 2, 2 };
    }
}
