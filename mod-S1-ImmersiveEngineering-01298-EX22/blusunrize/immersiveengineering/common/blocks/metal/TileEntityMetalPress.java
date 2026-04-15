// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.common.util.ListUtils;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockMetalPress;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;

public class TileEntityMetalPress extends TileEntityMultiblockMetal<TileEntityMetalPress, MetalPressRecipe> implements IEBlockInterfaces.IPlayerInteraction, ConveyorHandler.IConveyorAttachable
{
    public ItemStack mold;
    IItemHandler insertionHandler;
    
    public TileEntityMetalPress() {
        super(MultiblockMetalPress.instance, new int[] { 3, 3, 1 }, 16000, true);
        this.mold = ItemStack.field_190927_a;
        this.insertionHandler = (IItemHandler)new MultiblockInventoryHandler_DirectProcessing(this);
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy() || this.isRSDisabled() || this.field_145850_b.field_72995_K) {
            return;
        }
        for (final MultiblockProcess process : this.processQueue) {
            final float tick = 1.0f / process.maxTicks;
            final float transportTime = 0.4375f;
            final float pressTime = 0.03125f;
            final float fProcess = process.processTick * tick;
            if (fProcess >= transportTime && fProcess < transportTime + tick) {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), IESounds.metalpress_piston, SoundCategory.BLOCKS, 0.3f, 1.0f);
            }
            if (fProcess >= transportTime + pressTime && fProcess < transportTime + pressTime + tick) {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), IESounds.metalpress_smash, SoundCategory.BLOCKS, 0.3f, 1.0f);
            }
            if (fProcess >= 1.0f - transportTime && fProcess < 1.0f - transportTime + tick) {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), IESounds.metalpress_piston, SoundCategory.BLOCKS, 0.3f, 1.0f);
            }
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.mold = new ItemStack(nbt.func_74775_l("mold"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        if (!this.mold.func_190926_b()) {
            nbt.func_74782_a("mold", (NBTBase)this.mold.func_77955_b(new NBTTagCompound()));
        }
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        final TileEntityMetalPress master = ((TileEntityMultiblockPart<TileEntityMetalPress>)this).master();
        if (master != null) {
            if (player.func_70093_af() && !master.mold.func_190926_b()) {
                if (heldItem.func_190926_b()) {
                    player.func_184611_a(hand, master.mold.func_77946_l());
                }
                else if (!this.field_145850_b.field_72995_K) {
                    player.func_70099_a(master.mold.func_77946_l(), 0.0f);
                }
                master.mold = ItemStack.field_190927_a;
                this.updateMasterBlock(null, true);
                return true;
            }
            if (MetalPressRecipe.isValidMold(heldItem)) {
                final ItemStack tempMold = master.mold.func_190926_b() ? ItemStack.field_190927_a : master.mold.func_77946_l();
                master.mold = Utils.copyStackWithAmount(heldItem, 1);
                heldItem.func_190918_g(1);
                if (heldItem.func_190916_E() <= 0) {
                    heldItem = ItemStack.field_190927_a;
                }
                else {
                    player.func_184611_a(hand, heldItem);
                }
                if (!tempMold.func_190926_b()) {
                    if (heldItem.func_190926_b()) {
                        player.func_184611_a(hand, tempMold);
                    }
                    else if (!this.field_145850_b.field_72995_K) {
                        player.func_70099_a(tempMold, 0.0f);
                    }
                }
                this.updateMasterBlock(null, true);
                return true;
            }
        }
        return false;
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c == 3 || this.field_174879_c == 5) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.125f, 1.0f };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public void replaceStructureBlock(final BlockPos pos, final IBlockState state, final ItemStack stack, final int h, final int l, final int w) {
        super.replaceStructureBlock(pos, state, stack, h, l, w);
        if (h == 1 && l != 1) {
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            if (tile instanceof TileEntityConveyorBelt) {
                ((TileEntityConveyorBelt)tile).setFacing(this.facing);
            }
        }
    }
    
    @Override
    public void onEntityCollision(final World world, final Entity entity) {
        if (this.field_174879_c == 3 && !world.field_72995_K && entity != null && !entity.field_70128_L && entity instanceof EntityItem && !((EntityItem)entity).func_92059_d().func_190926_b()) {
            final TileEntityMetalPress master = ((TileEntityMultiblockPart<TileEntityMetalPress>)this).master();
            if (master == null) {
                return;
            }
            final ItemStack stack = ((EntityItem)entity).func_92059_d();
            if (stack.func_190926_b()) {
                return;
            }
            final IMultiblockRecipe recipe = master.findRecipeForInsertion(stack);
            if (recipe == null) {
                return;
            }
            final ItemStack displayStack = recipe.getDisplayStack(stack);
            final float transformationPoint = 0.46875f;
            final MultiblockProcess process = new MultiblockProcessInWorld(recipe, transformationPoint, Utils.createNonNullItemStackListFromItemStack(displayStack));
            if (((TileEntityMultiblockMetal<T, MetalPressRecipe>)master).addProcessToQueue(process, true)) {
                ((TileEntityMultiblockMetal<T, MetalPressRecipe>)master).addProcessToQueue(process, false);
                stack.func_190918_g(displayStack.func_190916_E());
                if (stack.func_190916_E() <= 0) {
                    entity.func_70106_y();
                }
            }
        }
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 7 };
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
    public boolean additionalCanProcessCheck(final MultiblockProcess<MetalPressRecipe> process) {
        return true;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177967_a(this.facing, 2);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, this.facing.func_176734_d());
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, this.facing);
        }
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<MetalPressRecipe> process) {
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
    public float getMinProcessDistance(final MultiblockProcess<MetalPressRecipe> process) {
        return 0.53125f;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return null;
    }
    
    @Override
    public NonNullList<ItemStack> getDroppedItems() {
        return ListUtils.fromItem(this.mold);
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return false;
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 0;
    }
    
    @Override
    public int[] getOutputSlots() {
        return null;
    }
    
    @Override
    public int[] getOutputTanks() {
        return null;
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return null;
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return new IFluidTank[0];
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
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            final TileEntityMetalPress master = ((TileEntityMultiblockPart<TileEntityMetalPress>)this).master();
            return master != null && this.field_174879_c == 3 && facing == this.facing.func_176734_d();
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityMetalPress master = ((TileEntityMultiblockPart<TileEntityMetalPress>)this).master();
        if (master == null) {
            return null;
        }
        if (this.field_174879_c == 3 && facing == this.facing.func_176734_d()) {
            return (T)master.insertionHandler;
        }
        return null;
    }
    
    @Override
    public MetalPressRecipe findRecipeForInsertion(final ItemStack inserting) {
        return MetalPressRecipe.findRecipe(this.mold, inserting);
    }
    
    @Override
    protected MetalPressRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return MetalPressRecipe.loadFromNBT(tag);
    }
    
    @Override
    public EnumFacing[] sigOutputDirections() {
        if (this.field_174879_c == 5) {
            return new EnumFacing[] { this.facing };
        }
        return new EnumFacing[0];
    }
}
