// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mutatron;

import net.minecraft.inventory.Slot;
import net.bdew.lib.gui.SlotValidating;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.data.base.TileDataSlots;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.data.base.ContainerDataSlots$class;
import net.minecraft.inventory.IContainerListener;
import scala.runtime.BoxedUnit;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.ContainerDataSlots;
import net.bdew.lib.gui.BaseContainer;

@ScalaSignature(bytes = "\u0006\u0001a3A!\u0001\u0002\u0001\u001b\t\t2i\u001c8uC&tWM]'vi\u0006$(o\u001c8\u000b\u0005\r!\u0011\u0001C7vi\u0006$(o\u001c8\u000b\u0005\u00151\u0011\u0001C7bG\"Lg.Z:\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001qa\u0003\u0005\u0002\u0010)5\t\u0001C\u0003\u0002\u0012%\u0005\u0019q-^5\u000b\u0005MA\u0011a\u00017jE&\u0011Q\u0003\u0005\u0002\u000e\u0005\u0006\u001cXmQ8oi\u0006Lg.\u001a:\u0011\u0005]aR\"\u0001\r\u000b\u0005eQ\u0012\u0001\u00022bg\u0016T!a\u0007\n\u0002\t\u0011\fG/Y\u0005\u0003;a\u0011!cQ8oi\u0006Lg.\u001a:ECR\f7\u000b\\8ug\"Aq\u0004\u0001BC\u0002\u0013\u0005\u0001%\u0001\u0002uKV\t\u0011\u0005\u0005\u0002#G5\t!!\u0003\u0002%\u0005\taA+\u001b7f\u001bV$\u0018\r\u001e:p]\"Aa\u0005\u0001B\u0001B\u0003%\u0011%A\u0002uK\u0002B\u0001\u0002\u000b\u0001\u0003\u0002\u0003\u0006I!K\u0001\u0007a2\f\u00170\u001a:\u0011\u0005)\u0002T\"A\u0016\u000b\u0005!b#BA\u0017/\u0003\u0019)g\u000e^5us*\u0011qFC\u0001\n[&tWm\u0019:bMRL!!M\u0016\u0003\u0019\u0015sG/\u001b;z!2\f\u00170\u001a:\t\u000bM\u0002A\u0011\u0001\u001b\u0002\rqJg.\u001b;?)\r)dg\u000e\t\u0003E\u0001AQa\b\u001aA\u0002\u0005BQ\u0001\u000b\u001aA\u0002%B\u0001\"\u000f\u0001\t\u0006\u0004%\t\u0001I\u0001\u000bI\u0006$\u0018mU8ve\u000e,\u0007\u0002C\u001e\u0001\u0011\u0003\u0005\u000b\u0015B\u0011\u0002\u0017\u0011\fG/Y*pkJ\u001cW\r\t\u0005\u0006{\u0001!\tEP\u0001\ng2|Go\u00117jG.$RaP#N\u001f^\u0003\"\u0001Q\"\u000e\u0003\u0005S!A\u0011\u0018\u0002\t%$X-\\\u0005\u0003\t\u0006\u0013\u0011\"\u0013;f[N#\u0018mY6\t\u000b\u0019c\u0004\u0019A$\u0002\u000fMdw\u000e\u001e(v[B\u0011\u0001jS\u0007\u0002\u0013*\t!*A\u0003tG\u0006d\u0017-\u0003\u0002M\u0013\n\u0019\u0011J\u001c;\t\u000b9c\u0004\u0019A$\u0002\r\t,H\u000f^8o\u0011\u0015\u0001F\b1\u0001R\u0003%\u0019G.[2l)f\u0004X\r\u0005\u0002S+6\t1K\u0003\u0002U]\u0005I\u0011N\u001c<f]R|'/_\u0005\u0003-N\u0013\u0011b\u00117jG.$\u0016\u0010]3\t\u000b!b\u0004\u0019A\u0015")
public class ContainerMutatron extends BaseContainer implements ContainerDataSlots
{
    private final TileMutatron te;
    private TileMutatron dataSource;
    private long lastSentChange;
    private volatile boolean bitmap$0;
    
    private TileMutatron dataSource$lzycompute() {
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
    
    public TileMutatron te() {
        return this.te;
    }
    
    public TileMutatron dataSource() {
        return this.bitmap$0 ? this.dataSource : this.dataSource$lzycompute();
    }
    
    public ItemStack func_184996_a(final int slotNum, final int button, final ClickType clickType, final EntityPlayer player) {
        this.te().lastPlayer().$colon$eq((Object)player.func_146103_bH());
        return super.func_184996_a(slotNum, button, clickType, player);
    }
    
    public ContainerMutatron(final TileMutatron te, final EntityPlayer player) {
        super((IInventory)(this.te = te));
        ContainerDataSlots$class.$init$((ContainerDataSlots)this);
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 0, 60, 30));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 1, 60, 53));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 2, 142, 41));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 3, 98, 17));
        this.bindPlayerInventory(player.field_71071_by, 8, 84, 142);
        te.lastPlayer().$colon$eq((Object)player.func_146103_bH());
    }
}
