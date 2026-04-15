// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import scala.Function1;
import scala.runtime.RichInt$;
import scala.collection.immutable.StringOps;
import net.bdew.gendustry.Gendustry$;
import net.bdew.lib.gui.SlotValidating;
import net.bdew.gendustry.gui.rscontrol.TileRSControllable;
import net.bdew.lib.data.base.TileDataSlots;
import net.bdew.gendustry.gui.rscontrol.ContainerRSControllable$class;
import net.minecraft.entity.player.InventoryPlayer;
import scala.collection.Iterable;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.items.ItemUtils$;
import scala.runtime.BoxesRunTime;
import scala.collection.Seq;
import scala.math.Ordering;
import scala.Predef$;
import net.bdew.lib.Misc$;
import net.minecraft.inventory.Slot;
import net.bdew.lib.data.base.ContainerDataSlots;
import net.bdew.lib.data.base.ContainerDataSlots$class;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import scala.runtime.BoxedUnit;
import scala.reflect.ScalaSignature;
import net.bdew.gendustry.gui.rscontrol.ContainerRSControllable;
import net.bdew.lib.gui.BaseContainer;

@ScalaSignature(bytes = "\u0006\u0001\u0005ua\u0001B\u0001\u0003\u00015\u0011qbQ8oi\u0006Lg.\u001a:Ba&\f'/\u001f\u0006\u0003\u0007\u0011\ta!\u00199jCJL(BA\u0003\u0007\u0003!i\u0017m\u00195j]\u0016\u001c(BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f-y\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\u0007\u001d,\u0018N\u0003\u0002\u0014\u0011\u0005\u0019A.\u001b2\n\u0005U\u0001\"!\u0004\"bg\u0016\u001cuN\u001c;bS:,'\u000f\u0005\u0002\u001895\t\u0001D\u0003\u0002\u001a5\u0005!!-Y:f\u0015\tY\"#\u0001\u0003eCR\f\u0017BA\u000f\u0019\u0005I\u0019uN\u001c;bS:,'\u000fR1uCNcw\u000e^:\u0011\u0005}\u0019S\"\u0001\u0011\u000b\u0005\u0005\u0012\u0013!\u0003:tG>tGO]8m\u0015\t\tb!\u0003\u0002%A\t92i\u001c8uC&tWM\u001d*T\u0007>tGO]8mY\u0006\u0014G.\u001a\u0005\tM\u0001\u0011)\u0019!C\u0001O\u0005\u0011A/Z\u000b\u0002QA\u0011\u0011FK\u0007\u0002\u0005%\u00111F\u0001\u0002\u000b)&dW-\u00119jCJL\b\u0002C\u0017\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0015\u0002\u0007Q,\u0007\u0005\u0003\u00050\u0001\t\u0005\t\u0015!\u00031\u0003\u0019\u0001H.Y=feB\u0011\u0011gN\u0007\u0002e)\u0011qf\r\u0006\u0003iU\na!\u001a8uSRL(B\u0001\u001c\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u00029e\taQI\u001c;jif\u0004F.Y=fe\")!\b\u0001C\u0001w\u00051A(\u001b8jiz\"2\u0001P\u001f?!\tI\u0003\u0001C\u0003's\u0001\u0007\u0001\u0006C\u00030s\u0001\u0007\u0001\u0007\u0003\u0005A\u0001!\u0015\r\u0011\"\u0001(\u0003)!\u0017\r^1T_V\u00148-\u001a\u0005\t\u0005\u0002A\t\u0011)Q\u0005Q\u0005YA-\u0019;b'>,(oY3!\r\u0011!\u0005\u0001A#\u0003\u0017Mcw\u000e^+qOJ\fG-Z\n\u0003\u0007\u001a\u0003\"aD$\n\u0005!\u0003\"AD*m_R4\u0016\r\\5eCRLgn\u001a\u0005\t\u0015\u000e\u0013\t\u0011)A\u0005\u0017\u0006\u0019\u0011N\u001c<\u0011\u00051{U\"A'\u000b\u00059+\u0014!C5om\u0016tGo\u001c:z\u0013\t\u0001VJ\u0001\u0006J\u0013:4XM\u001c;pefD\u0001BU\"\u0003\u0002\u0003\u0006IaU\u0001\u0005g2|G\u000f\u0005\u0002U/6\tQKC\u0001W\u0003\u0015\u00198-\u00197b\u0013\tAVKA\u0002J]RD\u0001BW\"\u0003\u0002\u0003\u0006IaU\u0001\u0002q\"AAl\u0011B\u0001B\u0003%1+A\u0001z\u0011\u0015Q4\t\"\u0001_)\u0015y\u0016MY2e!\t\u00017)D\u0001\u0001\u0011\u0015QU\f1\u0001L\u0011\u0015\u0011V\f1\u0001T\u0011\u0015QV\f1\u0001T\u0011\u0015aV\f1\u0001T\u0011\u001517\t\"\u0011h\u0003-I7/\u0013;f[Z\u000bG.\u001b3\u0015\u0005!\\\u0007C\u0001+j\u0013\tQWKA\u0004C_>dW-\u00198\t\u000b1,\u0007\u0019A7\u0002\u000bM$\u0018mY6\u0011\u00059\fX\"A8\u000b\u0005A,\u0014\u0001B5uK6L!A]8\u0003\u0013%#X-\\*uC\u000e\\\u0007\"\u0002;\u0001\t\u0003*\u0018a\u0005;sC:\u001ch-\u001a:Ti\u0006\u001c7.\u00138TY>$HcA7wo\")qf\u001da\u0001a!)!k\u001da\u0001'\")\u0011\u0010\u0001C!u\u0006I1\u000f\\8u\u00072L7m\u001b\u000b\u0007[ndh0a\u0002\t\u000bIC\b\u0019A*\t\u000buD\b\u0019A*\u0002\r\t,H\u000f^8o\u0011\u0019y\b\u00101\u0001\u0002\u0002\u0005I1\r\\5dWRK\b/\u001a\t\u0004\u0019\u0006\r\u0011bAA\u0003\u001b\nI1\t\\5dWRK\b/\u001a\u0005\u0006_a\u0004\r\u0001\r\u0005\r\u0003\u0017\u0001\u0001\u0013!A\u0001\u0002\u0013\u0005\u0011QB\u0001\u001daJ|G/Z2uK\u0012$\u0013\r\u001a3TY>$Hk\\\"p]R\f\u0017N\\3s)\u0011\ty!a\u0007\u0015\t\u0005E\u0011q\u0003\t\u0004\u0019\u0006M\u0011bAA\u000b\u001b\n!1\u000b\\8u\u0011)\tI\"!\u0003\u0002\u0002\u0003\u0007\u0011\u0011C\u0001\u0004q\u0012\n\u0004\"CA\r\u0003\u0013\t\t\u00111\u0001=\u0001")
public class ContainerApiary extends BaseContainer implements ContainerRSControllable
{
    private final TileApiary te;
    private TileApiary dataSource;
    private long lastSentChange;
    private volatile boolean bitmap$0;
    
