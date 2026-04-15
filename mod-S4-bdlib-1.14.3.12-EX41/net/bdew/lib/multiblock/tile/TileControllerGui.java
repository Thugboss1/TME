// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.tile;

import net.bdew.lib.helpers.ChatHelper;
import scala.collection.Seq;
import net.minecraft.util.text.ITextComponent;
import scala.Predef$;
import net.bdew.lib.helpers.ChatHelper$;
import scala.Function1;
import net.minecraft.entity.player.EntityPlayer;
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
import net.bdew.lib.multiblock.block.BlockModule;
import net.minecraft.util.math.BlockPos;
import scala.collection.immutable.Map;
import scala.collection.immutable.Set;
import scala.reflect.ClassTag;
import scala.runtime.TraitSetter;
import net.bdew.lib.data.base.DataSlot;
import scala.collection.mutable.HashMap;
import net.bdew.lib.Event0;
import net.bdew.lib.multiblock.data.DataSlotPosSet;
import scala.reflect.ScalaSignature;
import net.bdew.lib.tile.TileExtended;

@ScalaSignature(bytes = "\u0006\u0001M2Q!\u0001\u0002\u0002\u00025\u0011\u0011\u0003V5mK\u000e{g\u000e\u001e:pY2,'oR;j\u0015\t\u0019A!\u0001\u0003uS2,'BA\u0003\u0007\u0003)iW\u000f\u001c;jE2|7m\u001b\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001q1\u0003\u0005\u0002\u0010#5\t\u0001C\u0003\u0002\u0004\r%\u0011!\u0003\u0005\u0002\r)&dW-\u0012=uK:$W\r\u001a\t\u0003)Ui\u0011AA\u0005\u0003-\t\u0011a\u0002V5mK\u000e{g\u000e\u001e:pY2,'\u000fC\u0003\u0019\u0001\u0011\u0005\u0011$\u0001\u0004=S:LGO\u0010\u000b\u00025A\u0011A\u0003\u0001\u0005\u00069\u00011\t!H\u0001\b_B,gnR;j)\tqB\u0005\u0005\u0002 E5\t\u0001EC\u0001\"\u0003\u0015\u00198-\u00197b\u0013\t\u0019\u0003E\u0001\u0003V]&$\b\"B\u0013\u001c\u0001\u00041\u0013A\u00029mCf,'\u000f\u0005\u0002([5\t\u0001F\u0003\u0002&S)\u0011!fK\u0001\u0007K:$\u0018\u000e^=\u000b\u00051R\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tq\u0003F\u0001\u0007F]RLG/\u001f)mCf,'\u000fC\u00031\u0001\u0011\u0005\u0011'A\u0004p]\u000ec\u0017nY6\u0015\u0005y\u0011\u0004\"B\u00130\u0001\u00041\u0003")
public abstract class TileControllerGui extends TileExtended implements TileController
{
    private final DataSlotPosSet modules;
    private boolean acceptNewModules;
    private boolean revalidateOnNextTick;
    private boolean modulesChanged;
    private final Event0 clientTick;
    private final Event0 serverTick;
    private final HashMap<String, DataSlot> dataSlots;
    private long lastChange;
    private long lastGuiPacket;
    
    @Override
    public DataSlotPosSet modules() {
        return this.modules;
    }
    
    @Override
    public boolean acceptNewModules() {
        return this.acceptNewModules;
    }
    
    @TraitSetter
    @Override
    public void acceptNewModules_$eq(final boolean x$1) {
        this.acceptNewModules = x$1;
    }
    
    @Override
    public boolean revalidateOnNextTick() {
        return this.revalidateOnNextTick;
    }
    
    @TraitSetter
    @Override
    public void revalidateOnNextTick_$eq(final boolean x$1) {
        this.revalidateOnNextTick = x$1;
    }
    
    @Override
    public boolean modulesChanged() {
        return this.modulesChanged;
    }
    
    @TraitSetter
    @Override
    public void modulesChanged_$eq(final boolean x$1) {
        this.modulesChanged = x$1;
    }
    
    @Override
    public void net$bdew$lib$multiblock$tile$TileController$_setter_$modules_$eq(final DataSlotPosSet x$1) {
        this.modules = x$1;
    }
    
    @Override
    public int getNumOfModules(final String kind) {
        return TileController$class.getNumOfModules(this, kind);
    }
    
    @Override
    public <T> Set<T> getModuleTiles(final ClassTag<T> evidence$1) {
        return (Set<T>)TileController$class.getModuleTiles(this, evidence$1);
    }
    
    @Override
    public <T> Map<BlockPos, T> getModuleBlocks(final ClassTag<T> evidence$2) {
        return (Map<BlockPos, T>)TileController$class.getModuleBlocks(this, evidence$2);
    }
    
    @Override
    public Set<BlockPos> getModulePositions(final BlockModule<?> block) {
        return (Set<BlockPos>)TileController$class.getModulePositions(this, block);
    }
    
    @Override
    public boolean moduleConnected(final TileModule module) {
        return TileController$class.moduleConnected(this, module);
    }
    
    @Override
    public void moduleRemoved(final TileModule module) {
        TileController$class.moduleRemoved(this, module);
    }
    
    @Override
    public void onBreak() {
        TileController$class.onBreak(this);
    }
    
    @Override
    public void validateModules() {
        TileController$class.validateModules(this);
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
    
    public abstract void openGui(final EntityPlayer p0);
    
    @Override
    public void onClick(final EntityPlayer player) {
        final Map missing = (Map)this.cfg().required().filter((Function1)new TileControllerGui$$anonfun.TileControllerGui$$anonfun$1(this));
        if (missing.nonEmpty()) {
            player.func_145747_a(ChatHelper$.MODULE$.pimpITextComponent((ITextComponent)ChatHelper$.MODULE$.L("bdlib.multiblock.incomplete", (Seq<ITextComponent>)Predef$.MODULE$.wrapRefArray((Object[])new ITextComponent[0]))).setColor(ChatHelper.ChatHelper$Color$.MODULE$.RED()));
            missing.withFilter((Function1)new TileControllerGui$$anonfun$onClick.TileControllerGui$$anonfun$onClick$1(this)).foreach((Function1)new TileControllerGui$$anonfun$onClick.TileControllerGui$$anonfun$onClick$2(this, player));
        }
        else {
            this.openGui(player);
        }
    }
    
    public TileControllerGui() {
        DataSlotContainer$class.$init$(this);
        TileDataSlots$class.$init$(this);
        TileTicking$class.$init$(this);
        TileController$class.$init$(this);
    }
}
