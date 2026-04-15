// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.multiblock;

import scala.runtime.BoxedUnit;
import scala.Function0;
import net.bdew.lib.sensors.GenericSensorType;
import net.bdew.lib.sensors.SensorSystem;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichBlockAccess$;
import scala.Function1;
import net.bdew.lib.Misc$;
import scala.reflect.ClassTag$;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.data.base.DataSlotContainer$class;
import scala.Enumeration;
import scala.runtime.TraitSetter;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.bdew.lib.data.base.TileDataSlots;
import net.bdew.lib.data.base.TileDataSlots$class;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.multiblock.tile.TileModule$class;
import scala.Option;
import net.bdew.lib.multiblock.tile.TileController;
import scala.reflect.ClassTag;
import net.bdew.lib.tile.TileTicking$class;
import net.bdew.lib.data.base.DataSlot;
import scala.collection.mutable.HashMap;
import net.bdew.lib.multiblock.data.DataSlotPos;
import net.bdew.lib.Event0;
import net.bdew.lib.sensors.DataSlotSensor;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.sensors.RedstoneSensors;
import scala.reflect.ScalaSignature;
import net.bdew.lib.tile.TileTicking;
import net.bdew.lib.multiblock.tile.TileModule;
import net.bdew.lib.tile.TileExtended;

