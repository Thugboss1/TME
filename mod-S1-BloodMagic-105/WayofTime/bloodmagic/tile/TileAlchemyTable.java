// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.orb.BloodOrb;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Iterator;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyTable;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTableRecipe;
import WayofTime.bloodmagic.iface.ICustomAlchemyConsumable;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.api.event.BloodMagicCraftedEvent;
import org.apache.commons.lang3.ArrayUtils;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import WayofTime.bloodmagic.core.registry.AlchemyTableRecipeRegistry;
import java.util.ArrayList;
import java.util.List;
import WayofTime.bloodmagic.orb.IBloodOrb;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.inventory.ISidedInventory;

public class TileAlchemyTable extends TileInventory implements ISidedInventory, ITickable
{
    public static final int orbSlot = 6;
    public static final int toolSlot = 7;
    public static final int outputSlot = 8;
    public EnumFacing direction;
    public boolean isSlave;
    public int burnTime;
    public int ticksRequired;
    public BlockPos connectedPos;
    public boolean[] blockedSlots;
    
    public TileAlchemyTable() {
        super(9, "alchemyTable");
        this.direction = EnumFacing.NORTH;
        this.isSlave = false;
        this.burnTime = 0;
        this.ticksRequired = 1;
        this.connectedPos = BlockPos.field_177992_a;
        this.blockedSlots = new boolean[] { false, false, false, false, false, false };
    }
    
    public void setInitialTableParameters(final EnumFacing direction, final boolean isSlave, final BlockPos connectedPos) {
        this.isSlave = isSlave;
        this.connectedPos = connectedPos;
        if (!isSlave) {
            this.direction = direction;
        }
    }
    
    public boolean isInvisible() {
        return this.isSlave();
    }
    
    public boolean isInputSlotAccessible(final int slot) {
        return slot >= 6 || slot < 0 || !this.blockedSlots[slot];
    }
    
    public void toggleInputSlotAccessible(final int slot) {
        if (slot < 6 && slot >= 0) {
            this.blockedSlots[slot] = !this.blockedSlots[slot];
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.isSlave = tag.func_74767_n("isSlave");
        this.direction = EnumFacing.func_82600_a(tag.func_74762_e("direction"));
        this.connectedPos = new BlockPos(tag.func_74762_e("xCoord"), tag.func_74762_e("yCoord"), tag.func_74762_e("zCoord"));
        this.burnTime = tag.func_74762_e("burnTime");
        this.ticksRequired = tag.func_74762_e("ticksRequired");
        final byte[] array = tag.func_74770_j("blockedSlots");
        for (int i = 0; i < array.length; ++i) {
            this.blockedSlots[i] = (array[i] != 0);
        }
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74757_a("isSlave", this.isSlave);
        tag.func_74768_a("direction", this.direction.func_176745_a());
        tag.func_74768_a("xCoord", this.connectedPos.func_177958_n());
        tag.func_74768_a("yCoord", this.connectedPos.func_177956_o());
        tag.func_74768_a("zCoord", this.connectedPos.func_177952_p());
        tag.func_74768_a("burnTime", this.burnTime);
        tag.func_74768_a("ticksRequired", this.ticksRequired);
        final byte[] blockedSlotArray = new byte[this.blockedSlots.length];
        for (int i = 0; i < this.blockedSlots.length; ++i) {
            blockedSlotArray[i] = (byte)(this.blockedSlots[i] ? 1 : 0);
        }
        tag.func_74773_a("blockedSlots", blockedSlotArray);
        return tag;
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (facing != null && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            if (!this.isSlave()) {
                return super.getCapability(capability, facing);
            }
            final TileEntity tile = this.func_145831_w().func_175625_s(this.connectedPos);
            if (tile instanceof TileAlchemyTable && !((TileAlchemyTable)tile).isSlave) {
                return (T)tile.getCapability((Capability)capability, facing);
            }
        }
        return super.getCapability(capability, facing);
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        switch (side) {
            case DOWN: {
                return new int[] { 8 };
            }
            case UP: {
                return new int[] { 6, 7 };
            }
            default: {
                return new int[] { 0, 1, 2, 3, 4, 5 };
            }
        }
    }
    
    public boolean func_180462_a(final int index, final ItemStack stack, final EnumFacing direction) {
        switch (direction) {
            case DOWN: {
                return index != 8 && index != 6 && index != 7;
            }
            case UP: {
                return (index == 6 && !stack.func_190926_b() && stack.func_77973_b() instanceof IBloodOrb) || index != 7;
            }
            default: {
                if (this.isSlave) {
                    final TileEntity tile = this.func_145831_w().func_175625_s(this.connectedPos);
                    if (tile instanceof TileAlchemyTable && !((TileAlchemyTable)tile).isSlave) {
                        return ((TileAlchemyTable)tile).func_180462_a(index, stack, direction);
                    }
                }
                return this.getAccessibleInputSlots(direction).contains(index);
            }
        }
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        switch (direction) {
            case DOWN: {
                return index == 8;
            }
            case UP: {
                return (index == 6 && !stack.func_190926_b() && stack.func_77973_b() instanceof IBloodOrb) || index != 7 || true;
            }
            default: {
                if (this.isSlave) {
                    final TileEntity tile = this.func_145831_w().func_175625_s(this.connectedPos);
                    if (tile instanceof TileAlchemyTable && !((TileAlchemyTable)tile).isSlave) {
                        return ((TileAlchemyTable)tile).func_180461_b(index, stack, direction);
                    }
                }
                return this.getAccessibleInputSlots(direction).contains(index);
            }
        }
    }
    
    public List<Integer> getAccessibleInputSlots(final EnumFacing direction) {
        final List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < 6; ++i) {
            if (this.isInputSlotAccessible(i)) {
                list.add(i);
            }
        }
        return list;
    }
    
