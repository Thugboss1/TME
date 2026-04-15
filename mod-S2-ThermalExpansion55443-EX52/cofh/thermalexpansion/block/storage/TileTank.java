// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.gui.container.ContainerTileAugmentable;
import cofh.thermalexpansion.gui.client.storage.GuiTank;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import cofh.core.util.helpers.MathHelper;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.fluid.FluidTankCore;
import cofh.api.tileentity.ITileInfo;
import net.minecraft.util.ITickable;
import cofh.core.block.TileAugmentableSecure;

public class TileTank extends TileAugmentableSecure implements ITickable, ITileInfo
{
    public static final int CAPACITY_BASE = 20000;
    public static final int[] CAPACITY;
    public static final int RENDER_LEVELS = 100;
    private int compareTracker;
    private int lastDisplayLevel;
    public short enchantHolding;
    boolean lock;
    boolean renderFlag;
    boolean cached;
    boolean[] adjacentTanks;
    private FluidTankCore tank;
    
    public TileTank() {
        this.lock = false;
        this.renderFlag = true;
        this.cached = false;
        this.adjacentTanks = new boolean[2];
        this.tank = new FluidTankCore(getMaxCapacity(0, 0));
    }
    
    public static void initialize() {
        GameRegistry.registerTileEntity((Class)TileTank.class, "thermalexpansion:storage_tank");
        config();
    }
    
