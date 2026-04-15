// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.tile;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thelm.packagedauto.client.gui.GuiPackagerExtension;
import thelm.packagedauto.container.ContainerPackagerExtension;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import java.util.function.Predicate;
import thelm.packagedauto.integration.appeng.recipe.PackageCraftingPatternHelper;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.tileentity.TileEntity;
import thelm.packagedauto.api.IPackageItem;
import java.util.function.Consumer;
import thelm.packagedauto.api.IRecipeListItem;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.RecipeMatcher;
import com.google.common.collect.Lists;
import thelm.packagedauto.api.MiscUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.common.Loader;
import thelm.packagedauto.energy.EnergyStorage;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packagedauto.inventory.InventoryPackagerExtension;
import java.util.ArrayList;
import net.minecraft.inventory.InventoryBasic;
import thelm.packagedauto.integration.appeng.networking.HostHelperTilePackagerExtension;
import thelm.packagedauto.api.IPackagePattern;
import java.util.List;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.common.Optional;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import net.minecraft.util.ITickable;

@Optional.InterfaceList({ @Optional.Interface(iface = "appeng.api.networking.IGridHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.security.IActionHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.crafting.ICraftingProvider", modid = "appliedenergistics2") })
public class TilePackagerExtension extends TileBase implements ITickable, IGridHost, IActionHost, ICraftingProvider
{
    public static int energyCapacity;
    public static int energyReq;
    public static int energyUsage;
    public static boolean drawMEEnergy;
    public boolean isWorking;
    public int remainingProgress;
    public IInventory listStackInventory;
    public List<IPackagePattern> patternList;
    public IPackagePattern currentPattern;
    public boolean lockPattern;
    public TilePackager.Mode mode;
    public boolean disjoint;
    public boolean powered;
    public boolean firstTick;
    public HostHelperTilePackagerExtension hostHelper;
    
    public TilePackagerExtension() {
        this.isWorking = false;
        this.remainingProgress = 0;
        this.listStackInventory = (IInventory)new InventoryBasic("Recipe List", false, 1);
        this.patternList = new ArrayList<IPackagePattern>();
        this.lockPattern = false;
        this.mode = TilePackager.Mode.EXACT;
        this.disjoint = false;
        this.powered = false;
        this.firstTick = true;
        this.setInventory(new InventoryPackagerExtension(this));
        this.setEnergyStorage(new EnergyStorage(this, TilePackagerExtension.energyCapacity));
        if (Loader.isModLoaded("appliedenergistics2")) {
            this.hostHelper = new HostHelperTilePackagerExtension(this);
        }
    }
    
    @Override
    protected String getLocalizedName() {
        return I18n.func_74838_a("tile.packagedauto.packager_extension.name");
    }
    
    public void onLoad() {
        this.updatePowered();
    }
    
