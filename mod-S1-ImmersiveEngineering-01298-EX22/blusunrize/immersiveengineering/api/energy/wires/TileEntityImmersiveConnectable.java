// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires;

import net.minecraft.tileentity.TileEntity;
import java.util.HashSet;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.Level;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import javax.annotation.Nonnull;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import org.apache.commons.lang3.tuple.ImmutablePair;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.TargetingInfo;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public abstract class TileEntityImmersiveConnectable extends TileEntityIEBase implements IImmersiveConnectable
{
    protected WireType limitType;
    private List<Pair<Float, Consumer<Float>>> sources;
    private long lastSourceUpdate;
    
    public TileEntityImmersiveConnectable() {
        this.limitType = null;
        this.sources = new ArrayList<Pair<Float, Consumer<Float>>>();
        this.lastSourceUpdate = 0L;
    }
    
    protected boolean canTakeLV() {
        return false;
    }
    
    protected boolean canTakeMV() {
        return false;
    }
    
    protected boolean canTakeHV() {
        return false;
    }
    
    protected boolean isRelay() {
        return false;
    }
    
    @Override
    public void onEnergyPassthrough(final int amount) {
    }
    
    @Override
    public boolean allowEnergyToPass(final ImmersiveNetHandler.Connection con) {
        return true;
    }
    
    @Override
    public boolean canConnect() {
        return true;
    }
    
    @Override
    public boolean isEnergyOutput() {
        return false;
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        return 0;
    }
    
    @Override
    public BlockPos getConnectionMaster(final WireType cableType, final TargetingInfo target) {
        return this.func_174877_v();
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        final String category = cableType.getCategory();
        final boolean foundAccepting = ("HV".equals(category) && this.canTakeHV()) || ("MV".equals(category) && this.canTakeMV()) || ("LV".equals(category) && this.canTakeLV());
        return foundAccepting && (this.limitType == null || (this.isRelay() && WireApi.canMix(this.limitType, cableType)));
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
        this.limitType = cableType;
    }
    
    @Override
    public WireType getCableLimiter(final TargetingInfo target) {
        return this.limitType;
    }
    
    @Override
    public void removeCable(final ImmersiveNetHandler.Connection connection) {
        final WireType type = (connection != null) ? connection.cableType : null;
        final Set<ImmersiveNetHandler.Connection> outputs = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, Utils.toCC(this));
        if ((outputs == null || outputs.size() == 0) && (type == this.limitType || type == null)) {
            this.limitType = null;
        }
        this.func_70296_d();
        if (this.field_145850_b != null) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
        }
    }
    
    @Override
    public void addAvailableEnergy(final float amount, final Consumer<Float> consume) {
        final long currentTime = this.field_145850_b.func_82737_E();
        if (this.lastSourceUpdate != currentTime) {
            this.sources.clear();
            final Pair<Float, Consumer<Float>> own = this.getOwnEnergy();
            if (own != null) {
                this.sources.add(own);
            }
            this.lastSourceUpdate = currentTime;
        }
        if (amount > 0.0f && consume != null) {
            this.sources.add((Pair<Float, Consumer<Float>>)new ImmutablePair((Object)amount, (Object)consume));
        }
    }
    
    @Nullable
    protected Pair<Float, Consumer<Float>> getOwnEnergy() {
        return null;
    }
    
    @Override
    public float getDamageAmount(final Entity e, final ImmersiveNetHandler.Connection c) {
        final float baseDmg = this.getBaseDamage(c);
        final float max = this.getMaxDamage(c);
        if (baseDmg == 0.0f || this.field_145850_b.func_82737_E() - this.lastSourceUpdate > 1L) {
            return 0.0f;
        }
        float damage = 0.0f;
        int consume;
        for (int i = 0; i < this.sources.size() && damage < max; damage += baseDmg * consume, ++i) {
            consume = (int)Math.min((float)this.sources.get(i).getLeft(), (max - damage) / baseDmg);
        }
        return damage;
    }
    
    @Override
    public void processDamage(final Entity e, final float amount, final ImmersiveNetHandler.Connection c) {
        final float baseDmg = this.getBaseDamage(c);
        float damage = 0.0f;
        for (int i = 0; i < this.sources.size() && damage < amount; ++i) {
            final float consume = Math.min((float)this.sources.get(i).getLeft(), (amount - damage) / baseDmg);
            ((Consumer)this.sources.get(i).getRight()).accept(consume);
            damage += baseDmg * consume;
            if (consume == (float)this.sources.get(i).getLeft()) {
                this.sources.remove(i);
                --i;
            }
        }
    }
    
    protected float getBaseDamage(final ImmersiveNetHandler.Connection c) {
        if (c.cableType == WireType.COPPER) {
            return 16.0f / c.cableType.getTransferRate();
        }
        if (c.cableType == WireType.ELECTRUM) {
            return 40.0f / c.cableType.getTransferRate();
        }
        if (c.cableType == WireType.STEEL) {
            return 120.0f / c.cableType.getTransferRate();
        }
        return 0.0f;
    }
    
    protected float getMaxDamage(final ImmersiveNetHandler.Connection c) {
        return c.cableType.getTransferRate() / 8 * this.getBaseDamage(c);
    }
    
    @Override
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.func_189515_b(nbttagcompound);
        this.writeConnsToNBT(nbttagcompound);
        return new SPacketUpdateTileEntity(this.field_174879_c, 3, nbttagcompound);
    }
    
    @Override
    public void onDataPacket(@Nonnull final NetworkManager net, @Nonnull final SPacketUpdateTileEntity pkt) {
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.func_145839_a(nbt);
        this.loadConnsFromNBT(nbt);
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == -1 || id == 255) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            return true;
        }
        if (id == 254) {
            IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state instanceof IExtendedBlockState) {
                state = state.func_185899_b((IBlockAccess)this.field_145850_b, this.func_174877_v());
                state = state.func_177230_c().getExtendedState(state, (IBlockAccess)this.field_145850_b, this.func_174877_v());
                ImmersiveEngineering.proxy.removeStateFromSmartModelCache((IExtendedBlockState)state);
                ImmersiveEngineering.proxy.removeStateFromConnectionModelCache((IExtendedBlockState)state);
            }
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            return true;
        }
        return super.func_145842_c(id, arg);
    }
    
    @Override
    public void readCustomNBT(@Nonnull final NBTTagCompound nbt, final boolean descPacket) {
        try {
            if (nbt.func_74764_b("limitType")) {
                this.limitType = ApiUtils.getWireTypeFromNBT(nbt, "limitType");
            }
            else {
                this.limitType = null;
            }
            if (nbt.func_74764_b("connectionList")) {
                this.loadConnsFromNBT(nbt);
            }
        }
        catch (final Exception e) {
            IELogger.error((Object)"TileEntityImmersiveConenctable encountered MASSIVE error reading NBT. You should probably report this.");
            IELogger.logger.catching(Level.ERROR, (Throwable)e);
        }
    }
    
    @Override
    public void writeCustomNBT(@Nonnull final NBTTagCompound nbt, final boolean descPacket) {
        try {
            if (this.limitType != null) {
                nbt.func_74778_a("limitType", this.limitType.getUniqueName());
            }
            if (descPacket) {
                this.writeConnsToNBT(nbt);
            }
        }
        catch (final Exception e) {
            IELogger.error((Object)"TileEntityImmersiveConenctable encountered MASSIVE error writing NBT. You should probably report this.");
            IELogger.logger.catching(Level.ERROR, (Throwable)e);
        }
    }
    
    private void loadConnsFromNBT(final NBTTagCompound nbt) {
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K && !Minecraft.func_71410_x().func_71356_B() && nbt != null) {
            final NBTTagList connectionList = nbt.func_150295_c("connectionList", 10);
            ImmersiveNetHandler.INSTANCE.clearConnectionsOriginatingFrom(Utils.toCC(this), this.field_145850_b);
            for (int i = 0; i < connectionList.func_74745_c(); ++i) {
                final NBTTagCompound conTag = connectionList.func_150305_b(i);
                final ImmersiveNetHandler.Connection con = ImmersiveNetHandler.Connection.readFromNBT(conTag);
                if (con != null) {
                    ImmersiveNetHandler.INSTANCE.addConnection(this.field_145850_b, Utils.toCC(this), con);
                }
                else {
                    IELogger.error("CLIENT read connection as null from {}", nbt);
                }
            }
        }
    }
    
    private void writeConnsToNBT(final NBTTagCompound nbt) {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && nbt != null) {
            final NBTTagList connectionList = new NBTTagList();
            final Set<ImmersiveNetHandler.Connection> conL = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, Utils.toCC(this));
            if (conL != null) {
                for (final ImmersiveNetHandler.Connection con : conL) {
                    connectionList.func_74742_a((NBTBase)con.writeToNBT());
                }
            }
            nbt.func_74782_a("connectionList", (NBTBase)connectionList);
        }
    }
    
    public Set<ImmersiveNetHandler.Connection> genConnBlockstate() {
        final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, this.field_174879_c);
        if (conns == null) {
            return (Set<ImmersiveNetHandler.Connection>)ImmutableSet.of();
        }
        final Set<ImmersiveNetHandler.Connection> ret = new HashSet<ImmersiveNetHandler.Connection>() {
            @Override
            public boolean equals(final Object o) {
                if (o == this) {
                    return true;
                }
                if (!(o instanceof HashSet)) {
                    return false;
                }
                final HashSet<ImmersiveNetHandler.Connection> other = (HashSet<ImmersiveNetHandler.Connection>)o;
                if (other.size() != this.size()) {
                    return false;
                }
                for (final ImmersiveNetHandler.Connection c : this) {
                    if (!other.contains(c)) {
                        return false;
                    }
                }
                return true;
            }
        };
        for (final ImmersiveNetHandler.Connection c : conns) {
            final IImmersiveConnectable end = ApiUtils.toIIC(c.end, this.field_145850_b, false);
            if (end == null) {
                continue;
            }
            c.getSubVertices(this.field_145850_b);
            ret.add(c);
        }
        return ret;
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (!this.field_145850_b.field_72995_K) {
            ImmersiveNetHandler.INSTANCE.addProxy(new IICProxy(this));
        }
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        if (!this.field_145850_b.field_72995_K) {
            ApiUtils.addFutureServerTask(this.field_145850_b, () -> ImmersiveNetHandler.INSTANCE.onTEValidated(this));
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (this.field_145850_b.field_72995_K && !Minecraft.func_71410_x().func_71356_B()) {
            ImmersiveNetHandler.INSTANCE.clearAllConnectionsFor(this.field_174879_c, this.field_145850_b, this, false);
        }
    }
}