    public void func_73660_a() {
        if (this.isSlave()) {
            return;
        }
        final List<ItemStack> inputList = new ArrayList<ItemStack>();
        for (int i = 0; i < 6; ++i) {
            if (!this.func_70301_a(i).func_190926_b()) {
                inputList.add(this.func_70301_a(i));
            }
        }
        final int tier = this.getTierOfOrb();
        final AlchemyTableRecipe recipe = AlchemyTableRecipeRegistry.getMatchingRecipe(inputList, this.func_145831_w(), this.func_174877_v());
        if (recipe != null && (this.burnTime > 0 || (!this.func_145831_w().field_72995_K && tier >= recipe.getTierRequired() && this.getContainedLp() >= recipe.getLpDrained()))) {
            if (this.burnTime == 1) {
                this.notifyUpdate();
            }
            if (this.canCraft(recipe.getRecipeOutput(inputList))) {
                this.ticksRequired = recipe.getTicksRequired();
                ++this.burnTime;
                if (this.burnTime == this.ticksRequired) {
                    if (!this.func_145831_w().field_72995_K) {
                        final int requiredLp = recipe.getLpDrained();
                        if (requiredLp > 0 && !this.func_145831_w().field_72995_K) {
                            this.consumeLp(requiredLp);
                        }
                        if (!this.func_145831_w().field_72995_K) {
                            this.craftItem(inputList, recipe);
                        }
                    }
                    this.burnTime = 0;
                    final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
                    this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
                }
                else if (this.burnTime > this.ticksRequired + 10) {
                    this.burnTime = 0;
                }
            }
            else {
                this.burnTime = 0;
            }
        }
        else {
            final RecipeAlchemyTable recipeAlchemyTable = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAlchemyTable(inputList);
            if (recipeAlchemyTable != null && (this.burnTime > 0 || (!this.func_145831_w().field_72995_K && tier >= recipeAlchemyTable.getMinimumTier() && this.getContainedLp() >= recipeAlchemyTable.getSyphon()))) {
                if (this.burnTime == 1) {
                    this.notifyUpdate();
                }
                if (this.canCraft(recipeAlchemyTable.getOutput())) {
                    this.ticksRequired = recipeAlchemyTable.getTicks();
                    ++this.burnTime;
                    if (this.burnTime >= this.ticksRequired && !this.func_145831_w().field_72995_K) {
                        if (recipeAlchemyTable.getSyphon() > 0 && this.consumeLp(recipeAlchemyTable.getSyphon()) < recipeAlchemyTable.getSyphon()) {
                            this.burnTime = 0;
                            this.notifyUpdate();
                            return;
                        }
                        final ItemStack[] inputs = new ItemStack[0];
                        for (final ItemStack stack : inputList) {
                            ArrayUtils.add((Object[])inputs, (Object)stack.func_77946_l());
                        }
                        final BloodMagicCraftedEvent.AlchemyTable event = new BloodMagicCraftedEvent.AlchemyTable(recipeAlchemyTable.getOutput().func_77946_l(), inputs);
                        MinecraftForge.EVENT_BUS.post((Event)event);
                        final ItemStack outputSlotStack = this.func_70301_a(8);
                        if (outputSlotStack.func_190926_b()) {
                            this.func_70299_a(8, event.getOutput());
                        }
                        else {
                            outputSlotStack.func_190917_f(event.getOutput().func_190916_E());
                        }
                        for (int j = 0; j < 6; ++j) {
                            final ItemStack currentStack = this.func_70301_a(j);
                            if (currentStack.func_77973_b().hasContainerItem(currentStack)) {
                                this.func_70299_a(j, currentStack.func_77973_b().getContainerItem(currentStack));
                            }
                            else if (currentStack.func_77973_b() instanceof ICustomAlchemyConsumable) {
                                this.func_70299_a(j, ((ICustomAlchemyConsumable)currentStack.func_77973_b()).drainUseOnAlchemyCraft(currentStack));
                            }
                            else {
                                currentStack.func_190918_g(1);
                            }
                        }
                        this.burnTime = 0;
                        this.notifyUpdate();
                    }
                }
            }
            else {
                this.burnTime = 0;
            }
        }
    }
    
