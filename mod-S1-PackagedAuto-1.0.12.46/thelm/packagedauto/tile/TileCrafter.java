// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.tile;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thelm.packagedauto.client.gui.GuiCrafter;
import thelm.packagedauto.container.ContainerCrafter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import java.util.function.Predicate;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import java.util.List;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.common.Loader;
import thelm.packagedauto.energy.EnergyStorage;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packagedauto.inventory.InventoryCrafter;
import thelm.packagedauto.integration.appeng.networking.HostHelperTileCrafter;
import thelm.packagedauto.recipe.IRecipeInfoCrafting;
import net.minecraftforge.fml.common.Optional;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import thelm.packagedauto.api.IPackageCraftingMachine;
import net.minecraft.util.ITickable;

@Optional.InterfaceList({ @Optional.Interface(iface = "appeng.api.networking.IGridHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.security.IActionHost", modid = "appliedenergistics2") })
public class TileCrafter extends TileBase implements ITickable, IPackageCraftingMachine, IGridHost, IActionHost
{
    public static boolean enabled;
    public static int energyCapacity;
    public static int energyReq;
    public static int energyUsage;
    public static boolean drawMEEnergy;
    public boolean isWorking;
    public int remainingProgress;
    public IRecipeInfoCrafting currentRecipe;
    public HostHelperTileCrafter hostHelper;
    
    public TileCrafter() {
        this.isWorking = false;
        this.remainingProgress = 0;
        this.setInventory(new InventoryCrafter(this));
        this.setEnergyStorage(new EnergyStorage(this, TileCrafter.energyCapacity));
        if (Loader.isModLoaded("appliedenergistics2")) {
            this.hostHelper = new HostHelperTileCrafter(this);
        }
    }
    
    @Override
    protected String getLocalizedName() {
        return I18n.func_74838_a("tile.packagedauto.crafter.name");
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.isWorking) {
                this.tickProcess();
                if (this.remainingProgress <= 0) {
                    this.finishProcess();
                    if (this.hostHelper != null && this.hostHelper.isActive()) {
                        this.hostHelper.ejectItem();
                    }
                    else {
                        this.ejectItems();
                    }
                }
            }
            this.chargeEnergy();
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                if (this.hostHelper != null && this.hostHelper.isActive()) {
                    this.hostHelper.ejectItem();
                    if (TileCrafter.drawMEEnergy) {
                        this.hostHelper.chargeEnergy();
                    }
                }
                else {
                    this.ejectItems();
                }
            }
        }
    }
    
    public boolean acceptPackage(final IRecipeInfo recipeInfo, final List<ItemStack> stacks, final EnumFacing facing) {
        if (!this.isBusy() && recipeInfo instanceof IRecipeInfoCrafting) {
            final IRecipeInfoCrafting recipe = (IRecipeInfoCrafting)recipeInfo;
            final ItemStack slotStack = this.inventory.func_70301_a(9);
            final ItemStack outputStack = recipe.getOutput();
            if (slotStack.func_190926_b() || (slotStack.func_77973_b() == outputStack.func_77973_b() && slotStack.func_77952_i() == outputStack.func_77952_i() && ItemStack.areItemStackShareTagsEqual(slotStack, outputStack) && slotStack.func_190916_E() + outputStack.func_190916_E() <= outputStack.func_77976_d())) {
                this.currentRecipe = recipe;
                this.isWorking = true;
                this.remainingProgress = TileCrafter.energyReq;
                for (int i = 0; i < 9; ++i) {
                    this.inventory.func_70299_a(i, recipe.getMatrix().func_70301_a(i).func_77946_l());
                }
                this.func_70296_d();
                return true;
            }
        }
        return false;
    }
    
    public boolean isBusy() {
        return this.isWorking || !this.inventory.stacks.subList(0, 9).stream().allMatch(ItemStack::func_190926_b);
    }
    
    protected void tickProcess() {
        final int energy = this.energyStorage.extractEnergy(Math.min(TileCrafter.energyUsage, this.remainingProgress), false);
        this.remainingProgress -= energy;
    }
    
    protected void finishProcess() {
        if (this.currentRecipe == null) {
            this.endProcess();
            return;
        }
        if (this.inventory.func_70301_a(9).func_190926_b()) {
            this.inventory.func_70299_a(9, this.currentRecipe.getOutput());
        }
        else {
            this.inventory.func_70301_a(9).func_190917_f(this.currentRecipe.getOutput().func_190916_E());
        }
        final List<ItemStack> remainingItems = this.currentRecipe.getRemainingItems();
        for (int i = 0; i < 9; ++i) {
            this.inventory.func_70299_a(i, remainingItems.get(i));
        }
        this.endProcess();
    }
    
    public void endProcess() {
        this.remainingProgress = 0;
        this.isWorking = false;
        this.currentRecipe = null;
        this.func_70296_d();
    }
    
    protected void ejectItems() {
        final int endIndex = this.isWorking ? 9 : 0;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (tile != null && !(tile instanceof TileUnpackager) && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
                final IItemHandler itemHandler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d());
                for (int i = 9; i >= endIndex; --i) {
                    final ItemStack stack = this.inventory.func_70301_a(i);
                    if (!stack.func_190926_b()) {
                        final ItemStack stackRem = ItemHandlerHelper.insertItem(itemHandler, stack, false);
                        this.inventory.func_70299_a(i, stackRem);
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
    
    @Override
    public int getComparatorSignal() {
        if (this.isWorking) {
            return 1;
        }
        if (!this.inventory.stacks.subList(0, 10).stream().allMatch(ItemStack::func_190926_b)) {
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
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.isWorking = nbt.func_74767_n("Working");
        this.remainingProgress = nbt.func_74762_e("Progress");
        this.currentRecipe = null;
        if (nbt.func_74764_b("Recipe")) {
            final NBTTagCompound tag = nbt.func_74775_l("Recipe");
            final IRecipeInfo recipe = MiscUtil.readRecipeFromNBT(tag);
            if (recipe instanceof IRecipeInfoCrafting) {
                this.currentRecipe = (IRecipeInfoCrafting)recipe;
            }
        }
        if (this.hostHelper != null) {
            this.hostHelper.readFromNBT(nbt);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74757_a("Working", this.isWorking);
        nbt.func_74768_a("Progress", this.remainingProgress);
        if (this.currentRecipe != null) {
            final NBTTagCompound tag = MiscUtil.writeRecipeToNBT(new NBTTagCompound(), this.currentRecipe);
            nbt.func_74782_a("Recipe", (NBTBase)tag);
        }
        if (this.hostHelper != null) {
            this.hostHelper.writeToNBT(nbt);
        }
        return nbt;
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
        return scale * (TileCrafter.energyReq - this.remainingProgress) / TileCrafter.energyReq;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getClientGuiElement(final EntityPlayer player, final Object... args) {
        return new GuiCrafter(new ContainerCrafter(player.field_71071_by, this));
    }
    
    public Container getServerGuiElement(final EntityPlayer player, final Object... args) {
        return new ContainerCrafter(player.field_71071_by, this);
    }
    
    static {
        TileCrafter.enabled = false;
        TileCrafter.energyCapacity = 5000;
        TileCrafter.energyReq = 500;
        TileCrafter.energyUsage = 100;
        TileCrafter.drawMEEnergy = true;
    }
}
