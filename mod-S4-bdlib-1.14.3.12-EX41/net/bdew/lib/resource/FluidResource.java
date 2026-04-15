// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Product$class;
import net.bdew.lib.gui.Texture;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.StringOps;
import scala.collection.Seq;
import net.bdew.lib.DecFormat$;
import scala.Predef$;
import net.bdew.lib.Misc$;
import net.minecraftforge.fluids.FluidStack;
import net.bdew.lib.gui.Color$;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.Texture$;
import net.bdew.lib.gui.Sprite;
import scala.Function1;
import scala.Option;
import net.minecraftforge.fluids.Fluid;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005}d\u0001B\u0001\u0003\u0001.\u0011QB\u00127vS\u0012\u0014Vm]8ve\u000e,'BA\u0002\u0005\u0003!\u0011Xm]8ve\u000e,'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0003\u0001\u0019I1\u0012\u0004\u0005\u0002\u000e!5\taBC\u0001\u0010\u0003\u0015\u00198-\u00197b\u0013\t\tbB\u0001\u0004B]f\u0014VM\u001a\t\u0003'Qi\u0011AA\u0005\u0003+\t\u0011ABU3t_V\u00148-Z&j]\u0012\u0004\"!D\f\n\u0005aq!a\u0002)s_\u0012,8\r\u001e\t\u0003\u001biI!a\u0007\b\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011u\u0001!Q3A\u0005\u0002y\tQA\u001a7vS\u0012,\u0012a\b\t\u0003A\u0015j\u0011!\t\u0006\u0003E\r\naA\u001a7vS\u0012\u001c(B\u0001\u0013\t\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!AJ\u0011\u0003\u000b\u0019cW/\u001b3\t\u0011!\u0002!\u0011#Q\u0001\n}\taA\u001a7vS\u0012\u0004\u0003\"\u0002\u0016\u0001\t\u0003Y\u0013A\u0002\u001fj]&$h\b\u0006\u0002-[A\u00111\u0003\u0001\u0005\u0006;%\u0002\ra\b\u0005\u0006_\u0001!\t\u0005M\u0001\u000bO\u0016$H+\u001a=ukJ,W#A\u0019\u0011\u0005I*T\"A\u001a\u000b\u0005Q\"\u0011aA4vS&\u0011ag\r\u0002\u0007'B\u0014\u0018\u000e^3\t\u000ba\u0002A\u0011I\u001d\u0002\u0011\u001d,GoQ8m_J,\u0012A\u000f\t\u0003emJ!\u0001P\u001a\u0003\u000b\r{Gn\u001c:\t\u000by\u0002A\u0011I \u0002!\u001d,G\u000fT8dC2L'0\u001a3OC6,W#\u0001!\u0011\u0005\u00053U\"\u0001\"\u000b\u0005\r#\u0015\u0001\u00027b]\u001eT\u0011!R\u0001\u0005U\u00064\u0018-\u0003\u0002H\u0005\n11\u000b\u001e:j]\u001eDQ!\u0013\u0001\u0005B}\n!cZ3u+:dwnY1mSj,GMT1nK\")1\n\u0001C!\u0019\u0006\u0011r-\u001a;G_Jl\u0017\r\u001e;fIN#(/\u001b8h)\ri5\u000b\u0017\t\u0003\u001dFs!!D(\n\u0005As\u0011A\u0002)sK\u0012,g-\u0003\u0002H%*\u0011\u0001K\u0004\u0005\u0006)*\u0003\r!V\u0001\u0007C6|WO\u001c;\u0011\u000551\u0016BA,\u000f\u0005\u0019!u.\u001e2mK\")\u0011L\u0013a\u0001+\u0006A1-\u00199bG&$\u0018\u0010C\u0003\\\u0001\u0011\u0005C,\u0001\ndCB\f7-\u001b;z\u001bVdG/\u001b9mS\u0016\u0014X#A+\t\u000by\u0003A\u0011I0\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u0014\u0005\u0006C\u0002!\tEY\u0001\rQ\u0016d\u0007/\u001a:PE*,7\r^\u000b\u0002G:\u00111\u0003Z\u0005\u0003K\n\t1C\u00127vS\u0012\u0014Vm]8ve\u000e,\u0007*\u001a7qKJDqa\u001a\u0001\u0002\u0002\u0013\u0005\u0001.\u0001\u0003d_BLHC\u0001\u0017j\u0011\u001dib\r%AA\u0002}Aqa\u001b\u0001\u0012\u0002\u0013\u0005A.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u00035T#a\b8,\u0003=\u0004\"\u0001];\u000e\u0003ET!A]:\u0002\u0013Ut7\r[3dW\u0016$'B\u0001;\u000f\u0003)\tgN\\8uCRLwN\\\u0005\u0003mF\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dA\b!!A\u0005B}\nQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&D\bb\u0002>\u0001\u0003\u0003%\ta_\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002yB\u0011Q\"`\u0005\u0003}:\u00111!\u00138u\u0011%\t\t\u0001AA\u0001\n\u0003\t\u0019!\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\t\u0005\u0015\u00111\u0002\t\u0004\u001b\u0005\u001d\u0011bAA\u0005\u001d\t\u0019\u0011I\\=\t\u0011\u00055q0!AA\u0002q\f1\u0001\u001f\u00132\u0011%\t\t\u0002AA\u0001\n\u0003\n\u0019\"A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\t\t)\u0002\u0005\u0004\u0002\u0018\u0005u\u0011QA\u0007\u0003\u00033Q1!a\u0007\u000f\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0005\u0003?\tIB\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%\t\u0019\u0003AA\u0001\n\u0003\t)#\u0001\u0005dC:,\u0015/^1m)\u0011\t9#!\f\u0011\u00075\tI#C\u0002\u0002,9\u0011qAQ8pY\u0016\fg\u000e\u0003\u0006\u0002\u000e\u0005\u0005\u0012\u0011!a\u0001\u0003\u000bA\u0011\"!\r\u0001\u0003\u0003%\t%a\r\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012\u0001 \u0005\n\u0003o\u0001\u0011\u0011!C!\u0003s\ta!Z9vC2\u001cH\u0003BA\u0014\u0003wA!\"!\u0004\u00026\u0005\u0005\t\u0019AA\u0003\u000f%\tyDAA\u0001\u0012\u0003\t\t%A\u0007GYVLGMU3t_V\u00148-\u001a\t\u0004'\u0005\rc\u0001C\u0001\u0003\u0003\u0003E\t!!\u0012\u0014\u000b\u0005\r\u0013qI\r\u0011\r\u0005%\u0013qJ\u0010-\u001b\t\tYEC\u0002\u0002N9\tqA];oi&lW-\u0003\u0003\u0002R\u0005-#!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oc!9!&a\u0011\u0005\u0002\u0005UCCAA!\u0011%q\u00161IA\u0001\n\u000b\nI\u0006F\u0001A\u0011)\ti&a\u0011\u0002\u0002\u0013\u0005\u0015qL\u0001\u0006CB\u0004H.\u001f\u000b\u0004Y\u0005\u0005\u0004BB\u000f\u0002\\\u0001\u0007q\u0004\u0003\u0006\u0002f\u0005\r\u0013\u0011!CA\u0003O\nq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002j\u0005=\u0004\u0003B\u0007\u0002l}I1!!\u001c\u000f\u0005\u0019y\u0005\u000f^5p]\"I\u0011\u0011OA2\u0003\u0003\u0005\r\u0001L\u0001\u0004q\u0012\u0002\u0004BCA;\u0003\u0007\n\t\u0011\"\u0003\u0002x\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\tI\bE\u0002B\u0003wJ1!! C\u0005\u0019y%M[3di\u0002")
public class FluidResource implements ResourceKind, Product, Serializable
{
    private final Fluid fluid;
    
