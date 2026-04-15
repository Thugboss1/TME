// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.tile;

import scala.runtime.BoxedUnit;
import scala.Function0;
import scala.collection.immutable.Set;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.Function1;
import net.minecraft.util.EnumFacing;
import scala.reflect.ClassTag$;
import net.bdew.lib.multiblock.interact.CIOutputFaces;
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
import net.minecraft.util.math.BlockPos;
import scala.Option;
import scala.reflect.ClassTag;
import net.bdew.lib.tile.TileTicking$class;
import net.bdew.lib.data.base.DataSlot;
import scala.collection.mutable.HashMap;
import net.bdew.lib.multiblock.data.DataSlotPos;
import net.bdew.lib.Event0;
import scala.reflect.ScalaSignature;
import net.bdew.lib.tile.TileTicking;
import net.bdew.lib.multiblock.interact.MIOutput;
import net.bdew.lib.tile.TileExtended;
import net.bdew.lib.multiblock.data.OutputConfig;

@ScalaSignature(bytes = "\u0006\u0001\u0005%a!B\u0001\u0003\u0003\u0003i!A\u0003+jY\u0016|U\u000f\u001e9vi*\u00111\u0001B\u0001\u0005i&dWM\u0003\u0002\u0006\r\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001+\tq\u0001eE\u0003\u0001\u001fQAr\u0006\u0005\u0002\u0011%5\t\u0011C\u0003\u0002\u0004\r%\u00111#\u0005\u0002\r)&dW-\u0012=uK:$W\r\u001a\t\u0003+Yi\u0011AA\u0005\u0003/\t\u0011!\u0002V5mK6{G-\u001e7f!\rIBDH\u0007\u00025)\u00111\u0004B\u0001\tS:$XM]1di&\u0011QD\u0007\u0002\t\u001b&{U\u000f\u001e9viB\u0011q\u0004\t\u0007\u0001\t\u0015\t\u0003A1\u0001#\u0005\u0005!\u0016CA\u0012*!\t!s%D\u0001&\u0015\u00051\u0013!B:dC2\f\u0017B\u0001\u0015&\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"AK\u0017\u000e\u0003-R!\u0001\f\u0003\u0002\t\u0011\fG/Y\u0005\u0003]-\u0012AbT;uaV$8i\u001c8gS\u001e\u0004\"\u0001\u0005\u0019\n\u0005E\n\"a\u0003+jY\u0016$\u0016nY6j]\u001eDQa\r\u0001\u0005\u0002Q\na\u0001P5oSRtD#A\u001b\u0011\u0007U\u0001a\u0004C\u00038\u0001\u0011\u0005\u0003(A\u0004hKR\u001cuN]3\u0016\u0003e\u00022\u0001\n\u001e=\u0013\tYTE\u0001\u0004PaRLwN\u001c\t\u00033uJ!A\u0010\u000e\u0003\u001b\rKu*\u001e;qkR4\u0015mY3t\u0011\u0015\u0001\u0005A\"\u0001B\u00035i\u0017m[3DM\u001e|%M[3diR\u0011aD\u0011\u0005\u0006\u0007~\u0002\r\u0001R\u0001\u0005M\u0006\u001cW\r\u0005\u0002F\u00156\taI\u0003\u0002H\u0011\u0006!Q\u000f^5m\u0015\tI%\"A\u0005nS:,7M]1gi&\u00111J\u0012\u0002\u000b\u000b:,XNR1dS:<\u0007bB'\u0001\u0001\u0004%\tAT\u0001\fe\u0016\u001c8-\u00198GC\u000e,7/F\u0001P!\t!\u0003+\u0003\u0002RK\t9!i\\8mK\u0006t\u0007bB*\u0001\u0001\u0004%\t\u0001V\u0001\u0010e\u0016\u001c8-\u00198GC\u000e,7o\u0018\u0013fcR\u0011Q\u000b\u0017\t\u0003IYK!aV\u0013\u0003\tUs\u0017\u000e\u001e\u0005\b3J\u000b\t\u00111\u0001P\u0003\rAH%\r\u0005\u00077\u0002\u0001\u000b\u0015B(\u0002\u0019I,7oY1o\r\u0006\u001cWm\u001d\u0011\t\u000bu\u0003A\u0011\u00010\u0002\r\u001d,Go\u00114h)\ty\u0006\rE\u0002%uyAQ!\u0019/A\u0002\u0011\u000b1\u0001Z5s\u0011\u0015\u0019\u0007\u0001\"\u0011e\u0003)!(/_\"p]:,7\r\u001e\u000b\u0002+\")a\r\u0001D\u0001O\u0006\u00012-\u00198D_:tWm\u0019;U_\u001a\u000b7-\u001a\u000b\u0003\u001f\"DQ![3A\u0002\u0011\u000b\u0011\u0001\u001a\u0005\u0006W\u0002!\t\u0001\\\u0001\u0015_:\u001cuN\u001c8fGRLwN\\:DQ\u0006tw-\u001a3\u0015\u0007Ukg\u000fC\u0003oU\u0002\u0007q.A\u0003bI\u0012,G\rE\u0002qg\u0012s!\u0001J9\n\u0005I,\u0013A\u0002)sK\u0012,g-\u0003\u0002uk\n\u00191+\u001a;\u000b\u0005I,\u0003\"B<k\u0001\u0004y\u0017a\u0002:f[>4X\r\u001a\u0005\u0006s\u0002!\t\u0001Z\u0001\u000eI>\u0014Vm]2b]\u001a\u000b7-Z:\t\u0015m\u0004\u0001\u0013!A\u0001\u0002\u0013\u0005A0A\u0007qe>$Xm\u0019;fI\u0012\u0002xn\u001d\u000b\u0004{\u0006\u001d\u0001c\u0001@\u0002\u00045\tqPC\u0002\u0002\u0002\u0019\u000bA!\\1uQ&\u0019\u0011QA@\u0003\u0011\tcwnY6Q_NDq!\u0017>\u0002\u0002\u0003\u0007Q\u0007")
public abstract class TileOutput<T extends OutputConfig> extends TileExtended implements TileModule, MIOutput<T>, TileTicking
{
    private boolean rescanFaces;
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
    public void connect(final TileController target) {
        TileModule$class.connect(this, target);
    }
    
