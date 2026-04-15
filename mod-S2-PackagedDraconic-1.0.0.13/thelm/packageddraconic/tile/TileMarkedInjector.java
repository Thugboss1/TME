// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.tile;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirectional;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import net.minecraft.block.Block;
import thelm.packageddraconic.block.BlockMarkedInjector;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Loader;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packageddraconic.inventory.InventoryMarkedInjector;
import thelm.packageddraconic.integration.appeng.networking.HostHelperTileMarkedInjector;
import net.minecraft.util.math.BlockPos;
import thelm.packageddraconic.energy.EnergyStorageMarkedInjector;
import net.minecraftforge.fml.common.Optional;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import com.brandon3055.draconicevolution.api.fusioncrafting.ICraftingInjector;
import net.minecraft.util.ITickable;
import thelm.packagedauto.tile.TileBase;

@Optional.InterfaceList({ @Optional.Interface(iface = "appeng.api.networking.IGridHost", modid = "appliedenergistics2"), @Optional.Interface(iface = "appeng.api.networking.security.IActionHost", modid = "appliedenergistics2") })
public class TileMarkedInjector extends TileBase implements ITickable, ICraftingInjector, IGridHost, IActionHost
{
    public boolean firstTick;
    public EnergyStorageMarkedInjector energyStorage;
    public BlockPos crafterPos;
    public int tier;
    public HostHelperTileMarkedInjector hostHelper;
    
    public TileMarkedInjector() {
        this.firstTick = true;
        this.energyStorage = new EnergyStorageMarkedInjector(this);
        this.crafterPos = null;
        this.tier = -1;
        this.setInventory((InventoryTileBase)new InventoryMarkedInjector(this));
        if (Loader.isModLoaded("appliedenergistics2")) {
            this.hostHelper = new HostHelperTileMarkedInjector(this);
        }
    }
    
    protected String getLocalizedName() {
        return this.func_145838_q().func_149732_F();
    }
    
    public void func_73660_a() {
        if (this.firstTick) {
            this.firstTick = false;
            if (!this.field_145850_b.field_72995_K && this.hostHelper != null) {
                this.hostHelper.isActive();
            }
        }
    }
    
    public void ejectItem() {
        if (this.hostHelper != null && this.hostHelper.isActive()) {
            this.hostHelper.ejectItem();
        }
        final ItemStack stack = this.inventory.func_70301_a(0);
        this.inventory.func_70299_a(0, ItemStack.field_190927_a);
        if (!stack.func_190926_b()) {
            final EnumFacing facing = this.getDirection();
            final double dx = this.field_145850_b.field_73012_v.nextFloat() / 2.0f + 0.25 + facing.func_82601_c() * 0.5;
            final double dy = this.field_145850_b.field_73012_v.nextFloat() / 2.0f + 0.25 + facing.func_96559_d() * 0.5;
            final double dz = this.field_145850_b.field_73012_v.nextFloat() / 2.0f + 0.25 + facing.func_82599_e() * 0.5;
            final EntityItem entityitem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + dx, this.field_174879_c.func_177956_o() + dy, this.field_174879_c.func_177952_p() + dz, stack);
            entityitem.func_174869_p();
            this.field_145850_b.func_72838_d((Entity)entityitem);
        }
    }
    
    public int getPedestalTier() {
        if (this.tier == -1) {
            final Block block = this.func_145838_q();
            if (block instanceof BlockMarkedInjector) {
                this.tier = ((BlockMarkedInjector)block).tier;
            }
        }
        return this.tier;
    }
    
    public ItemStack getStackInPedestal() {
        return this.inventory.func_70301_a(0);
    }
    
    public void setStackInPedestal(final ItemStack stack) {
        this.inventory.func_70299_a(0, stack);
    }
    
    public boolean setCraftingInventory(final IFusionCraftingInventory craftingInventory) {
        if (craftingInventory == null) {
            this.crafterPos = null;
            return false;
        }
        if (this.validateCraftingInventory() && !this.field_145850_b.field_72995_K) {
            return false;
        }
        this.crafterPos = ((TileEntity)craftingInventory).func_174877_v();
        return true;
    }
    
    public IFusionCraftingInventory getCraftingInventory() {
        this.validateCraftingInventory();
        if (this.crafterPos != null) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.crafterPos);
            if (tile instanceof IFusionCraftingInventory) {
                return (IFusionCraftingInventory)tile;
            }
        }
        return null;
    }
    
    public EnumFacing getDirection() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() instanceof BlockMarkedInjector) {
            return (EnumFacing)state.func_177229_b((IProperty)BlockDirectional.field_176387_N);
        }
        return EnumFacing.UP;
    }
    
    public long getInjectorCharge() {
        return this.energyStorage.getExtendedEnergyStored();
    }
    
    public boolean validateCraftingInventory() {
        if (!this.getStackInPedestal().func_190926_b() && this.crafterPos != null) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.crafterPos);
            if (tile instanceof IFusionCraftingInventory && !tile.func_145837_r() && ((IFusionCraftingInventory)tile).craftingInProgress()) {
                return true;
            }
        }
        this.crafterPos = null;
        return false;
    }
    
    public void onCraft() {
        if (this.crafterPos != null) {
            this.energyStorage.setEnergyStored(0L);
            this.crafterPos = null;
        }
    }
    
    public int getComparatorSignal() {
        return this.inventory.func_70301_a(0).func_190926_b() ? 0 : 15;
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
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.energyStorage.readFromNBT(nbt);
        this.crafterPos = null;
        if (nbt.func_74764_b("CrafterPos")) {
            final int[] posArray = nbt.func_74759_k("CrafterPos");
            this.crafterPos = new BlockPos(posArray[0], posArray[1], posArray[2]);
        }
        if (this.hostHelper != null) {
            this.hostHelper.readFromNBT(nbt);
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.energyStorage.writeToNBT(nbt);
        if (this.crafterPos != null) {
            nbt.func_74783_a("CrafterPos", new int[] { this.crafterPos.func_177958_n(), this.crafterPos.func_177956_o(), this.crafterPos.func_177952_p() });
        }
        if (this.hostHelper != null) {
            this.hostHelper.writeToNBT(nbt);
        }
        return nbt;
    }
    
    public void readSyncNBT(final NBTTagCompound nbt) {
        super.readSyncNBT(nbt);
        this.inventory.readFromNBT(nbt);
    }
    
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbt) {
        super.writeSyncNBT(nbt);
        this.inventory.writeToNBT(nbt);
        return nbt;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return (capability == CapabilityEnergy.ENERGY && this.getDirection() != from) || super.hasCapability((Capability)capability, from);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)((capability == CapabilityEnergy.ENERGY && this.getDirection() != facing) ? this.energyStorage : super.getCapability((Capability)capability, facing));
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getClientGuiElement(final EntityPlayer player, final Object... args) {
        return null;
    }
    
    public Container getServerGuiElement(final EntityPlayer player, final Object... args) {
        return null;
    }
}