    public static Option<Fluid> unapply(final FluidResource x$0) {
        return FluidResource$.MODULE$.unapply(x$0);
    }
    
    public static FluidResource apply(final Fluid fluid) {
        return FluidResource$.MODULE$.apply(fluid);
    }
    
    public static <A> Function1<Fluid, A> andThen(final Function1<FluidResource, A> function1) {
        return (Function1<Fluid, A>)FluidResource$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, FluidResource> compose(final Function1<A, Fluid> function1) {
        return (Function1<A, FluidResource>)FluidResource$.MODULE$.compose((Function1)function1);
    }
    
    public Fluid fluid() {
        return this.fluid;
    }
    
    @Override
    public Sprite getTexture() {
        return Texture$.MODULE$.apply(this.fluid().getStill());
    }
    
    @Override
    public Color getColor() {
        return Color$.MODULE$.fromInt(this.fluid().getColor());
    }
    
    @Override
    public String getLocalizedName() {
        return this.fluid().getLocalizedName(new FluidStack(this.fluid(), 1));
    }
    
    @Override
    public String getUnlocalizedName() {
        return this.fluid().getUnlocalizedName();
    }
    
    @Override
    public String getFormattedString(final double amount, final double capacity) {
        return Misc$.MODULE$.toLocalF("resource.fluid.format", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { DecFormat$.MODULE$.round(amount), DecFormat$.MODULE$.round(capacity) }));
    }
    
    @Override
    public double capacityMultiplier() {
        return 1.0;
    }
    
    @Override
    public String toString() {
        return new StringOps(Predef$.MODULE$.augmentString("FluidResource(%s)")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.getUnlocalizedName() }));
    }
    
    @Override
    public FluidResourceHelper$ helperObject() {
        return FluidResourceHelper$.MODULE$;
    }
    
    public FluidResource copy(final Fluid fluid) {
        return new FluidResource(fluid);
    }
    
    public Fluid copy$default$1() {
        return this.fluid();
    }
    
    public String productPrefix() {
        return "FluidResource";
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
                return this.fluid();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof FluidResource;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof FluidResource) {
                final FluidResource fluidResource = (FluidResource)x$1;
                final Fluid fluid = this.fluid();
                final Fluid fluid2 = fluidResource.fluid();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (fluid == null) {
                            if (fluid2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!fluid.equals(fluid2)) {
                            break Label_0076;
                        }
                        if (fluidResource.canEqual(this)) {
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
    
    public FluidResource(final Fluid fluid) {
        this.fluid = fluid;
        Product$class.$init$((Product)this);
    }
}