    @Override
    public void coreRemoved() {
        TileModule$class.coreRemoved(this);
    }
    
    @Override
    public void onBreak() {
        TileModule$class.onBreak(this);
    }
    
    @Override
    public boolean canConnectToCore(final BlockPos br) {
        return TileModule$class.canConnectToCore(this, br);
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
    
    @Override
    public Option<CIOutputFaces> getCore() {
        return this.getCoreAs((scala.reflect.ClassTag<CIOutputFaces>)ClassTag$.MODULE$.apply((Class)CIOutputFaces.class));
    }
    
    @Override
    public abstract T makeCfgObject(final EnumFacing p0);
    
    public boolean rescanFaces() {
        return this.rescanFaces;
    }
    
    public void rescanFaces_$eq(final boolean x$1) {
        this.rescanFaces = x$1;
    }
    
    public Option<T> getCfg(final EnumFacing dir) {
        return (Option<T>)this.getCore().flatMap((Function1)new TileOutput$$anonfun$getCfg.TileOutput$$anonfun$getCfg$1(this, dir));
    }
    
    @Override
    public void tryConnect() {
        TileModule$class.tryConnect(this);
        if (DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)this.connected()).isDefined()) {
            this.rescanFaces_$eq(true);
        }
    }
    
    public abstract boolean canConnectToFace(final EnumFacing p0);
    
    public void onConnectionsChanged(final Set<EnumFacing> added, final Set<EnumFacing> removed) {
    }
    
    public void doRescanFaces() {
        this.getCore().foreach((Function1)new TileOutput$$anonfun$doRescanFaces.TileOutput$$anonfun$doRescanFaces$1(this));
    }
    
    public TileOutput() {
        DataSlotContainer$class.$init$(this);
        TileDataSlots$class.$init$(this);
        TileModule$class.$init$(this);
        TileTicking$class.$init$(this);
        this.rescanFaces = false;
        this.serverTick().listen((Function0<BoxedUnit>)new TileOutput$$anonfun.TileOutput$$anonfun$1(this));
    }
}
