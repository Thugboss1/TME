// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.Option;
import scala.Function1;
import scala.runtime.TraitSetter;
import scala.PartialFunction;
import scala.collection.immutable.Map;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import scala.reflect.ScalaSignature;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

@ScalaSignature(bytes = "\u0006\u0001\u00055daB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0013\u0007\u0006\u0004\u0018MY5mSRL\bK]8wS\u0012,'O\u0003\u0002\u0004\t\u0005a1-\u00199bE&d\u0017\u000e^5fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u00192\u0001\u0001\u0007\u0015!\ti!#D\u0001\u000f\u0015\ty\u0001#\u0001\u0003mC:<'\"A\t\u0002\t)\fg/Y\u0005\u0003'9\u0011aa\u00142kK\u000e$\bCA\u000b\u001c\u001b\u00051\"BA\u0002\u0018\u0015\tA\u0012$\u0001\u0004d_6lwN\u001c\u0006\u00035!\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0002\u001d-\t\u0019\u0012jQ1qC\nLG.\u001b;z!J|g/\u001b3fe\")a\u0004\u0001C\u0001?\u00051A%\u001b8ji\u0012\"\u0012\u0001\t\t\u0003C\u0011j\u0011A\t\u0006\u0002G\u0005)1oY1mC&\u0011QE\t\u0002\u0005+:LG\u000f\u0003\u0005(\u0001\u0001\u0007I\u0011\u0001\u0002)\u0003\u0011\u0019\u0017\r]:\u0016\u0003%\u0002BAK\u00182\u00056\t1F\u0003\u0002-[\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003]\t\n!bY8mY\u0016\u001cG/[8o\u0013\t\u00014FA\u0002NCB\u0004$AM\u001c\u0011\u0007U\u0019T'\u0003\u00025-\tQ1)\u00199bE&d\u0017\u000e^=\u0011\u0005Y:D\u0002\u0001\u0003\nqe\n\t\u0011!A\u0003\u0002m\u00121a\u0018\u00132\u0011\u0019Q\u0004\u0001)Q\u0005S\u0005)1-\u00199tAE\u0011Ah\u0010\t\u0003CuJ!A\u0010\u0012\u0003\u000f9{G\u000f[5oOB\u0011\u0011\u0005Q\u0005\u0003\u0003\n\u00121!\u00118za\t\u0019u\n\u0005\u0003\"\t\u001as\u0015BA##\u0005=\u0001\u0016M\u001d;jC24UO\\2uS>t\u0007CA$M\u001b\u0005A%BA%K\u0003\u0011)H/\u001b7\u000b\u0005-C\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ti\u0005J\u0001\u0006F]Vlg)Y2j]\u001e\u0004\"AN(\u0005\u0013AK\u0014\u0011!A\u0001\u0006\u0003Y$aA0%e!A!\u000b\u0001a\u0001\n\u0003\u00111+\u0001\u0005dCB\u001cx\fJ3r)\t\u0001C\u000bC\u0004V#\u0006\u0005\t\u0019A\u0015\u0002\u0007a$\u0013\u0007C\u0003X\u0001\u0011\u0005\u0001,A\u0007bI\u0012\u001c\u0015\r]1cS2LG/_\u000b\u00033~#\"AW1\u0015\u0005\u0001Z\u0006\"\u0002/W\u0001\u0004i\u0016!\u00014\u0011\t\u0005\"eI\u0018\t\u0003m}#Q\u0001\u0019,C\u0002m\u0012\u0011\u0001\u0016\u0005\u0006EZ\u0003\raY\u0001\u0004G\u0006\u0004\bcA\u000b4=\")q\u000b\u0001C\u0001KV\u0011aM\u001b\u000b\u0004A\u001d\\\u0007\"\u00022e\u0001\u0004A\u0007cA\u000b4SB\u0011aG\u001b\u0003\u0006A\u0012\u0014\ra\u000f\u0005\u0006Y\u0012\u0004\r![\u0001\bQ\u0006tG\r\\3s\u0011\u0015q\u0007\u0001\"\u0001p\u0003M\tG\rZ\"ba\u0006\u0014\u0017\u000e\\5us>\u0003H/[8o+\t\u0001(\u0010\u0006\u0002rwR\u0011\u0001E\u001d\u0005\u000696\u0004\ra\u001d\t\u0005CQ4e/\u0003\u0002vE\tIa)\u001e8di&|g.\r\t\u0004C]L\u0018B\u0001=#\u0005\u0019y\u0005\u000f^5p]B\u0011aG\u001f\u0003\u0006A6\u0014\ra\u000f\u0005\u0006E6\u0004\r\u0001 \t\u0004+MJ\b\"\u0002@\u0001\t\u0003y\u0018\u0001G1eI\u000e\u000b7\r[3e'&$W\rZ\"ba\u0006\u0014\u0017\u000e\\5usV!\u0011\u0011AA\u0005)\u0015\u0001\u00131AA\u0006\u0011\u0019\u0011W\u00101\u0001\u0002\u0006A!QcMA\u0004!\r1\u0014\u0011\u0002\u0003\u0006Av\u0014\ra\u000f\u0005\b\u0003\u001bi\b\u0019AA\b\u0003\u001d1\u0017m\u0019;pef\u0004R!\t;G\u0003\u000fA\u0001\"a\u0005\u0001!\u0013\u0015\u0011QC\u0001\u000eO\u0016$8)\u00199bE&d\u0017\u000e^=\u0016\t\u0005]\u00111\u0004\u000b\u0007\u00033\ti\"a\t\u0011\u0007Y\nY\u0002\u0002\u0004a\u0003#\u0011\ra\u000f\u0005\t\u0003?\t\t\u00021\u0001\u0002\"\u0005Q1-\u00199bE&d\u0017\u000e^=\u0011\tU\u0019\u0014\u0011\u0004\u0005\b\u0003K\t\t\u00021\u0001G\u0003\u00191\u0017mY5oO\"A\u0011\u0011\u0006\u0001\u0011\n\u000b\tY#A\u0007iCN\u001c\u0015\r]1cS2LG/\u001f\u000b\u0007\u0003[\t\u0019$a\u0010\u0011\u0007\u0005\ny#C\u0002\u00022\t\u0012qAQ8pY\u0016\fg\u000e\u0003\u0005\u0002 \u0005\u001d\u0002\u0019AA\u001ba\u0011\t9$a\u000f\u0011\tU\u0019\u0014\u0011\b\t\u0004m\u0005mBaCA\u001f\u0003g\t\t\u0011!A\u0003\u0002m\u00121a\u0018\u00134\u0011\u001d\t)#a\nA\u0002\u0019Ca\"a\u0011\u0001!\u0003\r\t\u0011!C\u0005\u0003\u000b\n)&A\ntkB,'\u000fJ4fi\u000e\u000b\u0007/\u00192jY&$\u00180\u0006\u0003\u0002H\u0005-CCBA%\u0003\u001b\n\t\u0006E\u00027\u0003\u0017\"a\u0001YA!\u0005\u0004Y\u0004\"C+\u0002B\u0005\u0005\t\u0019AA(!\u0011)2'!\u0013\t\u0013\u0005M\u0013\u0011IA\u0001\u0002\u00041\u0015a\u0001=%e%\u0019\u00111C\u000e\t\u001d\u0005e\u0003\u0001%A\u0002\u0002\u0003%I!a\u0017\u0002l\u0005\u00192/\u001e9fe\u0012B\u0017m]\"ba\u0006\u0014\u0017\u000e\\5usR1\u0011QFA/\u0003SB\u0011\"VA,\u0003\u0003\u0005\r!a\u00181\t\u0005\u0005\u0014Q\r\t\u0005+M\n\u0019\u0007E\u00027\u0003K\"1\"a\u001a\u0002^\u0005\u0005\t\u0011!B\u0001w\t\u0011q\b\r\u0005\n\u0003'\n9&!AA\u0002\u0019K1!!\u000b\u001c\u0001")
public interface CapabilityProvider extends ICapabilityProvider
{
    Map<Capability<?>, PartialFunction<EnumFacing, ?>> caps();
    
    @TraitSetter
    void caps_$eq(final Map<Capability<?>, PartialFunction<EnumFacing, ?>> p0);
    
     <T> void addCapability(final Capability<T> p0, final PartialFunction<EnumFacing, T> p1);
    
     <T> void addCapability(final Capability<T> p0, final T p1);
    
     <T> void addCapabilityOption(final Capability<T> p0, final Function1<EnumFacing, Option<T>> p1);
    
     <T> void addCachedSidedCapability(final Capability<T> p0, final Function1<EnumFacing, T> p1);
    
     <T> T getCapability(final Capability<T> p0, final EnumFacing p1);
    
    boolean hasCapability(final Capability<?> p0, final EnumFacing p1);
}
