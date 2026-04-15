// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import scala.collection.Seq$;
import scala.collection.Seq;
import scala.Predef$;
import scala.collection.IterableLike;
import scala.collection.TraversableLike;
import scala.collection.Iterable;
import net.minecraft.util.text.ITextComponent;
import scala.runtime.Null$;
import net.minecraft.entity.player.EntityPlayer;
import scala.Function0;
import net.minecraft.item.ItemStack;
import scala.Option;
import scala.Function2;
import scala.runtime.BoxesRunTime;
import scala.math.Ordering;
import scala.collection.immutable.Set$;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.collection.Iterable$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Set;
import scala.Tuple2;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;
import net.minecraft.inventory.IInventory;

@ScalaSignature(bytes = "\u0006\u0001\u0005Uf\u0001B\u0001\u0003\u00015\u0011\u0001$T;mi&\u0004H.Z%om\u0016tGo\u001c:z\u0003\u0012\f\u0007\u000f^3s\u0015\t\u0019A!A\u0005j]Z,g\u000e^8ss*\u0011QAB\u0001\u0005i&dWM\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u000191\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u0011a\u0017M\\4\u000b\u0003M\tAA[1wC&\u0011Q\u0003\u0005\u0002\u0007\u001f\nTWm\u0019;\u0011\u0005]YR\"\u0001\r\u000b\u0005\rI\"B\u0001\u000e\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002\u001d1\tQ\u0011*\u00138wK:$xN]=\t\u0011y\u0001!Q1A\u0005\u0002}\t1!\\1q+\u0005\u0001\u0003\u0003B\u0011(U5r!AI\u0013\u000e\u0003\rR\u0011\u0001J\u0001\u0006g\u000e\fG.Y\u0005\u0003M\r\na\u0001\u0015:fI\u00164\u0017B\u0001\u0015*\u0005\ri\u0015\r\u001d\u0006\u0003M\r\u0002\"AI\u0016\n\u00051\u001a#aA%oiB!!E\f\f+\u0013\ty3E\u0001\u0004UkBdWM\r\u0005\tc\u0001\u0011\t\u0011)A\u0005A\u0005!Q.\u00199!\u0011\u0015\u0019\u0004\u0001\"\u00015\u0003\u0019a\u0014N\\5u}Q\u0011Qg\u000e\t\u0003m\u0001i\u0011A\u0001\u0005\u0006=I\u0002\r\u0001\t\u0005\u0006g\u0001!\t!\u000f\u000b\u0003kiBQa\u000f\u001dA\u0002q\n1\"\u001b8wK:$xN]5fgB\u0019Q(\u0012\f\u000f\u0005y\u001aeBA C\u001b\u0005\u0001%BA!\r\u0003\u0019a$o\\8u}%\tA%\u0003\u0002EG\u00059\u0001/Y2lC\u001e,\u0017B\u0001$H\u0005!IE/\u001a:bE2,'B\u0001#$\u0011\u0015\u0019\u0004\u0001\"\u0001J)\t)$\nC\u0003<\u0011\u0002\u00071\nE\u0002#\u0019ZI!!T\u0012\u0003\u0015q\u0012X\r]3bi\u0016$g\b\u0003\u0005<\u0001!\u0015\r\u0011\"\u0001P+\u0005\u0001\u0006cA)W-5\t!K\u0003\u0002T)\u0006I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003+\u000e\n!bY8mY\u0016\u001cG/[8o\u0013\t9&KA\u0002TKRD\u0001\"\u0017\u0001\t\u0002\u0003\u0006K\u0001U\u0001\rS:4XM\u001c;pe&,7\u000f\t\u0005\t7\u0002A)\u0019!C!9\u00061r-\u001a;J]Z,g\u000e^8ssN#\u0018mY6MS6LG/F\u0001+\u0011!q\u0006\u0001#A!B\u0013Q\u0013aF4fi&sg/\u001a8u_JL8\u000b^1dW2KW.\u001b;!\u0011!\u0001\u0007\u0001#b\u0001\n\u0003b\u0016\u0001E4fiNK'0Z%om\u0016tGo\u001c:z\u0011!\u0011\u0007\u0001#A!B\u0013Q\u0013!E4fiNK'0Z%om\u0016tGo\u001c:zA!)A\r\u0001C\u0005K\u0006\u0019!/\u001e8\u0016\u0005\u0019dGcA4voB\u0019!\u0005\u001b6\n\u0005%\u001c#AB(qi&|g\u000e\u0005\u0002lY2\u0001A!B7d\u0005\u0004q'!\u0001+\u0012\u0005=\u0014\bC\u0001\u0012q\u0013\t\t8EA\u0004O_RD\u0017N\\4\u0011\u0005\t\u001a\u0018B\u0001;$\u0005\r\te.\u001f\u0005\u0006m\u000e\u0004\rAK\u0001\u0005g2|G\u000fC\u0003yG\u0002\u0007\u00110A\u0001g!\u0015\u0011#P\u0006\u0016k\u0013\tY8EA\u0005Gk:\u001cG/[8oe!)Q\u0010\u0001C!}\u0006iA-Z2s'R\f7m[*ju\u0016$Ra`A\u0006\u0003\u001b\u0001B!!\u0001\u0002\b5\u0011\u00111\u0001\u0006\u0004\u0003\u000bI\u0012\u0001B5uK6LA!!\u0003\u0002\u0004\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006mr\u0004\rA\u000b\u0005\u0007\u0003\u001fa\b\u0019\u0001\u0016\u0002\u00079,X\u000eC\u0004\u0002\u0014\u0001!\t%!\u0006\u0002%%\u001c\u0018\n^3n-\u0006d\u0017\u000e\u001a$peNcw\u000e\u001e\u000b\u0007\u0003/\ti\"a\b\u0011\u0007\t\nI\"C\u0002\u0002\u001c\r\u0012qAQ8pY\u0016\fg\u000e\u0003\u0004w\u0003#\u0001\rA\u000b\u0005\b\u0003\u000b\t\t\u00021\u0001\u0000\u0011\u001d\t\u0019\u0003\u0001C!\u0003K\t\u0001d]3u\u0013:4XM\u001c;pef\u001cFn\u001c;D_:$XM\u001c;t)\u0019\t9#!\f\u00020A\u0019!%!\u000b\n\u0007\u0005-2E\u0001\u0003V]&$\bB\u0002<\u0002\"\u0001\u0007!\u0006C\u0004\u00022\u0005\u0005\u0002\u0019A@\u0002\u000bM$\u0018mY6\t\u000f\u0005U\u0002\u0001\"\u0011\u00028\u0005qq-\u001a;Ti\u0006\u001c7.\u00138TY>$HcA@\u0002:!1a/a\rA\u0002)Bq!!\u0010\u0001\t\u0003\ny$A\nsK6|g/Z*uC\u000e\\gI]8n'2|G\u000fF\u0002\u0000\u0003\u0003BaA^A\u001e\u0001\u0004Q\u0003bBA#\u0001\u0011\u0005\u0013qI\u0001\u0006G2,\u0017M\u001d\u000b\u0003\u0003OAq!a\u0013\u0001\t\u0003\ni%A\u0004jg\u0016k\u0007\u000f^=\u0015\u0005\u0005]\u0001bBA)\u0001\u0011\u0005\u0013qI\u0001\n[\u0006\u00148\u000eR5sifDq!!\u0016\u0001\t\u0003\n9&\u0001\bdY>\u001cX-\u00138wK:$xN]=\u0015\t\u0005\u001d\u0012\u0011\f\u0005\t\u00037\n\u0019\u00061\u0001\u0002^\u00051\u0001\u000f\\1zKJ\u0004B!a\u0018\u0002h5\u0011\u0011\u0011\r\u0006\u0005\u00037\n\u0019GC\u0002\u0002fe\ta!\u001a8uSRL\u0018\u0002BA5\u0003C\u0012A\"\u00128uSRL\b\u000b\\1zKJDq!!\u001c\u0001\t\u0003\ny'A\u0007pa\u0016t\u0017J\u001c<f]R|'/\u001f\u000b\u0005\u0003O\t\t\b\u0003\u0005\u0002\\\u0005-\u0004\u0019AA/\u0011\u001d\t)\b\u0001C!\u0003o\n\u0001#[:Vg\u0006\u0014G.\u001a\"z!2\f\u00170\u001a:\u0015\t\u0005]\u0011\u0011\u0010\u0005\t\u0003w\n\u0019\b1\u0001\u0002^\u0005\t\u0001\u000fC\u0004\u0002\u0000\u0001!\t%!!\u0002\u001b\u001d,GOR5fY\u0012\u001cu.\u001e8u)\u0005Q\u0003bBAC\u0001\u0011\u0005\u0013qQ\u0001\tO\u0016$h)[3mIR\u0019!&!#\t\u000f\u0005-\u00151\u0011a\u0001U\u0005\u0011\u0011\u000e\u001a\u0005\b\u0003\u001f\u0003A\u0011IAI\u0003!\u0019X\r\u001e$jK2$GCBA\u0014\u0003'\u000b)\nC\u0004\u0002\f\u00065\u0005\u0019\u0001\u0016\t\u000f\u0005]\u0015Q\u0012a\u0001U\u0005)a/\u00197vK\"9\u00111\u0014\u0001\u0005B\u0005u\u0015AD4fi\u0012K7\u000f\u001d7bs:\u000bW.\u001a\u000b\u0003\u0003?\u00032AIAQ\u0013\r\t\u0019k\t\u0002\u0005\u001dVdG\u000eC\u0004\u0002(\u0002!\t%!+\u0002\u000f\u001d,GOT1nKR\u0011\u00111\u0016\t\u0004\u001f\u00055\u0016bAAX!\t11\u000b\u001e:j]\u001eDq!a-\u0001\t\u0003\ni%A\u0007iCN\u001cUo\u001d;p[:\u000bW.\u001a")
public class MultipleInventoryAdapter implements IInventory
{
    private final Map<Object, Tuple2<IInventory, Object>> map;
    private Set<IInventory> inventories;
    private int getInventoryStackLimit;
    private int getSizeInventory;
    private volatile byte bitmap$0;
    
