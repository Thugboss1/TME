// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.networking.energy.IEnergySource;
import appeng.util.Platform;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.packets.PacketTransitionEffect;
import appeng.core.AppEng;
import appeng.api.storage.data.IAEFluidStack;
import appeng.fluids.util.AEFluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.IFluidBlock;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.GridAccessException;
import appeng.api.parts.IPart;
import appeng.api.util.AECableType;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.AEPartLocation;
import appeng.parts.automation.PlaneConnections;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.api.networking.security.IActionSource;
import appeng.parts.automation.PlaneModels;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.PartBasicState;

public class PartFluidAnnihilationPlane extends PartBasicState implements IGridTickable
{
    private static final PlaneModels MODELS;
    private final IActionSource mySrc;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartFluidAnnihilationPlane.MODELS.getModels();
    }
    
    public PartFluidAnnihilationPlane(final ItemStack is) {
        super(is);
        this.mySrc = new MachineSource(this);
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        int minX = 1;
        int minY = 1;
        int maxX = 15;
        int maxY = 15;
        final IPartHost host = this.getHost();
        if (host != null) {
            final TileEntity te = host.getTile();
            final BlockPos pos = te.func_174877_v();
            final EnumFacing e = bch.getWorldX();
            final EnumFacing u = bch.getWorldY();
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(e.func_176734_d())), this.getSide())) {
                minX = 0;
            }
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(e)), this.getSide())) {
                maxX = 16;
            }
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(u.func_176734_d())), this.getSide())) {
                minY = 0;
            }
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(e)), this.getSide())) {
                maxY = 16;
            }
        }
        bch.addBox(5.0, 5.0, 14.0, 11.0, 11.0, 15.0);
        bch.addBox(minX, minY, 15.0, maxX, maxY, 16.0);
    }
    
    public PlaneConnections getConnections() {
        final AEPartLocation location = this.getSide();
        EnumFacing facingRight = null;
        EnumFacing facingUp = null;
        switch (location) {
            case UP: {
                facingRight = EnumFacing.EAST;
                facingUp = EnumFacing.NORTH;
                break;
            }
            case DOWN: {
                facingRight = EnumFacing.WEST;
                facingUp = EnumFacing.NORTH;
                break;
            }
            case NORTH: {
                facingRight = EnumFacing.WEST;
                facingUp = EnumFacing.UP;
                break;
            }
            case SOUTH: {
                facingRight = EnumFacing.EAST;
                facingUp = EnumFacing.UP;
                break;
            }
            case WEST: {
                facingRight = EnumFacing.SOUTH;
                facingUp = EnumFacing.UP;
                break;
            }
            case EAST: {
                facingRight = EnumFacing.NORTH;
                facingUp = EnumFacing.UP;
                break;
            }
            default: {
                return PlaneConnections.of(false, false, false, false);
            }
        }
        boolean left = false;
        boolean right = false;
        boolean down = false;
        boolean up = false;
        final IPartHost host = this.getHost();
        if (host != null) {
            final TileEntity te = host.getTile();
            final BlockPos pos = te.func_174877_v();
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingRight.func_176734_d())), this.getSide())) {
                left = true;
            }
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingRight)), this.getSide())) {
                right = true;
            }
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingUp.func_176734_d())), this.getSide())) {
                down = true;
            }
            if (this.isAnnihilationPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingUp)), this.getSide())) {
                up = true;
            }
        }
        return PlaneConnections.of(up, right, down, left);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (pos.func_177972_a(this.getSide().getFacing()).equals((Object)neighbor)) {
            this.refresh();
        }
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 1.0f;
    }
    
    private boolean isAnnihilationPlane(final TileEntity blockTileEntity, final AEPartLocation side) {
        if (blockTileEntity instanceof IPartHost) {
            final IPart p = ((IPartHost)blockTileEntity).getPart(side);
            return p != null && p.getClass() == this.getClass();
        }
        return false;
    }
    
    private void refresh() {
        try {
            this.getProxy().getTick().alertDevice(this.getProxy().getNode());
        }
        catch (final GridAccessException ex) {}
    }
    
    @MENetworkEventSubscribe
    @Override
    public void chanRender(final MENetworkChannelsChanged c) {
        this.refresh();
        this.getHost().markForUpdate();
    }
    
    @MENetworkEventSubscribe
    @Override
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.refresh();
        this.getHost().markForUpdate();
    }
    
    private TickRateModulation pickupFluid() {
        if (!this.getProxy().isActive()) {
            return TickRateModulation.SLEEP;
        }
        final TileEntity te = this.getTile();
        final World w = te.func_145831_w();
        final BlockPos pos = te.func_174877_v().func_177972_a(this.getSide().getFacing());
        final IBlockState state = w.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block instanceof IFluidBlock || block instanceof BlockLiquid) {
            final IFluidHandler fh = FluidUtil.getFluidHandler(w, pos, (EnumFacing)null);
            final IAEFluidStack blockFluid = AEFluidStack.fromFluidStack(fh.drain(Integer.MAX_VALUE, false));
            if (blockFluid != null) {
                if (this.storeFluid(blockFluid, false)) {
                    this.storeFluid(AEFluidStack.fromFluidStack(fh.drain(Integer.MAX_VALUE, true)), true);
                    AppEng.proxy.sendToAllNearExcept(null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 64.0, w, new PacketTransitionEffect(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), this.getSide(), true));
                    return TickRateModulation.URGENT;
                }
                return TickRateModulation.IDLE;
            }
        }
        return TickRateModulation.SLEEP;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.AnnihilationPlane.getMin(), TickRates.AnnihilationPlane.getMax(), false, true);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.pickupFluid();
    }
    
    private boolean storeFluid(final IAEFluidStack stack, final boolean modulate) {
        try {
            final IStorageGrid storage = this.getProxy().getStorage();
            final IMEInventory<IAEFluidStack> inv = (IMEInventory<IAEFluidStack>)storage.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IFluidStorageChannel.class));
            if (modulate) {
                final IEnergyGrid energy = this.getProxy().getEnergy();
                return Platform.poweredInsert(energy, inv, stack, this.mySrc) == null;
            }
            final float requiredPower = stack.getStackSize() / Math.min(1.0f, (float)stack.getChannel().transferFactor());
            final IEnergyGrid energy2 = this.getProxy().getEnergy();
            if (energy2.extractAEPower(requiredPower, Actionable.SIMULATE, PowerMultiplier.CONFIG) < requiredPower) {
                return false;
            }
            final IAEFluidStack leftOver = inv.injectItems(stack, Actionable.SIMULATE, this.mySrc);
            return leftOver == null || leftOver.getStackSize() == 0L;
        }
        catch (final GridAccessException ex) {
            return false;
        }
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartFluidAnnihilationPlane.MODELS.getModel(this.getConnections(), this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new PlaneModels("part/fluid_annihilation_plane_", "part/fluid_annihilation_plane_on_");
    }
}
