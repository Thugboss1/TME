// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Product$class;
import net.minecraft.util.text.ITextComponent;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.Null$;
import net.bdew.lib.data.base.DataSlot;
import net.minecraft.entity.player.EntityPlayer;
import scala.Function0;
import net.minecraft.item.ItemStack;
import scala.None$;
import scala.runtime.BoxesRunTime;
import scala.Some;
import scala.Tuple2;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.minecraft.inventory.IInventory;

@ScalaSignature(bytes = "\u0006\u0001\u00055h\u0001B\u0001\u0003\u0001.\u0011qCU3t_V\u00148-Z%om\u0016tGo\u001c:z\u001fV$\b/\u001e;\u000b\u0005\r!\u0011\u0001\u0003:fg>,(oY3\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\u0015\u0001A\u0002\u0006\u000f#!\ti!#D\u0001\u000f\u0015\ty\u0001#\u0001\u0003mC:<'\"A\t\u0002\t)\fg/Y\u0005\u0003'9\u0011aa\u00142kK\u000e$\bCA\u000b\u001b\u001b\u00051\"BA\f\u0019\u0003%IgN^3oi>\u0014\u0018P\u0003\u0002\u001a\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u00037Y\u0011!\"S%om\u0016tGo\u001c:z!\ti\u0002%D\u0001\u001f\u0015\u0005y\u0012!B:dC2\f\u0017BA\u0011\u001f\u0005\u001d\u0001&o\u001c3vGR\u0004\"!H\u0012\n\u0005\u0011r\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u0014\u0001\u0005+\u0007I\u0011A\u0014\u0002\u0007I,7/F\u0001)!\tI#&D\u0001\u0003\u0013\tY#A\u0001\tECR\f7\u000b\\8u%\u0016\u001cx.\u001e:dK\"AQ\u0006\u0001B\tB\u0003%\u0001&\u0001\u0003sKN\u0004\u0003\"B\u0018\u0001\t\u0003\u0001\u0014A\u0002\u001fj]&$h\b\u0006\u00022eA\u0011\u0011\u0006\u0001\u0005\u0006M9\u0002\r\u0001\u000b\u0005\u0006i\u0001!\t%N\u0001\u0011O\u0016$8+\u001b>f\u0013:4XM\u001c;pef$\u0012A\u000e\t\u0003;]J!\u0001\u000f\u0010\u0003\u0007%sG\u000fC\u0003;\u0001\u0011\u0005S'\u0001\fhKRLeN^3oi>\u0014\u0018p\u0015;bG.d\u0015.\\5u\u0011\u0015a\u0004\u0001\"\u0001>\u0003-9W\r\u001e*fg>,(oY3\u0016\u0003y\u00022!H B\u0013\t\u0001eD\u0001\u0004PaRLwN\u001c\t\u0005;\t#u)\u0003\u0002D=\t1A+\u001e9mKJ\u0002\"!K#\n\u0005\u0019\u0013!\u0001D%uK6\u0014Vm]8ve\u000e,\u0007CA\u000fI\u0013\tIeD\u0001\u0004E_V\u0014G.\u001a\u0005\u0006\u0017\u0002!\t\u0005T\u0001\u000fO\u0016$8\u000b^1dW&s7\u000b\\8u)\ti5\u000b\u0005\u0002O#6\tqJ\u0003\u0002Q1\u0005!\u0011\u000e^3n\u0013\t\u0011vJA\u0005Ji\u0016l7\u000b^1dW\")AK\u0013a\u0001m\u0005!1\u000f\\8u\u0011\u00151\u0006\u0001\"\u0011X\u0003II7/\u0013;f[Z\u000bG.\u001b3G_J\u001cFn\u001c;\u0015\u0007a[F\f\u0005\u0002\u001e3&\u0011!L\b\u0002\b\u0005>|G.Z1o\u0011\u0015!V\u000b1\u00017\u0011\u0015iV\u000b1\u0001N\u0003\u0015\u0019H/Y2l\u0011\u0015y\u0006\u0001\"\u0011a\u00035!Wm\u0019:Ti\u0006\u001c7nU5{KR\u0019Q*\u00192\t\u000bQs\u0006\u0019\u0001\u001c\t\u000b\rt\u0006\u0019\u0001\u001c\u0002\u0007\u0005lG\u000fC\u0003f\u0001\u0011\u0005c-\u0001\rtKRLeN^3oi>\u0014\u0018p\u00157pi\u000e{g\u000e^3oiN$2a\u001a6l!\ti\u0002.\u0003\u0002j=\t!QK\\5u\u0011\u0015!F\r1\u00017\u0011\u0015iF\r1\u0001N\u0011\u0015i\u0007\u0001\"\u0011o\u0003M\u0011X-\\8wKN#\u0018mY6Ge>l7\u000b\\8u)\tiu\u000eC\u0003UY\u0002\u0007a\u0007C\u0003r\u0001\u0011\u0005#/A\u0003dY\u0016\f'\u000fF\u0001h\u0011\u0015!\b\u0001\"\u0011v\u0003\u001dI7/R7qif$\u0012\u0001\u0017\u0005\u0006o\u0002!\t\u0005_\u0001\u000fG2|7/Z%om\u0016tGo\u001c:z)\t9\u0017\u0010C\u0003{m\u0002\u000710\u0001\u0004qY\u0006LXM\u001d\t\u0004y\u0006\u0005Q\"A?\u000b\u0005it(BA@\u0019\u0003\u0019)g\u000e^5us&\u0019\u00111A?\u0003\u0019\u0015sG/\u001b;z!2\f\u00170\u001a:\t\u000f\u0005\u001d\u0001\u0001\"\u0011\u0002\n\u0005iq\u000e]3o\u0013:4XM\u001c;pef$2aZA\u0006\u0011\u0019Q\u0018Q\u0001a\u0001w\"9\u0011q\u0002\u0001\u0005B\u0005E\u0011\u0001E5t+N\f'\r\\3CsBc\u0017-_3s)\rA\u00161\u0003\u0005\u0007u\u00065\u0001\u0019A>\t\r\u0005]\u0001\u0001\"\u0011s\u0003%i\u0017M]6ESJ$\u0018\u0010\u0003\u0004\u0002\u001c\u0001!\t%N\u0001\u000eO\u0016$h)[3mI\u000e{WO\u001c;\t\u000f\u0005}\u0001\u0001\"\u0011\u0002\"\u0005Aq-\u001a;GS\u0016dG\rF\u00027\u0003GAq!!\n\u0002\u001e\u0001\u0007a'\u0001\u0002jI\"9\u0011\u0011\u0006\u0001\u0005B\u0005-\u0012\u0001C:fi\u001aKW\r\u001c3\u0015\u000b\u001d\fi#a\f\t\u000f\u0005\u0015\u0012q\u0005a\u0001m!9\u0011\u0011GA\u0014\u0001\u00041\u0014!\u0002<bYV,\u0007BBA\u001b\u0001\u0011\u0005S/A\u0007iCN\u001cUo\u001d;p[:\u000bW.\u001a\u0005\b\u0003s\u0001A\u0011IA\u001e\u000399W\r\u001e#jgBd\u0017-\u001f(b[\u0016$\"!!\u0010\u0011\u0007u\ty$C\u0002\u0002By\u0011AAT;mY\"9\u0011Q\t\u0001\u0005B\u0005\u001d\u0013aB4fi:\u000bW.\u001a\u000b\u0003\u0003\u0013\u00022!DA&\u0013\r\tiE\u0004\u0002\u0007'R\u0014\u0018N\\4\t\u0013\u0005E\u0003!!A\u0005\u0002\u0005M\u0013\u0001B2paf$2!MA+\u0011!1\u0013q\nI\u0001\u0002\u0004A\u0003\"CA-\u0001E\u0005I\u0011AA.\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\"!!\u0018+\u0007!\nyf\u000b\u0002\u0002bA!\u00111MA7\u001b\t\t)G\u0003\u0003\u0002h\u0005%\u0014!C;oG\",7m[3e\u0015\r\tYGH\u0001\u000bC:tw\u000e^1uS>t\u0017\u0002BA8\u0003K\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011%\t\u0019\bAA\u0001\n\u0003\n)(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0003\u0003\u0013B\u0011\"!\u001f\u0001\u0003\u0003%\t!a\u001f\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003YB\u0011\"a \u0001\u0003\u0003%\t!!!\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR!\u00111QAE!\ri\u0012QQ\u0005\u0004\u0003\u000fs\"aA!os\"I\u00111RA?\u0003\u0003\u0005\rAN\u0001\u0004q\u0012\n\u0004\"CAH\u0001\u0005\u0005I\u0011IAI\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAAJ!\u0019\t)*a'\u0002\u00046\u0011\u0011q\u0013\u0006\u0004\u00033s\u0012AC2pY2,7\r^5p]&!\u0011QTAL\u0005!IE/\u001a:bi>\u0014\b\"CAQ\u0001\u0005\u0005I\u0011AAR\u0003!\u0019\u0017M\\#rk\u0006dGc\u0001-\u0002&\"Q\u00111RAP\u0003\u0003\u0005\r!a!\t\u0011\u0005%\u0006!!A\u0005BU\n\u0001\u0002[1tQ\u000e{G-\u001a\u0005\n\u0003[\u0003\u0011\u0011!C!\u0003\u000f\n\u0001\u0002^8TiJLgn\u001a\u0005\n\u0003c\u0003\u0011\u0011!C!\u0003g\u000ba!Z9vC2\u001cHc\u0001-\u00026\"Q\u00111RAX\u0003\u0003\u0005\r!a!\b\u0013\u0005e&!!A\t\u0002\u0005m\u0016a\u0006*fg>,(oY3J]Z,g\u000e^8ss>+H\u000f];u!\rI\u0013Q\u0018\u0004\t\u0003\t\t\t\u0011#\u0001\u0002@N)\u0011QXAaEA1\u00111YAeQEj!!!2\u000b\u0007\u0005\u001dg$A\u0004sk:$\u0018.\\3\n\t\u0005-\u0017Q\u0019\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004bB\u0018\u0002>\u0012\u0005\u0011q\u001a\u000b\u0003\u0003wC!\"!,\u0002>\u0006\u0005IQIA$\u0011)\t).!0\u0002\u0002\u0013\u0005\u0015q[\u0001\u0006CB\u0004H.\u001f\u000b\u0004c\u0005e\u0007B\u0002\u0014\u0002T\u0002\u0007\u0001\u0006\u0003\u0006\u0002^\u0006u\u0016\u0011!CA\u0003?\fq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002b\u0006\r\bcA\u000f@Q!I\u0011Q]An\u0003\u0003\u0005\r!M\u0001\u0004q\u0012\u0002\u0004BCAu\u0003{\u000b\t\u0011\"\u0003\u0002l\u0006Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\u0005a\u0001")
public class ResourceInventoryOutput implements IInventory, Product, Serializable
{
    private final DataSlotResource res;
    