    private TileApiary dataSource$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.dataSource = this.te();
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.dataSource;
        }
    }
    
    public final int RSMODE_SLOT_NUM() {
        return 1000;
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
    
    public TileApiary te() {
        return this.te;
    }
    
    public TileApiary dataSource() {
        return this.bitmap$0 ? this.dataSource : this.dataSource$lzycompute();
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        final ItemStack stack = this.func_75139_a(slot).func_75211_c();
        final IInventory field_75224_c = this.func_75139_a(slot).field_75224_c;
        final InventoryPlayer field_71071_by = player.field_71071_by;
        if (field_75224_c == null) {
            if (field_71071_by != null) {
                return super.func_82846_b(player, slot);
            }
        }
        else if (!field_75224_c.equals(field_71071_by)) {
            return super.func_82846_b(player, slot);
        }
        if (this.te().isUpgrade(stack)) {
            final int canAdd = BoxesRunTime.unboxToInt(Misc$.MODULE$.min((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.te().getMaxAdditionalUpgrades(stack), stack.func_190916_E() }), (Ordering)Ordering.Ordering$Int$.MODULE$));
            if (canAdd > 0) {
                final ItemStack remains = ItemUtils$.MODULE$.addStackToSlots(stack.func_77979_a(canAdd), (IInventory)this.te(), (Iterable)this.te().slots().upgrades(), true);
                if (!remains.func_190926_b()) {
                    stack.func_190917_f(remains.func_190916_E());
                }
            }
            this.func_75139_a(slot).func_75215_d(stack);
            return ItemStack.field_190927_a;
        }
        return super.func_82846_b(player, slot);
    }
    
    public ItemStack func_184996_a(final int slot, final int button, final ClickType clickType, final EntityPlayer player) {
        ItemStack oldStack = player.field_71071_by.func_70445_o();
        if (this.te().slots().upgrades().contains(slot) && this.te().isUpgrade(oldStack)) {
            final int idx = this.field_75151_b.get(slot).getSlotIndex();
            if (this.te().slots().upgrades().contains(idx)) {
                final ClickType pickup = ClickType.PICKUP;
                if (clickType == null) {
                    if (pickup != null) {
                        return ContainerRSControllable$class.slotClick(this, slot, button, clickType, player);
                    }
                }
                else if (!clickType.equals(pickup)) {
                    return ContainerRSControllable$class.slotClick(this, slot, button, clickType, player);
                }
                if (button <= 1 && (this.te().func_70301_a(idx).func_190926_b() || ItemUtils$.MODULE$.isSameItem(oldStack, this.te().func_70301_a(idx)))) {
                    int canAdd = this.te().getMaxAdditionalUpgrades(oldStack);
                    if (canAdd > 0) {
                        if (button == 1) {
                            canAdd = 1;
                        }
                        ItemStack func_77979_a;
                        if (canAdd >= oldStack.func_190916_E()) {
                            final ItemStack t = oldStack;
                            oldStack = ItemStack.field_190927_a;
                            func_77979_a = t;
                        }
                        else {
                            func_77979_a = oldStack.func_77979_a(canAdd);
                        }
                        final ItemStack newStack = func_77979_a;
                        player.field_71071_by.func_70437_b(newStack);
                        final ItemStack res = ContainerRSControllable$class.slotClick(this, slot, button, clickType, player);
                        player.field_71071_by.func_70437_b(oldStack);
                        return res;
                    }
                }
            }
        }
        return ContainerRSControllable$class.slotClick(this, slot, button, clickType, player);
    }
    
    public ContainerApiary(final TileApiary te, final EntityPlayer player) {
        super((IInventory)(this.te = te));
        ContainerDataSlots$class.$init$((ContainerDataSlots)this);
        ContainerRSControllable$class.$init$(this);
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 0, 39, 29));
        this.func_75146_a((Slot)new SlotValidating((IInventory)te, 1, 39, 52));
        if (!te.func_145831_w().field_72995_K && te.owner().$colon$eq$eq((Object)null)) {
            Gendustry$.MODULE$.logInfo(new StringOps(Predef$.MODULE$.augmentString("Owner information missing on apiary at (%s), assigning: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { te.func_174877_v(), player.func_146103_bH() })), (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            te.owner().$colon$eq((Object)player.func_146103_bH());
        }
        RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(0), 1).foreach$mVc$sp((Function1)new ContainerApiary$$anonfun.ContainerApiary$$anonfun$1(this));
        RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(0), 2).foreach$mVc$sp((Function1)new ContainerApiary$$anonfun.ContainerApiary$$anonfun$2(this));
        this.bindPlayerInventory(player.field_71071_by, 8, 84, 142);
    }
    
    public class SlotUpgrade extends SlotValidating
    {
        public boolean func_75214_a(final ItemStack stack) {
            final ItemStack func_75211_c = this.func_75211_c();
            if (stack == null) {
                if (func_75211_c == null) {
                    return true;
                }
            }
            else if (stack.equals(func_75211_c)) {
                return true;
            }
            if (!super.func_75214_a(stack)) {
                return false;
            }
            return true;
        }
        
        public SlotUpgrade(final IInventory inv, final int slot, final int x, final int y) {
            if (ContainerApiary.this == null) {
                throw null;
            }
            super(inv, slot, x, y);
        }
    }
}