    public void func_73660_a() {
        if (this.firstTick) {
            this.firstTick = false;
            this.updatePatternList();
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.isWorking) {
                this.tickProcess();
                if (this.remainingProgress <= 0 && this.isInputValid()) {
                    this.finishProcess();
                    if (this.hostHelper != null && this.hostHelper.isActive() && !this.inventory.func_70301_a(9).func_190926_b()) {
                        this.hostHelper.ejectItem();
                    }
                    else if (!this.inventory.func_70301_a(9).func_190926_b()) {
                        this.ejectItem();
                    }
                    if (!this.canStart()) {
                        this.endProcess();
                    }
                    else {
                        this.startProcess();
                    }
                }
            }
            else if (this.field_145850_b.func_82737_E() % 8L == 0L && this.canStart()) {
                this.startProcess();
                this.tickProcess();
                this.isWorking = true;
            }
            this.chargeEnergy();
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                if (this.hostHelper != null && this.hostHelper.isActive()) {
                    if (!this.inventory.func_70301_a(9).func_190926_b()) {
                        this.hostHelper.ejectItem();
                    }
                    if (TilePackagerExtension.drawMEEnergy) {
                        this.hostHelper.chargeEnergy();
                    }
                }
                else if (!this.inventory.func_70301_a(9).func_190926_b()) {
                    this.ejectItem();
                }
            }
        }
    }
    
    public boolean isInputValid() {
        if (this.currentPattern == null) {
            this.getPattern();
        }
        if (this.currentPattern == null) {
            return false;
        }
        final List<ItemStack> input = (List<ItemStack>)this.inventory.stacks.subList(0, 9).stream().filter(stack -> !stack.func_190926_b()).collect(Collectors.toList());
        if (input.isEmpty()) {
            return false;
        }
        if (!this.lockPattern && this.disjoint) {
            return MiscUtil.removeExactSet(input, this.currentPattern.getInputs(), true);
        }
        final List<Ingredient> matchers = Lists.transform((List)this.currentPattern.getInputs(), TilePackager::getIngredient);
        final int[] matches = RecipeMatcher.findMatches((List)input, (List)matchers);
        if (matches == null) {
            return false;
        }
        for (int i = 0; i < matches.length; ++i) {
            if (input.get(i).func_190916_E() < this.currentPattern.getInputs().get(matches[i]).func_190916_E()) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean canStart() {
        this.getPattern();
        if (this.currentPattern == null) {
            return false;
        }
        if (!this.isInputValid()) {
            return false;
        }
        final ItemStack slotStack = this.inventory.func_70301_a(9);
        final ItemStack outputStack = this.currentPattern.getOutput();
        return slotStack.func_190926_b() || (slotStack.func_77973_b() == outputStack.func_77973_b() && slotStack.func_77952_i() == outputStack.func_77952_i() && ItemStack.areItemStackShareTagsEqual(slotStack, outputStack) && slotStack.func_190916_E() + 1 <= outputStack.func_77976_d());
    }
    
    protected boolean canFinish() {
        return this.remainingProgress <= 0 && this.isInputValid();
    }
    
    protected void getPattern() {
        if (this.currentPattern != null && this.lockPattern) {
            return;
        }
        this.lockPattern = false;
        this.currentPattern = null;
        if (this.powered) {
            return;
        }
        final List<ItemStack> input = (List<ItemStack>)this.inventory.stacks.subList(0, 9).stream().filter(stack -> !stack.func_190926_b()).collect(Collectors.toList());
        if (input.isEmpty()) {
            return;
        }
        for (final IPackagePattern pattern : this.patternList) {
            if (this.disjoint) {
                if (MiscUtil.removeExactSet(input, pattern.getInputs(), true)) {
                    this.currentPattern = pattern;
                    return;
                }
                continue;
            }
            else {
                final List<Ingredient> matchers = Lists.transform((List)pattern.getInputs(), TilePackager::getIngredient);
                final int[] matches = RecipeMatcher.findMatches((List)input, (List)matchers);
                if (matches != null) {
                    this.currentPattern = pattern;
                    return;
                }
                continue;
            }
        }
    }
    
    public void updatePatternList() {
        this.patternList.clear();
        if (this.field_145850_b != null) {
            for (final BlockPos posP : BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-1, -1, -1), this.field_174879_c.func_177982_a(1, 1, 1))) {
                final TileEntity te = this.field_145850_b.func_175625_s(posP);
                if (te instanceof TilePackager) {
                    final TilePackager packager = (TilePackager)te;
                    final ItemStack listStack = packager.inventory.func_70301_a(10);
                    this.listStackInventory.func_70299_a(0, listStack);
                    if (listStack.func_77973_b() instanceof IRecipeListItem) {
                        final IRecipeInfo recipe;
                        ((IRecipeListItem)listStack.func_77973_b()).getRecipeList(listStack).getRecipeList().forEach(recipe -> recipe.getPatterns().forEach(this.patternList::add));
                    }
                    else if (listStack.func_77973_b() instanceof IPackageItem) {
                        final IPackageItem packageItem = (IPackageItem)listStack.func_77973_b();
                        final IRecipeInfo recipe = packageItem.getRecipeInfo(listStack);
                        final int index = packageItem.getIndex(listStack);
                        if (recipe != null && recipe.validPatternIndex(index)) {
                            this.patternList.add(recipe.getPatterns().get(index));
                        }
                    }
                    switch (this.mode) {
                        case EXACT: {
                            this.disjoint = false;
                            break;
                        }
                        case DISJOINT: {
                            this.disjoint = MiscUtil.arePatternsDisjoint(this.patternList);
                            break;
                        }
                        case FIRST: {
                            this.disjoint = true;
                            break;
                        }
                    }
                    break;
                }
            }
            if (!this.field_145850_b.field_72995_K && this.hostHelper != null) {
                this.hostHelper.postPatternChange();
            }
        }
    }
    
    protected void tickProcess() {
        final int energy = this.energyStorage.extractEnergy(Math.min(TilePackagerExtension.energyUsage, this.remainingProgress), false);
        this.remainingProgress -= energy;
    }
    
    protected void finishProcess() {
        if (this.currentPattern == null) {
            this.getPattern();
        }
        if (this.currentPattern == null) {
            this.endProcess();
            return;
        }
        final List<ItemStack> input = (List<ItemStack>)this.inventory.stacks.subList(0, 9).stream().filter(stack -> !stack.func_190926_b()).collect(Collectors.toList());
        if (input.isEmpty()) {
            this.endProcess();
            return;
        }
        if (!this.lockPattern && this.disjoint) {
            if (!MiscUtil.removeExactSet(input, this.currentPattern.getInputs(), true)) {
                this.endProcess();
                return;
            }
            if (this.inventory.func_70301_a(9).func_190926_b()) {
                this.inventory.func_70299_a(9, this.currentPattern.getOutput());
            }
            else {
                if (!(this.inventory.func_70301_a(9).func_77973_b() instanceof IPackageItem)) {
                    this.endProcess();
                    return;
                }
                this.inventory.func_70301_a(9).func_190917_f(1);
            }
            MiscUtil.removeExactSet(input, this.currentPattern.getInputs(), false);
        }
        else {
            final List<Ingredient> matchers = Lists.transform((List)this.currentPattern.getInputs(), TilePackager::getIngredient);
            final int[] matches = RecipeMatcher.findMatches((List)input, (List)matchers);
            if (matches == null) {
                this.endProcess();
                return;
            }
            if (this.inventory.func_70301_a(9).func_190926_b()) {
                this.inventory.func_70299_a(9, this.currentPattern.getOutput());
            }
            else {
                if (!(this.inventory.func_70301_a(9).func_77973_b() instanceof IPackageItem)) {
                    this.endProcess();
                    return;
                }
                this.inventory.func_70301_a(9).func_190917_f(1);
            }
            for (int i = 0; i < matches.length; ++i) {
                input.get(i).func_190918_g(this.currentPattern.getInputs().get(matches[i]).func_190916_E());
            }
        }
        for (int j = 0; j < 9; ++j) {
            if (this.inventory.func_70301_a(j).func_190926_b()) {
                this.inventory.func_70299_a(j, ItemStack.field_190927_a);
            }
        }
    }
    
    protected void startProcess() {
        this.remainingProgress = TilePackagerExtension.energyReq;
        this.func_70296_d();
    }
    
    public void endProcess() {
        this.remainingProgress = 0;
        this.isWorking = false;
        this.lockPattern = false;
        this.func_70296_d();
    }
    
    protected void ejectItem() {
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (te instanceof TileUnpackager) {
                final TileUnpackager tile = (TileUnpackager)te;
                final ItemStack stack = this.inventory.func_70301_a(9);
                if (!stack.func_190926_b()) {
                    final IItemHandler itemHandler = tile.getCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d());
                    final ItemStack stackRem = ItemHandlerHelper.insertItem(itemHandler, stack, false);
                    this.inventory.func_70299_a(9, stackRem);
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
        if (this.isWorking) {
            return 1;
        }
        if (!this.inventory.func_70301_a(9).func_190926_b()) {
            return 15;
        }
        return 0;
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
        if (!this.isBusy() && patternDetails instanceof PackageCraftingPatternHelper) {
            final PackageCraftingPatternHelper pattern = (PackageCraftingPatternHelper)patternDetails;
            final ItemStack slotStack = this.inventory.func_70301_a(9);
            final ItemStack outputStack = pattern.pattern.getOutput();
            if (slotStack.func_190926_b() || (slotStack.func_77973_b() == outputStack.func_77973_b() && slotStack.func_77952_i() == outputStack.func_77952_i() && ItemStack.areItemStackShareTagsEqual(slotStack, outputStack) && slotStack.func_190916_E() + 1 <= outputStack.func_77976_d())) {
                this.currentPattern = pattern.pattern;
                this.lockPattern = true;
                for (int i = 0; i < table.func_70302_i_() && i < 9; ++i) {
                    this.inventory.func_70299_a(i, table.func_70301_a(i).func_77946_l());
                }
                return true;
            }
        }
        return false;
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public boolean isBusy() {
        return this.isWorking || !this.inventory.stacks.subList(0, 9).stream().allMatch(ItemStack::func_190926_b);
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public void provideCrafting(final ICraftingProviderHelper craftingTracker) {
        final ItemStack listStack = this.listStackInventory.func_70301_a(0);
        for (final IPackagePattern pattern : this.patternList) {
            craftingTracker.addCraftingOption((ICraftingMedium)this, (ICraftingPatternDetails)new PackageCraftingPatternHelper(listStack, pattern));
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        this.mode = TilePackager.Mode.values()[nbt.func_74771_c("Mode")];
        super.func_145839_a(nbt);
        this.updatePatternList();
        this.isWorking = nbt.func_74767_n("Working");
        this.remainingProgress = nbt.func_74762_e("Progress");
        this.powered = nbt.func_74767_n("Powered");
        this.lockPattern = false;
        this.currentPattern = null;
        if (nbt.func_74764_b("Pattern")) {
            final NBTTagCompound tag = nbt.func_74775_l("Pattern");
            final IRecipeInfo recipe = MiscUtil.readRecipeFromNBT(tag);
            if (recipe != null) {
                final List<IPackagePattern> patterns = recipe.getPatterns();
                final byte index = tag.func_74771_c("Index");
                if (index >= 0 && index < patterns.size()) {
                    this.currentPattern = patterns.get(index);
                    this.lockPattern = true;
                }
            }
        }
        if (this.hostHelper != null) {
            this.hostHelper.readFromNBT(nbt);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74774_a("Mode", (byte)this.mode.ordinal());
        nbt.func_74757_a("Working", this.isWorking);
        nbt.func_74768_a("Progress", this.remainingProgress);
        nbt.func_74757_a("Powered", this.powered);
        if (this.lockPattern) {
            final NBTTagCompound tag = MiscUtil.writeRecipeToNBT(new NBTTagCompound(), this.currentPattern.getRecipeInfo());
            tag.func_74774_a("Index", (byte)this.currentPattern.getIndex());
            nbt.func_74782_a("Pattern", (NBTBase)tag);
        }
        if (this.hostHelper != null) {
            this.hostHelper.writeToNBT(nbt);
        }
        return nbt;
    }
    
    public void changePackagingMode() {
        this.mode = TilePackager.Mode.values()[(this.mode.ordinal() + 1) % 3];
        this.updatePatternList();
        this.func_70296_d();
    }
    
    public void func_70296_d() {
        if (this.isWorking && !this.isInputValid()) {
            this.endProcess();
        }
        super.func_70296_d();
    }
    
    public int getScaledEnergy(final int scale) {
        if (this.energyStorage.getMaxEnergyStored() <= 0) {
            return 0;
        }
        return scale * this.energyStorage.getEnergyStored() / this.energyStorage.getMaxEnergyStored();
    }
    
    public int getScaledProgress(final int scale) {
        if (this.remainingProgress <= 0) {
            return 0;
        }
        return scale * (TilePackagerExtension.energyReq - this.remainingProgress) / TilePackagerExtension.energyReq;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getClientGuiElement(final EntityPlayer player, final Object... args) {
        return new GuiPackagerExtension(new ContainerPackagerExtension(player.field_71071_by, this));
    }
    
    public Container getServerGuiElement(final EntityPlayer player, final Object... args) {
        return new ContainerPackagerExtension(player.field_71071_by, this);
    }
    
    static {
        TilePackagerExtension.energyCapacity = 5000;
        TilePackagerExtension.energyReq = 500;
        TilePackagerExtension.energyUsage = 100;
        TilePackagerExtension.drawMEEnergy = true;
    }
}
