// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.advmutatron;

import scala.Function1;
import net.bdew.lib.gui.SlotValidating;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.data.base.TileDataSlots;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.data.base.ContainerDataSlots$class;
import net.minecraft.inventory.IContainerListener;
import scala.runtime.BoxedUnit;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.ContainerDataSlots;
import net.bdew.lib.gui.BaseContainer;

@ScalaSignature(bytes = "\u0006\u0001\t4A!\u0001\u0002\u0001\u001b\t!2i\u001c8uC&tWM]'vi\u0006$(o\u001c8BIZT!a\u0001\u0003\u0002\u0017\u0005$g/\\;uCR\u0014xN\u001c\u0006\u0003\u000b\u0019\t\u0001\"\\1dQ&tWm\u001d\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u000191\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\r9W/\u001b\u0006\u0003'!\t1\u0001\\5c\u0013\t)\u0002CA\u0007CCN,7i\u001c8uC&tWM\u001d\t\u0003/qi\u0011\u0001\u0007\u0006\u00033i\tAAY1tK*\u00111DE\u0001\u0005I\u0006$\u0018-\u0003\u0002\u001e1\t\u00112i\u001c8uC&tWM\u001d#bi\u0006\u001cFn\u001c;t\u0011!y\u0002A!b\u0001\n\u0003\u0001\u0013A\u0001;f+\u0005\t\u0003C\u0001\u0012$\u001b\u0005\u0011\u0011B\u0001\u0013\u0003\u0005=!\u0016\u000e\\3NkR\fGO]8o\u0003\u00124\b\u0002\u0003\u0014\u0001\u0005\u0003\u0005\u000b\u0011B\u0011\u0002\u0007Q,\u0007\u0005\u0003\u0005)\u0001\t\u0005\t\u0015!\u0003*\u0003\u0019\u0001H.Y=feB\u0011!\u0006M\u0007\u0002W)\u0011\u0001\u0006\f\u0006\u0003[9\na!\u001a8uSRL(BA\u0018\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u00022W\taQI\u001c;jif\u0004F.Y=fe\")1\u0007\u0001C\u0001i\u00051A(\u001b8jiz\"2!\u000e\u001c8!\t\u0011\u0003\u0001C\u0003 e\u0001\u0007\u0011\u0005C\u0003)e\u0001\u0007\u0011\u0006\u0003\u0005:\u0001!\u0015\r\u0011\"\u0001!\u0003)!\u0017\r^1T_V\u00148-\u001a\u0005\tw\u0001A\t\u0011)Q\u0005C\u0005YA-\u0019;b'>,(oY3!\u0011\u0015i\u0004\u0001\"\u0011?\u0003%\u0019Hn\u001c;DY&\u001c7\u000eF\u0003@\u000b6{u\u000b\u0005\u0002A\u00076\t\u0011I\u0003\u0002C]\u0005!\u0011\u000e^3n\u0013\t!\u0015IA\u0005Ji\u0016l7\u000b^1dW\")a\t\u0010a\u0001\u000f\u000691\u000f\\8u\u001dVl\u0007C\u0001%L\u001b\u0005I%\"\u0001&\u0002\u000bM\u001c\u0017\r\\1\n\u00051K%aA%oi\")a\n\u0010a\u0001\u000f\u00061!-\u001e;u_:DQ\u0001\u0015\u001fA\u0002E\u000b\u0011b\u00197jG.$\u0016\u0010]3\u0011\u0005I+V\"A*\u000b\u0005Qs\u0013!C5om\u0016tGo\u001c:z\u0013\t16KA\u0005DY&\u001c7\u000eV=qK\")\u0001\u0006\u0010a\u0001S!Q\u0011\f\u0001I\u0001\u0002\u0003\u0005I\u0011\u0001.\u00029A\u0014x\u000e^3di\u0016$G%\u00193e'2|G\u000fV8D_:$\u0018-\u001b8feR\u00111,\u0019\u000b\u00039~\u0003\"AU/\n\u0005y\u001b&\u0001B*m_RDq\u0001\u0019-\u0002\u0002\u0003\u0007A,A\u0002yIEBq\u0001\u0019-\u0002\u0002\u0003\u0007Q\u0007")
public class ContainerMutatronAdv extends BaseContainer implements ContainerDataSlots
{
    private final TileMutatronAdv te;
    private TileMutatronAdv dataSource;
    private long lastSentChange;
    private volatile boolean bitmap$0;
    
    private TileMutatronAdv dataSource$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.dataSource = this.te();
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.dataSource;
        }
    }
    
    public long lastSentChange() {
        return this.lastSentChange;
    }
    
    public void lastSentChange_$eq(final long x$1) {
        this.lastSentChange = x$1;
    }
    
    public void func_75132_a(final IContainerListener crafter) {
        ContainerDataSlots$class.addListener((ContainerDataSlots)this, crafter);
    }
    
    public void func_75142_b() {
        ContainerDataSlots$class.detectAndSendChanges((ContainerDataSlots)this);
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return ContainerDataSlots$class.canInteractWith((ContainerDataSlots)this, player);
    }
    
    public TileMutatronAdv te() {
        return this.te;
    }
    
    public TileMutatronAdv dataSource() {
        return this.bitmap$0 ? this.dataSource : this.dataSource$lzycompute();
    }
    
    public ItemStack func_184996_a(final int slotNum, final int button, final ClickType clickType, final EntityPlayer player) {
        this.te().lastPlayer().$colon$eq((Object)player.func_146103_bH());
        final ItemStack r = super.func_184996_a(slotNum, button, clickType, player);
        this.func_75142_b();
        return r;
    }
    
    public ContainerMutatronAdv(final TileMutatronAdv te, final EntityPlayer player) {
        super((IInventory)(this.te = te));
        ContainerDataSlots$class.$init$((ContainerDataSlots)this);
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 0, 60, 30));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 1, 60, 53));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 2, 142, 41));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 3, 98, 17));
        te.slots().selectors().foreach((Function1)new ContainerMutatronAdv$$anonfun.ContainerMutatronAdv$$anonfun$1(this));
        this.bindPlayerInventory(player.field_71071_by, 8, 106, 164);
        te.lastPlayer().$colon$eq((Object)player.func_146103_bH());
    }
}
