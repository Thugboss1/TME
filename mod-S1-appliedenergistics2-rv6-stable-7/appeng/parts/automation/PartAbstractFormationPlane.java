// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import appeng.api.storage.ICellInventory;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.storage.data.IItemList;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.parts.IPart;
import appeng.api.util.AECableType;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.IConfigManager;
import net.minecraft.item.ItemStack;
import appeng.api.storage.IMEInventory;
import appeng.helpers.IPriorityHost;
import appeng.api.storage.ICellContainer;
import appeng.api.storage.data.IAEStack;

public abstract class PartAbstractFormationPlane<T extends IAEStack<T>> extends PartUpgradeable implements ICellContainer, IPriorityHost, IMEInventory<T>
{
    private boolean wasActive;
    private int priority;
    protected boolean blocked;
    
    public PartAbstractFormationPlane(final ItemStack is) {
        super(is);
        this.wasActive = false;
        this.priority = 0;
        this.blocked = false;
    }
    
    protected abstract void updateHandler();
    
    @Override
    protected int getUpgradeSlots() {
        return 5;
    }
    
    @Override
    public void upgradesChanged() {
        this.updateHandler();
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.updateHandler();
        this.getHost().markForSave();
    }
    
    public void stateChanged() {
        final boolean currentActive = this.getProxy().isActive();
        if (this.wasActive != currentActive) {
            this.wasActive = currentActive;
            this.updateHandler();
            this.getHost().markForUpdate();
        }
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
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(e.func_176734_d())), this.getSide())) {
                minX = 0;
            }
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(e)), this.getSide())) {
                maxX = 16;
            }
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(u.func_176734_d())), this.getSide())) {
                minY = 0;
            }
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(u)), this.getSide())) {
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
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingRight.func_176734_d())), this.getSide())) {
                left = true;
            }
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingRight)), this.getSide())) {
                right = true;
            }
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingUp.func_176734_d())), this.getSide())) {
                down = true;
            }
            if (this.isTransitionPlane(te.func_145831_w().func_175625_s(pos.func_177972_a(facingUp)), this.getSide())) {
                up = true;
            }
        }
        return PlaneConnections.of(up, right, down, left);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (pos.func_177972_a(this.getSide().getFacing()).equals((Object)neighbor)) {
            final TileEntity te = this.getHost().getTile();
            final AEPartLocation side = this.getSide();
            final BlockPos tePos = te.func_174877_v().func_177972_a(side.getFacing());
            this.blocked = !w.func_180495_p(tePos).func_177230_c().func_176200_f(w, tePos);
        }
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 1.0f;
    }
    
    protected boolean isTransitionPlane(final TileEntity blockTileEntity, final AEPartLocation side) {
        if (blockTileEntity instanceof IPartHost) {
            final IPart p = ((IPartHost)blockTileEntity).getPart(side);
            return p != null && this.getClass() == p.getClass();
        }
        return false;
    }
    
    @Override
    public T extractItems(final T request, final Actionable mode, final IActionSource src) {
        return null;
    }
    
    @Override
    public IItemList<T> getAvailableItems(final IItemList<T> out) {
        return out;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.priority = data.func_74762_e("priority");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74768_a("priority", this.getPriority());
    }
    
    @Override
    public int getPriority() {
        return this.priority;
    }
    
    @Override
    public void setPriority(final int newValue) {
        this.priority = newValue;
        this.getHost().markForSave();
        this.updateHandler();
    }
    
    @Override
    public void blinkCell(final int slot) {
    }
    
    @Override
    public void saveChanges(final ICellInventory<?> cell) {
    }
}
