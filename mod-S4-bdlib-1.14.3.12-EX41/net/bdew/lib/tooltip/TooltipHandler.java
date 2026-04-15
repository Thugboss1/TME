// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tooltip;

import scala.collection.immutable.List;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001U;Q!\u0001\u0002\t\u0002-\ta\u0002V8pYRL\u0007\u000fS1oI2,'O\u0003\u0002\u0004\t\u00059Ao\\8mi&\u0004(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qB\u0001\bU_>dG/\u001b9IC:$G.\u001a:\u0014\u00055\u0001\u0002CA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"AB!osJ+g\rC\u0003\u0018\u001b\u0011\u0005\u0001$\u0001\u0004=S:LGO\u0010\u000b\u0002\u0017!9!$\u0004a\u0001\n\u0003Y\u0012\u0001\u0003:fO&\u001cHO]=\u0016\u0003q\u00012!\b\u0012%\u001b\u0005q\"BA\u0010!\u0003%IW.\\;uC\ndWM\u0003\u0002\"%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005\rr\"\u0001\u0002'jgR\u0004\"\u0001D\u0013\n\u0005\u0019\u0012!a\u0004+p_2$\u0018\u000e\u001d)s_ZLG-\u001a:\t\u000f!j\u0001\u0019!C\u0001S\u0005a!/Z4jgR\u0014\u0018p\u0018\u0013fcR\u0011!&\f\t\u0003#-J!\u0001\f\n\u0003\tUs\u0017\u000e\u001e\u0005\b]\u001d\n\t\u00111\u0001\u001d\u0003\rAH%\r\u0005\u0007a5\u0001\u000b\u0015\u0002\u000f\u0002\u0013I,w-[:uef\u0004\u0003\"\u0002\u001a\u000e\t\u0003\u0019\u0014\u0001B5oSR$\u0012A\u000b\u0005\u0006k5!\tAN\u0001\te\u0016<\u0017n\u001d;feR\u0011!f\u000e\u0005\u0006qQ\u0002\r\u0001J\u0001\u0002a\")!(\u0004C\u0001w\u0005\u0011\u0002.\u00198eY\u0016$vn\u001c7uSB,e/\u001a8u)\tQC\bC\u0003>s\u0001\u0007a(\u0001\u0002fmB\u0011q\bS\u0007\u0002\u0001*\u0011\u0011IQ\u0001\u0007a2\f\u00170\u001a:\u000b\u0005\r#\u0015AB3oi&$\u0018P\u0003\u0002F\r\u0006)QM^3oi*\u0011q\tC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\tI\u0005I\u0001\tJi\u0016lGk\\8mi&\u0004XI^3oi\"\u0012\u0011h\u0013\t\u0003\u0019Nk\u0011!\u0014\u0006\u0003\u001d>\u000bA\"\u001a<f]RD\u0017M\u001c3mKJT!\u0001U)\u0002\r\r|W.\\8o\u0015\t\u0011f)A\u0002g[2L!\u0001V'\u0003\u001dM+(m]2sS\n,WI^3oi\u0002")
public final class TooltipHandler
{
    @SubscribeEvent
    public static void handleTooltipEvent(final ItemTooltipEvent ev) {
        TooltipHandler$.MODULE$.handleTooltipEvent(ev);
    }
    
    public static void register(final TooltipProvider p) {
        TooltipHandler$.MODULE$.register(p);
    }
    
    public static void init() {
        TooltipHandler$.MODULE$.init();
    }
    
    public static void registry_$eq(final List<TooltipProvider> x$1) {
        TooltipHandler$.MODULE$.registry_$eq(x$1);
    }
    
    public static List<TooltipProvider> registry() {
        return TooltipHandler$.MODULE$.registry();
    }
}
