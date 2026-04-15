// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import scala.runtime.BoxedUnit;
import scala.Function0;
import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Predef$;
import net.bdew.lib.data.DataSlotFloat$;
import net.bdew.lib.tile.inventory.PersistentInventoryTile$class;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.data.base.DataSlotContainer$class;
import scala.Enumeration;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.bdew.lib.data.base.TileDataSlots;
import net.bdew.lib.data.base.TileDataSlots$class;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.tile.TileTicking;
import net.bdew.lib.tile.TileTicking$class;
import scala.Option;
import scala.Function1;
import net.bdew.lib.capabilities.CapabilityProvider;
import net.bdew.lib.capabilities.CapabilityProvider$class;
import scala.runtime.TraitSetter;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.tile.inventory.InventoryTile;
import net.bdew.lib.tile.inventory.InventoryTile$class;
import net.bdew.lib.tile.inventory.BaseInventory;
import net.bdew.lib.tile.inventory.BaseInventory$class;
import net.minecraft.util.text.ITextComponent;
import net.bdew.lib.tile.inventory.SidedInventory$class;
import net.bdew.lib.machine.PoweredMachine;
import net.bdew.lib.data.base.DataSlot;
import scala.collection.mutable.HashMap;
import net.bdew.lib.Event0;
import net.minecraft.util.EnumFacing;
import scala.PartialFunction;
import net.minecraftforge.common.capabilities.Capability;
import scala.collection.immutable.Map;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotFloat;
import scala.reflect.ScalaSignature;
import net.bdew.lib.tile.inventory.SidedInventory;
import net.bdew.lib.tile.inventory.PersistentInventoryTile;
import net.bdew.lib.data.base.TileDataSlotsTicking;
import net.bdew.lib.tile.TileExtended;

@ScalaSignature(bytes = "\u0006\u0001I3Q!\u0001\u0002\u0002\u0002-\u0011\u0011\u0003V5mK\n\u000b7/\u001a)s_\u000e,7o]8s\u0015\t\u0019A!A\u0003q_^,'O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0007\u00011\u0011\"\u0004I\u0012\u0011\u00055\u0001R\"\u0001\b\u000b\u0005=!\u0011\u0001\u0002;jY\u0016L!!\u0005\b\u0003\u0019QKG.Z#yi\u0016tG-\u001a3\u0011\u0005MAR\"\u0001\u000b\u000b\u0005U1\u0012\u0001\u00022bg\u0016T!a\u0006\u0003\u0002\t\u0011\fG/Y\u0005\u00033Q\u0011A\u0003V5mK\u0012\u000bG/Y*m_R\u001cH+[2lS:<\u0007CA\u000e\u001f\u001b\u0005a\"BA\u000f\u000f\u0003%IgN^3oi>\u0014\u00180\u0003\u0002 9\t9\u0002+\u001a:tSN$XM\u001c;J]Z,g\u000e^8ssRKG.\u001a\t\u00037\u0005J!A\t\u000f\u0003\u001dMKG-\u001a3J]Z,g\u000e^8ssB\u0011A%J\u0007\u0002\u0005%\u0011aE\u0001\u0002\u0010)&dW\rU8xKJ,GMQ1tK\")\u0001\u0006\u0001C\u0001S\u00051A(\u001b8jiz\"\u0012A\u000b\t\u0003I\u0001AQ\u0001\f\u0001\u0007\u00025\n1a\u00194h+\u0005q\u0003CA\u00183\u001b\u0005\u0001$BA\u0019\u0005\u0003\u001di\u0017m\u00195j]\u0016L!a\r\u0019\u0003!A\u0013xnY3tg>\u0014X*Y2iS:,\u0007bB\u0002\u0001\u0005\u0004%\t!N\u000b\u0002mA\u0011AeN\u0005\u0003q\t\u0011Q\u0002R1uCNcw\u000e\u001e)po\u0016\u0014\bB\u0002\u001e\u0001A\u0003%a'\u0001\u0004q_^,'\u000f\t\u0005\by\u0001\u0011\r\u0011\"\u0001>\u0003!\u0001(o\\4sKN\u001cX#\u0001 \u0011\u0005}\u0002U\"\u0001\f\n\u0005\u00053\"!\u0004#bi\u0006\u001cFn\u001c;GY>\fG\u000f\u0003\u0004D\u0001\u0001\u0006IAP\u0001\naJ|wM]3tg\u0002BQ!\u0012\u0001\u0007\u0002\u0019\u000b\u0011\"[:X_J\\\u0017N\\4\u0016\u0003\u001d\u0003\"\u0001S&\u000e\u0003%S\u0011AS\u0001\u0006g\u000e\fG.Y\u0005\u0003\u0019&\u0013qAQ8pY\u0016\fg\u000eC\u0003O\u0001\u0019\u0005q*\u0001\u0005uef\u001cF/\u0019:u)\u00059\u0005\"B)\u0001\r\u0003y\u0015!\u0003;ss\u001aKg.[:i\u0001")
public abstract class TileBaseProcessor extends TileExtended implements TileDataSlotsTicking, PersistentInventoryTile, SidedInventory, TilePoweredBase
{
    private final DataSlotPower power;
    private final DataSlotFloat progress;
    private boolean allowSided;
    private ItemStack[] inv;
    private Map<Capability<?>, PartialFunction<EnumFacing, ?>> caps;
    private final Event0 clientTick;
    private final Event0 serverTick;
    private final HashMap<String, DataSlot> dataSlots;
    private long lastChange;
    private long lastGuiPacket;
    