    private Set inventories$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.inventories = (Set<IInventory>)((TraversableOnce)this.map().values().map((Function1)new MultipleInventoryAdapter$$anonfun$inventories.MultipleInventoryAdapter$$anonfun$inventories$1(this), Iterable$.MODULE$.canBuildFrom())).toSet();
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.inventories;
        }
    }
    
    private int getInventoryStackLimit$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.getInventoryStackLimit = BoxesRunTime.unboxToInt(((TraversableOnce)this.inventories().map((Function1)new MultipleInventoryAdapter$$anonfun$getInventoryStackLimit.MultipleInventoryAdapter$$anonfun$getInventoryStackLimit$1(this), Set$.MODULE$.canBuildFrom())).min((Ordering)Ordering.Ordering$Int$.MODULE$));
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.getInventoryStackLimit;
        }
    }
    
    private int getSizeInventory$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.getSizeInventory = BoxesRunTime.unboxToInt(this.map().keySet().max((Ordering)Ordering.Ordering$Int$.MODULE$)) + 1;
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.getSizeInventory;
        }
    }
    
    public Map<Object, Tuple2<IInventory, Object>> map() {
        return this.map;
    }
    
    public Set<IInventory> inventories() {
        return (Set<IInventory>)(((byte)(this.bitmap$0 & 0x1) == 0) ? this.inventories$lzycompute() : this.inventories);
    }
    
    public int func_70297_j_() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.getInventoryStackLimit$lzycompute() : this.getInventoryStackLimit;
    }
    
    public int func_70302_i_() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.getSizeInventory$lzycompute() : this.getSizeInventory;
    }
    
    private <T> Option<T> run(final int slot, final Function2<IInventory, Object, T> f) {
        return (Option<T>)this.map().get((Object)BoxesRunTime.boxToInteger(slot)).map(f.tupled());
    }
    
    public ItemStack func_70298_a(final int slot, final int num) {
        return (ItemStack)this.run(slot, (scala.Function2<IInventory, Object, Object>)new MultipleInventoryAdapter$$anonfun$decrStackSize.MultipleInventoryAdapter$$anonfun$decrStackSize$1(this, num)).getOrElse((Function0)new MultipleInventoryAdapter$$anonfun$decrStackSize.MultipleInventoryAdapter$$anonfun$decrStackSize$2(this));
    }
    
    public boolean func_94041_b(final int slot, final ItemStack item) {
        return BoxesRunTime.unboxToBoolean(this.run(slot, (scala.Function2<IInventory, Object, Object>)new MultipleInventoryAdapter$$anonfun$isItemValidForSlot.MultipleInventoryAdapter$$anonfun$isItemValidForSlot$2(this, item)).getOrElse((Function0)new MultipleInventoryAdapter$$anonfun$isItemValidForSlot.MultipleInventoryAdapter$$anonfun$isItemValidForSlot$1(this)));
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.run(slot, (scala.Function2<IInventory, Object, Object>)new MultipleInventoryAdapter$$anonfun$setInventorySlotContents.MultipleInventoryAdapter$$anonfun$setInventorySlotContents$1(this, stack));
    }
    
    public ItemStack func_70301_a(final int slot) {
        return (ItemStack)this.run(slot, (scala.Function2<IInventory, Object, Object>)new MultipleInventoryAdapter$$anonfun$getStackInSlot.MultipleInventoryAdapter$$anonfun$getStackInSlot$1(this)).getOrElse((Function0)new MultipleInventoryAdapter$$anonfun$getStackInSlot.MultipleInventoryAdapter$$anonfun$getStackInSlot$2(this));
    }
    
    public ItemStack func_70304_b(final int slot) {
        return (ItemStack)this.run(slot, (scala.Function2<IInventory, Object, Object>)new MultipleInventoryAdapter$$anonfun$removeStackFromSlot.MultipleInventoryAdapter$$anonfun$removeStackFromSlot$1(this)).getOrElse((Function0)new MultipleInventoryAdapter$$anonfun$removeStackFromSlot.MultipleInventoryAdapter$$anonfun$removeStackFromSlot$2(this));
    }
    
    public void func_174888_l() {
        this.inventories().foreach((Function1)new MultipleInventoryAdapter$$anonfun$clear.MultipleInventoryAdapter$$anonfun$clear$1(this));
    }
    
    public boolean func_191420_l() {
        return this.inventories().forall((Function1)new MultipleInventoryAdapter$$anonfun$isEmpty.MultipleInventoryAdapter$$anonfun$isEmpty$1(this));
    }
    
    public void func_70296_d() {
        this.inventories().foreach((Function1)new MultipleInventoryAdapter$$anonfun$markDirty.MultipleInventoryAdapter$$anonfun$markDirty$1(this));
    }
    
    public void func_174886_c(final EntityPlayer player) {
        this.inventories().foreach((Function1)new MultipleInventoryAdapter$$anonfun$closeInventory.MultipleInventoryAdapter$$anonfun$closeInventory$1(this, player));
    }
    
    public void func_174889_b(final EntityPlayer player) {
        this.inventories().foreach((Function1)new MultipleInventoryAdapter$$anonfun$openInventory.MultipleInventoryAdapter$$anonfun$openInventory$1(this, player));
    }
    
    public boolean func_70300_a(final EntityPlayer p) {
        return this.inventories().exists((Function1)new MultipleInventoryAdapter$$anonfun$isUsableByPlayer.MultipleInventoryAdapter$$anonfun$isUsableByPlayer$1(this, p));
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public Null$ getDisplayName() {
        return null;
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public MultipleInventoryAdapter(final Map<Object, Tuple2<IInventory, Object>> map) {
        this.map = map;
    }
    
    public MultipleInventoryAdapter(final Iterable<IInventory> inventories) {
        this((Map<Object, Tuple2<IInventory, Object>>)((TraversableOnce)((TraversableLike)((IterableLike)inventories.flatMap((Function1)new MultipleInventoryAdapter$$anonfun$$lessinit$greater.MultipleInventoryAdapter$$anonfun$$lessinit$greater$1(), Iterable$.MODULE$.canBuildFrom())).zipWithIndex(Iterable$.MODULE$.canBuildFrom())).map((Function1)new MultipleInventoryAdapter$$anonfun$$lessinit$greater.MultipleInventoryAdapter$$anonfun$$lessinit$greater$2(), Iterable$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms()));
    }
    
    public MultipleInventoryAdapter(final Seq<IInventory> inventories) {
        this((Map<Object, Tuple2<IInventory, Object>>)((TraversableOnce)((TraversableLike)((IterableLike)inventories.flatMap((Function1)new MultipleInventoryAdapter$$anonfun$$lessinit$greater.MultipleInventoryAdapter$$anonfun$$lessinit$greater$3(), Seq$.MODULE$.canBuildFrom())).zipWithIndex(Seq$.MODULE$.canBuildFrom())).map((Function1)new MultipleInventoryAdapter$$anonfun$$lessinit$greater.MultipleInventoryAdapter$$anonfun$$lessinit$greater$4(), Seq$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms()));
    }
}