@ScalaSignature(bytes = "\u0006\u0001\u0005ec!B\u0001\u0003\u0003\u0003i!\u0001\u0007+jY\u0016\u0014V\rZ:u_:,7+\u001a8t_Jlu\u000eZ;mK*\u00111\u0001B\u0001\u000b[VdG/\u001b2m_\u000e\\'BA\u0003\u0007\u0003\u001d\u0019XM\\:peNT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f)i\u0001\"a\u0004\n\u000e\u0003AQ!!\u0005\u0004\u0002\tQLG.Z\u0005\u0003'A\u0011A\u0002V5mK\u0016CH/\u001a8eK\u0012\u0004\"!\u0006\r\u000e\u0003YQ!!E\f\u000b\u0005\r1\u0011BA\r\u0017\u0005)!\u0016\u000e\\3N_\u0012,H.\u001a\t\u0003\u001fmI!\u0001\b\t\u0003\u0017QKG.\u001a+jG.Lgn\u001a\u0005\t=\u0001\u0011)\u0019!C\u0001?\u000511/_:uK6,\u0012\u0001\t\t\u0004C\t\"S\"\u0001\u0003\n\u0005\r\"!a\u0004*fIN$xN\\3TK:\u001cxN]:\u0011\u0005\u0015RS\"\u0001\u0014\u000b\u0005\u001dB\u0013A\u0003;jY\u0016,g\u000e^5us*\u0011\u0011FC\u0001\n[&tWm\u0019:bMRL!a\u000b\u0014\u0003\u0015QKG.Z#oi&$\u0018\u0010\u0003\u0005.\u0001\t\u0005\t\u0015!\u0003!\u0003\u001d\u0019\u0018p\u001d;f[\u0002B\u0001b\f\u0001\u0003\u0002\u0003\u0006I\u0001M\u0001\u0006E2|7m\u001b\u0019\u0003c]\u00022AM\u001a6\u001b\u0005\u0011\u0011B\u0001\u001b\u0003\u0005e\u0011En\\2l%\u0016$7\u000f^8oKN+gn]8s\u001b>$W\u000f\\3\u0011\u0005Y:D\u0002\u0001\u0003\nq9\n\t\u0011!A\u0003\u0002e\u00121a\u0018\u00132#\tQ\u0004\t\u0005\u0002<}5\tAHC\u0001>\u0003\u0015\u00198-\u00197b\u0013\tyDHA\u0004O_RD\u0017N\\4\u0011\u0005m\n\u0015B\u0001\"=\u0005\r\te.\u001f\u0005\u0006\t\u0002!\t!R\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007\u0019;\u0005\n\u0005\u00023\u0001!)ad\u0011a\u0001A!)qf\u0011a\u0001\u0013B\u0012!\n\u0014\t\u0004eMZ\u0005C\u0001\u001cM\t%A\u0004*!A\u0001\u0002\u000b\u0005\u0011\bC\u0004O\u0001\t\u0007I\u0011I(\u0002\t-Lg\u000eZ\u000b\u0002!B\u0011\u0011KV\u0007\u0002%*\u00111\u000bV\u0001\u0005Y\u0006twMC\u0001V\u0003\u0011Q\u0017M^1\n\u0005]\u0013&AB*ue&tw\r\u0003\u0004Z\u0001\u0001\u0006I\u0001U\u0001\u0006W&tG\r\t\u0005\u00067\u0002!\t\u0005X\u0001\bO\u0016$8i\u001c:f+\u0005i\u0006cA\u001e_A&\u0011q\f\u0010\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u0005I\n\u0017B\u00012\u0003\u0005E\u0019\u0015JU3egR|g.Z*f]N|'o\u001d\u0005\bI\u0002\u0011\r\u0011\"\u0001f\u0003\u0019\u0019wN\u001c4jOV\ta\r\u0005\u0003\"O\u0012J\u0017B\u00015\u0005\u00059!\u0015\r^1TY>$8+\u001a8t_J\u0004\"a\u000f6\n\u0005-d$a\u0002\"p_2,\u0017M\u001c\u0005\u0007[\u0002\u0001\u000b\u0011\u00024\u0002\u000f\r|gNZ5hA!)q\u000e\u0001C!a\u000691m\u001c8oK\u000e$HCA9u!\tY$/\u0003\u0002ty\t!QK\\5u\u0011\u0015)h\u000e1\u0001w\u0003\u0019!\u0018M]4fiB\u0011Qc^\u0005\u0003qZ\u0011a\u0002V5mK\u000e{g\u000e\u001e:pY2,'\u000fC\u0003{\u0001\u0011\u000530A\u0006d_J,'+Z7pm\u0016$G#A9\t\u000bu\u0004A\u0011\t@\u0002!\r\fgnQ8o]\u0016\u001cG\u000fV8D_J,GCA5\u0000\u0011\u001d\t\t\u0001 a\u0001\u0003\u0007\t!A\u00199\u0011\t\u0005\u0015\u0011qB\u0007\u0003\u0003\u000fQA!!\u0003\u0002\f\u0005!Q.\u0019;i\u0015\r\ti\u0001K\u0001\u0005kRLG.\u0003\u0003\u0002\u0012\u0005\u001d!\u0001\u0003\"m_\u000e\\\u0007k\\:\t\u000f\u0005U\u0001\u0001\"\u0001\u0002\u0018\u0005Q\u0011n]*jO:\fGn\u00148\u0016\u0003%Dq!a\u0007\u0001\t\u0003\ni\"A\u0007tQ>,H\u000e\u001a*fMJ,7\u000f\u001b\u000b\nS\u0006}\u0011QFA\u0019\u0003\u0007B\u0001\"!\t\u0002\u001a\u0001\u0007\u00111E\u0001\u0006o>\u0014H\u000e\u001a\t\u0005\u0003K\tI#\u0004\u0002\u0002()\u0019\u0011\u0011\u0005\u0015\n\t\u0005-\u0012q\u0005\u0002\u0006/>\u0014H\u000e\u001a\u0005\t\u0003_\tI\u00021\u0001\u0002\u0004\u0005\u0019\u0001o\\:\t\u0011\u0005M\u0012\u0011\u0004a\u0001\u0003k\t\u0001b\u001c7e'R\fG/\u001a\t\u0005\u0003o\ty$\u0004\u0002\u0002:)!\u00111HA\u001f\u0003\u0015\u0019H/\u0019;f\u0015\ty\u0003&\u0003\u0003\u0002B\u0005e\"aC%CY>\u001c7n\u0015;bi\u0016D\u0001\"!\u0012\u0002\u001a\u0001\u0007\u0011QG\u0001\b]\u0016<8+\u0019;f\u00111\tI\u0005\u0001I\u0001\u0002\u0003\u0005I\u0011AA&\u0003=\u0001(o\u001c;fGR,G\rJ<pe2$G\u0003BA\u0012\u0003\u001bB\u0011\"a\u0014\u0002H\u0005\u0005\t\u0019\u0001$\u0002\u0007a$\u0013\u0007\u0003\u0007\u0002T\u0001\u0001\n\u0011!A\u0001\n\u0003\t)&A\u0007qe>$Xm\u0019;fI\u0012\u0002xn\u001d\u000b\u0005\u0003\u0007\t9\u0006C\u0005\u0002P\u0005E\u0013\u0011!a\u0001\r\u0002")
public abstract class TileRedstoneSensorModule extends TileExtended implements TileModule, TileTicking
{
    private final RedstoneSensors<TileEntity> system;
    public final BlockRedstoneSensorModule<?> net$bdew$lib$sensors$multiblock$TileRedstoneSensorModule$$block;
    private final String kind;
    private final DataSlotSensor<TileEntity, Object> config;
    private final Event0 clientTick;
    private final Event0 serverTick;
    private final DataSlotPos connected;
    private final HashMap<String, DataSlot> dataSlots;
    private long lastChange;
    private long lastGuiPacket;
    
    @Override
    public Event0 clientTick() {
        return this.clientTick;
    }
    
    @Override
    public Event0 serverTick() {
        return this.serverTick;
    }
    
    @Override
    public void net$bdew$lib$tile$TileTicking$_setter_$clientTick_$eq(final Event0 x$1) {
        this.clientTick = x$1;
    }
    
    @Override
    public void net$bdew$lib$tile$TileTicking$_setter_$serverTick_$eq(final Event0 x$1) {
        this.serverTick = x$1;
    }
    
    @Override
    public final void func_73660_a() {
        TileTicking$class.update(this);
    }
    
    @Override
    public DataSlotPos connected() {
        return this.connected;
    }
    
    @Override
    public void net$bdew$lib$multiblock$tile$TileModule$_setter_$connected_$eq(final DataSlotPos x$1) {
        this.connected = x$1;
    }
    
