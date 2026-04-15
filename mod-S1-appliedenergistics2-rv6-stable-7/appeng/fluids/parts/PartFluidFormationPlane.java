// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.api.storage.data.IAEStack;
import java.util.Collections;
import java.util.ArrayList;
import appeng.api.storage.IMEInventoryHandler;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import net.minecraft.nbt.NBTTagCompound;
import appeng.fluids.util.IAEFluidTank;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import appeng.api.util.AEPartLocation;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidTank;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IItemList;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.util.prioritylist.IPartitionList;
import appeng.util.prioritylist.PrecisePriorityList;
import appeng.api.config.IncludeExclude;
import appeng.api.config.Upgrades;
import appeng.api.config.AccessRestriction;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.fluids.util.AEFluidInventory;
import appeng.me.storage.MEInventoryHandler;
import appeng.parts.automation.PlaneModels;
import appeng.fluids.util.IAEFluidInventory;
import appeng.api.storage.data.IAEFluidStack;
import appeng.parts.automation.PartAbstractFormationPlane;

public class PartFluidFormationPlane extends PartAbstractFormationPlane<IAEFluidStack> implements IAEFluidInventory
{
    private static final PlaneModels MODELS;
    private final MEInventoryHandler<IAEFluidStack> myHandler;
    private final AEFluidInventory config;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartFluidFormationPlane.MODELS.getModels();
    }
    
    public PartFluidFormationPlane(final ItemStack is) {
        super(is);
        this.myHandler = new MEInventoryHandler<IAEFluidStack>(this, AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class));
        this.config = new AEFluidInventory(this, 63);
        this.updateHandler();
    }
    
    @Override
    protected void updateHandler() {
        this.myHandler.setBaseAccess(AccessRestriction.WRITE);
        this.myHandler.setWhitelist((this.getInstalledUpgrades(Upgrades.INVERTER) > 0) ? IncludeExclude.BLACKLIST : IncludeExclude.WHITELIST);
        this.myHandler.setPriority(this.getPriority());
        final IItemList<IAEFluidStack> priorityList = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
        for (int slotsToUse = 18 + this.getInstalledUpgrades(Upgrades.CAPACITY) * 9, x = 0; x < this.config.getSlots() && x < slotsToUse; ++x) {
            final IAEFluidStack is = this.config.getFluidInSlot(x);
            if (is != null) {
                priorityList.add(is);
            }
        }
        this.myHandler.setPartitionList(new PrecisePriorityList<IAEFluidStack>(priorityList));
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public IAEFluidStack injectItems(final IAEFluidStack input, final Actionable type, final IActionSource src) {
        if (this.blocked || input == null || input.getStackSize() < 1000L) {
            return input;
        }
        final TileEntity te = this.getHost().getTile();
        final World w = te.func_145831_w();
        final AEPartLocation side = this.getSide();
        final BlockPos pos = te.func_174877_v().func_177972_a(side.getFacing());
        final IBlockState state = w.func_180495_p(pos);
        if (this.canReplace(w, state, state.func_177230_c(), pos)) {
            if (type == Actionable.MODULATE) {
                final FluidStack fs = input.getFluidStack();
                fs.amount = 1000;
                final FluidTank tank = new FluidTank(fs, 1000);
                if (!FluidUtil.tryPlaceFluid((EntityPlayer)null, w, pos, (IFluidHandler)tank, fs)) {
                    return input;
                }
            }
            final IAEFluidStack ret = input.copy();
            ret.setStackSize(input.getStackSize() - 1000L);
            return (ret.getStackSize() == 0L) ? null : ret;
        }
        this.blocked = true;
        return input;
    }
    
    private boolean canReplace(final World w, final IBlockState state, final Block block, final BlockPos pos) {
        return block.func_176200_f((IBlockAccess)w, pos) && !(block instanceof IFluidBlock) && !(block instanceof BlockLiquid) && !state.func_185904_a().func_76224_d();
    }
    
    @Override
    public void onFluidInventoryChanged(final IAEFluidTank inv, final int slot) {
        if (inv == this.config) {
            this.updateHandler();
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.config.readFromNBT(data, "config");
        this.updateHandler();
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.config.writeToNBT(data, "config");
    }
    
    @MENetworkEventSubscribe
    @Override
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.stateChanged();
    }
    
    @MENetworkEventSubscribe
    public void updateChannels(final MENetworkChannelsChanged changedChannels) {
        this.stateChanged();
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_FLUID_FORMATION_PLANE);
        }
        return true;
    }
    
    @Override
    public IStorageChannel<IAEFluidStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    @Override
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel channel) {
        if (this.getProxy().isActive() && channel == AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class)) {
            final List<IMEInventoryHandler> handler = new ArrayList<IMEInventoryHandler>(1);
            handler.add(this.myHandler);
            return handler;
        }
        return (List<IMEInventoryHandler>)Collections.emptyList();
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartFluidFormationPlane.MODELS.getModel(this.getConnections(), this.isPowered(), this.isActive());
    }
    
    public IAEFluidTank getConfig() {
        return this.config;
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().parts().fluidFormationnPlane().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_FLUID_FORMATION_PLANE;
    }
    
    static {
        MODELS = new PlaneModels("part/fluid_formation_plane_", "part/fluid_formation_plane_on_");
    }
}
