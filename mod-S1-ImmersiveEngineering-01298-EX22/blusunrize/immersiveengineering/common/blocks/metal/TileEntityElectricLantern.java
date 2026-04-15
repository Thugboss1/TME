// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.EventHandler;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityElectricLantern extends TileEntityImmersiveConnectable implements IEBlockInterfaces.ISpawnInterdiction, ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IActiveState, IEBlockInterfaces.ILightValue
{
    public int energyStorage;
    private int energyDraw;
    private int maximumStorage;
    public boolean active;
    private boolean interdictionList;
    private boolean flipped;
    
    public TileEntityElectricLantern() {
        this.energyStorage = 0;
        this.energyDraw = Config.IEConfig.Machines.lantern_energyDraw;
        this.maximumStorage = Config.IEConfig.Machines.lantern_maximumStorage;
        this.active = false;
        this.interdictionList = false;
        this.flipped = false;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (!this.interdictionList && Config.IEConfig.Machines.lantern_spawnPrevent) {
            synchronized (EventHandler.interdictionTiles) {
                if (!EventHandler.interdictionTiles.contains(this)) {
                    EventHandler.interdictionTiles.add(this);
                }
            }
            this.interdictionList = true;
        }
        final boolean b = this.active;
        if (this.energyStorage >= this.energyDraw) {
            this.energyStorage -= this.energyDraw;
            if (!this.active) {
                this.active = true;
            }
        }
        else if (this.active) {
            this.active = false;
        }
        if (this.active != b) {
            this.markContainingBlockForUpdate(null);
            this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.func_174877_v());
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, 0);
        }
    }
    
    @Override
    public double getInterdictionRangeSquared() {
        return this.active ? 1024.0 : 0.0;
    }
    
    @Override
    public void func_145843_s() {
        synchronized (EventHandler.interdictionTiles) {
            EventHandler.interdictionTiles.remove(this);
        }
        super.func_145843_s();
    }
    
    @Override
    public void onChunkUnload() {
        synchronized (EventHandler.interdictionTiles) {
            EventHandler.interdictionTiles.remove(this);
        }
        super.onChunkUnload();
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.active = nbt.func_74767_n("active");
        this.energyStorage = nbt.func_74762_e("energyStorage");
        this.flipped = nbt.func_74767_n("flipped");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74757_a("active", this.active);
        nbt.func_74768_a("energyStorage", this.energyStorage);
        nbt.func_74757_a("flipped", this.flipped);
    }
    
    @Override
    protected boolean canTakeLV() {
        return true;
    }
    
    @Override
    public boolean isEnergyOutput() {
        return true;
    }
    
    @Override
    protected boolean isRelay() {
        return true;
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        if (amount <= 0 || this.energyStorage >= this.maximumStorage) {
            return 0;
        }
        if (!simulate) {
            final int rec = Math.min(this.maximumStorage - this.energyStorage, this.energyDraw);
            this.energyStorage += rec;
            return rec;
        }
        return Math.min(this.maximumStorage - this.energyStorage, this.energyDraw);
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 1) {
            this.markContainingBlockForUpdate(null);
            this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.func_174877_v());
            return true;
        }
        return super.func_145842_c(id, arg);
    }
    
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final int xDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)this.func_174877_v()) && con.end != null) ? (con.end.func_177958_n() - this.func_174877_v().func_177958_n()) : ((con.end.equals((Object)this.func_174877_v()) && con.start != null) ? (con.start.func_177958_n() - this.func_174877_v().func_177958_n()) : 0));
        final int zDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)this.func_174877_v()) && con.end != null) ? (con.end.func_177952_p() - this.func_174877_v().func_177952_p()) : ((con.end.equals((Object)this.func_174877_v()) && con.start != null) ? (con.start.func_177952_p() - this.func_174877_v().func_177952_p()) : 0));
        if (Math.abs(xDif) >= Math.abs(zDif)) {
            return new Vec3d((xDif < 0) ? 0.25 : ((xDif > 0) ? 0.75 : 0.5), this.flipped ? 0.9375 : 0.0625, 0.5);
        }
        return new Vec3d(0.5, this.flipped ? 0.9375 : 0.0625, (zDif < 0) ? 0.25 : ((zDif > 0) ? 0.75 : 0.5));
    }
    
    public float[] getBlockBounds() {
        return new float[] { 0.1875f, 0.0f, 0.1875f, 0.8125f, 1.0f, 0.8125f };
    }
    
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return IEProperties.BOOLEANS[0];
    }
    
    public boolean getIsActive() {
        return this.active;
    }
    
    public int getLightValue() {
        return this.active ? 15 : 0;
    }
    
    public EnumFacing getFacing() {
        return this.flipped ? EnumFacing.UP : EnumFacing.NORTH;
    }
    
    public void setFacing(final EnumFacing facing) {
    }
    
    public int getFacingLimitation() {
        return -1;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        this.flipped = !this.flipped;
        this.markContainingBlockForUpdate(null);
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), (int)(this.active ? 1 : 0), 0);
        return true;
    }
    
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
}