    @Override
    public void configurePower(final PoweredMachine cfg) {
        TilePoweredBase$class.configurePower(this, cfg);
    }
    
    @Override
    public boolean allowSided() {
        return this.allowSided;
    }
    
    @Override
    public void allowSided_$eq(final boolean x$1) {
        this.allowSided = x$1;
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return SidedInventory$class.getSlotsForFace(this, side);
    }
    
    @Override
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing direction) {
        return SidedInventory$class.canExtractItem(this, slot, stack, direction);
    }
    
    @Override
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing direction) {
        return SidedInventory$class.canInsertItem(this, slot, stack, direction);
    }
    
    public ITextComponent func_145748_c_() {
        return InventoryTile$class.getDisplayName(this);
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return InventoryTile$class.isUsableByPlayer(this, player);
    }
    
    public ItemStack[] inv() {
        return this.inv;
    }
    
    public void inv_$eq(final ItemStack[] x$1) {
        this.inv = x$1;
    }
    
    public int func_70297_j_() {
        return BaseInventory$class.getInventoryStackLimit(this);
    }
    
    public boolean func_145818_k_() {
        return BaseInventory$class.hasCustomName(this);
    }
    
    public String func_70005_c_() {
        return BaseInventory$class.getName(this);
    }
    
    public void func_174886_c(final EntityPlayer player) {
        BaseInventory$class.closeInventory(this, player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        BaseInventory$class.openInventory(this, player);
    }
    
    public boolean func_191420_l() {
        return BaseInventory$class.isEmpty(this);
    }
    
    public ItemStack func_70301_a(final int i) {
        return BaseInventory$class.getStackInSlot(this, i);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return BaseInventory$class.isItemValidForSlot(this, slot, stack);
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        BaseInventory$class.setInventorySlotContents(this, slot, stack);
    }
    
    public ItemStack func_70304_b(final int slot) {
        return BaseInventory$class.removeStackFromSlot(this, slot);
    }
    
    public ItemStack func_70298_a(final int slot, final int n) {
        return BaseInventory$class.decrStackSize(this, slot, n);
    }
    
    public void func_174888_l() {
        BaseInventory$class.clear(this);
    }
    
    public int func_174890_g() {
        return BaseInventory$class.getFieldCount(this);
    }
    
    public int func_174887_a_(final int id) {
        return BaseInventory$class.getField(this, id);
    }
    
    public void func_174885_b(final int id, final int value) {
        BaseInventory$class.setField(this, id, value);
    }
    
    public Map<Capability<?>, PartialFunction<EnumFacing, ?>> caps() {
        return this.caps;
    }
    
    @TraitSetter
    public void caps_$eq(final Map<Capability<?>, PartialFunction<EnumFacing, ?>> x$1) {
        this.caps = x$1;
    }
    
    public <T> void addCapability(final Capability<T> cap, final PartialFunction<EnumFacing, T> f) {
        CapabilityProvider$class.addCapability(this, cap, f);
    }
    
    public <T> void addCapability(final Capability<T> cap, final T handler) {
        CapabilityProvider$class.addCapability(this, cap, handler);
    }
    
    public <T> void addCapabilityOption(final Capability<T> cap, final Function1<EnumFacing, Option<T>> f) {
        CapabilityProvider$class.addCapabilityOption(this, cap, f);
    }
    
    public <T> void addCachedSidedCapability(final Capability<T> cap, final Function1<EnumFacing, T> factory) {
        CapabilityProvider$class.addCachedSidedCapability(this, cap, factory);
    }
    
    public final <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)CapabilityProvider$class.getCapability(this, capability, facing);
    }
    
    public final boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return CapabilityProvider$class.hasCapability(this, capability, facing);
    }
    
    public Event0 clientTick() {
        return this.clientTick;
    }
    
    public Event0 serverTick() {
        return this.serverTick;
    }
    
    public void net$bdew$lib$tile$TileTicking$_setter_$clientTick_$eq(final Event0 x$1) {
        this.clientTick = x$1;
    }
    
    public void net$bdew$lib$tile$TileTicking$_setter_$serverTick_$eq(final Event0 x$1) {
        this.serverTick = x$1;
    }
    
    public final void func_73660_a() {
        TileTicking$class.update(this);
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
    
    public abstract ProcessorMachine cfg();
    
    @Override
    public DataSlotPower power() {
        return this.power;
    }
    
    public DataSlotFloat progress() {
        return this.progress;
    }
    
    public abstract boolean isWorking();
    
    public abstract boolean tryStart();
    
    public abstract boolean tryFinish();
    
    public TileBaseProcessor() {
        DataSlotContainer$class.$init$(this);
        TileDataSlots$class.$init$(this);
        TileTicking$class.$init$(this);
        CapabilityProvider$class.$init$(this);
        BaseInventory$class.$init$(this);
        InventoryTile$class.$init$(this);
        PersistentInventoryTile$class.$init$(this);
        SidedInventory$class.$init$(this);
        TilePoweredBase$class.$init$(this);
        this.power = new DataSlotPower("power", this);
        this.progress = (DataSlotFloat)new DataSlotFloat("progress", this, DataSlotFloat$.MODULE$.apply$default$3()).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI() }));
        this.configurePower(this.cfg());
        this.serverTick().listen((Function0<BoxedUnit>)new TileBaseProcessor$$anonfun.TileBaseProcessor$$anonfun$1(this));
    }
}
