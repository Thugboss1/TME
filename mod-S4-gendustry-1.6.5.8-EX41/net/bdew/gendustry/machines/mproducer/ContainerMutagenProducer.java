// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mproducer;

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

@ScalaSignature(bytes = "\u0006\u0001q2A!\u0001\u0002\u0001\u001b\tA2i\u001c8uC&tWM]'vi\u0006<WM\u001c)s_\u0012,8-\u001a:\u000b\u0005\r!\u0011!C7qe>$WoY3s\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001aB\u0006\t\u0003\u001fQi\u0011\u0001\u0005\u0006\u0003#I\t1aZ;j\u0015\t\u0019\u0002\"A\u0002mS\nL!!\u0006\t\u0003\u001b\t\u000b7/Z\"p]R\f\u0017N\\3s!\t9B$D\u0001\u0019\u0015\tI\"$\u0001\u0003cCN,'BA\u000e\u0013\u0003\u0011!\u0017\r^1\n\u0005uA\"AE\"p]R\f\u0017N\\3s\t\u0006$\u0018m\u00157piND\u0001b\b\u0001\u0003\u0006\u0004%\t\u0001I\u0001\u0003i\u0016,\u0012!\t\t\u0003E\rj\u0011AA\u0005\u0003I\t\u00111\u0003V5mK6+H/Y4f]B\u0013x\u000eZ;dKJD\u0001B\n\u0001\u0003\u0002\u0003\u0006I!I\u0001\u0004i\u0016\u0004\u0003\u0002\u0003\u0015\u0001\u0005\u0003\u0005\u000b\u0011B\u0015\u0002\rAd\u0017-_3s!\tQ\u0003'D\u0001,\u0015\tACF\u0003\u0002.]\u00051QM\u001c;jifT!a\f\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0019,\u00051)e\u000e^5usBc\u0017-_3s\u0011\u0015\u0019\u0004\u0001\"\u00015\u0003\u0019a\u0014N\\5u}Q\u0019QGN\u001c\u0011\u0005\t\u0002\u0001\"B\u00103\u0001\u0004\t\u0003\"\u0002\u00153\u0001\u0004I\u0003\u0002C\u001d\u0001\u0011\u000b\u0007I\u0011\u0001\u0011\u0002\u0015\u0011\fG/Y*pkJ\u001cW\r\u0003\u0005<\u0001!\u0005\t\u0015)\u0003\"\u0003-!\u0017\r^1T_V\u00148-\u001a\u0011")
public class ContainerMutagenProducer extends BaseContainer implements ContainerDataSlots
{
    private final TileMutagenProducer te;
    private TileMutagenProducer dataSource;
    private long lastSentChange;
    private volatile boolean bitmap$0;
    
    private TileMutagenProducer dataSource$lzycompute() {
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
    
    public TileMutagenProducer te() {
        return this.te;
    }
    
    public TileMutagenProducer dataSource() {
        return this.bitmap$0 ? this.dataSource : this.dataSource$lzycompute();
    }
    
    public ContainerMutagenProducer(final TileMutagenProducer te, final EntityPlayer player) {
        super((IInventory)(this.te = te));
        ContainerDataSlots$class.$init$((ContainerDataSlots)this);
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 0, 44, 41));
        this.bindPlayerInventory(player.field_71071_by, 8, 84, 142);
    }
}
