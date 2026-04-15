// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.tile;

import net.minecraft.nbt.NBTTagList;
import java.util.Collection;
import it.unimi.dsi.fastutil.booleans.BooleanListIterator;
import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.booleans.BooleanList;
import net.minecraft.world.World;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thelm.packagedauto.client.gui.GuiUnpackager;
import thelm.packagedauto.container.ContainerUnpackager;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thelm.packagedauto.integration.appeng.AppEngUtil;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import thelm.packagedauto.integration.appeng.recipe.RecipeCraftingPatternHelper;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import thelm.packagedauto.api.IRecipeType;
import net.minecraft.tileentity.TileEntity;
import thelm.packagedauto.api.MiscUtil;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import com.google.common.collect.Lists;
import thelm.packagedauto.api.IPackageCraftingMachine;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.api.IPackageItem;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.common.Loader;
import thelm.packagedauto.energy.EnergyStorage;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packagedauto.inventory.InventoryUnpackager;
import java.util.ArrayList;
import thelm.packagedauto.integration.appeng.networking.HostHelperTileUnpackager;
import thelm.packagedauto.api.IRecipeInfo;
import java.util.List;
import net.minecraftforge.fml.common.Optional;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import net.minecraft.util.ITickable;

@Optional.InterfaceList({ @Optional.Interface(iface = "appeng.api.networking.IGridHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.security.IActionHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.crafting.ICraftingProvider", modid = "appliedenergistics2") })
public class TileUnpackager extends TileBase implements ITickable, IGridHost, IActionHost, ICraftingProvider
{
    public static int energyCapacity;
    public static int energyUsage;
    public static boolean drawMEEnergy;
    public final PackageTracker[] trackers;
    public List<IRecipeInfo> recipeList;
    public boolean powered;
    public boolean blocking;
    public HostHelperTileUnpackager hostHelper;
    
    public TileUnpackager() {
        this.trackers = new PackageTracker[10];
        this.recipeList = new ArrayList<IRecipeInfo>();
        this.powered = false;
        this.blocking = false;
        this.setInventory(new InventoryUnpackager(this));
        this.setEnergyStorage(new EnergyStorage(this, TileUnpackager.energyCapacity));
        for (int i = 0; i < this.trackers.length; ++i) {
            this.trackers[i] = new PackageTracker();
        }
        if (Loader.isModLoaded("appliedenergistics2")) {
            this.hostHelper = new HostHelperTileUnpackager(this);
        }
    }
    
    @Override
    protected String getLocalizedName() {
        return I18n.func_74838_a("tile.packagedauto.unpackager.name");
    }
    
