// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.replicator;

import net.minecraft.inventory.Slot;
import net.bdew.lib.gui.SlotValidating;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.data.base.TileDataSlots;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.data.base.ContainerDataSlots$class;
import net.minecraft.inventory.IContainerListener;
import scala.runtime.BoxedUnit;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.ContainerDataSlots;
import net.bdew.lib.gui.BaseContainer;

@ScalaSignature(bytes = "\u0006\u0001q2A!\u0001\u0002\u0001\u001b\t\u00192i\u001c8uC&tWM\u001d*fa2L7-\u0019;pe*\u00111\u0001B\u0001\u000be\u0016\u0004H.[2bi>\u0014(BA\u0003\u0007\u0003!i\u0017m\u00195j]\u0016\u001c(BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011c\u0001\u0001\u000f-A\u0011q\u0002F\u0007\u0002!)\u0011\u0011CE\u0001\u0004OVL'BA\n\t\u0003\ra\u0017NY\u0005\u0003+A\u0011QBQ1tK\u000e{g\u000e^1j]\u0016\u0014\bCA\f\u001d\u001b\u0005A\"BA\r\u001b\u0003\u0011\u0011\u0017m]3\u000b\u0005m\u0011\u0012\u0001\u00023bi\u0006L!!\b\r\u0003%\r{g\u000e^1j]\u0016\u0014H)\u0019;b'2|Go\u001d\u0005\t?\u0001\u0011)\u0019!C\u0001A\u0005\u0011A/Z\u000b\u0002CA\u0011!eI\u0007\u0002\u0005%\u0011AE\u0001\u0002\u000f)&dWMU3qY&\u001c\u0017\r^8s\u0011!1\u0003A!A!\u0002\u0013\t\u0013a\u0001;fA!A\u0001\u0006\u0001B\u0001B\u0003%\u0011&\u0001\u0004qY\u0006LXM\u001d\t\u0003UAj\u0011a\u000b\u0006\u0003Q1R!!\f\u0018\u0002\r\u0015tG/\u001b;z\u0015\ty#\"A\u0005nS:,7M]1gi&\u0011\u0011g\u000b\u0002\r\u000b:$\u0018\u000e^=QY\u0006LXM\u001d\u0005\u0006g\u0001!\t\u0001N\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007U2t\u0007\u0005\u0002#\u0001!)qD\ra\u0001C!)\u0001F\ra\u0001S!A\u0011\b\u0001EC\u0002\u0013\u0005\u0001%\u0001\u0006eCR\f7k\\;sG\u0016D\u0001b\u000f\u0001\t\u0002\u0003\u0006K!I\u0001\fI\u0006$\u0018mU8ve\u000e,\u0007\u0005")
public class ContainerReplicator extends BaseContainer implements ContainerDataSlots
{
    private final TileReplicator te;
    private TileReplicator dataSource;
    private long lastSentChange;
    private volatile boolean bitmap$0;
    
    private TileReplicator dataSource$lzycompute() {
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
    
    public TileReplicator te() {
        return this.te;
    }
    
    public TileReplicator dataSource() {
        return this.bitmap$0 ? this.dataSource : this.dataSource$lzycompute();
    }
    
    public ContainerReplicator(final TileReplicator te, final EntityPlayer player) {
        super((IInventory)(this.te = te));
        ContainerDataSlots$class.$init$((ContainerDataSlots)this);
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, te.slots().inTemplate(), 98, 17));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, te.slots().outIndividual(), 142, 41));
        this.bindPlayerInventory(player.field_71071_by, 8, 84, 142);
    }
}
