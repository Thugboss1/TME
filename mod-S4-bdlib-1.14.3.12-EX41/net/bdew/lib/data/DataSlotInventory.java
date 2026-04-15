// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import net.bdew.lib.data.base.UpdateKind$;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import scala.collection.mutable.IndexedSeqView$;
import scala.Predef$;
import scala.collection.TraversableViewLike;
import scala.collection.IterableLike;
import net.minecraft.nbt.NBTTagList;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.bdew.lib.tile.inventory.BaseInventory$class;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.tile.inventory.BaseInventory;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\u0005Eg\u0001B\u0001\u0003\u0001.\u0011\u0011\u0003R1uCNcw\u000e^%om\u0016tGo\u001c:z\u0015\t\u0019A!\u0001\u0003eCR\f'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0004\u0001\u0019IA\u0002e\t\t\u0003\u001bAi\u0011A\u0004\u0006\u0002\u001f\u0005)1oY1mC&\u0011\u0011C\u0004\u0002\u0007\u0003:L(+\u001a4\u0011\u0005M1R\"\u0001\u000b\u000b\u0005U\u0011\u0011\u0001\u00022bg\u0016L!a\u0006\u000b\u0003\u0011\u0011\u000bG/Y*m_R\u0004\"!\u0007\u0010\u000e\u0003iQ!a\u0007\u000f\u0002\u0013%tg/\u001a8u_JL(BA\u000f\u0005\u0003\u0011!\u0018\u000e\\3\n\u0005}Q\"!\u0004\"bg\u0016LeN^3oi>\u0014\u0018\u0010\u0005\u0002\u000eC%\u0011!E\u0004\u0002\b!J|G-^2u!\tiA%\u0003\u0002&\u001d\ta1+\u001a:jC2L'0\u00192mK\"Aq\u0005\u0001BK\u0002\u0013\u0005\u0001&\u0001\u0003oC6,W#A\u0015\u0011\u0005)jcBA\u0007,\u0013\tac\"\u0001\u0004Qe\u0016$WMZ\u0005\u0003]=\u0012aa\u0015;sS:<'B\u0001\u0017\u000f\u0011!\t\u0004A!E!\u0002\u0013I\u0013!\u00028b[\u0016\u0004\u0003\u0002C\u001a\u0001\u0005+\u0007I\u0011\u0001\u001b\u0002\rA\f'/\u001a8u+\u0005)\u0004CA\n7\u0013\t9DCA\tECR\f7\u000b\\8u\u0007>tG/Y5oKJD\u0001\"\u000f\u0001\u0003\u0012\u0003\u0006I!N\u0001\ba\u0006\u0014XM\u001c;!\u0011!Y\u0004A!f\u0001\n\u0003a\u0014\u0001B:ju\u0016,\u0012!\u0010\t\u0003\u001byJ!a\u0010\b\u0003\u0007%sG\u000f\u0003\u0005B\u0001\tE\t\u0015!\u0003>\u0003\u0015\u0019\u0018N_3!\u0011\u0015\u0019\u0005\u0001\"\u0001E\u0003\u0019a\u0014N\\5u}Q!Qi\u0012%J!\t1\u0005!D\u0001\u0003\u0011\u00159#\t1\u0001*\u0011\u0015\u0019$\t1\u00016\u0011\u0015Y$\t1\u0001>\u0011\u0015Y\u0005\u0001\"\u0011M\u0003A9W\r^*ju\u0016LeN^3oi>\u0014\u0018\u0010F\u0001>\u0011\u0015q\u0005\u0001\"\u0011P\u0003%i\u0017M]6ESJ$\u0018\u0010F\u0001Q!\ti\u0011+\u0003\u0002S\u001d\t!QK\\5u\u0011\u0015!\u0006\u0001\"\u0011V\u0003\u0011aw.\u00193\u0015\u0007A3\u0006\rC\u0003X'\u0002\u0007\u0001,A\u0001u!\tIf,D\u0001[\u0015\tYF,A\u0002oERT!!\u0018\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA0[\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012DQ!Y*A\u0002\t\fAa[5oIB\u00111M\u001a\b\u0003'\u0011L!!\u001a\u000b\u0002\u0015U\u0003H-\u0019;f\u0017&tG-\u0003\u0002hQ\n)a+\u00197vK&\u0011\u0011N\u0004\u0002\f\u000b:,X.\u001a:bi&|g\u000eC\u0003l\u0001\u0011\u0005C.\u0001\u0003tCZ,Gc\u0001)n]\")qK\u001ba\u00011\")\u0011M\u001ba\u0001E\")\u0001\u000f\u0001C!c\u0006\u0001\u0012n]+tC\ndWMQ=QY\u0006LXM\u001d\u000b\u0003eV\u0004\"!D:\n\u0005Qt!a\u0002\"p_2,\u0017M\u001c\u0005\u0006m>\u0004\ra^\u0001\u0007a2\f\u00170\u001a:\u0011\u0005adX\"A=\u000b\u0005YT(BA>]\u0003\u0019)g\u000e^5us&\u0011Q0\u001f\u0002\r\u000b:$\u0018\u000e^=QY\u0006LXM\u001d\u0005\t\u007f\u0002\t\t\u0011\"\u0001\u0002\u0002\u0005!1m\u001c9z)\u001d)\u00151AA\u0003\u0003\u000fAqa\n@\u0011\u0002\u0003\u0007\u0011\u0006C\u00044}B\u0005\t\u0019A\u001b\t\u000fmr\b\u0013!a\u0001{!I\u00111\u0002\u0001\u0012\u0002\u0013\u0005\u0011QB\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\t\tyAK\u0002*\u0003#Y#!a\u0005\u0011\t\u0005U\u0011qD\u0007\u0003\u0003/QA!!\u0007\u0002\u001c\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0004\u0003;q\u0011AC1o]>$\u0018\r^5p]&!\u0011\u0011EA\f\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\n\u0003K\u0001\u0011\u0013!C\u0001\u0003O\tabY8qs\u0012\"WMZ1vYR$#'\u0006\u0002\u0002*)\u001aQ'!\u0005\t\u0013\u00055\u0002!%A\u0005\u0002\u0005=\u0012AD2paf$C-\u001a4bk2$HeM\u000b\u0003\u0003cQ3!PA\t\u0011%\t)\u0004AA\u0001\n\u0003\n9$A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0003\u0003s\u0001B!a\u000f\u0002F5\u0011\u0011Q\b\u0006\u0005\u0003\u007f\t\t%\u0001\u0003mC:<'BAA\"\u0003\u0011Q\u0017M^1\n\u00079\ni\u0004\u0003\u0005\u0002J\u0001\t\t\u0011\"\u0001=\u00031\u0001(o\u001c3vGR\f%/\u001b;z\u0011%\ti\u0005AA\u0001\n\u0003\ty%\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\t\u0005E\u0013q\u000b\t\u0004\u001b\u0005M\u0013bAA+\u001d\t\u0019\u0011I\\=\t\u0013\u0005e\u00131JA\u0001\u0002\u0004i\u0014a\u0001=%c!I\u0011Q\f\u0001\u0002\u0002\u0013\u0005\u0013qL\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0011\u0011\r\t\u0007\u0003G\nI'!\u0015\u000e\u0005\u0005\u0015$bAA4\u001d\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\u0005-\u0014Q\r\u0002\t\u0013R,'/\u0019;pe\"I\u0011q\u000e\u0001\u0002\u0002\u0013\u0005\u0011\u0011O\u0001\tG\u0006tW)];bYR\u0019!/a\u001d\t\u0015\u0005e\u0013QNA\u0001\u0002\u0004\t\t\u0006\u0003\u0005\u0002x\u0001\t\t\u0011\"\u0011M\u0003!A\u0017m\u001d5D_\u0012,\u0007\"CA>\u0001\u0005\u0005I\u0011IA?\u0003!!xn\u0015;sS:<GCAA\u001d\u0011%\t\t\tAA\u0001\n\u0003\n\u0019)\u0001\u0004fcV\fGn\u001d\u000b\u0004e\u0006\u0015\u0005BCA-\u0003\u007f\n\t\u00111\u0001\u0002R\u001dI\u0011\u0011\u0012\u0002\u0002\u0002#\u0005\u00111R\u0001\u0012\t\u0006$\u0018m\u00157pi&sg/\u001a8u_JL\bc\u0001$\u0002\u000e\u001aA\u0011AAA\u0001\u0012\u0003\tyiE\u0003\u0002\u000e\u0006E5\u0005\u0005\u0005\u0002\u0014\u0006e\u0015&N\u001fF\u001b\t\t)JC\u0002\u0002\u0018:\tqA];oi&lW-\u0003\u0003\u0002\u001c\u0006U%!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8og!91)!$\u0005\u0002\u0005}ECAAF\u0011)\tY(!$\u0002\u0002\u0013\u0015\u0013Q\u0010\u0005\u000b\u0003K\u000bi)!A\u0005\u0002\u0006\u001d\u0016!B1qa2LHcB#\u0002*\u0006-\u0016Q\u0016\u0005\u0007O\u0005\r\u0006\u0019A\u0015\t\rM\n\u0019\u000b1\u00016\u0011\u0019Y\u00141\u0015a\u0001{!Q\u0011\u0011WAG\u0003\u0003%\t)a-\u0002\u000fUt\u0017\r\u001d9msR!\u0011QWAa!\u0015i\u0011qWA^\u0013\r\tIL\u0004\u0002\u0007\u001fB$\u0018n\u001c8\u0011\r5\ti,K\u001b>\u0013\r\tyL\u0004\u0002\u0007)V\u0004H.Z\u001a\t\u0013\u0005\r\u0017qVA\u0001\u0002\u0004)\u0015a\u0001=%a!Q\u0011qYAG\u0003\u0003%I!!3\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003\u0017\u0004B!a\u000f\u0002N&!\u0011qZA\u001f\u0005\u0019y%M[3di\u0002")
public class DataSlotInventory implements DataSlot, BaseInventory, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    private final int size;
    private ItemStack[] inv;
    private Set<Enumeration.Value> updateKind;
    
    public static Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotInventory x$0) {
        return DataSlotInventory$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotInventory apply(final String name, final DataSlotContainer parent, final int size) {
        return DataSlotInventory$.MODULE$.apply(name, parent, size);
    }
    
    public static Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotInventory> tupled() {
        return (Function1<Tuple3<String, DataSlotContainer, Object>, DataSlotInventory>)DataSlotInventory$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotInventory>>> curried() {
        return (Function1<String, Function1<DataSlotContainer, Function1<Object, DataSlotInventory>>>)DataSlotInventory$.MODULE$.curried();
    }
    
    @Override
    public ItemStack[] inv() {
        return this.inv;
    }
    
    @Override
    public void inv_$eq(final ItemStack[] x$1) {
        this.inv = x$1;
    }
    
    @Override
    public int func_70297_j_() {
        return BaseInventory$class.getInventoryStackLimit(this);
    }
    
    @Override
    public boolean func_145818_k_() {
        return BaseInventory$class.hasCustomName(this);
    }
    
    @Override
    public ITextComponent func_145748_c_() {
        return BaseInventory$class.getDisplayName(this);
    }
    
    @Override
    public String func_70005_c_() {
        return BaseInventory$class.getName(this);
    }
    
    @Override
    public void func_174886_c(final EntityPlayer player) {
        BaseInventory$class.closeInventory(this, player);
    }
    
    @Override
    public void func_174889_b(final EntityPlayer player) {
        BaseInventory$class.openInventory(this, player);
    }
    
    @Override
    public boolean func_191420_l() {
        return BaseInventory$class.isEmpty(this);
    }
    
    @Override
    public ItemStack func_70301_a(final int i) {
        return BaseInventory$class.getStackInSlot(this, i);
    }
    
    @Override
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return BaseInventory$class.isItemValidForSlot(this, slot, stack);
    }
    
    @Override
    public void func_70299_a(final int slot, final ItemStack stack) {
        BaseInventory$class.setInventorySlotContents(this, slot, stack);
    }
    
    @Override
    public ItemStack func_70304_b(final int slot) {
        return BaseInventory$class.removeStackFromSlot(this, slot);
    }
    
    @Override
    public ItemStack func_70298_a(final int slot, final int n) {
        return BaseInventory$class.decrStackSize(this, slot, n);
    }
    
    @Override
    public void func_174888_l() {
        BaseInventory$class.clear(this);
    }
    
    @Override
    public int func_174890_g() {
        return BaseInventory$class.getFieldCount(this);
    }
    
    @Override
    public int func_174887_a_(final int id) {
        return BaseInventory$class.getField(this, id);
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
        BaseInventory$class.setField(this, id, value);
    }
    
    @Override
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    @Override
    public void updateKind_$eq(final Set<Enumeration.Value> x$1) {
        this.updateKind = x$1;
    }
    
    @Override
    public <T> T execWithChangeNotify(final Function0<T> f) {
        return (T)DataSlot$class.execWithChangeNotify(this, f);
    }
    
    @Override
    public <T> T execWithChangeNotifyConditional(final Function0<T> f, final Function1<T, Object> condition) {
        return (T)DataSlot$class.execWithChangeNotifyConditional(this, f, condition);
    }
    
    @Override
    public DataSlot setUpdate(final Seq<Enumeration.Value> vals) {
        return DataSlot$class.setUpdate(this, vals);
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public int size() {
        return this.size;
    }
    
    public int func_70302_i_() {
        return this.size();
    }
    
    public void func_70296_d() {
        this.parent().dataSlotChanged(this);
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        this.inv_$eq((ItemStack[])Array$.MODULE$.fill(this.func_70302_i_(), (Function0)new DataSlotInventory$$anonfun$load.DataSlotInventory$$anonfun$load$1(this), ClassTag$.MODULE$.apply((Class)ItemStack.class)));
        RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(t), this.name(), Type$.MODULE$.TCompound()).foreach((Function1)new DataSlotInventory$$anonfun$load.DataSlotInventory$$anonfun$load$2(this));
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        final NBTTagList itemList = new NBTTagList();
        ((IterableLike)((TraversableViewLike)Predef$.MODULE$.refArrayOps((Object[])this.inv()).view().zipWithIndex(IndexedSeqView$.MODULE$.arrCanBuildFrom())).withFilter((Function1)new DataSlotInventory$$anonfun$save.DataSlotInventory$$anonfun$save$1(this)).withFilter((Function1)new DataSlotInventory$$anonfun$save.DataSlotInventory$$anonfun$save$2(this))).foreach((Function1)new DataSlotInventory$$anonfun$save.DataSlotInventory$$anonfun$save$3(this, itemList));
        t.func_74782_a(this.name(), (NBTBase)itemList);
    }
    
    @Override
    public boolean func_70300_a(final EntityPlayer player) {
        return this.parent().isEntityInRange((Entity)player, 64.0);
    }
    
    public DataSlotInventory copy(final String name, final DataSlotContainer parent, final int size) {
        return new DataSlotInventory(name, parent, size);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public int copy$default$3() {
        return this.size();
    }
    
    public String productPrefix() {
        return "DataSlotInventory";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.size());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotInventory;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.size()), 3);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotInventory) {
                final DataSlotInventory dataSlotInventory = (DataSlotInventory)x$1;
                final String name = this.name();
                final String name2 = dataSlotInventory.name();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0120;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = dataSlotInventory.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0120;
                        }
                        if (this.size() == dataSlotInventory.size() && dataSlotInventory.canEqual(this)) {
                            b = true;
                            break Label_0121;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public DataSlotInventory(final String name, final DataSlotContainer parent, final int size) {
        this.name = name;
        this.parent = parent;
        this.size = size;
        DataSlot$class.$init$(this);
        BaseInventory$class.$init$(this);
        Product$class.$init$((Product)this);
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
    }
}