    public void onLoad() {
        this.updatePowered();
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            this.chargeEnergy();
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                this.fillTrackers();
                this.emptyTrackers();
                if (TileUnpackager.drawMEEnergy && this.hostHelper != null && this.hostHelper.isActive()) {
                    this.hostHelper.chargeEnergy();
                }
            }
        }
    }
    
    protected void fillTrackers() {
        final List<PackageTracker> emptyTrackers = Arrays.stream(this.trackers).filter(t -> t.isEmpty()).collect((Collector<? super PackageTracker, ?, List<PackageTracker>>)Collectors.toList());
        final List<PackageTracker> nonEmptyTrackers = Arrays.stream(this.trackers).filter(t -> !t.isEmpty()).filter(t -> !t.isFilled()).collect((Collector<? super PackageTracker, ?, List<PackageTracker>>)Collectors.toList());
        for (int i = 0; i < 9; ++i) {
            if (this.energyStorage.getEnergyStored() >= TileUnpackager.energyUsage) {
                final ItemStack stack = this.inventory.func_70301_a(i);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof IPackageItem) {
                    final IPackageItem packageItem = (IPackageItem)stack.func_77973_b();
                    boolean flag = false;
                    for (final PackageTracker tracker : nonEmptyTrackers) {
                        if (tracker.tryAcceptPackage(packageItem, stack, i)) {
                            flag = true;
                            stack.func_190918_g(1);
                            if (stack.func_190926_b()) {
                                this.inventory.func_70299_a(i, ItemStack.field_190927_a);
                            }
                            else {
                                tracker.setRejectedIndex(i, true);
                            }
                            this.energyStorage.extractEnergy(TileUnpackager.energyUsage, false);
                            break;
                        }
                        tracker.setRejectedIndex(i, true);
                    }
                    if (!flag) {
                        for (final PackageTracker tracker : emptyTrackers) {
                            if (tracker.tryAcceptPackage(packageItem, stack, i)) {
                                stack.func_190918_g(1);
                                if (stack.func_190926_b()) {
                                    this.inventory.func_70299_a(i, ItemStack.field_190927_a);
                                }
                                else {
                                    tracker.setRejectedIndex(i, true);
                                }
                                this.energyStorage.extractEnergy(TileUnpackager.energyUsage, false);
                                break;
                            }
                            tracker.setRejectedIndex(i, true);
                        }
                    }
                }
            }
        }
    }
    
    protected void emptyTrackers() {
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (tile instanceof IPackageCraftingMachine) {
                final IPackageCraftingMachine machine = (IPackageCraftingMachine)tile;
                for (final PackageTracker tracker : this.trackers) {
                    if (tracker.isFilled() && tracker.recipe != null && tracker.recipe.getRecipeType().hasMachine() && !machine.isBusy() && machine.acceptPackage(tracker.recipe, Lists.transform((List)tracker.recipe.getInputs(), ItemStack::func_77946_l), facing.func_176734_d())) {
                        tracker.clearRecipe();
                        this.func_70296_d();
                        break;
                    }
                }
            }
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            final PackageTracker trackerToEmpty = Arrays.stream(this.trackers).filter(t -> t.facing == facing).findFirst().orElse(null);
            Label_0520: {
                if (trackerToEmpty != null) {
                    if (trackerToEmpty.toSend.isEmpty()) {
                        trackerToEmpty.setupToSend();
                    }
                    boolean ordered = false;
                    if (trackerToEmpty.recipe != null) {
                        final IRecipeType recipeType = trackerToEmpty.recipe.getRecipeType();
                        if (recipeType.hasMachine()) {
                            trackerToEmpty.facing = null;
                            break Label_0520;
                        }
                        ordered = recipeType.isOrdered();
                    }
                    if (tile == null || tile instanceof TilePackager || tile instanceof TileUnpackager || this.isInterface(tile, facing.func_176734_d()) || !tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
                        trackerToEmpty.facing = null;
                    }
                    else {
                        final IItemHandler itemHandler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d());
                        for (int i = 0; i < trackerToEmpty.toSend.size(); ++i) {
                            final ItemStack stack = trackerToEmpty.toSend.get(i);
                            final ItemStack stackRem = MiscUtil.insertItem(itemHandler, stack, ordered, false);
                            trackerToEmpty.toSend.set(i, stackRem);
                        }
                        trackerToEmpty.toSend.removeIf(ItemStack::func_190926_b);
                        if (trackerToEmpty.toSend.isEmpty()) {
                            trackerToEmpty.clearRecipe();
                        }
                        this.func_70296_d();
                    }
                }
            }
        }
        if (this.powered) {
            return;
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (tile != null && !(tile instanceof TilePackager) && !(tile instanceof TileUnpackager) && !this.isInterface(tile, facing.func_176734_d())) {
                if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
                    final IItemHandler itemHandler2 = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d());
                    if (!this.blocking || MiscUtil.isEmpty(itemHandler2)) {
                        final PackageTracker trackerToEmpty2 = Arrays.stream(this.trackers).filter(t -> t.isFilled() && t.facing == null && t.recipe != null && !t.recipe.getRecipeType().hasMachine()).findFirst().orElse(null);
                        if (trackerToEmpty2 != null) {
                            if (trackerToEmpty2.toSend.isEmpty()) {
                                trackerToEmpty2.setupToSend();
                            }
                            final boolean ordered2 = trackerToEmpty2.recipe.getRecipeType().isOrdered();
                            boolean inserted = false;
                            for (int j = 0; j < trackerToEmpty2.toSend.size(); ++j) {
                                final ItemStack stack2 = trackerToEmpty2.toSend.get(j);
                                final ItemStack stackRem2 = MiscUtil.insertItem(itemHandler2, stack2, ordered2, false);
                                inserted |= (stackRem2.func_190916_E() < stack2.func_190916_E());
                                trackerToEmpty2.toSend.set(j, stackRem2);
                            }
                            trackerToEmpty2.toSend.removeIf(ItemStack::func_190926_b);
                            if (inserted) {
                                trackerToEmpty2.facing = facing;
                                if (trackerToEmpty2.toSend.isEmpty()) {
                                    trackerToEmpty2.clearRecipe();
                                }
                                this.func_70296_d();
                            }
                        }
                    }
                }
            }
        }
    }
    
    protected void chargeEnergy() {
        final ItemStack energyStack = this.inventory.func_70301_a(10);
        if (energyStack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final int energyRequest = Math.min(this.energyStorage.getMaxReceive(), this.energyStorage.getMaxEnergyStored() - this.energyStorage.getEnergyStored());
            this.energyStorage.receiveEnergy(((IEnergyStorage)energyStack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).extractEnergy(energyRequest, false), false);
            if (energyStack.func_190916_E() <= 0) {
                this.inventory.func_70299_a(10, ItemStack.field_190927_a);
            }
        }
    }
    
    public void updatePowered() {
        if (this.field_145850_b.func_175687_A(this.field_174879_c) > 0 != this.powered) {
            this.powered = !this.powered;
            this.func_70296_d();
        }
    }
    
    @Override
    public int getComparatorSignal() {
        return Math.min((int)Arrays.stream(this.trackers).filter(t -> t.isFilled()).count(), 15);
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (this.hostHelper != null) {
            this.hostHelper.invalidate();
        }
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (this.hostHelper != null) {
            this.hostHelper.invalidate();
        }
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public IGridNode getGridNode(final AEPartLocation dir) {
        return this.getActionableNode();
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public void securityBreak() {
        this.field_145850_b.func_175655_b(this.field_174879_c, true);
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public IGridNode getActionableNode() {
        return this.hostHelper.getNode();
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public boolean pushPattern(final ICraftingPatternDetails patternDetails, final InventoryCrafting table) {
        if (this.isBusy() || !(patternDetails instanceof RecipeCraftingPatternHelper)) {
            return false;
        }
        final IntList emptySlots = (IntList)new IntArrayList();
        for (int i = 0; i < 9; ++i) {
            if (this.inventory.func_70301_a(i).func_190926_b()) {
                emptySlots.add(i);
            }
        }
        final IntList requiredSlots = (IntList)new IntArrayList();
        for (int j = 0; j < table.func_70302_i_(); ++j) {
            if (!table.func_70301_a(j).func_190926_b()) {
                requiredSlots.add(j);
            }
        }
        if (requiredSlots.size() > emptySlots.size()) {
            return false;
        }
        for (int j = 0; j < requiredSlots.size(); ++j) {
            this.inventory.func_70299_a(emptySlots.getInt(j), table.func_70301_a(requiredSlots.getInt(j)).func_77946_l());
        }
        return true;
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public boolean isBusy() {
        return Arrays.stream(this.trackers).noneMatch(PackageTracker::isEmpty);
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public void provideCrafting(final ICraftingProviderHelper craftingTracker) {
        final ItemStack patternStack = this.inventory.func_70301_a(9);
        for (final IRecipeInfo pattern : this.recipeList) {
            if (!pattern.getOutputs().isEmpty()) {
                craftingTracker.addCraftingOption((ICraftingMedium)this, (ICraftingPatternDetails)new RecipeCraftingPatternHelper(patternStack, pattern));
            }
        }
    }
    
    protected boolean isInterface(final TileEntity tile, final EnumFacing facing) {
        return Loader.isModLoaded("appliedenergistics2") && AppEngUtil.isInterface(tile, facing);
    }
    
    public int getScaledEnergy(final int scale) {
        if (this.energyStorage.getMaxEnergyStored() <= 0) {
            return 0;
        }
        return scale * this.energyStorage.getEnergyStored() / this.energyStorage.getMaxEnergyStored();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.blocking = nbt.func_74767_n("Blocking");
        this.powered = nbt.func_74767_n("Powered");
        for (int i = 0; i < this.trackers.length; ++i) {
            this.trackers[i].readFromNBT(nbt.func_74775_l(String.format("Tracker%02d", i)));
        }
        if (this.hostHelper != null) {
            this.hostHelper.readFromNBT(nbt);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74757_a("Blocking", this.blocking);
        nbt.func_74757_a("Powered", this.powered);
        for (int i = 0; i < this.trackers.length; ++i) {
            final NBTTagCompound subNBT = new NBTTagCompound();
            this.trackers[i].writeToNBT(subNBT);
            nbt.func_74782_a(String.format("Tracker%02d", i), (NBTBase)subNBT);
        }
        if (this.hostHelper != null) {
            this.hostHelper.writeToNBT(nbt);
        }
        return nbt;
    }
    
    public void changeBlockingMode() {
        this.blocking = !this.blocking;
        this.func_70296_d();
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getClientGuiElement(final EntityPlayer player, final Object... args) {
        return new GuiUnpackager(new ContainerUnpackager(player.field_71071_by, this));
    }
    
    public Container getServerGuiElement(final EntityPlayer player, final Object... args) {
        return new ContainerUnpackager(player.field_71071_by, this);
    }
    
    static {
        TileUnpackager.energyCapacity = 5000;
        TileUnpackager.energyUsage = 50;
        TileUnpackager.drawMEEnergy = true;
    }
    
    public class PackageTracker
    {
        public boolean[] rejectedIndexes;
        public IRecipeInfo recipe;
        public int amount;
        public BooleanList received;
        public List<ItemStack> toSend;
        public EnumFacing facing;
        
        public PackageTracker() {
            this.rejectedIndexes = new boolean[9];
            this.received = (BooleanList)new BooleanArrayList();
            this.toSend = new ArrayList<ItemStack>();
        }
        
        public void setRecipe(final IRecipeInfo recipe) {
            this.recipe = recipe;
        }
        
        public void clearRecipe() {
            this.clearRejectedIndexes();
            this.recipe = null;
            this.amount = 0;
            this.received.clear();
            this.facing = null;
            if (TileUnpackager.this.field_145850_b != null && !TileUnpackager.this.field_145850_b.field_72995_K) {
                TileUnpackager.this.func_70296_d();
            }
        }
        
        public boolean tryAcceptPackage(final IPackageItem packageItem, final ItemStack stack, final int invIndex) {
            if (this.rejectedIndexes[invIndex]) {
                return false;
            }
            final IRecipeInfo recipe = packageItem.getRecipeInfo(stack);
            final int index = packageItem.getIndex(stack);
            if (recipe != null && recipe.validPatternIndex(index)) {
                if (this.recipe == null) {
                    this.recipe = recipe;
                    this.amount = recipe.getPatterns().size();
                    this.received.size(this.amount);
                    this.received.set(index, true);
                    TileUnpackager.this.func_70296_d();
                    return true;
                }
                if (this.recipe.equals(recipe) && !(boolean)this.received.get(index)) {
                    this.received.set(index, true);
                    TileUnpackager.this.func_70296_d();
                    return true;
                }
            }
            return false;
        }
        
        public void setRejectedIndex(final int index, final boolean rejected) {
            this.rejectedIndexes[index] = rejected;
        }
        
        public void clearRejectedIndexes() {
            Arrays.fill(this.rejectedIndexes, false);
        }
        
        public boolean isFilled() {
            if (!this.toSend.isEmpty()) {
                return true;
            }
            if (this.received.isEmpty()) {
                return false;
            }
            for (final boolean b : this.received) {
                if (!b) {
                    return false;
                }
            }
            return true;
        }
        
        public boolean isEmpty() {
            return this.recipe == null || !this.recipe.isValid();
        }
        
        public void setupToSend() {
            if (this.isEmpty() || this.recipe.getRecipeType().hasMachine() || !this.toSend.isEmpty()) {
                return;
            }
            this.toSend.addAll(Lists.transform((List)this.recipe.getInputs(), ItemStack::func_77946_l));
        }
        
        public void readFromNBT(final NBTTagCompound nbt) {
            this.clearRecipe();
            final NBTTagCompound tag = nbt.func_74775_l("Recipe");
            final IRecipeInfo recipe = MiscUtil.readRecipeFromNBT(tag);
            if (recipe != null) {
                this.recipe = recipe;
                this.amount = nbt.func_74771_c("Amount");
                this.received.size(this.amount);
                final byte[] receivedArray = nbt.func_74770_j("Received");
                for (int i = 0; i < this.received.size(); ++i) {
                    this.received.set(i, receivedArray[i] != 0);
                }
            }
            MiscUtil.loadAllItems(nbt.func_150295_c("ToSend", 10), this.toSend);
            if (nbt.func_74764_b("Facing")) {
                this.facing = EnumFacing.func_82600_a((int)nbt.func_74771_c("Facing"));
            }
        }
        
        public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
            if (this.recipe != null) {
                final NBTTagCompound tag = MiscUtil.writeRecipeToNBT(new NBTTagCompound(), this.recipe);
                nbt.func_74782_a("Recipe", (NBTBase)tag);
                nbt.func_74774_a("Amount", (byte)this.amount);
                final byte[] receivedArray = new byte[this.received.size()];
                for (int i = 0; i < this.received.size(); ++i) {
                    receivedArray[i] = (byte)(this.received.getBoolean(i) ? 1 : 0);
                }
                nbt.func_74773_a("Received", receivedArray);
            }
            nbt.func_74782_a("ToSend", (NBTBase)MiscUtil.saveAllItems(new NBTTagList(), this.toSend));
            if (this.facing != null) {
                nbt.func_74774_a("Facing", (byte)this.facing.func_176745_a());
            }
            return nbt;
        }
        
        public int getSyncValue() {
            int val = 0;
            for (int i = 0; i < this.received.size(); ++i) {
                if (this.received.getBoolean(i)) {
                    val |= 1 << i;
                }
            }
            val <<= 4;
            val |= this.amount;
            return val;
        }
        
        public void setSyncValue(int val) {
            this.amount = (val & 0xF);
            this.received.size(this.amount);
            val >>>= 4;
            for (int i = 0; i < this.received.size(); ++i) {
                this.received.set(i, (val >>> i & 0x1) != 0x0);
            }
        }
    }
}
