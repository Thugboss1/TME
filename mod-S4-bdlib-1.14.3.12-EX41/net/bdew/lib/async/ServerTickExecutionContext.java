// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.async;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import scala.concurrent.ExecutionContext;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001y<Q!\u0001\u0002\t\u0002-\t!dU3sm\u0016\u0014H+[2l\u000bb,7-\u001e;j_:\u001cuN\u001c;fqRT!a\u0001\u0003\u0002\u000b\u0005\u001c\u0018P\\2\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u0005i\u0019VM\u001d<feRK7m[#yK\u000e,H/[8o\u0007>tG/\u001a=u'\ri\u0001C\u0006\t\u0003#Qi\u0011A\u0005\u0006\u0002'\u0005)1oY1mC&\u0011QC\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005]QR\"\u0001\r\u000b\u0005e\u0011\u0012AC2p]\u000e,(O]3oi&\u00111\u0004\u0007\u0002\u0011\u000bb,7-\u001e;j_:\u001cuN\u001c;fqRDQ!H\u0007\u0005\u0002y\ta\u0001P5oSRtD#A\u0006\t\u000f\u0001j!\u0019!C\u0005C\u0005)\u0011/^3vKV\t!\u0005E\u0002$Q)j\u0011\u0001\n\u0006\u0003K\u0019\nq!\\;uC\ndWM\u0003\u0002(%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005%\"#!B)vKV,\u0007CA\u00161\u001b\u0005a#BA\u0017/\u0003\u0011a\u0017M\\4\u000b\u0003=\nAA[1wC&\u0011\u0011\u0007\f\u0002\t%Vtg.\u00192mK\"11'\u0004Q\u0001\n\t\na!];fk\u0016\u0004\u0003\"B\u001b\u000e\t\u00131\u0014\u0001D4fi:+\u0007\u0010\u001e\"bi\u000eDW#A\u001c\u0011\u0007aZ$&D\u0001:\u0015\tQd%A\u0005j[6,H/\u00192mK&\u0011A(\u000f\u0002\u0005\u0019&\u001cH\u000fC\u0003?\u001b\u0011\u0005s(A\u0004fq\u0016\u001cW\u000f^3\u0015\u0005\u0001\u001b\u0005CA\tB\u0013\t\u0011%C\u0001\u0003V]&$\b\"\u0002#>\u0001\u0004Q\u0013\u0001\u0003:v]:\f'\r\\3\t\u000b\u0019kA\u0011I$\u0002\u001bI,\u0007o\u001c:u\r\u0006LG.\u001e:f)\t\u0001\u0005\nC\u0003J\u000b\u0002\u0007!*A\u0003dCV\u001cX\r\u0005\u0002L':\u0011A*\u0015\b\u0003\u001bBk\u0011A\u0014\u0006\u0003\u001f*\ta\u0001\u0010:p_Rt\u0014\"A\n\n\u0005I\u0013\u0012a\u00029bG.\fw-Z\u0005\u0003)V\u0013\u0011\u0002\u00165s_^\f'\r\\3\u000b\u0005I\u0013\u0002\"B,\u000e\t\u0003A\u0016\u0001\u00043p'&tw\r\\3M_>\u0004H#\u0001!\t\u000bikA\u0011A.\u0002\r=tG+[2l)\t\u0001E\fC\u0003^3\u0002\u0007a,\u0001\u0002fmB\u0011q\f\u001e\b\u0003AFt!!\u00198\u000f\u0005\t\\gBA2i\u001d\t!gM\u0004\u0002NK&\t\u0011\"\u0003\u0002h\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA5k\u0003\r1W\u000e\u001c\u0006\u0003O\"I!\u0001\\7\u0002\r\r|W.\\8o\u0015\tI'.\u0003\u0002pa\u0006Iq-Y7fKZ,g\u000e\u001e\u0006\u0003Y6L!A]:\u0002\u0013QK7m[#wK:$(BA8q\u0013\t)hOA\bTKJ4XM\u001d+jG.,e/\u001a8u\u0015\t\u00118\u000f\u000b\u0002ZqB\u0011\u0011\u0010`\u0007\u0002u*\u00111\u0010]\u0001\rKZ,g\u000e\u001e5b]\u0012dWM]\u0005\u0003{j\u0014abU;cg\u000e\u0014\u0018NY3Fm\u0016tG\u000f")
public final class ServerTickExecutionContext
{
    public static ExecutionContext prepare() {
        return ServerTickExecutionContext$.MODULE$.prepare();
    }
    
    @SubscribeEvent
    public static void onTick(final TickEvent.ServerTickEvent ev) {
        ServerTickExecutionContext$.MODULE$.onTick(ev);
    }
    
    public static void doSingleLoop() {
        ServerTickExecutionContext$.MODULE$.doSingleLoop();
    }
    
    public static void reportFailure(final Throwable cause) {
        ServerTickExecutionContext$.MODULE$.reportFailure(cause);
    }
    
    public static void execute(final Runnable runnable) {
        ServerTickExecutionContext$.MODULE$.execute(runnable);
    }
}