    @Override
    public <T extends TileController> Option<T> getCoreAs(final ClassTag<T> evidence$1) {
        return (Option<T>)TileModule$class.getCoreAs(this, evidence$1);
    }
    
    @Override
    public void onBreak() {
        TileModule$class.onBreak(this);
    }
    
    @Override
    public void tryConnect() {
        TileModule$class.tryConnect(this);
    }
    
    public World getWorldObject() {
        return TileDataSlots$class.getWorldObject(this);
    }
    
    public void dataSlotChanged(final DataSlot slot) {
        TileDataSlots$class.dataSlotChanged(this, slot);
    }
    
    public SPacketUpdateTileEntity getDataSlotPacket() {
        return TileDataSlots$class.getDataSlotPacket(this);
    }
    
    @Override
    public void extDataPacket(final int id, final NBTTagCompound data) {
        TileDataSlots$class.extDataPacket(this, id, data);
    }
    
    public boolean isEntityInRange(final Entity entity, final double range) {
        return TileDataSlots$class.isEntityInRange(this, entity, range);
    }
    
    public HashMap<String, DataSlot> dataSlots() {
        return this.dataSlots;
    }
    
    public long lastChange() {
        return this.lastChange;
    }
    
    @TraitSetter
    public void lastChange_$eq(final long x$1) {
        this.lastChange = x$1;
    }
    
    public long lastGuiPacket() {
        return this.lastGuiPacket;
    }
    
    @TraitSetter
    public void lastGuiPacket_$eq(final long x$1) {
        this.lastGuiPacket = x$1;
    }
    
    public final boolean TRACE() {
        return false;
    }
    
    public void net$bdew$lib$data$base$DataSlotContainer$_setter_$dataSlots_$eq(final HashMap x$1) {
        this.dataSlots = (HashMap<String, DataSlot>)x$1;
    }
    
    public void doSave(final Enumeration.Value kind, final NBTTagCompound t) {
        DataSlotContainer$class.doSave(this, kind, t);
    }
    
    public void doLoad(final Enumeration.Value kind, final NBTTagCompound t) {
        DataSlotContainer$class.doLoad(this, kind, t);
    }
    
    public RedstoneSensors<TileEntity> system() {
        return this.system;
    }
    
    @Override
    public String kind() {
        return this.kind;
    }
    
    @Override
    public Option<CIRedstoneSensors> getCore() {
        return this.getCoreAs((scala.reflect.ClassTag<CIRedstoneSensors>)ClassTag$.MODULE$.apply((Class)CIRedstoneSensors.class));
    }
    
    public DataSlotSensor<TileEntity, Object> config() {
        return this.config;
    }
    
    @Override
    public void connect(final TileController target) {
        TileModule$class.connect(this, target);
        Misc$.MODULE$.asInstanceOpt(target, CIRedstoneSensors.class).foreach((Function1)new TileRedstoneSensorModule$$anonfun$connect.TileRedstoneSensorModule$$anonfun$connect$1(this));
    }
    
    @Override
    public void coreRemoved() {
        this.config().$colon$eq(this.system().DisabledSensorPair());
        TileModule$class.coreRemoved(this);
    }
    
    @Override
    public boolean canConnectToCore(final BlockPos bp) {
        return RichBlockAccess$.MODULE$.getTileSafe$extension(PimpVanilla$.MODULE$.pimpBlockAccess((IBlockAccess)this.field_145850_b), bp, (scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)CIRedstoneSensors.class)).exists((Function1)new TileRedstoneSensorModule$$anonfun$canConnectToCore.TileRedstoneSensorModule$$anonfun$canConnectToCore$1(this));
    }
    
    public boolean isSignalOn() {
        return this.net$bdew$lib$sensors$multiblock$TileRedstoneSensorModule$$block.getSignal((IBlockAccess)this.field_145850_b, this.field_174879_c);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        final Block func_177230_c = oldState.func_177230_c();
        final Block func_177230_c2 = newSate.func_177230_c();
        if (func_177230_c == null) {
            if (func_177230_c2 != null) {
                return true;
            }
        }
        else if (!func_177230_c.equals(func_177230_c2)) {
            return true;
        }
        return false;
        b = true;
        return b;
    }
    
    public TileRedstoneSensorModule(final RedstoneSensors<TileEntity> system, final BlockRedstoneSensorModule<?> block) {
        this.system = system;
        this.net$bdew$lib$sensors$multiblock$TileRedstoneSensorModule$$block = block;
        DataSlotContainer$class.$init$(this);
        TileDataSlots$class.$init$(this);
        TileModule$class.$init$(this);
        TileTicking$class.$init$(this);
        this.kind = "Sensor";
        this.config = new DataSlotSensor<TileEntity, Object>((SensorSystem<TileEntity, Object>)system, "sensor", this, (GenericSensorType<TileEntity, Object>)system.DisabledSensor());
        this.serverTick().listen((Function0<BoxedUnit>)new TileRedstoneSensorModule$$anonfun.TileRedstoneSensorModule$$anonfun$1(this));
    }
}