    public static void config() {
        final String category = "Storage.Tank";
        String comment = "If TRUE, Tanks are enabled.";
        BlockTank.enable = ThermalExpansion.CONFIG.get(category, "Enable", BlockTank.enable, comment);
        comment = "If TRUE, Tanks may be turned into Creative versions using a Creative Conversion Kit.";
        BlockTank.enableCreative = ThermalExpansion.CONFIG.get(category, "Creative", BlockTank.enableCreative, comment);
        comment = "If TRUE, Tanks are securable.";
        BlockTank.enableSecurity = ThermalExpansion.CONFIG.get(category, "Securable", BlockTank.enableSecurity, comment);
        comment = "If TRUE, 'Classic' Crafting is enabled - Non-Creative Upgrade Kits WILL NOT WORK in a Crafting Grid.";
        BlockTank.enableClassicRecipes = ThermalExpansion.CONFIG.get(category, "ClassicCrafting", BlockTank.enableClassicRecipes, comment);
        comment = "If TRUE, Tanks can be upgraded in a Crafting Grid using Kits. If Classic Crafting is enabled, only the Creative Conversion Kit may be used in this fashion.";
        BlockTank.enableUpgradeKitCrafting = ThermalExpansion.CONFIG.get(category, "UpgradeKitCrafting", BlockTank.enableUpgradeKitCrafting, comment);
        int capacity = 20000;
        comment = "Adjust this value to change the amount of Fluid (in mB) stored by a Basic Tank. This base value will scale with block level.";
        capacity = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 2000, 1000000, comment);
        for (int i = 0; i < TileTank.CAPACITY.length; ++i) {
            final int[] capacity2 = TileTank.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
        }
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.storage.tank.name";
    }
    
    public void blockPlaced() {
        super.blockPlaced();
        this.sendTilePacket(Side.CLIENT);
    }
    
    public int getComparatorInputOverride() {
        return this.compareTracker;
    }
    
    public boolean enableSecurity() {
        return BlockTank.enableSecurity;
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        this.enableAutoOutput = !this.enableAutoOutput;
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public int getLightValue() {
        return (this.tank.getFluid() == null) ? 0 : this.tank.getFluid().getFluid().getLuminosity();
    }
    
    public void func_145843_s() {
        this.cached = false;
        super.func_145843_s();
    }
    
    public void onNeighborBlockChange() {
        super.onNeighborBlockChange();
        this.updateAdjacentHandlers(true);
    }
    
    public void onNeighborTileChange(final BlockPos pos) {
        super.onNeighborTileChange(pos);
        this.updateAdjacentHandlers(true);
    }
    
    public void func_73660_a() {
        if (this.redstoneControlOrDisable()) {
            this.transferFluid();
        }
        if (this.timeCheck()) {
            final int curScale = (this.getTankFluidAmount() > 0) ? (1 + this.getScaledFluidStored(14)) : 0;
            if (curScale != this.compareTracker) {
                this.compareTracker = curScale;
                this.callNeighborTileChange();
            }
            if (!this.cached) {
                this.updateLighting();
                this.updateAdjacentHandlers(false);
                this.sendTilePacket(Side.CLIENT);
            }
        }
        if (this.renderFlag && this.timeCheckEighth()) {
            this.updateRender();
        }
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public boolean canUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade)) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    return !BlockTank.enableClassicRecipes;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return !BlockTank.enableClassicRecipes;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative && BlockTank.enableCreative;
            }
        }
        return false;
    }
    
    protected boolean setLevel(final int level) {
        if (super.setLevel(level)) {
            this.tank.setCapacity(getMaxCapacity(level, this.enchantHolding));
            if (this.isCreative && this.getTankFluidAmount() > 0) {
                this.tank.getFluid().amount = this.tank.getCapacity();
            }
            return true;
        }
        return false;
    }
    
    protected int getNumAugmentSlots(final int level) {
        return 0;
    }
    
    public static int getMaxCapacity(final int level, final int enchant) {
        return (int)Math.max(TileTank.CAPACITY[MathHelper.clamp(level, 0, 4)] + TileTank.CAPACITY[MathHelper.clamp(level, 0, 4)] * (double)enchant / 2.0, 0.0);
    }
    
    protected void transferFluid() {
        if (!this.getTransferOut() || this.tank.getFluidAmount() <= 0) {
            return;
        }
        final int toDrain = FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.DOWN, new FluidStack(this.tank.getFluid(), Math.min(this.getFluidTransfer((int)this.level), this.tank.getFluidAmount())), true);
        if (toDrain > 0) {
            this.renderFlag = !this.isCreative;
            this.tank.drain(toDrain, !this.isCreative);
        }
    }
    
    protected void updateAdjacentHandlers(final boolean packet) {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        final boolean curAutoOutput = this.enableAutoOutput;
        this.adjacentTanks[0] = (BlockHelper.getAdjacentTileEntity((TileEntity)this, EnumFacing.DOWN) instanceof TileTank);
        this.adjacentTanks[1] = (BlockHelper.getAdjacentTileEntity((TileEntity)this, EnumFacing.UP) instanceof TileTank);
        if (!this.lock && this.getTankFluid() == null) {
            this.enableAutoOutput |= this.adjacentTanks[0];
        }
        if (packet && curAutoOutput != this.enableAutoOutput) {
            this.sendTilePacket(Side.CLIENT);
        }
        this.cached = true;
    }
    
    public void setLocked(boolean lock) {
        if (this.getTankFluid() == null) {
            lock = false;
        }
        this.lock = lock;
        this.tank.setLocked(lock);
        this.sendTilePacket(Side.CLIENT);
    }
    
    public boolean isLocked() {
        return this.lock;
    }
    
    public int getScaledFluidStored(final int scale) {
        return (this.tank.getFluid() == null) ? 0 : (this.tank.getFluid().amount * scale / this.tank.getCapacity());
    }
    
    public int getTankFluidAmount() {
        return this.tank.getFluidAmount();
    }
    
    public void updateRender() {
        this.renderFlag = false;
        boolean sendUpdate = false;
        if (this.tank.getFluidAmount() > 0) {
            final int curDisplayLevel = (int)Math.max(1.0f, this.tank.getFluidAmount() / (float)getMaxCapacity(this.level, this.enchantHolding) * 99.0f);
            if (this.lastDisplayLevel != curDisplayLevel) {
                this.lastDisplayLevel = curDisplayLevel;
                sendUpdate = true;
            }
        }
        else {
            this.lastDisplayLevel = 0;
            sendUpdate = true;
        }
        if (sendUpdate) {
            this.updateLighting();
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return new GuiTank(inventory, (TileEntity)this);
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return new ContainerTileAugmentable(inventory, (TileEntity)this);
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public void toggleLock() {
        this.lock = !this.lock;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        this.enchantHolding = nbt.func_74765_d("EncHolding");
        super.func_145839_a(nbt);
        this.tank.readFromNBT(nbt);
        this.lock = this.tank.isLocked();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74777_a("EncHolding", this.enchantHolding);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addBool(this.lock);
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.setLocked(payload.getBool());
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.lock);
        payload.addInt(this.tank.getCapacity());
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addShort(this.enchantHolding);
        payload.addBool(this.lock);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.lock = payload.getBool();
        this.tank.setCapacity(payload.getInt());
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.enchantHolding = payload.getShort();
        this.lock = payload.getBool();
        this.tank.setFluid(payload.getFluidStack());
        this.callBlockUpdate();
    }
    
    public void getTileInfo(final List<ITextComponent> info, final EnumFacing side, final EntityPlayer player, final boolean debug) {
        if (debug) {
            return;
        }
        if (this.tank.getFluid() != null) {
            info.add(new TextComponentTranslation("info.cofh.fluid", new Object[0]).func_150258_a(": " + StringHelper.getFluidName(this.tank.getFluid())));
            info.add(new TextComponentTranslation("info.cofh.amount", new Object[0]).func_150258_a(": " + StringHelper.formatNumber((long)this.tank.getFluidAmount()) + "/" + StringHelper.formatNumber((long)this.tank.getCapacity()) + " mB"));
            info.add((ITextComponent)new TextComponentTranslation(this.lock ? "info.cofh.locked" : "info.cofh.unlocked", new Object[0]));
        }
        else {
            info.add(new TextComponentTranslation("info.cofh.fluid", new Object[0]).func_150258_a(": ").func_150257_a((ITextComponent)new TextComponentTranslation("info.cofh.empty", new Object[0])));
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileTank.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (TileTank.this.isCreative) {
                        if (resource == null || (from == EnumFacing.DOWN && !TileTank.this.adjacentTanks[0] && TileTank.this.getTransferOut())) {
                            return 0;
                        }
                        if (resource.isFluidEqual(TileTank.this.tank.getFluid())) {
                            return 0;
                        }
                        TileTank.this.tank.setFluid(new FluidStack(resource, TileTank.getMaxCapacity(TileTank.this.level, TileTank.this.enchantHolding)));
                        TileTank.this.sendTilePacket(Side.CLIENT);
                        TileTank.this.updateRender();
                        return 0;
                    }
                    else {
                        if (resource == null || (from == EnumFacing.DOWN && !TileTank.this.adjacentTanks[0] && TileTank.this.getTransferOut())) {
                            return 0;
                        }
                        TileTank.this.renderFlag = true;
                        final int amount = TileTank.this.tank.fill(resource, doFill);
                        if (TileTank.this.adjacentTanks[1] && from != EnumFacing.UP && amount != resource.amount) {
                            final FluidStack copy;
                            final FluidStack remaining = copy = resource.copy();
                            copy.amount -= amount;
                            return amount + FluidHelper.insertFluidIntoAdjacentFluidHandler(TileTank.this.field_145850_b, TileTank.this.field_174879_c, EnumFacing.UP, remaining, doFill);
                        }
                        return amount;
                    }
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (!TileTank.this.isCreative) {
                        final FluidStack retStack = TileTank.this.tank.drain(resource, doDrain);
                        if (retStack != null) {
                            TileTank.this.renderFlag = true;
                        }
                        return retStack;
                    }
                    if (!FluidHelper.isFluidEqual(resource, TileTank.this.tank.getFluid())) {
                        return null;
                    }
                    return resource.copy();
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (!TileTank.this.isCreative) {
                        final FluidStack retStack = TileTank.this.tank.drain(maxDrain, doDrain);
                        if (retStack != null) {
                            TileTank.this.renderFlag = true;
                        }
                        return retStack;
                    }
                    if (TileTank.this.tank.getFluid() == null) {
                        return null;
                    }
                    return new FluidStack(TileTank.this.tank.getFluid(), maxDrain);
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        CAPACITY = new int[] { 1, 4, 9, 16, 25 };
    }
}