    public static Option<DataSlotResource> unapply(final ResourceInventoryOutput x$0) {
        return ResourceInventoryOutput$.MODULE$.unapply(x$0);
    }
    
    public static ResourceInventoryOutput apply(final DataSlotResource res) {
        return ResourceInventoryOutput$.MODULE$.apply(res);
    }
    
    public static <A> Function1<DataSlotResource, A> andThen(final Function1<ResourceInventoryOutput, A> function1) {
        return (Function1<DataSlotResource, A>)ResourceInventoryOutput$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ResourceInventoryOutput> compose(final Function1<A, DataSlotResource> function1) {
        return (Function1<A, ResourceInventoryOutput>)ResourceInventoryOutput$.MODULE$.compose((Function1)function1);
    }
    
    public DataSlotResource res() {
        return this.res;
    }
    
    public int func_70302_i_() {
        return 1;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public Option<Tuple2<ItemResource, Object>> getResource() {
        final Option<Resource> resource = this.res().resource();
        if (resource instanceof Some) {
            final Resource resource2 = (Resource)((Some)resource).x();
            if (resource2 != null) {
                final ResourceKind kind = resource2.kind();
                final double amount = resource2.amount();
                if (kind instanceof ItemResource) {
                    final Object module$ = new Some((Object)new Tuple2((Object)kind, (Object)BoxesRunTime.boxToDouble(amount)));
                    return (Option<Tuple2<ItemResource, Object>>)module$;
                }
            }
        }
        final Object module$ = None$.MODULE$;
        return (Option<Tuple2<ItemResource, Object>>)module$;
    }
    
    public ItemStack func_70301_a(final int slot) {
        return (ItemStack)((slot == 0) ? this.getResource().map((Function1)new ResourceInventoryOutput$$anonfun$getStackInSlot.ResourceInventoryOutput$$anonfun$getStackInSlot$1(this)).getOrElse((Function0)new ResourceInventoryOutput$$anonfun$getStackInSlot.ResourceInventoryOutput$$anonfun$getStackInSlot$2(this)) : ItemStack.field_190927_a);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return slot == 0;
    }
    
    public ItemStack func_70298_a(final int slot, final int amt) {
        return (ItemStack)((slot == 0) ? this.getResource().withFilter((Function1)new ResourceInventoryOutput$$anonfun$decrStackSize.ResourceInventoryOutput$$anonfun$decrStackSize$1(this)).flatMap((Function1)new ResourceInventoryOutput$$anonfun$decrStackSize.ResourceInventoryOutput$$anonfun$decrStackSize$2(this, amt)).getOrElse((Function0)new ResourceInventoryOutput$$anonfun$decrStackSize.ResourceInventoryOutput$$anonfun$decrStackSize$3(this)) : ItemStack.field_190927_a);
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (slot == 0) {
            if (stack.func_190926_b()) {
                this.func_70298_a(0, Integer.MAX_VALUE);
            }
            else {
                final Resource stackRes = Resource$.MODULE$.from(stack);
                this.getResource().withFilter((Function1)new ResourceInventoryOutput$$anonfun$setInventorySlotContents.ResourceInventoryOutput$$anonfun$setInventorySlotContents$1(this)).withFilter((Function1)new ResourceInventoryOutput$$anonfun$setInventorySlotContents.ResourceInventoryOutput$$anonfun$setInventorySlotContents$2(this, stackRes)).foreach((Function1)new ResourceInventoryOutput$$anonfun$setInventorySlotContents.ResourceInventoryOutput$$anonfun$setInventorySlotContents$3(this, stackRes));
            }
        }
    }
    
    public ItemStack func_70304_b(final int slot) {
        final ItemStack stack = this.func_70301_a(slot);
        this.func_70299_a(slot, ItemStack.field_190927_a);
        return stack;
    }
    
    public void func_174888_l() {
        this.res().resource_$eq((Option<Resource>)None$.MODULE$);
        this.func_70296_d();
    }
    
    public boolean func_191420_l() {
        return this.res().resource().isEmpty();
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_70296_d() {
        this.res().parent().dataSlotChanged(this.res());
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public Null$ getDisplayName() {
        return null;
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public ResourceInventoryOutput copy(final DataSlotResource res) {
        return new ResourceInventoryOutput(res);
    }
    
    public DataSlotResource copy$default$1() {
        return this.res();
    }
    
    public String productPrefix() {
        return "ResourceInventoryOutput";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return this.res();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof ResourceInventoryOutput;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ResourceInventoryOutput) {
                final ResourceInventoryOutput resourceInventoryOutput = (ResourceInventoryOutput)x$1;
                final DataSlotResource res = this.res();
                final DataSlotResource res2 = resourceInventoryOutput.res();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (res == null) {
                            if (res2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!res.equals(res2)) {
                            break Label_0076;
                        }
                        if (resourceInventoryOutput.canEqual(this)) {
                            b = true;
                            break Label_0077;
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
    
    public ResourceInventoryOutput(final DataSlotResource res) {
        this.res = res;
        Product$class.$init$((Product)this);
    }
}
