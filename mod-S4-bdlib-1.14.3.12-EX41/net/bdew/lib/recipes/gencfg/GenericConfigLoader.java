// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.collection.immutable.List;
import net.bdew.lib.recipes.ConfigStatement;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001)3q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\nHK:,'/[2D_:4\u0017n\u001a'pC\u0012,'O\u0003\u0002\u0004\t\u00051q-\u001a8dM\u001eT!!\u0002\u0004\u0002\u000fI,7-\u001b9fg*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\b\u0011\u0005=\u0001R\"\u0001\u0003\n\u0005E!!\u0001\u0004*fG&\u0004X\rT8bI\u0016\u0014\b\"B\n\u0001\t\u0003!\u0012A\u0002\u0013j]&$H\u0005F\u0001\u0016!\t1\u0012$D\u0001\u0018\u0015\u0005A\u0012!B:dC2\f\u0017B\u0001\u000e\u0018\u0005\u0011)f.\u001b;\t\u000fq\u0001!\u0019!D\u0001;\u0005A1MZ4Ti>\u0014X-F\u0001\u001f!\ty\u0002%D\u0001\u0003\u0013\t\t#AA\u0007D_:4\u0017nZ*fGRLwN\u001c\u0005\u0006G\u0001!\t\u0001J\u0001\u0017aJ|7-Z:t\u0007>tg-[4Ti\u0006$X-\\3oiR\u0019Q#J\u0014\t\u000b\u0019\u0012\u0003\u0019\u0001\u0010\u0002\u000fM,7\r^5p]\")\u0001F\ta\u0001S\u0005\t1\u000f\u0005\u0002 U%\u00111F\u0001\u0002\t\u0007\u001a<WI\u001c;ss\")Q\u0006\u0001C\u0001]\u0005\u0011\u0002O]8dKN\u001c8i\u001c8gS\u001e\u0014En\\2l)\r)r&\r\u0005\u0006a1\u0002\rAH\u0001\u0005m&,w\u000fC\u00033Y\u0001\u00071'A\u0003cY>\u001c7\u000eE\u00025y%r!!\u000e\u001e\u000f\u0005YJT\"A\u001c\u000b\u0005ab\u0011A\u0002\u001fs_>$h(C\u0001\u0019\u0013\tYt#A\u0004qC\u000e\\\u0017mZ3\n\u0005ur$\u0001\u0002'jgRT!aO\f\t\u000b\r\u0002A\u0011\t!\u0015\u0005U\t\u0005\"\u0002\u0015@\u0001\u0004\u0011\u0005CA\bD\u0013\t!EAA\bD_:4\u0017nZ*uCR,W.\u001a8u\u0011-1\u0005\u0001%A\u0002\u0002\u0003%IaR%\u00029M,\b/\u001a:%aJ|7-Z:t\u0007>tg-[4Ti\u0006$X-\\3oiR\u0011Q\u0003\u0013\u0005\u0006Q\u0015\u0003\rAQ\u0005\u0003GA\u0001")
public interface GenericConfigLoader
{
    ConfigSection cfgStore();
    
    void processConfigStatement(final ConfigSection p0, final CfgEntry p1);
    
    void processConfigBlock(final ConfigSection p0, final List<CfgEntry> p1);
    
    void processConfigStatement(final ConfigStatement p0);
}
