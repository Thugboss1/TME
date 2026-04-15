// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001!<Q!\u0001\u0002\t\u0002-\tAbQ1qC\nLG.\u001b;jKNT!a\u0001\u0003\u0002\u0019\r\f\u0007/\u00192jY&$\u0018.Z:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u00051\u0019\u0015\r]1cS2LG/[3t'\ti\u0001\u0003\u0005\u0002\u0012)5\t!CC\u0001\u0014\u0003\u0015\u00198-\u00197b\u0013\t)\"C\u0001\u0004B]f\u0014VM\u001a\u0005\u0006/5!\t\u0001G\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-A\u0011BG\u0007A\u0002\u0003\u0007I\u0011A\u000e\u0002#\r\u000b\u0005k\u0018$M+&#u\fS!O\t2+%+F\u0001\u001d!\ri2%J\u0007\u0002=)\u00111a\b\u0006\u0003A\u0005\naaY8n[>t'B\u0001\u0012\t\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!\u0001\n\u0010\u0003\u0015\r\u000b\u0007/\u00192jY&$\u0018\u0010\u0005\u0002'W5\tqE\u0003\u0002)S\u0005Q1-\u00199bE&d\u0017\u000e^=\u000b\u0005)\n\u0013A\u00024mk&$7/\u0003\u0002-O\ti\u0011J\u00127vS\u0012D\u0015M\u001c3mKJD\u0011BL\u0007A\u0002\u0003\u0007I\u0011A\u0018\u0002+\r\u000b\u0005k\u0018$M+&#u\fS!O\t2+%k\u0018\u0013fcR\u0011\u0001g\r\t\u0003#EJ!A\r\n\u0003\tUs\u0017\u000e\u001e\u0005\bi5\n\t\u00111\u0001\u001d\u0003\rAH%\r\u0015\u0005[Y\u001aEI\u000b\u00028uA\u0011Q\u0004O\u0005\u0003sy\u0011\u0001cQ1qC\nLG.\u001b;z\u0013:TWm\u0019;,\u0003m\u0002\"\u0001P!\u000e\u0003uR!AP \u0002\t5,G/\u0019\u0006\u0003\u0001J\t!\"\u00198o_R\fG/[8o\u0013\t\u0011UH\u0001\u0004tKR$XM]\u0001\u0006m\u0006dW/Z\u0012\u0002K!1a)\u0004Q!\nq\t!cQ!Q?\u001acU+\u0013#`\u0011\u0006sE\tT#SA!I\u0001*\u0004a\u0001\u0002\u0004%\t!S\u0001\u0017\u0007\u0006\u0003vL\u0012'V\u0013\u0012{\u0006*\u0011(E\u0019\u0016\u0013v,\u0013+F\u001bV\t!\nE\u0002\u001eG-\u0003\"A\n'\n\u00055;#!E%GYVLG\rS1oI2,'/\u0013;f[\"Iq*\u0004a\u0001\u0002\u0004%\t\u0001U\u0001\u001b\u0007\u0006\u0003vL\u0012'V\u0013\u0012{\u0006*\u0011(E\u0019\u0016\u0013v,\u0013+F\u001b~#S-\u001d\u000b\u0003aECq\u0001\u000e(\u0002\u0002\u0003\u0007!\n\u000b\u0003Om\r\u001b6%A&\t\rUk\u0001\u0015)\u0003K\u0003]\u0019\u0015\tU0G\u0019VKEi\u0018%B\u001d\u0012cUIU0J)\u0016k\u0005\u0005C\u0005X\u001b\u0001\u0007\t\u0019!C\u00011\u0006\u00012)\u0011)`\u0013R+Uj\u0018%B\u001d\u0012cUIU\u000b\u00023B\u0019Qd\t.\u0011\u0005msV\"\u0001/\u000b\u0005u\u000b\u0013!B5uK6\u001c\u0018BA0]\u00051I\u0015\n^3n\u0011\u0006tG\r\\3s\u0011%\tW\u00021AA\u0002\u0013\u0005!-\u0001\u000bD\u0003B{\u0016\nV#N?\"\u000be\n\u0012'F%~#S-\u001d\u000b\u0003a\rDq\u0001\u000e1\u0002\u0002\u0003\u0007\u0011\f\u000b\u0003am\r+7%\u0001.\t\r\u001dl\u0001\u0015)\u0003Z\u0003E\u0019\u0015\tU0J)\u0016ku\fS!O\t2+%\u000b\t")
public final class Capabilities
{
    @CapabilityInject(IItemHandler.class)
    public static void CAP_ITEM_HANDLER_$eq(final Capability<IItemHandler> x$1) {
        Capabilities$.MODULE$.CAP_ITEM_HANDLER_$eq(x$1);
    }
    
    public static Capability<IItemHandler> CAP_ITEM_HANDLER() {
        return Capabilities$.MODULE$.CAP_ITEM_HANDLER();
    }
    
    @CapabilityInject(IFluidHandlerItem.class)
    public static void CAP_FLUID_HANDLER_ITEM_$eq(final Capability<IFluidHandlerItem> x$1) {
        Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM_$eq(x$1);
    }
    
    public static Capability<IFluidHandlerItem> CAP_FLUID_HANDLER_ITEM() {
        return Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM();
    }
    
    @CapabilityInject(IFluidHandler.class)
    public static void CAP_FLUID_HANDLER_$eq(final Capability<IFluidHandler> x$1) {
        Capabilities$.MODULE$.CAP_FLUID_HANDLER_$eq(x$1);
    }
    
    public static Capability<IFluidHandler> CAP_FLUID_HANDLER() {
        return Capabilities$.MODULE$.CAP_FLUID_HANDLER();
    }
}
