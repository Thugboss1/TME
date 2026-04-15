// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAutoWorkbench;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;

public class TileEntityAutoWorkbench extends TileEntityMultiblockMetal<TileEntityAutoWorkbench, IMultiblockRecipe> implements IEBlockInterfaces.IGuiTile, ConveyorHandler.IConveyorAttachable
{
    public NonNullList<ItemStack> inventory;
    public int selectedRecipe;
    IItemHandler insertionHandler;
    
    public TileEntityAutoWorkbench() {
        super(MultiblockAutoWorkbench.instance, new int[] { 2, 3, 3 }, 32000, true);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(17, (Object)ItemStack.field_190927_a);
        this.selectedRecipe = -1;
        this.insertionHandler = (IItemHandler)new IEInventoryHandler(16, this, 1, true, false);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.selectedRecipe = nbt.func_74762_e("selectedRecipe");
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 17);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("selectedRecipe", this.selectedRecipe);
        nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        if (message.func_74764_b("recipe")) {
            this.selectedRecipe = message.func_74762_e("recipe");
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy() || this.isRSDisabled() || this.field_145850_b.field_72995_K || this.field_145850_b.func_82737_E() % 16L != ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0xF) || ((ItemStack)this.inventory.get(0)).func_190926_b()) {
            return;
        }
        final BlueprintCraftingRecipe[] recipes = BlueprintCraftingRecipe.findRecipes(ItemNBTHelper.getString((ItemStack)this.inventory.get(0), "blueprint"));
        if (recipes.length > 0 && this.selectedRecipe >= 0 && this.selectedRecipe < recipes.length) {
            final BlueprintCraftingRecipe recipe = recipes[this.selectedRecipe];
            if (recipe != null && !recipe.output.func_190926_b()) {
                final NonNullList<ItemStack> query = (NonNullList<ItemStack>)NonNullList.func_191197_a(16, (Object)ItemStack.field_190927_a);
                for (int i = 0; i < query.size(); ++i) {
                    query.set(i, this.inventory.get(i + 1));
                }
                final int crafted = recipe.getMaxCrafted(query);
                if (crafted > 0 && ((TileEntityMultiblockMetal<T, IMultiblockRecipe>)this).addProcessToQueue(new MultiblockProcessInWorld<IMultiblockRecipe>(recipe, 0.78f, (NonNullList<ItemStack>)NonNullList.func_191196_a()), true)) {
                    ((TileEntityMultiblockMetal<T, IMultiblockRecipe>)this).addProcessToQueue(new MultiblockProcessInWorld<IMultiblockRecipe>(recipe, 0.78f, recipe.consumeInputs(query, 1)), false);
                    for (int j = 0; j < query.size(); ++j) {
                        this.inventory.set(j + 1, query.get(j));
                    }
                    this.func_70296_d();
                    this.markContainingBlockForUpdate(null);
                }
            }
        }
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c < 10 || this.field_174879_c == 12) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        if (this.field_174879_c >= 13 && this.field_174879_c <= 16) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.125f, 1.0f };
        }
        float xMin = 0.0f;
        final float yMin = 0.0f;
        float zMin = 0.0f;
        float xMax = 1.0f;
        float yMax = 1.0f;
        float zMax = 1.0f;
        if (this.field_174879_c == 10 || this.field_174879_c == 11) {
            yMax = 0.8125f;
            if (this.facing == EnumFacing.NORTH) {
                zMin = 0.1875f;
                if (this.field_174879_c == 11) {
                    xMax = 0.875f;
                }
            }
            else if (this.facing == EnumFacing.SOUTH) {
                zMax = 0.8125f;
                if (this.field_174879_c == 11) {
                    xMin = 0.125f;
                }
            }
            else if (this.facing == EnumFacing.WEST) {
                xMin = 0.1875f;
                if (this.field_174879_c == 11) {
                    zMin = 0.125f;
                }
            }
            else if (this.facing == EnumFacing.EAST) {
                xMax = 0.8125f;
                if (this.field_174879_c == 11) {
                    zMax = 0.875f;
                }
            }
        }
        if (this.field_174879_c == 17) {
            yMax = 0.3125f;
            if (this.facing == EnumFacing.NORTH) {
                zMin = 0.25f;
                xMax = 0.875f;
            }
            else if (this.facing == EnumFacing.SOUTH) {
                zMax = 0.75f;
                xMin = 0.125f;
            }
            else if (this.facing == EnumFacing.WEST) {
                xMin = 0.25f;
                zMin = 0.125f;
            }
            else if (this.facing == EnumFacing.EAST) {
                xMax = 0.75f;
                zMax = 0.875f;
            }
        }
        return new float[] { xMin, yMin, zMin, xMax, yMax, zMax };
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 9 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 1 };
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return true;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<IMultiblockRecipe> process) {
        return true;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final EnumFacing outDir = this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e();
        final BlockPos pos = this.func_174877_v().func_177967_a(outDir, 2);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, outDir.func_176734_d());
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, outDir);
        }
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<IMultiblockRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 3;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 3;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<IMultiblockRecipe> process) {
        return 0.4375f;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    @Override
    public int[] getOutputSlots() {
        return null;
    }
    
    @Override
    public int[] getOutputTanks() {
        return new int[0];
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return null;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (this.field_174879_c == 9 && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (this.field_174879_c != 9 || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityAutoWorkbench master = ((TileEntityMultiblockPart<TileEntityAutoWorkbench>)this).master();
        if (master == null) {
            return null;
        }
        return (T)master.insertionHandler;
    }
    
    @Override
    public IMultiblockRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected IMultiblockRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return BlueprintCraftingRecipe.loadFromNBT(tag);
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed;
    }
    
    @Override
    public int getGuiID() {
        return 11;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        return true;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return true;
    }
    
    @Override
    public EnumFacing[] sigOutputDirections() {
        if (this.field_174879_c == 14) {
            return new EnumFacing[] { this.facing.func_176746_e() };
        }
        return new EnumFacing[0];
    }
    
    @Override
    public void replaceStructureBlock(final BlockPos pos, IBlockState state, final ItemStack stack, final int h, final int l, final int w) {
        if (state.func_177230_c() == IEContent.blockConveyor) {
            if ((l == 2 && w == 0) || l == 1) {
                state = state.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)this.facing.func_176746_e());
            }
            else {
                state = state.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)this.facing.func_176734_d());
            }
        }
        super.replaceStructureBlock(pos, state, stack, h, l, w);
    }
}
