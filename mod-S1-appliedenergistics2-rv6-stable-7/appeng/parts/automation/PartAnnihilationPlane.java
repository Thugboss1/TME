// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import com.google.common.collect.Lists;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.hooks.TickHandler;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import net.minecraft.world.WorldServer;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.parts.IPart;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.storage.IStorageGrid;
import appeng.me.GridAccessException;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.util.item.AEItemStack;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.util.AECableType;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.packets.PacketTransitionEffect;
import appeng.core.AppEng;
import appeng.util.Platform;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IPartCollisionHelper;
import net.minecraft.world.World;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.util.IWorldCallable;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.PartBasicState;

public class PartAnnihilationPlane extends PartBasicState implements IGridTickable, IWorldCallable<TickRateModulation>
{
    private static final PlaneModels MODELS;
    private final IActionSource mySrc;
    private boolean isAccepting;
    private boolean breaking;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartAnnihilationPlane.MODELS.getModels();
    }
    
    public PartAnnihilationPlane(final ItemStack is) {
        super(is);
        this.mySrc = new MachineSource(this);
        this.isAccepting = true;
        this.breaking = false;
    }
    
    @Override
    public TickRateModulation call(final World world) throws Exception {
        this.breaking = false;
        return this.breakBlock(true);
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
        bch.addBox(minX, minY, 15.0, maxX, maxY, bch.isBBCollision() ? 15.0 : 16.0);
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
    public void onEntityCollision(final Entity entity) {
        if (this.isAccepting && entity instanceof EntityItem && !entity.field_70128_L && Platform.isServer() && this.getProxy().isActive()) {
            boolean capture = false;
            final BlockPos pos = this.getTile().func_174877_v();
            final double posYMiddle = (entity.func_174813_aQ().field_72338_b + entity.func_174813_aQ().field_72337_e) / 2.0;
            switch (this.getSide()) {
                case UP:
                case DOWN: {
                    if (entity.field_70165_t > pos.func_177958_n() && entity.field_70165_t < pos.func_177958_n() + 1 && entity.field_70161_v > pos.func_177952_p() && entity.field_70161_v < pos.func_177952_p() + 1 && ((entity.field_70163_u > pos.func_177956_o() + 0.9 && this.getSide() == AEPartLocation.UP) || (entity.field_70163_u < pos.func_177956_o() + 0.1 && this.getSide() == AEPartLocation.DOWN))) {
                        capture = true;
                        break;
                    }
                    break;
                }
                case NORTH:
                case SOUTH: {
                    if (entity.field_70165_t > pos.func_177958_n() && entity.field_70165_t < pos.func_177958_n() + 1 && posYMiddle > pos.func_177956_o() && posYMiddle < pos.func_177956_o() + 1 && ((entity.field_70161_v > pos.func_177952_p() + 0.9 && this.getSide() == AEPartLocation.SOUTH) || (entity.field_70161_v < pos.func_177952_p() + 0.1 && this.getSide() == AEPartLocation.NORTH))) {
                        capture = true;
                        break;
                    }
                    break;
                }
                case WEST:
                case EAST: {
                    if (entity.field_70161_v > pos.func_177952_p() && entity.field_70161_v < pos.func_177952_p() + 1 && posYMiddle > pos.func_177956_o() && posYMiddle < pos.func_177956_o() + 1 && ((entity.field_70165_t > pos.func_177958_n() + 0.9 && this.getSide() == AEPartLocation.EAST) || (entity.field_70165_t < pos.func_177958_n() + 0.1 && this.getSide() == AEPartLocation.WEST))) {
                        capture = true;
                        break;
                    }
                    break;
                }
            }
            if (capture) {
                final boolean changed = this.storeEntityItem((EntityItem)entity);
                if (changed) {
                    AppEng.proxy.sendToAllNearExcept(null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 64.0, this.getTile().func_145831_w(), new PacketTransitionEffect(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, this.getSide(), false));
                }
            }
        }
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 1.0f;
    }
    
    private boolean storeEntityItem(final EntityItem entityItem) {
        if (!entityItem.field_70128_L) {
            final IAEItemStack overflow = this.storeItemStack(entityItem.func_92059_d());
            return this.handleOverflow(entityItem, overflow);
        }
        return false;
    }
    
    private IAEItemStack storeItemStack(final ItemStack item) {
        final IAEItemStack itemToStore = AEItemStack.fromItemStack(item);
        try {
            final IStorageGrid storage = this.getProxy().getStorage();
            final IEnergyGrid energy = this.getProxy().getEnergy();
            final IAEItemStack overflow = Platform.poweredInsert(energy, (IMEInventory<IAEItemStack>)storage.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)), itemToStore, this.mySrc);
            this.isAccepting = (overflow == null);
            return overflow;
        }
        catch (final GridAccessException ex) {
            return null;
        }
    }
    
    private boolean handleOverflow(final EntityItem entityItem, final IAEItemStack overflow) {
        if (overflow == null || overflow.getStackSize() == 0L) {
            entityItem.func_70106_y();
            return true;
        }
        final int oldStackSize = entityItem.func_92059_d().func_190916_E();
        final int newStackSize = (int)overflow.getStackSize();
        final boolean changed = oldStackSize != newStackSize;
        entityItem.func_92059_d().func_190920_e(newStackSize);
        return changed;
    }
    
    protected boolean isAnnihilationPlane(final TileEntity blockTileEntity, final AEPartLocation side) {
        if (blockTileEntity instanceof IPartHost) {
            final IPart p = ((IPartHost)blockTileEntity).getPart(side);
            return p != null && p.getClass() == this.getClass();
        }
        return false;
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
    
    private TickRateModulation breakBlock(final boolean modulate) {
        if (this.isAccepting && this.getProxy().isActive()) {
            try {
                final TileEntity te = this.getTile();
                final WorldServer w = (WorldServer)te.func_145831_w();
                final BlockPos pos = te.func_174877_v().func_177972_a(this.getSide().getFacing());
                final IEnergyGrid energy = this.getProxy().getEnergy();
                if (this.canHandleBlock(w, pos)) {
                    final List<ItemStack> items = this.obtainBlockDrops(w, pos);
                    final float requiredPower = this.calculateEnergyUsage(w, pos, items);
                    final boolean hasPower = energy.extractAEPower(requiredPower, Actionable.SIMULATE, PowerMultiplier.CONFIG) > requiredPower - 0.1;
                    final boolean canStore = this.canStoreItemStacks(items);
                    if (hasPower && canStore) {
                        if (modulate) {
                            energy.extractAEPower(requiredPower, Actionable.MODULATE, PowerMultiplier.CONFIG);
                            this.breakBlockAndStoreItems(w, pos);
                            AppEng.proxy.sendToAllNearExcept(null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 64.0, (World)w, new PacketTransitionEffect(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), this.getSide(), true));
                        }
                        else {
                            this.breaking = true;
                            TickHandler.INSTANCE.addCallable(this.getTile().func_145831_w(), this);
                        }
                        return TickRateModulation.URGENT;
                    }
                }
            }
            catch (final GridAccessException ex) {}
        }
        return TickRateModulation.IDLE;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.AnnihilationPlane.getMin(), TickRates.AnnihilationPlane.getMax(), false, true);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        if (this.breaking) {
            return TickRateModulation.URGENT;
        }
        this.isAccepting = true;
        return this.breakBlock(false);
    }
    
    private boolean canHandleBlock(final WorldServer w, final BlockPos pos) {
        final IBlockState state = w.func_180495_p(pos);
        final Material material = state.func_185904_a();
        final float hardness = state.func_185887_b((World)w, pos);
        final boolean ignoreMaterials = material == Material.field_151579_a || material == Material.field_151587_i || material == Material.field_151586_h || material.func_76224_d();
        final boolean ignoreBlocks = state.func_177230_c() == Blocks.field_150357_h || state.func_177230_c() == Blocks.field_150384_bq || state.func_177230_c() == Blocks.field_150378_br || state.func_177230_c() == Blocks.field_150483_bI;
        return !ignoreMaterials && !ignoreBlocks && hardness >= 0.0f && !w.func_175623_d(pos) && w.func_175667_e(pos) && w.canMineBlockBody(Platform.getPlayer(w), pos);
    }
    
    protected List<ItemStack> obtainBlockDrops(final WorldServer w, final BlockPos pos) {
        final ItemStack[] out = Platform.getBlockDrops((World)w, pos);
        return Lists.newArrayList((Object[])out);
    }
    
    protected float calculateEnergyUsage(final WorldServer w, final BlockPos pos, final List<ItemStack> items) {
        final IBlockState state = w.func_180495_p(pos);
        final float hardness = state.func_185887_b((World)w, pos);
        float requiredEnergy = 1.0f + hardness;
        for (final ItemStack is : items) {
            requiredEnergy += is.func_190916_E();
        }
        return requiredEnergy;
    }
    
    private boolean canStoreItemStacks(final List<ItemStack> itemStacks) {
        boolean canStore = itemStacks.isEmpty();
        try {
            final IStorageGrid storage = this.getProxy().getStorage();
            for (final ItemStack itemStack : itemStacks) {
                final IAEItemStack itemToTest = AEItemStack.fromItemStack(itemStack);
                final IAEItemStack overflow = storage.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)).injectItems(itemToTest, Actionable.SIMULATE, this.mySrc);
                if (overflow == null || itemToTest.getStackSize() > overflow.getStackSize()) {
                    canStore = true;
                }
            }
        }
        catch (final GridAccessException ex) {}
        return this.isAccepting = canStore;
    }
    
    private void breakBlockAndStoreItems(final WorldServer w, final BlockPos pos) {
        w.func_175655_b(pos, true);
        final AxisAlignedBB box = new AxisAlignedBB(pos).func_186662_g(0.2);
        for (final Object ei : w.func_72872_a((Class)EntityItem.class, box)) {
            if (ei instanceof EntityItem) {
                final EntityItem entityItem = (EntityItem)ei;
                this.storeEntityItem(entityItem);
            }
        }
    }
    
    private void refresh() {
        this.isAccepting = true;
        try {
            this.getProxy().getTick().alertDevice(this.getProxy().getNode());
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartAnnihilationPlane.MODELS.getModel(this.getConnections(), this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new PlaneModels("part/annihilation_plane_", "part/annihilation_plane_on_");
    }
}