    public double getProgressForGui() {
        return this.burnTime / (double)this.ticksRequired;
    }
    
    private boolean canCraft(final ItemStack output) {
        final ItemStack currentOutputStack = this.func_70301_a(8);
        if (output.func_190926_b()) {
            return false;
        }
        if (currentOutputStack.func_190926_b()) {
            return true;
        }
        if (!ItemHandlerHelper.canItemStacksStack(output, currentOutputStack)) {
            return false;
        }
        final int result = currentOutputStack.func_190916_E() + output.func_190916_E();
        return result <= this.func_70297_j_() && result <= currentOutputStack.func_77976_d();
    }
    
    public int getTierOfOrb() {
        final ItemStack orbStack = this.func_70301_a(6);
        if (!orbStack.func_190926_b() && orbStack.func_77973_b() instanceof IBloodOrb) {
            final BloodOrb orb = ((IBloodOrb)orbStack.func_77973_b()).getOrb(orbStack);
            return (orb == null) ? 0 : orb.getTier();
        }
        return 0;
    }
    
    public int getContainedLp() {
        final ItemStack orbStack = this.func_70301_a(6);
        if (orbStack.func_190926_b() || !(orbStack.func_77973_b() instanceof IBloodOrb)) {
            return 0;
        }
        final Binding binding = ((IBindable)orbStack.func_77973_b()).getBinding(orbStack);
        if (binding == null) {
            return 0;
        }
        final SoulNetwork network = NetworkHelper.getSoulNetwork(binding);
        return network.getCurrentEssence();
    }
    
    public void craftItem(final List<ItemStack> inputList, final AlchemyTableRecipe recipe) {
        ItemStack outputStack = recipe.getRecipeOutput(inputList);
        if (this.canCraft(outputStack)) {
            final ItemStack currentOutputStack = this.func_70301_a(8);
            final ItemStack[] inputs = new ItemStack[0];
            for (final ItemStack stack : inputList) {
                ArrayUtils.add((Object[])inputs, (Object)stack.func_77946_l());
            }
            final BloodMagicCraftedEvent.AlchemyTable event = new BloodMagicCraftedEvent.AlchemyTable(outputStack.func_77946_l(), inputs);
            MinecraftForge.EVENT_BUS.post((Event)event);
            outputStack = event.getOutput();
            if (currentOutputStack.func_190926_b()) {
                this.func_70299_a(8, outputStack);
            }
            else if (ItemHandlerHelper.canItemStacksStack(outputStack, currentOutputStack)) {
                currentOutputStack.func_190917_f(outputStack.func_190916_E());
            }
            this.consumeInventory(recipe);
        }
    }
    
    public int consumeLp(final int requested) {
        final ItemStack orbStack = this.func_70301_a(6);
        if (!orbStack.func_190926_b() && orbStack.func_77973_b() instanceof IBloodOrb && NetworkHelper.syphonFromContainer(orbStack, SoulTicket.item(orbStack, this.field_145850_b, this.field_174879_c, requested))) {
            return requested;
        }
        return 0;
    }
    
    public void consumeInventory(final AlchemyTableRecipe recipe) {
        final ItemStack[] input = new ItemStack[6];
        for (int i = 0; i < 6; ++i) {
            input[i] = this.func_70301_a(i);
        }
        final ItemStack[] result = recipe.getRemainingItems(input);
        for (int j = 0; j < 6; ++j) {
            this.func_70299_a(j, result[j]);
        }
    }
    
    public EnumFacing getDirection() {
        return this.direction;
    }
    
    public boolean isSlave() {
        return this.isSlave;
    }
    
    public int getBurnTime() {
        return this.burnTime;
    }
    
    public int getTicksRequired() {
        return this.ticksRequired;
    }
    
    public BlockPos getConnectedPos() {
        return this.connectedPos;
    }
    
    public boolean[] getBlockedSlots() {
        return this.blockedSlots;
    }
    
    public static int getOrbSlot() {
        return 6;
    }
    
    public static int getToolSlot() {
        return 7;
    }
    
    public static int getOutputSlot() {
        return 8;
    }
}
