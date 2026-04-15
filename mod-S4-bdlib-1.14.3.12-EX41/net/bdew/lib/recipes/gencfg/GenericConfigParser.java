// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.collection.immutable.List;
import scala.Tuple2;
import scala.Product;
import net.bdew.lib.recipes.ConfigStatement;
import scala.util.parsing.combinator.Parsers;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005ebaB\u0001\u0003!\u0003\r\t!\u0004\u0002\u0014\u000f\u0016tWM]5d\u0007>tg-[4QCJ\u001cXM\u001d\u0006\u0003\u0007\u0011\taaZ3oG\u001a<'BA\u0003\u0007\u0003\u001d\u0011XmY5qKNT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000f!\ty\u0001#D\u0001\u0005\u0013\t\tBA\u0001\u0007SK\u000eL\u0007/\u001a)beN,'\u000fC\u0003\u0014\u0001\u0011\u0005A#\u0001\u0004%S:LG\u000f\n\u000b\u0002+A\u0011a#G\u0007\u0002/)\t\u0001$A\u0003tG\u0006d\u0017-\u0003\u0002\u001b/\t!QK\\5u\u0011\u0015a\u0002\u0001\"\u0011\u001e\u0003=\u0019wN\u001c4jON#\u0018\r^3nK:$X#\u0001\u0010\u0011\u0007}\u0001#&D\u0001\u0001\u0013\t\t#E\u0001\u0004QCJ\u001cXM]\u0005\u0003G\u0011\u0012q\u0001U1sg\u0016\u00148O\u0003\u0002&M\u0005Q1m\\7cS:\fGo\u001c:\u000b\u0005\u001dB\u0013a\u00029beNLgn\u001a\u0006\u0003S]\tA!\u001e;jYB\u0011qbK\u0005\u0003Y\u0011\u0011qbQ8oM&<7\u000b^1uK6,g\u000e\u001e\u0005\u0006]\u0001!\taL\u0001\rg&<g.\u001a3Ok6\u0014WM]\u000b\u0002aA\u0019q\u0004I\u0019\u0011\u0005Y\u0011\u0014BA\u001a\u0018\u0005\u0019!u.\u001e2mK\")Q\u0007\u0001C\u0001m\u0005)1M\u001e(v[V\tq\u0007E\u0002 Aa\u0002\"!\u000f\u001e\u000e\u0003\tI!a\u000f\u0002\u0003\u0017\u0015sGO]=E_V\u0014G.\u001a\u0005\u0006{\u0001!\tAP\u0001\u0006GZ\u001cFO]\u000b\u0002\u007fA\u0019q\u0004\t!\u0011\u0005e\n\u0015B\u0001\"\u0003\u0005!)e\u000e\u001e:z'R\u0014\b\"\u0002#\u0001\t\u0003)\u0015!C2w\u001dVlG*[:u+\u00051\u0005cA\u0010!\u000fB\u0011\u0011\bS\u0005\u0003\u0013\n\u0011A\"\u00128ueftU/\u001c'jgRDQa\u0013\u0001\u0005\u00021\u000b\u0011b\u0019<TiJd\u0015n\u001d;\u0016\u00035\u00032a\b\u0011O!\tIt*\u0003\u0002Q\u0005\taQI\u001c;ssN#(\u000fT5ti\")!\u000b\u0001C\u0001'\u0006A1MZ4WC2,X-F\u0001U!\ry\u0002%\u0016\n\u0005-b[fL\u0002\u0003X\u0001\u0001)&\u0001\u0004\u001fsK\u001aLg.Z7f]Rt\u0004C\u0001\fZ\u0013\tQvCA\u0004Qe>$Wo\u0019;\u0011\u0005Ya\u0016BA/\u0018\u00051\u0019VM]5bY&T\u0018M\u00197f!\tIt,\u0003\u0002a\u0005\tY1i\u001c8gS\u001e,e\u000e\u001e:z\u0011\u0015\u0011\u0007\u0001\"\u0001d\u0003\u0015\u0019WmU;c+\u0005!\u0007cA\u0010!KB\u0011\u0011HZ\u0005\u0003O\n\u0011!b\u00114h'\u0016\u001cG/[8o\u0011\u0015I\u0007\u0001\"\u0001k\u0003!\u0019W-Q:tS\u001etW#A6\u0011\u0007}\u0001C\u000e\u0005\u0002:[&\u0011aN\u0001\u0002\u0007\u0007\u001a<g+\u00197\t\u000bA\u0004A\u0011A9\u0002\u0011\r4w-\u00128uef,\u0012A\u001d\t\u0004?\u0001\u001a(\u0003\u0002;Y7V4Aa\u0016\u0001\u0001gB\u0011\u0011H^\u0005\u0003o\n\u0011\u0001b\u00114h\u000b:$(/\u001f\u0005\u0006s\u0002!\tA_\u0001\tG\u001a<'\t\\8dWV\t1\u0010E\u0002 Aq\u0004RAF?\u0000\u0003\u001bI!A`\f\u0003\rQ+\b\u000f\\33!\u0011\t\t!a\u0002\u000f\u0007Y\t\u0019!C\u0002\u0002\u0006]\ta\u0001\u0015:fI\u00164\u0017\u0002BA\u0005\u0003\u0017\u0011aa\u0015;sS:<'bAA\u0003/A)\u0011qBA\u0010k:!\u0011\u0011CA\u000e\u001d\u0011\t\u0019\"!\u0007\u000e\u0005\u0005U!bAA\f\u0019\u00051AH]8pizJ\u0011\u0001G\u0005\u0004\u0003;9\u0012a\u00029bG.\fw-Z\u0005\u0005\u0003C\t\u0019C\u0001\u0003MSN$(bAA\u000f/!9\u0011q\u0005\u0001\u0005\u0002\u0005%\u0012\u0001D:uCR,W.\u001a8u\u0007\u001a<WCAA\u0016!\u0011y\u0002%!\f\u0011\u0007e\ny#C\u0002\u00022\t\u0011AbQ:DM\u001e\u001cVm\u0019;j_:DQ\"!\u000e\u0001!\u0003\r\t\u0011!C\u0005;\u0005]\u0012!F:va\u0016\u0014HeY8oM&<7\u000b^1uK6,g\u000e^\u0005\u00039A\u0001")
public interface GenericConfigParser
{
    Parsers.Parser<ConfigStatement> configStatement();
    
    Parsers.Parser<Object> signedNumber();
    
    Parsers.Parser<EntryDouble> cvNum();
    
    Parsers.Parser<EntryStr> cvStr();
    
    Parsers.Parser<EntryNumList> cvNumList();
    
    Parsers.Parser<EntryStrList> cvStrList();
    
    Parsers.Parser<Product> cfgValue();
    
    Parsers.Parser<CfgSection> ceSub();
    
    Parsers.Parser<CfgVal> ceAssign();
    
    Parsers.Parser<Product> cfgEntry();
    
    Parsers.Parser<Tuple2<String, List<CfgEntry>>> cfgBlock();
    
    Parsers.Parser<CsCfgSection> statementCfg();
}
