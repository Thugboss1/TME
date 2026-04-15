// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerNullifier;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiNullifier;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;

public class TileNullifier extends TileDeviceBase
{
    private static final int TYPE;
    private static final int[] SLOTS;
    
    public static void initialize() {
        TileNullifier.SIDE_CONFIGS[TileNullifier.TYPE] = new SideConfig();
        TileNullifier.SIDE_CONFIGS[TileNullifier.TYPE].numConfig = 2;
        TileNullifier.SIDE_CONFIGS[TileNullifier.TYPE].slotGroups = new int[][] { new int[0], { 0 }, new int[0] };
        TileNullifier.SIDE_CONFIGS[TileNullifier.TYPE].sideTypes = new int[] { 0, 1 };
        TileNullifier.SIDE_CONFIGS[TileNullifier.TYPE].defaultSides = new byte[] { 0, 1, 1, 1, 1, 1 };
        TileNullifier.SLOT_CONFIGS[TileNullifier.TYPE] = new SlotConfig();
        TileNullifier.SLOT_CONFIGS[TileNullifier.TYPE].allowInsertionSlot = new boolean[] { true };
        TileNullifier.SLOT_CONFIGS[TileNullifier.TYPE].allowExtractionSlot = new boolean[] { false };
        GameRegistry.registerTileEntity((Class)TileNullifier.class, "thermalexpansion:device_nullifier");
        config();
    }
    
    public static void config() {
        final String category = "Device.Nullifier";
        BlockDevice.enable[TileNullifier.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileNullifier() {
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
    }
    
    public int getType() {
        return TileNullifier.TYPE;
    }
    
    @Override
    public int getLightValue() {
        return this.redstoneControlOrDisable() ? FluidHelper.getFluidLuminosity(FluidRegistry.LAVA) : 0;
    }
    
    @Override
    public void onRedstoneUpdate() {
        final boolean curActive = this.isActive;
        this.isActive = this.redstoneControlOrDisable();
        this.updateIfChanged(curActive);
    }
    
    protected boolean isSideAccessible(final EnumFacing side) {
        return side == null || (SideConfig.allowInsertion(this.sideConfig.sideTypes[this.sideCache[side.ordinal()]]) && this.redstoneControlOrDisable());
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiNullifier(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerNullifier(inventory, (TileEntity)this);
    }
    
    public void readInventoryFromNBT(final NBTTagCompound nbt) {
    }
    
    public void writeInventoryToNBT(final NBTTagCompound nbt) {
    }
    
    public ItemStack func_70301_a(final int slot) {
        return this.inventory[slot];
    }
    
    public ItemStack func_70298_a(final int slot, int amount) {
        if (this.inventory[slot].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.inventory[slot].func_190916_E() <= amount) {
            amount = this.inventory[slot].func_190916_E();
        }
        final ItemStack stack = this.inventory[slot].func_77979_a(amount);
        if (this.inventory[slot].func_190916_E() <= 0) {
            this.inventory[slot] = ItemStack.field_190927_a;
        }
        return stack;
    }
    
    public ItemStack func_70304_b(final int slot) {
        if (this.inventory[slot].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = this.inventory[slot];
        this.inventory[slot] = ItemStack.field_190927_a;
        return stack;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (slot == 0) {
            return;
        }
        this.inventory[slot] = stack;
        this.markChunkDirty();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            if (side == 0) {
                return TETextures.DEVICE_BOTTOM;
            }
            if (side == 1) {
                return TETextures.DEVICE_TOP;
            }
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? RenderHelper.getFluidTexture(FluidRegistry.LAVA) : TETextures.DEVICE_FACE[TileNullifier.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.DEVICE_ACTIVE[TileNullifier.TYPE] : TETextures.DEVICE_FACE[TileNullifier.TYPE]);
            }
            return TETextures.DEVICE_SIDE;
        }
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.isSideAccessible(side) ? TileNullifier.SLOTS : CoreProps.EMPTY_INVENTORY;
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.isSideAccessible(side);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties((FluidStack)null, Integer.MAX_VALUE, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return TileNullifier.this.isSideAccessible(facing) ? resource.amount : 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        TYPE = BlockDevice.Type.NULLIFIER.getMetadata();
        SLOTS = new int[] { 0 };
    }
}
