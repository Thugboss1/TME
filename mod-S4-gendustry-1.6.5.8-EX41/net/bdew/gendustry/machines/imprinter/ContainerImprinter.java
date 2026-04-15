// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.imprinter;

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

@ScalaSignature(bytes = "\u0006\u0001q2A!\u0001\u0002\u0001\u001b\t\u00112i\u001c8uC&tWM]%naJLg\u000e^3s\u0015\t\u0019A!A\u0005j[B\u0014\u0018N\u001c;fe*\u0011QAB\u0001\t[\u0006\u001c\u0007.\u001b8fg*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001A\u0004\f\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012aA4vS*\u00111\u0003C\u0001\u0004Y&\u0014\u0017BA\u000b\u0011\u00055\u0011\u0015m]3D_:$\u0018-\u001b8feB\u0011q\u0003H\u0007\u00021)\u0011\u0011DG\u0001\u0005E\u0006\u001cXM\u0003\u0002\u001c%\u0005!A-\u0019;b\u0013\ti\u0002D\u0001\nD_:$\u0018-\u001b8fe\u0012\u000bG/Y*m_R\u001c\b\u0002C\u0010\u0001\u0005\u000b\u0007I\u0011\u0001\u0011\u0002\u0005Q,W#A\u0011\u0011\u0005\t\u001aS\"\u0001\u0002\n\u0005\u0011\u0012!!\u0004+jY\u0016LU\u000e\u001d:j]R,'\u000f\u0003\u0005'\u0001\t\u0005\t\u0015!\u0003\"\u0003\r!X\r\t\u0005\tQ\u0001\u0011\t\u0011)A\u0005S\u00051\u0001\u000f\\1zKJ\u0004\"A\u000b\u0019\u000e\u0003-R!\u0001\u000b\u0017\u000b\u00055r\u0013AB3oi&$\u0018P\u0003\u00020\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003c-\u0012A\"\u00128uSRL\b\u000b\\1zKJDQa\r\u0001\u0005\u0002Q\na\u0001P5oSRtDcA\u001b7oA\u0011!\u0005\u0001\u0005\u0006?I\u0002\r!\t\u0005\u0006QI\u0002\r!\u000b\u0005\ts\u0001A)\u0019!C\u0001A\u0005QA-\u0019;b'>,(oY3\t\u0011m\u0002\u0001\u0012!Q!\n\u0005\n1\u0002Z1uCN{WO]2fA\u0001")
public class ContainerImprinter extends BaseContainer implements ContainerDataSlots
{
    private final TileImprinter te;
    private TileImprinter dataSource;
    private long lastSentChange;
    private volatile boolean bitmap$0;
    
    private TileImprinter dataSource$lzycompute() {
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
    
    public TileImprinter te() {
        return this.te;
    }
    
    public TileImprinter dataSource() {
        return this.bitmap$0 ? this.dataSource : this.dataSource$lzycompute();
    }
    
    public ContainerImprinter(final TileImprinter te, final EntityPlayer player) {
        super((IInventory)(this.te = te));
        ContainerDataSlots$class.$init$((ContainerDataSlots)this);
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 0, 74, 28));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 1, 98, 28));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 2, 41, 49));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 3, 137, 49));
        this.bindPlayerInventory(player.field_71071_by, 8, 84, 142);
    }
}
