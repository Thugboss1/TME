// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.api.tool.AssemblerHandler;
import blusunrize.immersiveengineering.common.Config;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAssembler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;

public class TileEntityAssembler extends TileEntityMultiblockMetal<TileEntityAssembler, IMultiblockRecipe> implements IEBlockInterfaces.IGuiTile, ConveyorHandler.IConveyorAttachable
{
    public boolean[] computerOn;
    public boolean isComputerControlled;
    public FluidTank[] tanks;
    public NonNullList<ItemStack> inventory;
    public CrafterPatternInventory[] patterns;
    public boolean recursiveIngredients;
    IItemHandler insertionHandler;
    IItemHandler extractionHandler;
    
    public TileEntityAssembler() {
        super(MultiblockAssembler.instance, new int[] { 3, 3, 3 }, 32000, true);
        this.computerOn = new boolean[3];
        this.isComputerControlled = false;
        this.tanks = new FluidTank[] { new FluidTank(8000), new FluidTank(8000), new FluidTank(8000) };
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(21, (Object)ItemStack.field_190927_a);
        this.patterns = new CrafterPatternInventory[] { new CrafterPatternInventory(this), new CrafterPatternInventory(this), new CrafterPatternInventory(this) };
        this.recursiveIngredients = false;
        this.insertionHandler = (IItemHandler)new IEInventoryHandler(18, this, 0, true, false);
        this.extractionHandler = (IItemHandler)new IEInventoryHandler(3, this, 18, false, true);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tanks[0].readFromNBT(nbt.func_74775_l("tank0"));
        this.tanks[1].readFromNBT(nbt.func_74775_l("tank1"));
        this.tanks[2].readFromNBT(nbt.func_74775_l("tank2"));
        this.recursiveIngredients = nbt.func_74767_n("recursiveIngredients");
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 21);
            for (int iPattern = 0; iPattern < this.patterns.length; ++iPattern) {
                final NBTTagList patternList = nbt.func_150295_c("pattern" + iPattern, 10);
                (this.patterns[iPattern] = new CrafterPatternInventory(this)).readFromNBT(patternList);
            }
        }
        final byte cOn = nbt.func_74771_c("computerControlled");
        this.isComputerControlled = ((cOn & 0x1) != 0x0);
        if (this.isComputerControlled) {
            for (int i = 0; i < 3; ++i) {
                this.computerOn[i] = ((cOn & 2 << i) != 0x0);
            }
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74782_a("tank0", (NBTBase)this.tanks[0].writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("tank1", (NBTBase)this.tanks[1].writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("tank2", (NBTBase)this.tanks[2].writeToNBT(new NBTTagCompound()));
        nbt.func_74757_a("recursiveIngredients", this.recursiveIngredients);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
            for (int iPattern = 0; iPattern < this.patterns.length; ++iPattern) {
                final NBTTagList patternList = new NBTTagList();
                this.patterns[iPattern].writeToNBT(patternList);
                nbt.func_74782_a("pattern" + iPattern, (NBTBase)patternList);
            }
        }
        if (this.isComputerControlled) {
            byte cOn = 1;
            for (int i = 0; i < 3; ++i) {
                if (this.computerOn[i]) {
                    cOn |= (byte)(2 << i);
                }
            }
            nbt.func_74774_a("computerControlled", cOn);
        }
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        if (message.func_74764_b("buttonID")) {
            final int id = message.func_74762_e("buttonID");
            if (id >= 0 && id < this.patterns.length) {
                final CrafterPatternInventory pattern = this.patterns[id];
                for (int i = 0; i < pattern.inv.size(); ++i) {
                    pattern.inv.set(i, (Object)ItemStack.field_190927_a);
                }
            }
            else if (id == 3) {
                this.recursiveIngredients = !this.recursiveIngredients;
            }
        }
        else if (message.func_74764_b("patternSync")) {
            final int r = message.func_74762_e("recipe");
            final NBTTagList list = message.func_150295_c("patternSync", 10);
            final CrafterPatternInventory pattern2 = this.patterns[r];
            for (int j = 0; j < list.func_74745_c(); ++j) {
                final NBTTagCompound itemTag = list.func_150305_b(j);
                pattern2.inv.set(itemTag.func_74762_e("slot"), (Object)new ItemStack(itemTag));
            }
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy() || this.isRSDisabled() || this.field_145850_b.field_72995_K || this.field_145850_b.func_82737_E() % 16L != ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0xF)) {
            return;
        }
        boolean update = false;
        final NonNullList<ItemStack>[] outputBuffer = (NonNullList<ItemStack>[])new NonNullList[this.patterns.length];
        for (int p = 0; p < this.patterns.length; ++p) {
            final CrafterPatternInventory pattern = this.patterns[p];
            if (!this.isComputerControlled || this.computerOn[p]) {
                if (!((ItemStack)pattern.inv.get(9)).func_190926_b() && this.canOutput((ItemStack)pattern.inv.get(9), p)) {
                    final ItemStack output = ((ItemStack)pattern.inv.get(9)).func_77946_l();
                    final ArrayList<ItemStack> availableStacks = new ArrayList<ItemStack>();
                    for (final NonNullList<ItemStack> bufferedStacks : outputBuffer) {
                        if (bufferedStacks != null) {
                            for (final ItemStack stack : bufferedStacks) {
                                if (!stack.func_190926_b()) {
                                    availableStacks.add(stack);
                                }
                            }
                        }
                    }
                    for (final ItemStack stack2 : this.inventory) {
                        if (!stack2.func_190926_b()) {
                            availableStacks.add(stack2);
                        }
                    }
                    final int consumed = Config.IEConfig.Machines.assembler_consumption;
                    final AssemblerHandler.IRecipeAdapter adapter = AssemblerHandler.findAdapter(pattern.recipe);
                    final AssemblerHandler.RecipeQuery[] queries = adapter.getQueriedInputs(pattern.recipe, pattern.inv);
                    if (queries != null) {
                        if (this.energyStorage.extractEnergy(consumed, true) == consumed && this.consumeIngredients(queries, availableStacks, false, null)) {
                            this.energyStorage.extractEnergy(consumed, false);
                            final NonNullList<ItemStack> outputList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                            outputList.add((Object)output);
                            final NonNullList<ItemStack> gridItems = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
                            this.consumeIngredients(queries, availableStacks, true, gridItems);
                            final NonNullList<ItemStack> remainingItems = (NonNullList<ItemStack>)pattern.recipe.func_179532_b(Utils.InventoryCraftingFalse.createFilledCraftingInventory(3, 3, gridItems));
                            for (final ItemStack rem : remainingItems) {
                                if (!rem.func_190926_b()) {
                                    outputList.add((Object)rem);
                                }
                            }
                            outputBuffer[p] = outputList;
                            update = true;
                        }
                    }
                }
            }
        }
        final BlockPos outputPos = this.func_174877_v().func_177967_a(this.facing, 2);
        final TileEntity inventoryTile = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
        for (int buffer = 0; buffer < outputBuffer.length; ++buffer) {
            if (outputBuffer[buffer] != null && outputBuffer[buffer].size() > 0) {
                for (int iOutput = 0; iOutput < outputBuffer[buffer].size(); ++iOutput) {
                    ItemStack output2 = (ItemStack)outputBuffer[buffer].get(iOutput);
                    if (!output2.func_190926_b() && output2.func_190916_E() > 0) {
                        if (!this.isRecipeIngredient(output2, buffer) && inventoryTile != null) {
                            output2 = Utils.insertStackIntoInventory(inventoryTile, output2, this.facing.func_176734_d());
                            if (output2.func_190926_b()) {
                                continue;
                            }
                            if (output2.func_190916_E() <= 0) {
                                continue;
                            }
                        }
                        int free = -1;
                        if (iOutput == 0) {
                            if (((ItemStack)this.inventory.get(18 + buffer)).func_190926_b() && free < 0) {
                                free = 18 + buffer;
                            }
                            else if (!((ItemStack)this.inventory.get(18 + buffer)).func_190926_b() && OreDictionary.itemMatches(output2, (ItemStack)this.inventory.get(18 + buffer), true) && ((ItemStack)this.inventory.get(18 + buffer)).func_190916_E() + output2.func_190916_E() <= ((ItemStack)this.inventory.get(18 + buffer)).func_77976_d()) {
                                ((ItemStack)this.inventory.get(18 + buffer)).func_190917_f(output2.func_190916_E());
                                free = -1;
                                continue;
                            }
                        }
                        else {
                            for (int i = 0; i < this.inventory.size(); ++i) {
                                if (((ItemStack)this.inventory.get(i)).func_190926_b() && free < 0) {
                                    free = i;
                                }
                                else if (!((ItemStack)this.inventory.get(i)).func_190926_b() && OreDictionary.itemMatches(output2, (ItemStack)this.inventory.get(i), true) && ((ItemStack)this.inventory.get(i)).func_190916_E() + output2.func_190916_E() <= ((ItemStack)this.inventory.get(i)).func_77976_d()) {
                                    ((ItemStack)this.inventory.get(i)).func_190917_f(output2.func_190916_E());
                                    free = -1;
                                    break;
                                }
                            }
                        }
                        if (free >= 0) {
                            this.inventory.set(free, (Object)output2.func_77946_l());
                        }
                    }
                }
            }
        }
        for (int j = 0; j < 3; ++j) {
            if (!this.isRecipeIngredient((ItemStack)this.inventory.get(18 + j), j) && inventoryTile != null) {
                this.inventory.set(18 + j, (Object)Utils.insertStackIntoInventory(inventoryTile, (ItemStack)this.inventory.get(18 + j), this.facing.func_176734_d()));
            }
        }
        if (update) {
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
    }
    
    public boolean consumeIngredients(final AssemblerHandler.RecipeQuery[] queries, ArrayList<ItemStack> itemStacks, final boolean doConsume, @Nullable final NonNullList<ItemStack> gridItems) {
        if (!doConsume) {
            final ArrayList<ItemStack> dupeList = new ArrayList<ItemStack>(itemStacks.size());
            for (final ItemStack stack : itemStacks) {
                dupeList.add(stack.func_77946_l());
            }
            itemStacks = dupeList;
        }
        for (int i = 0; i < queries.length; ++i) {
            final AssemblerHandler.RecipeQuery recipeQuery = queries[i];
            if (recipeQuery != null && recipeQuery.query != null) {
                final FluidStack fs = (FluidStack)((recipeQuery.query instanceof FluidStack) ? recipeQuery.query : ((recipeQuery.query instanceof IngredientStack && ((IngredientStack)recipeQuery.query).fluid != null) ? ((IngredientStack)recipeQuery.query).fluid : null));
                int querySize = recipeQuery.querySize;
                if (fs != null) {
                    boolean hasFluid = false;
                    final FluidTank[] tanks = this.tanks;
                    final int length = tanks.length;
                    int j = 0;
                    while (j < length) {
                        final FluidTank tank = tanks[j];
                        if (tank.getFluid() != null && tank.getFluid().containsFluid(fs)) {
                            hasFluid = true;
                            if (doConsume) {
                                tank.drain(fs.amount, true);
                                break;
                            }
                            break;
                        }
                        else {
                            ++j;
                        }
                    }
                    if (hasFluid) {
                        continue;
                    }
                    querySize = 1;
                }
                final Iterator<ItemStack> it = itemStacks.iterator();
                while (it.hasNext()) {
                    final ItemStack next = it.next();
                    if (!next.func_190926_b() && ApiUtils.stackMatchesObject(next, recipeQuery.query, true)) {
                        final int taken = Math.min(querySize, next.func_190916_E());
                        final ItemStack forGrid = next.func_77979_a(taken);
                        if (gridItems != null) {
                            gridItems.set(i, (Object)forGrid);
                        }
                        if (next.func_190916_E() <= 0) {
                            it.remove();
                        }
                        querySize -= taken;
                        if (querySize <= 0) {
                            break;
                        }
                        continue;
                    }
                }
                if (querySize > 0) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean canOutput(final ItemStack output, final int iPattern) {
        return ((ItemStack)this.inventory.get(18 + iPattern)).func_190926_b() || (OreDictionary.itemMatches(output, (ItemStack)this.inventory.get(18 + iPattern), true) && Utils.compareItemNBT(output, (ItemStack)this.inventory.get(18 + iPattern)) && ((ItemStack)this.inventory.get(18 + iPattern)).func_190916_E() + output.func_190916_E() <= ((ItemStack)this.inventory.get(18 + iPattern)).func_77976_d());
    }
    
    public boolean isRecipeIngredient(final ItemStack stack, final int slot) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (slot - 1 < this.patterns.length || this.recursiveIngredients) {
            for (int p = this.recursiveIngredients ? 0 : slot; p < this.patterns.length; ++p) {
                final CrafterPatternInventory pattern = this.patterns[p];
                for (int i = 0; i < 9; ++i) {
                    if (!((ItemStack)pattern.inv.get(i)).func_190926_b()) {
                        if (OreDictionary.itemMatches((ItemStack)pattern.inv.get(i), stack, false)) {
                            return true;
                        }
                        if (((ItemStack)pattern.inv.get(i)).func_77973_b() == stack.func_77973_b() && !((ItemStack)pattern.inv.get(i)).func_77981_g() && ((ItemStack)pattern.inv.get(i)).func_77984_f()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c < 9 || this.field_174879_c == 10 || this.field_174879_c == 13 || this.field_174879_c == 16 || this.field_174879_c == 22) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        float xMin = 0.0f;
        final float yMin = 0.0f;
        float zMin = 0.0f;
        float xMax = 1.0f;
        final float yMax = 1.0f;
        float zMax = 1.0f;
        if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.SOUTH) || (this.field_174879_c % 9 >= 6 && this.facing == EnumFacing.NORTH)) {
            zMin = 0.25f;
        }
        else if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.NORTH) || (this.field_174879_c % 9 >= 6 && this.facing == EnumFacing.SOUTH)) {
            zMax = 0.75f;
        }
        else if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.EAST) || (this.field_174879_c % 9 >= 6 && this.facing == EnumFacing.WEST)) {
            xMin = 0.25f;
        }
        else if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.WEST) || (this.field_174879_c % 9 >= 6 && this.facing == EnumFacing.EAST)) {
            xMax = 0.75f;
        }
        if ((this.field_174879_c % 3 == 0 && this.facing == EnumFacing.EAST) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.WEST)) {
            zMin = 0.1875f;
        }
        else if ((this.field_174879_c % 3 == 0 && this.facing == EnumFacing.WEST) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.EAST)) {
            zMax = 0.8125f;
        }
        else if ((this.field_174879_c % 3 == 0 && this.facing == EnumFacing.NORTH) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.SOUTH)) {
            xMin = 0.1875f;
        }
        else if ((this.field_174879_c % 3 == 0 && this.facing == EnumFacing.SOUTH) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.NORTH)) {
            xMax = 0.8125f;
        }
        return new float[] { xMin, yMin, zMin, xMax, yMax, zMax };
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 22 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 3, 5 };
    }
    
    @Override
    public void replaceStructureBlock(final BlockPos pos, final IBlockState state, final ItemStack stack, final int h, final int l, final int w) {
        super.replaceStructureBlock(pos, state, stack, h, l, w);
        if (h == 1 && w == 1 && l != 1) {
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            if (tile instanceof TileEntityConveyorBelt) {
                ((TileEntityConveyorBelt)tile).setFacing(this.facing);
            }
        }
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<IMultiblockRecipe> process) {
        return false;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177967_a(this.facing, -1);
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
    public void onProcessFinish(final MultiblockProcess<IMultiblockRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 0;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 0;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<IMultiblockRecipe> process) {
        return 0.0f;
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
        return new int[0];
    }
    
    @Override
    public int[] getOutputTanks() {
        return new int[0];
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return (IFluidTank[])this.tanks;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if ((this.field_174879_c == 10 || this.field_174879_c == 16) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return ((this.field_174879_c == 10 && facing == this.facing.func_176734_d()) || (this.field_174879_c == 16 && facing == this.facing)) && this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if ((this.field_174879_c != 10 && this.field_174879_c != 16) || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityAssembler master = ((TileEntityMultiblockPart<TileEntityAssembler>)this).master();
        if (master == null) {
            return null;
        }
        if (this.field_174879_c == 10 && facing == this.facing.func_176734_d()) {
            return (T)master.insertionHandler;
        }
        if (this.field_174879_c == 16 && facing == this.facing) {
            return (T)master.extractionHandler;
        }
        return null;
    }
    
    @Override
    public IMultiblockRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected IMultiblockRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed;
    }
    
    @Override
    public int getGuiID() {
        return 5;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityAssembler master = ((TileEntityMultiblockPart<TileEntityAssembler>)this).master();
        if (master != null && this.field_174879_c == 1 && (side == null || side == this.facing.func_176734_d())) {
            return (IFluidTank[])master.tanks;
        }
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
        if (this.field_174879_c == 16) {
            return new EnumFacing[] { this.facing };
        }
        return new EnumFacing[0];
    }
    
    public static class CrafterPatternInventory implements IInventory
    {
        public NonNullList<ItemStack> inv;
        public IRecipe recipe;
        final TileEntityAssembler tile;
        
        public CrafterPatternInventory(final TileEntityAssembler tile) {
            this.inv = (NonNullList<ItemStack>)NonNullList.func_191197_a(10, (Object)ItemStack.field_190927_a);
            this.tile = tile;
        }
        
        public int func_70302_i_() {
            return 10;
        }
        
        public boolean func_191420_l() {
            for (final ItemStack stack : this.inv) {
                if (!stack.func_190926_b()) {
                    return false;
                }
            }
            return true;
        }
        
        public ItemStack func_70301_a(final int slot) {
            return (ItemStack)this.inv.get(slot);
        }
        
        public ItemStack func_70298_a(final int slot, final int amount) {
            ItemStack stack = this.func_70301_a(slot);
            if (slot < 9 && !stack.func_190926_b()) {
                if (stack.func_190916_E() <= amount) {
                    this.func_70299_a(slot, ItemStack.field_190927_a);
                }
                else {
                    stack = stack.func_77979_a(amount);
                    if (stack.func_190916_E() == 0) {
                        this.func_70299_a(slot, ItemStack.field_190927_a);
                    }
                }
            }
            return stack;
        }
        
        public ItemStack func_70304_b(final int slot) {
            final ItemStack stack = this.func_70301_a(slot);
            if (!stack.func_190926_b()) {
                this.func_70299_a(slot, ItemStack.field_190927_a);
            }
            return stack;
        }
        
        public void func_70299_a(final int slot, final ItemStack stack) {
            if (slot < 9) {
                this.inv.set(slot, (Object)stack);
                if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
                    stack.func_190920_e(this.func_70297_j_());
                }
            }
            this.recalculateOutput();
        }
        
        public void func_174888_l() {
            for (int i = 0; i < this.inv.size(); ++i) {
                this.inv.set(i, (Object)ItemStack.field_190927_a);
            }
        }
        
        public void recalculateOutput() {
            final InventoryCrafting invC = Utils.InventoryCraftingFalse.createFilledCraftingInventory(3, 3, this.inv);
            this.recipe = Utils.findRecipe(invC, this.tile.func_145831_w());
            this.inv.set(9, (Object)((this.recipe != null) ? this.recipe.func_77572_b(invC) : ItemStack.field_190927_a));
        }
        
        public ArrayList<ItemStack> getTotalPossibleOutputs() {
            final ArrayList<ItemStack> outputList = new ArrayList<ItemStack>();
            outputList.add(((ItemStack)this.inv.get(9)).func_77946_l());
            for (int i = 0; i < 9; ++i) {
                final FluidStack fs = FluidUtil.getFluidContained((ItemStack)this.inv.get(i));
                if (fs != null) {
                    boolean hasFluid = false;
                    for (final FluidTank tank : this.tile.tanks) {
                        if (tank.getFluid() != null && tank.getFluid().containsFluid(fs)) {
                            hasFluid = true;
                            break;
                        }
                    }
                    if (hasFluid) {}
                }
            }
            final InventoryCrafting invC = Utils.InventoryCraftingFalse.createFilledCraftingInventory(3, 3, this.inv);
            for (final ItemStack ss : this.recipe.func_179532_b(invC)) {
                if (!ss.func_190926_b()) {
                    outputList.add(ss);
                }
            }
            return outputList;
        }
        
        public String func_70005_c_() {
            return "IECrafterPattern";
        }
        
        public boolean func_145818_k_() {
            return false;
        }
        
        public int func_70297_j_() {
            return 1;
        }
        
        public boolean func_70300_a(final EntityPlayer player) {
            return true;
        }
        
        public void func_174889_b(final EntityPlayer player) {
        }
        
        public void func_174886_c(final EntityPlayer player) {
        }
        
        public boolean func_94041_b(final int slot, final ItemStack stack) {
            return true;
        }
        
        public void func_70296_d() {
            this.tile.func_70296_d();
        }
        
        public void writeToNBT(final NBTTagList list) {
            for (int i = 0; i < this.inv.size(); ++i) {
                if (!((ItemStack)this.inv.get(i)).func_190926_b()) {
                    final NBTTagCompound itemTag = new NBTTagCompound();
                    itemTag.func_74774_a("Slot", (byte)i);
                    ((ItemStack)this.inv.get(i)).func_77955_b(itemTag);
                    list.func_74742_a((NBTBase)itemTag);
                }
            }
        }
        
        public void readFromNBT(final NBTTagList list) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound itemTag = list.func_150305_b(i);
                final int slot = itemTag.func_74771_c("Slot") & 0xFF;
                if (slot >= 0 && slot < this.func_70302_i_()) {
                    this.inv.set(slot, (Object)new ItemStack(itemTag));
                }
            }
            this.recalculateOutput();
        }
        
        public ITextComponent func_145748_c_() {
            return (ITextComponent)new TextComponentString(this.func_70005_c_());
        }
        
        public int func_174887_a_(final int id) {
            return 0;
        }
        
        public void func_174885_b(final int id, final int value) {
        }
        
        public int func_174890_g() {
            return 0;
        }
    }
}
