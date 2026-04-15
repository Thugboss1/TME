// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.collection.Seq;
import scala.sys.package$;
import scala.Tuple2;
import scala.MatchError;
import scala.Product;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.util.parsing.combinator.Parsers$$tilde;
import scala.Function2;
import scala.runtime.Nothing$;
import scala.collection.Iterable;
import scala.PartialFunction;
import scala.collection.immutable.List;
import scala.Function1;
import scala.runtime.BoxedUnit;
import scala.util.parsing.input.Reader;
import scala.util.parsing.input.Positional;
import scala.util.parsing.combinator.RegexParsers;
import scala.util.parsing.combinator.RegexParsers$class;
import scala.util.parsing.combinator.Parsers$class;
import scala.Function0;
import scala.util.parsing.combinator.JavaTokenParsers$class;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.Parsers$NoSuccess;
import scala.Option;
import scala.util.DynamicVariable;
import scala.util.matching.Regex;
import scala.reflect.ScalaSignature;
import scala.util.parsing.combinator.JavaTokenParsers;

@ScalaSignature(bytes = "\u0006\u0001\t]f\u0001B\u0001\u0003\u0001-\u0011ABU3dSB,\u0007+\u0019:tKJT!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u00192\u0001\u0001\u0007\u0013!\ti\u0001#D\u0001\u000f\u0015\u0005y\u0011!B:dC2\f\u0017BA\t\u000f\u0005\u0019\te.\u001f*fMB\u00111CG\u0007\u0002))\u0011QCF\u0001\u000bG>l'-\u001b8bi>\u0014(BA\f\u0019\u0003\u001d\u0001\u0018M]:j]\u001eT!!\u0007\b\u0002\tU$\u0018\u000e\\\u0005\u00037Q\u0011\u0001CS1wCR{7.\u001a8QCJ\u001cXM]:\t\u000bu\u0001A\u0011\u0001\u0010\u0002\rqJg.\u001b;?)\u0005y\u0002C\u0001\u0011\u0001\u001b\u0005\u0011\u0001b\u0002\u0012\u0001\u0005\u0004%\tfI\u0001\u000bo\"LG/Z*qC\u000e,W#\u0001\u0013\u0011\u0005\u0015BS\"\u0001\u0014\u000b\u0005\u001dB\u0012\u0001C7bi\u000eD\u0017N\\4\n\u0005%2#!\u0002*fO\u0016D\bBB\u0016\u0001A\u0003%A%A\u0006xQ&$Xm\u00159bG\u0016\u0004\u0003\"B\u0017\u0001\t\u0003q\u0013aA5oiV\tq\u0006E\u00021cUj\u0011\u0001A\u0005\u0003eM\u0012a\u0001U1sg\u0016\u0014\u0018B\u0001\u001b\u0015\u0005\u001d\u0001\u0016M]:feN\u0004\"!\u0004\u001c\n\u0005]r!aA%oi\")\u0011\b\u0001C\u0001]\u0005IQ.Y=cK6+G/\u0019\u0005\u0006w\u0001!\t\u0001P\u0001\u000b[\u0006L(-Z'pI&#W#A\u001f\u0011\u0007A\nd\b\u0005\u0002@\u0005:\u0011Q\u0002Q\u0005\u0003\u0003:\ta\u0001\u0015:fI\u00164\u0017BA\"E\u0005\u0019\u0019FO]5oO*\u0011\u0011I\u0004\u0005\u0006\r\u0002!\taR\u0001\bG2\u001c\b+\u0019;i+\u0005A\u0005c\u0001\u00192\u0013B!\u0001G\u0013'?\u0013\tY5G\u0001\u0004%i&dG-\u001a\t\u0004\u001bBsdBA\u0007O\u0013\tye\"A\u0004qC\u000e\\\u0017mZ3\n\u0005E\u0013&\u0001\u0002'jgRT!a\u0014\b\t\u000bQ\u0003A\u0011A+\u0002\u0015I,7-\u001b9f\u0007\"\f'/F\u0001W!\r\u0001\u0014g\u0016\t\u0003\u001baK!!\u0017\b\u0003\t\rC\u0017M\u001d\u0005\u00067\u0002!\t\u0001P\u0001\u000ee\u0016\u001c\u0017\u000e]3Ue&\u0004H.\u001a;\t\u000bu\u0003A\u0011\u0001\u001f\u0002\u0019I,7-\u001b9f\tV\u0004H.\u001a;\t\u000b}\u0003A\u0011\u00011\u0002\u0017UtWm]2ba\u0016\u001cFO]\u000b\u0002CB\u0019\u0001'\r2\u0011\u0005\rDW\"\u00013\u000b\u0005\u00154\u0017\u0001\u00027b]\u001eT\u0011aZ\u0001\u0005U\u00064\u0018-\u0003\u0002DI\")!\u000e\u0001C\u0001y\u0005\u00191\u000f\u001e:\t\u000b1\u0004A\u0011A7\u0002\rM\u0004XmY(E+\u0005q\u0007c\u0001\u00192_B\u0011\u0001\u0005]\u0005\u0003c\n\u0011Ab\u0015;bG.|%/\u001a#jGRDQa\u001d\u0001\u0005\u0002Q\f\u0011b\u001d9fG\ncwnY6\u0016\u0003U\u00042\u0001M\u0019w!\t\u0001s/\u0003\u0002y\u0005\tQ1\u000b^1dW\ncwnY6\t\u000bi\u0004A\u0011A>\u0002\u0011M\u0004XmY%uK6,\u0012\u0001 \t\u0004aEj\bC\u0001\u0011\u007f\u0013\ty(AA\u0005Ti\u0006\u001c7.\u0013;f[\"9\u00111\u0001\u0001\u0005\u0002\u0005\u0015\u0011!C:qK\u000el\u0015m\u0019:p+\t\t9\u0001\u0005\u00031c\u0005%\u0001c\u0001\u0011\u0002\f%\u0019\u0011Q\u0002\u0002\u0003\u0015M#\u0018mY6NC\u000e\u0014x\u000eC\u0004\u0002\u0012\u0001!\t!a\u0005\u0002\u0017M\u0004Xm\u0019*fM2,7\r^\u000b\u0003\u0003+\u0001B\u0001M\u0019\u0002\u0018A\u0019\u0001%!\u0007\n\u0007\u0005m!A\u0001\u0007Ti\u0006\u001c7NU3gY\u0016\u001cG\u000fC\u0004\u0002 \u0001!\t!!\t\u0002\u0015M\u0004XmY$fiR,'/\u0006\u0002\u0002$A!\u0001'MA\u0013!\r\u0001\u0013qE\u0005\u0004\u0003S\u0011!aC*uC\u000e\\w)\u001a;uKJDq!!\f\u0001\t\u0003\ty#\u0001\u0003ta\u0016\u001cWCAA\u0019!\u0011\u0001\u0014'a\r\u0013\u0011\u0005U\u0012\u0011HA \u0003\u000b2a!a\u000e\u0001\u0001\u0005M\"\u0001\u0004\u001fsK\u001aLg.Z7f]Rt\u0004cA\u0007\u0002<%\u0019\u0011Q\b\b\u0003\u000fA\u0013x\u000eZ;diB\u0019Q\"!\u0011\n\u0007\u0005\rcB\u0001\u0007TKJL\u0017\r\\5{C\ndW\rE\u0002!\u0003\u000fJ1!!\u0013\u0003\u0005!\u0019F/Y2l%\u00164\u0007bBA'\u0001\u0011\u0005\u0011qJ\u0001\u000egB,7mV5uQ\u000e{WO\u001c;\u0016\u0005\u0005E\u0003\u0003\u0002\u00192\u0003'\u0002b\u0001\r&\u00024\u0005U\u0003\u0003B\u0007\u0002XUJ1!!\u0017\u000f\u0005\u0019y\u0005\u000f^5p]\"9\u0011Q\f\u0001\u0005\u0002\u0005}\u0013AC2oI\"\u000bg/Z'pIV\u0011\u0011\u0011\r\t\u0005aE\n\u0019\u0007E\u0002!\u0003KJ1!a\u001a\u0003\u0005)\u0019e\u000e\u001a%bm\u0016lu\u000e\u001a\u0005\b\u0003W\u0002A\u0011AA7\u0003)\u0019g\u000e\u001a%bm\u0016\f\u0005+S\u000b\u0003\u0003_\u0002B\u0001M\u0019\u0002rA\u0019\u0001%a\u001d\n\u0007\u0005U$A\u0001\u0006D]\u0012D\u0015M^3B!&Cq!!\u001f\u0001\t\u0003\tY(A\u0005d]\u0012D\u0015M^3P\tV\u0011\u0011Q\u0010\t\u0005aE\ny\bE\u0002!\u0003\u0003K1!a!\u0003\u0005%\u0019e\u000e\u001a%bm\u0016|E\tC\u0004\u0002\b\u0002!\t!!#\u0002\r\rtGMT(U+\t\tY\t\u0005\u00031c\u00055\u0005c\u0001\u0011\u0002\u0010&\u0019\u0011\u0011\u0013\u0002\u0003\r\rsGMT(U\u0011\u001d\t)\n\u0001C\u0001\u0003/\u000bQa\u00198e\u001fJ+\"!!'\u0011\tA\n\u00141\u0014\t\u0004A\u0005u\u0015bAAP\u0005\t)1I\u001c3P%\"9\u00111\u0015\u0001\u0005\u0002\u0005\u0015\u0016AB2oI\u0006sE)\u0006\u0002\u0002(B!\u0001'MAU!\r\u0001\u00131V\u0005\u0004\u0003[\u0013!AB\"oI\u0006sE\tC\u0004\u00022\u0002!\t!a-\u0002\u0013\r|g\u000eZ5uS>tWCAA[!\u0011\u0001\u0014'a.\u0011\u0007\u0001\nI,C\u0002\u0002<\n\u0011\u0011bQ8oI&$\u0018n\u001c8\t\u000f\u0005}\u0006\u0001\"\u0001\u0002B\u0006y!/Z2ja\u0016\u001c8+\u001e2CY>\u001c7.\u0006\u0002\u0002DB!\u0001'MAc!\r\u0001\u0013qY\u0005\u0004\u0003\u0013\u0014!!\u0003*t%\u0016\u001c\u0017\u000e]3t\u0011\u001d\ti\r\u0001C\u0001\u0003\u001f\fqB]3dSB,7\u000fV8q\u00052|7m[\u000b\u0003\u0003#\u0004B\u0001M\u0019\u0002TB\u0019\u0001%!6\n\u0007\u0005]'AA\u0007DgJ+7-\u001b9f\u00052|7m\u001b\u0005\b\u00037\u0004A\u0011AAo\u0003A\u0019wN\u001c3ji&|gNU3dSB,7/\u0006\u0002\u0002`B!\u0001'MAq!\r\u0001\u00131]\u0005\u0004\u0003K\u0014!!\u0004*t\u0007>tG-\u001b;j_:\fG\u000eC\u0004\u0002j\u0002!\t!a;\u0002\u001f\r|g\u000eZ5uS>t7i\u001c8gS\u001e,\"!!<\u0011\tA\n\u0014q\u001e\t\u0004A\u0005E\u0018bAAz\u0005\t\u00192i]\"p]\u0012LG/[8oC2\u001cuN\u001c4jO\"9\u0011q\u001f\u0001\u0005\u0002\u0005=\u0017aD2p]\u0012LG/[8o\u0005JLGmZ3\t\u000f\u0005m\b\u0001\"\u0001\u0002~\u0006A1\r[1s'B,7-\u0006\u0002\u0002\u0000B!\u0001'\rB\u0001!\r\u0001#1A\u0005\u0004\u0005\u000b\u0011!\u0001\u0004*t\u0007\"\f'/Q:tS\u001et\u0007b\u0002B\u0005\u0001\u0011\u0005!1B\u0001\u000bG2\f7o]'bGJ|WC\u0001B\u0007!\u0011\u0001\u0014Ga\u0004\u0011\u0007\u0001\u0012\t\"C\u0002\u0003\u0014\t\u0011ABU:DY\u0006\u001c8/T1de>DqAa\u0006\u0001\t\u0003\u0011I\"A\bsK\u000eL\u0007/Z*iCB,Gm\r=4+\t\u0011Y\u0002\u0005\u00031c\tu\u0001c\u0001\u0011\u0003 %\u0019!\u0011\u0005\u0002\u0003\u001dI\u001b(+Z2ja\u0016\u001c\u0006.\u00199fI\"9!Q\u0005\u0001\u0005\u0002\te\u0011a\u0004:fG&\u0004Xm\u00155ba\u0016$'\u0007\u001f\u001a\t\u000f\t%\u0002\u0001\"\u0001\u0003\u001a\u0005i!/Z2ja\u0016\u001c\u0006.\u00199fIfBqA!\f\u0001\t\u0003\u0011y#A\bsK\u000eL\u0007/Z*iCB,G.Z:t+\t\u0011\t\u0004\u0005\u00031c\tM\u0002c\u0001\u0011\u00036%\u0019!q\u0007\u0002\u0003#I\u001b(+Z2ja\u0016\u001c\u0006.\u00199fY\u0016\u001c8\u000fC\u0004\u0003<\u0001!\tA!\u0010\u0002\u001dI,7-\u001b9f'6,G\u000e^5oOV\u0011!q\b\t\u0005aE\u0012\t\u0005E\u0002!\u0005\u0007J1A!\u0012\u0003\u0005A\u00116OU3dSB,7+\\3mi&tw\rC\u0004\u0003J\u0001!\tAa\u0013\u0002\u0015I,wm\u0014:f\t&\u001cG/\u0006\u0002\u0003NA!\u0001'\rB(!\r\u0001#\u0011K\u0005\u0004\u0005'\u0012!\u0001\u0004*t%\u0016<wJ]3eS\u000e$\bb\u0002B,\u0001\u0011\u0005!\u0011L\u0001\rG2,\u0017M\u001d*fG&\u0004Xm]\u000b\u0003\u00057\u0002B\u0001M\u0019\u0003^A\u0019\u0001Ea\u0018\n\u0007\t\u0005$A\u0001\bDg\u000ecW-\u0019:SK\u000eL\u0007/Z:\t\u000f\t\u0015\u0004\u0001\"\u0001\u0003h\u0005y!/Z2ja\u0016\u001cF/\u0019;f[\u0016tG/\u0006\u0002\u0003jA!\u0001'\rB6!\r\u0001#QN\u0005\u0004\u0005_\u0012!a\u0004*fG&\u0004Xm\u0015;bi\u0016lWM\u001c;\t\u000f\tM\u0004\u0001\"\u0001\u0003v\u0005y1m\u001c8gS\u001e\u001cF/\u0019;f[\u0016tG/\u0006\u0002\u0003xA!\u0001'\rB=!\r\u0001#1P\u0005\u0004\u0005{\u0012!aD\"p]\u001aLwm\u0015;bi\u0016lWM\u001c;\t\u000f\t\u0005\u0005\u0001\"\u0001\u0003\u0004\u0006\u00012m\u001c8gS\u001e\u001cF/\u0019;f[\u0016tGo]\u000b\u0003\u0005\u000b\u0003B\u0001M\u0019\u0003\bB!Q\n\u0015B=\u0011\u001d\u0011Y\t\u0001C\u0001\u0005\u001b\u000b\u0001C]3dSB,7\u000b^1uK6,g\u000e^:\u0016\u0005\t=\u0005\u0003\u0002\u00192\u0005#\u0003B!\u0014)\u0003l!9!Q\u0013\u0001\u0005\u0002\t]\u0015a\u00023p!\u0006\u00148/\u001a\u000b\u0005\u00053\u00139\u000bE\u0003\u0003\u001cB\u0013IHD\u0002\u0003\u001e:sAAa(\u0003&6\u0011!\u0011\u0015\u0006\u0004\u0005GS\u0011A\u0002\u001fs_>$h(C\u0001\u0010\u0011!\u0011IKa%A\u0002\t-\u0016!\u0001:\u0011\t\t5&1W\u0007\u0003\u0005_S1A!-g\u0003\tIw.\u0003\u0003\u00036\n=&A\u0002*fC\u0012,'\u000f")
public class RecipeParser implements JavaTokenParsers
{
    private final Regex whiteSpace;
    private final DynamicVariable<Option<Parsers$NoSuccess>> scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
    private volatile Parsers.Parsers$Success$ Success$module;
    private volatile boolean bitmap$0;
    private volatile Parsers.Parsers$NoSuccess$ NoSuccess$module;
    private volatile Parsers.Parsers$Failure$ Failure$module;
    private volatile Parsers.Parsers$Error$ Error$module;
    private volatile Parsers.Parsers$$tilde$ $tilde$module;
    
    public Parsers.Parser<String> ident() {
        return (Parsers.Parser<String>)JavaTokenParsers$class.ident((JavaTokenParsers)this);
    }
    
    public Parsers.Parser<String> wholeNumber() {
        return (Parsers.Parser<String>)JavaTokenParsers$class.wholeNumber((JavaTokenParsers)this);
    }
    
    public Parsers.Parser<String> decimalNumber() {
        return (Parsers.Parser<String>)JavaTokenParsers$class.decimalNumber((JavaTokenParsers)this);
    }
    
    public Parsers.Parser<String> stringLiteral() {
        return (Parsers.Parser<String>)JavaTokenParsers$class.stringLiteral((JavaTokenParsers)this);
    }
    
    public Parsers.Parser<String> floatingPointNumber() {
        return (Parsers.Parser<String>)JavaTokenParsers$class.floatingPointNumber((JavaTokenParsers)this);
    }
    
    public void scala$util$parsing$combinator$RegexParsers$_setter_$whiteSpace_$eq(final Regex x$1) {
    }
    
    public boolean skipWhitespace() {
        return RegexParsers$class.skipWhitespace((RegexParsers)this);
    }
    
    public int handleWhiteSpace(final CharSequence source, final int offset) {
        return RegexParsers$class.handleWhiteSpace((RegexParsers)this, source, offset);
    }
    
    public Parsers.Parser<String> literal(final String s) {
        return (Parsers.Parser<String>)RegexParsers$class.literal((RegexParsers)this, s);
    }
    
    public Parsers.Parser<String> regex(final Regex r) {
        return (Parsers.Parser<String>)RegexParsers$class.regex((RegexParsers)this, r);
    }
    
    public <T extends Positional> Parsers.Parser<T> positioned(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<T>)RegexParsers$class.positioned((RegexParsers)this, (Function0)p);
    }
    
    public <T> Parsers.Parser<T> phrase(final Parsers.Parser<T> p) {
        return (Parsers.Parser<T>)RegexParsers$class.phrase((RegexParsers)this, (Parsers.Parser)p);
    }
    
    public <T> Parsers.ParseResult<T> parse(final Parsers.Parser<T> p, final Reader<Object> in) {
        return (Parsers.ParseResult<T>)RegexParsers$class.parse((RegexParsers)this, (Parsers.Parser)p, (Reader)in);
    }
    
    public <T> Parsers.ParseResult<T> parse(final Parsers.Parser<T> p, final CharSequence in) {
        return (Parsers.ParseResult<T>)RegexParsers$class.parse((RegexParsers)this, (Parsers.Parser)p, in);
    }
    
    public <T> Parsers.ParseResult<T> parse(final Parsers.Parser<T> p, final java.io.Reader in) {
        return (Parsers.ParseResult<T>)RegexParsers$class.parse((RegexParsers)this, (Parsers.Parser)p, in);
    }
    
    public <T> Parsers.ParseResult<T> parseAll(final Parsers.Parser<T> p, final Reader<Object> in) {
        return (Parsers.ParseResult<T>)RegexParsers$class.parseAll((RegexParsers)this, (Parsers.Parser)p, (Reader)in);
    }
    
    public <T> Parsers.ParseResult<T> parseAll(final Parsers.Parser<T> p, final java.io.Reader in) {
        return (Parsers.ParseResult<T>)RegexParsers$class.parseAll((RegexParsers)this, (Parsers.Parser)p, in);
    }
    
    public <T> Parsers.ParseResult<T> parseAll(final Parsers.Parser<T> p, final CharSequence in) {
        return (Parsers.ParseResult<T>)RegexParsers$class.parseAll((RegexParsers)this, (Parsers.Parser)p, in);
    }
    
    private Parsers.Parsers$Success$ Success$lzycompute() {
        synchronized (this) {
            if (this.Success$module == null) {
                this.Success$module = new Parsers.Parsers$Success$((Parsers)this);
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.Success$module;
        }
    }
    
    public Parsers.Parsers$Success$ Success() {
        return (this.Success$module == null) ? this.Success$lzycompute() : this.Success$module;
    }
    
    private DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar = (DynamicVariable<Option<Parsers$NoSuccess>>)Parsers$class.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar((Parsers)this);
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
        }
    }
    
    public DynamicVariable<Option<Parsers$NoSuccess>> scala$util$parsing$combinator$Parsers$$lastNoSuccessVar() {
        return (DynamicVariable<Option<Parsers$NoSuccess>>)(this.bitmap$0 ? this.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar : this.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute());
    }
    
    private Parsers.Parsers$NoSuccess$ NoSuccess$lzycompute() {
        synchronized (this) {
            if (this.NoSuccess$module == null) {
                this.NoSuccess$module = new Parsers.Parsers$NoSuccess$((Parsers)this);
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.NoSuccess$module;
        }
    }
    
    public Parsers.Parsers$NoSuccess$ NoSuccess() {
        return (this.NoSuccess$module == null) ? this.NoSuccess$lzycompute() : this.NoSuccess$module;
    }
    
    private Parsers.Parsers$Failure$ Failure$lzycompute() {
        synchronized (this) {
            if (this.Failure$module == null) {
                this.Failure$module = new Parsers.Parsers$Failure$((Parsers)this);
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.Failure$module;
        }
    }
    
    public Parsers.Parsers$Failure$ Failure() {
        return (this.Failure$module == null) ? this.Failure$lzycompute() : this.Failure$module;
    }
    
    private Parsers.Parsers$Error$ Error$lzycompute() {
        synchronized (this) {
            if (this.Error$module == null) {
                this.Error$module = new Parsers.Parsers$Error$((Parsers)this);
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.Error$module;
        }
    }
    
    public Parsers.Parsers$Error$ Error() {
        return (this.Error$module == null) ? this.Error$lzycompute() : this.Error$module;
    }
    
    private Parsers.Parsers$$tilde$ $tilde$lzycompute() {
        synchronized (this) {
            if (this.$tilde$module == null) {
                this.$tilde$module = new Parsers.Parsers$$tilde$((Parsers)this);
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.$tilde$module;
        }
    }
    
    public Parsers.Parsers$$tilde$ $tilde() {
        return (this.$tilde$module == null) ? this.$tilde$lzycompute() : this.$tilde$module;
    }
    
    public <T> Parsers.Parser<T> Parser(final Function1<Reader<Object>, Parsers.ParseResult<T>> f) {
        return (Parsers.Parser<T>)Parsers$class.Parser((Parsers)this, (Function1)f);
    }
    
    public <T> Parsers.Parser<T> OnceParser(final Function1<Reader<Object>, Parsers.ParseResult<T>> f) {
        return (Parsers.Parser<T>)Parsers$class.OnceParser((Parsers)this, (Function1)f);
    }
    
    public <T> Parsers.Parser<T> commit(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<T>)Parsers$class.commit((Parsers)this, (Function0)p);
    }
    
    public Parsers.Parser<Object> elem(final String kind, final Function1<Object, Object> p) {
        return (Parsers.Parser<Object>)Parsers$class.elem((Parsers)this, kind, (Function1)p);
    }
    
    public Parsers.Parser<Object> elem(final Object e) {
        return (Parsers.Parser<Object>)Parsers$class.elem((Parsers)this, e);
    }
    
    public Parsers.Parser<Object> accept(final Object e) {
        return (Parsers.Parser<Object>)Parsers$class.accept((Parsers)this, e);
    }
    
    public <ES> Parsers.Parser<List<Object>> accept(final ES es, final Function1<ES, List<Object>> evidence$1) {
        return (Parsers.Parser<List<Object>>)Parsers$class.accept((Parsers)this, (Object)es, (Function1)evidence$1);
    }
    
    public <U> Parsers.Parser<U> accept(final String expected, final PartialFunction<Object, U> f) {
        return (Parsers.Parser<U>)Parsers$class.accept((Parsers)this, expected, (PartialFunction)f);
    }
    
    public Parsers.Parser<Object> acceptIf(final Function1<Object, Object> p, final Function1<Object, String> err) {
        return (Parsers.Parser<Object>)Parsers$class.acceptIf((Parsers)this, (Function1)p, (Function1)err);
    }
    
    public <U> Parsers.Parser<U> acceptMatch(final String expected, final PartialFunction<Object, U> f) {
        return (Parsers.Parser<U>)Parsers$class.acceptMatch((Parsers)this, expected, (PartialFunction)f);
    }
    
    public <ES> Parsers.Parser<List<Object>> acceptSeq(final ES es, final Function1<ES, Iterable<Object>> evidence$2) {
        return (Parsers.Parser<List<Object>>)Parsers$class.acceptSeq((Parsers)this, (Object)es, (Function1)evidence$2);
    }
    
    public Parsers.Parser<Nothing$> failure(final String msg) {
        return (Parsers.Parser<Nothing$>)Parsers$class.failure((Parsers)this, msg);
    }
    
    public Parsers.Parser<Nothing$> err(final String msg) {
        return (Parsers.Parser<Nothing$>)Parsers$class.err((Parsers)this, msg);
    }
    
    public <T> Parsers.Parser<T> success(final T v) {
        return (Parsers.Parser<T>)Parsers$class.success((Parsers)this, (Object)v);
    }
    
    public <T> Parsers.Parser<T> log(final Function0<Parsers.Parser<T>> p, final String name) {
        return (Parsers.Parser<T>)Parsers$class.log((Parsers)this, (Function0)p, name);
    }
    
    public <T> Parsers.Parser<List<T>> rep(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<List<T>>)Parsers$class.rep((Parsers)this, (Function0)p);
    }
    
    public <T> Parsers.Parser<List<T>> repsep(final Function0<Parsers.Parser<T>> p, final Function0<Parsers.Parser<Object>> q) {
        return (Parsers.Parser<List<T>>)Parsers$class.repsep((Parsers)this, (Function0)p, (Function0)q);
    }
    
    public <T> Parsers.Parser<List<T>> rep1(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<List<T>>)Parsers$class.rep1((Parsers)this, (Function0)p);
    }
    
    public <T> Parsers.Parser<List<T>> rep1(final Function0<Parsers.Parser<T>> first, final Function0<Parsers.Parser<T>> p0) {
        return (Parsers.Parser<List<T>>)Parsers$class.rep1((Parsers)this, (Function0)first, (Function0)p0);
    }
    
    public <T> Parsers.Parser<List<T>> repN(final int num, final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<List<T>>)Parsers$class.repN((Parsers)this, num, (Function0)p);
    }
    
    public <T> Parsers.Parser<List<T>> rep1sep(final Function0<Parsers.Parser<T>> p, final Function0<Parsers.Parser<Object>> q) {
        return (Parsers.Parser<List<T>>)Parsers$class.rep1sep((Parsers)this, (Function0)p, (Function0)q);
    }
    
    public <T> Parsers.Parser<T> chainl1(final Function0<Parsers.Parser<T>> p, final Function0<Parsers.Parser<Function2<T, T, T>>> q) {
        return (Parsers.Parser<T>)Parsers$class.chainl1((Parsers)this, (Function0)p, (Function0)q);
    }
    
    public <T, U> Parsers.Parser<T> chainl1(final Function0<Parsers.Parser<T>> first, final Function0<Parsers.Parser<U>> p, final Function0<Parsers.Parser<Function2<T, U, T>>> q) {
        return (Parsers.Parser<T>)Parsers$class.chainl1((Parsers)this, (Function0)first, (Function0)p, (Function0)q);
    }
    
    public <T, U> Parsers.Parser<U> chainr1(final Function0<Parsers.Parser<T>> p, final Function0<Parsers.Parser<Function2<T, U, U>>> q, final Function2<T, U, U> combine, final U first) {
        return (Parsers.Parser<U>)Parsers$class.chainr1((Parsers)this, (Function0)p, (Function0)q, (Function2)combine, (Object)first);
    }
    
    public <T> Parsers.Parser<Option<T>> opt(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<Option<T>>)Parsers$class.opt((Parsers)this, (Function0)p);
    }
    
    public <T> Parsers.Parser<BoxedUnit> not(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<BoxedUnit>)Parsers$class.not((Parsers)this, (Function0)p);
    }
    
    public <T> Parsers.Parser<T> guard(final Function0<Parsers.Parser<T>> p) {
        return (Parsers.Parser<T>)Parsers$class.guard((Parsers)this, (Function0)p);
    }
    
    public <T> Function1<Parsers$$tilde<T, List<T>>, List<T>> mkList() {
        return (Function1<Parsers$$tilde<T, List<T>>, List<T>>)Parsers$class.mkList((Parsers)this);
    }
    
    public Regex whiteSpace() {
        return this.whiteSpace;
    }
    
    public Parsers.Parser<Object> int() {
        return (Parsers.Parser<Object>)this.regex(new StringOps(Predef$.MODULE$.augmentString("\\d+")).r()).$up$up((Function1)new RecipeParser$$anonfun$int.RecipeParser$$anonfun$int$1(this));
    }
    
    public Parsers.Parser<Object> maybeMeta() {
        return (Parsers.Parser<Object>)this.literal("@").$tilde$greater((Function0)new RecipeParser$$anonfun$maybeMeta.RecipeParser$$anonfun$maybeMeta$1(this)).$qmark().$up$up((Function1)new RecipeParser$$anonfun$maybeMeta.RecipeParser$$anonfun$maybeMeta$2(this));
    }
    
    public Parsers.Parser<String> maybeModId() {
        return (Parsers.Parser<String>)this.str().$less$tilde((Function0)new RecipeParser$$anonfun$maybeModId.RecipeParser$$anonfun$maybeModId$1(this)).$qmark().$up$up((Function1)new RecipeParser$$anonfun$maybeModId.RecipeParser$$anonfun$maybeModId$2(this));
    }
    
    public Parsers.Parser<Parsers$$tilde<List<String>, String>> clsPath() {
        return (Parsers.Parser<Parsers$$tilde<List<String>, String>>)this.ident().$less$tilde((Function0)new RecipeParser$$anonfun$clsPath.RecipeParser$$anonfun$clsPath$1(this)).$times().$tilde((Function0)new RecipeParser$$anonfun$clsPath.RecipeParser$$anonfun$clsPath$2(this));
    }
    
    public Parsers.Parser<Object> recipeChar() {
        return (Parsers.Parser<Object>)this.regex(new StringOps(Predef$.MODULE$.augmentString("[a-zA-Z0-9]")).r()).$up$up((Function1)new RecipeParser$$anonfun$recipeChar.RecipeParser$$anonfun$recipeChar$1(this));
    }
    
    public Parsers.Parser<String> recipeTriplet() {
        return (Parsers.Parser<String>)this.repN(3, (scala.Function0<Parsers.Parser<Object>>)new RecipeParser$$anonfun$recipeTriplet.RecipeParser$$anonfun$recipeTriplet$1(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeTriplet.RecipeParser$$anonfun$recipeTriplet$2(this));
    }
    
    public Parsers.Parser<String> recipeDuplet() {
        return (Parsers.Parser<String>)this.repN(2, (scala.Function0<Parsers.Parser<Object>>)new RecipeParser$$anonfun$recipeDuplet.RecipeParser$$anonfun$recipeDuplet$1(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeDuplet.RecipeParser$$anonfun$recipeDuplet$2(this));
    }
    
    public Parsers.Parser<String> unescapeStr() {
        return (Parsers.Parser<String>)this.stringLiteral().$up$up((Function1)new RecipeParser$$anonfun$unescapeStr.RecipeParser$$anonfun$unescapeStr$1(this));
    }
    
    public Parsers.Parser<String> str() {
        return (Parsers.Parser<String>)this.ident().$bar((Function0)new RecipeParser$$anonfun$str.RecipeParser$$anonfun$str$1(this));
    }
    
    public Parsers.Parser<StackOreDict> specOD() {
        return (Parsers.Parser<StackOreDict>)this.literal("OD").$tilde$greater((Function0)new RecipeParser$$anonfun$specOD.RecipeParser$$anonfun$specOD$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$specOD.RecipeParser$$anonfun$specOD$2(this)).$up$up((Function1)StackOreDict$.MODULE$);
    }
    
    public Parsers.Parser<StackBlock> specBlock() {
        return (Parsers.Parser<StackBlock>)this.literal("B").$tilde$greater((Function0)new RecipeParser$$anonfun$specBlock.RecipeParser$$anonfun$specBlock$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$specBlock.RecipeParser$$anonfun$specBlock$2(this)).$tilde((Function0)new RecipeParser$$anonfun$specBlock.RecipeParser$$anonfun$specBlock$3(this)).$tilde((Function0)new RecipeParser$$anonfun$specBlock.RecipeParser$$anonfun$specBlock$4(this)).$up$up((Function1)new RecipeParser$$anonfun$specBlock.RecipeParser$$anonfun$specBlock$5(this));
    }
    
    public Parsers.Parser<StackItem> specItem() {
        return (Parsers.Parser<StackItem>)this.literal("I").$tilde$greater((Function0)new RecipeParser$$anonfun$specItem.RecipeParser$$anonfun$specItem$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$specItem.RecipeParser$$anonfun$specItem$2(this)).$tilde((Function0)new RecipeParser$$anonfun$specItem.RecipeParser$$anonfun$specItem$3(this)).$tilde((Function0)new RecipeParser$$anonfun$specItem.RecipeParser$$anonfun$specItem$4(this)).$up$up((Function1)new RecipeParser$$anonfun$specItem.RecipeParser$$anonfun$specItem$5(this));
    }
    
    public Parsers.Parser<StackMacro> specMacro() {
        return (Parsers.Parser<StackMacro>)this.literal("$").$tilde$greater((Function0)new RecipeParser$$anonfun$specMacro.RecipeParser$$anonfun$specMacro$1(this)).$up$up((Function1)StackMacro$.MODULE$);
    }
    
    public Parsers.Parser<StackReflect> specReflect() {
        return (Parsers.Parser<StackReflect>)this.clsPath().$tilde((Function0)new RecipeParser$$anonfun$specReflect.RecipeParser$$anonfun$specReflect$1(this)).$tilde((Function0)new RecipeParser$$anonfun$specReflect.RecipeParser$$anonfun$specReflect$2(this)).$up$up((Function1)new RecipeParser$$anonfun$specReflect.RecipeParser$$anonfun$specReflect$3(this));
    }
    
    public Parsers.Parser<StackGetter> specGetter() {
        return (Parsers.Parser<StackGetter>)this.clsPath().$tilde((Function0)new RecipeParser$$anonfun$specGetter.RecipeParser$$anonfun$specGetter$1(this)).$tilde((Function0)new RecipeParser$$anonfun$specGetter.RecipeParser$$anonfun$specGetter$2(this)).$up$up((Function1)new RecipeParser$$anonfun$specGetter.RecipeParser$$anonfun$specGetter$3(this));
    }
    
    public Parsers.Parser<Product> spec() {
        return (Parsers.Parser<Product>)this.specBlock().$bar((Function0)new RecipeParser$$anonfun$spec.RecipeParser$$anonfun$spec$1(this)).$bar((Function0)new RecipeParser$$anonfun$spec.RecipeParser$$anonfun$spec$2(this)).$bar((Function0)new RecipeParser$$anonfun$spec.RecipeParser$$anonfun$spec$3(this)).$bar((Function0)new RecipeParser$$anonfun$spec.RecipeParser$$anonfun$spec$4(this)).$bar((Function0)new RecipeParser$$anonfun$spec.RecipeParser$$anonfun$spec$5(this));
    }
    
    public Parsers.Parser<Parsers$$tilde<Product, Option<Object>>> specWithCount() {
        return (Parsers.Parser<Parsers$$tilde<Product, Option<Object>>>)this.spec().$tilde((Function0)new RecipeParser$$anonfun$specWithCount.RecipeParser$$anonfun$specWithCount$1(this));
    }
    
    public Parsers.Parser<CndHaveMod> cndHaveMod() {
        return (Parsers.Parser<CndHaveMod>)this.literal("HaveMod").$tilde$greater((Function0)new RecipeParser$$anonfun$cndHaveMod.RecipeParser$$anonfun$cndHaveMod$1(this)).$up$up((Function1)CndHaveMod$.MODULE$);
    }
    
    public Parsers.Parser<CndHaveAPI> cndHaveAPI() {
        return (Parsers.Parser<CndHaveAPI>)this.literal("HaveAPI").$tilde$greater((Function0)new RecipeParser$$anonfun$cndHaveAPI.RecipeParser$$anonfun$cndHaveAPI$1(this)).$up$up((Function1)CndHaveAPI$.MODULE$);
    }
    
    public Parsers.Parser<CndHaveOD> cndHaveOD() {
        return (Parsers.Parser<CndHaveOD>)this.literal("HaveOD").$tilde$greater((Function0)new RecipeParser$$anonfun$cndHaveOD.RecipeParser$$anonfun$cndHaveOD$1(this)).$up$up((Function1)CndHaveOD$.MODULE$);
    }
    
    public Parsers.Parser<CndNOT> cndNOT() {
        return (Parsers.Parser<CndNOT>)this.literal("!").$tilde$greater((Function0)new RecipeParser$$anonfun$cndNOT.RecipeParser$$anonfun$cndNOT$1(this)).$up$up((Function1)CndNOT$.MODULE$);
    }
    
    public Parsers.Parser<CndOR> cndOR() {
        return (Parsers.Parser<CndOR>)this.literal("(").$tilde$greater((Function0)new RecipeParser$$anonfun$cndOR.RecipeParser$$anonfun$cndOR$1(this)).$tilde((Function0)new RecipeParser$$anonfun$cndOR.RecipeParser$$anonfun$cndOR$2(this)).$tilde((Function0)new RecipeParser$$anonfun$cndOR.RecipeParser$$anonfun$cndOR$3(this)).$less$tilde((Function0)new RecipeParser$$anonfun$cndOR.RecipeParser$$anonfun$cndOR$4(this)).$up$up((Function1)new RecipeParser$$anonfun$cndOR.RecipeParser$$anonfun$cndOR$5(this));
    }
    
    public Parsers.Parser<CndAND> cndAND() {
        return (Parsers.Parser<CndAND>)this.literal("(").$tilde$greater((Function0)new RecipeParser$$anonfun$cndAND.RecipeParser$$anonfun$cndAND$1(this)).$tilde((Function0)new RecipeParser$$anonfun$cndAND.RecipeParser$$anonfun$cndAND$2(this)).$tilde((Function0)new RecipeParser$$anonfun$cndAND.RecipeParser$$anonfun$cndAND$3(this)).$less$tilde((Function0)new RecipeParser$$anonfun$cndAND.RecipeParser$$anonfun$cndAND$4(this)).$up$up((Function1)new RecipeParser$$anonfun$cndAND.RecipeParser$$anonfun$cndAND$5(this));
    }
    
    public Parsers.Parser<Condition> condition() {
        return (Parsers.Parser<Condition>)this.cndHaveAPI().$bar((Function0)new RecipeParser$$anonfun$condition.RecipeParser$$anonfun$condition$1(this)).$bar((Function0)new RecipeParser$$anonfun$condition.RecipeParser$$anonfun$condition$2(this)).$bar((Function0)new RecipeParser$$anonfun$condition.RecipeParser$$anonfun$condition$3(this)).$bar((Function0)new RecipeParser$$anonfun$condition.RecipeParser$$anonfun$condition$4(this)).$bar((Function0)new RecipeParser$$anonfun$condition.RecipeParser$$anonfun$condition$5(this));
    }
    
    public Parsers.Parser<RsRecipes> recipesSubBlock() {
        return (Parsers.Parser<RsRecipes>)this.literal("recipes").$tilde$greater((Function0)new RecipeParser$$anonfun$recipesSubBlock.RecipeParser$$anonfun$recipesSubBlock$1(this)).$up$up((Function1)RsRecipes$.MODULE$);
    }
    
    public Parsers.Parser<CsRecipeBlock> recipesTopBlock() {
        return (Parsers.Parser<CsRecipeBlock>)this.literal("recipes").$tilde$greater((Function0)new RecipeParser$$anonfun$recipesTopBlock.RecipeParser$$anonfun$recipesTopBlock$1(this)).$up$up((Function1)CsRecipeBlock$.MODULE$);
    }
    
    public Parsers.Parser<RsConditional> conditionRecipes() {
        return (Parsers.Parser<RsConditional>)this.literal("if").$tilde$greater((Function0)new RecipeParser$$anonfun$conditionRecipes.RecipeParser$$anonfun$conditionRecipes$1(this)).$tilde((Function0)new RecipeParser$$anonfun$conditionRecipes.RecipeParser$$anonfun$conditionRecipes$2(this)).$tilde((Function0)new RecipeParser$$anonfun$conditionRecipes.RecipeParser$$anonfun$conditionRecipes$3(this)).$up$up((Function1)new RecipeParser$$anonfun$conditionRecipes.RecipeParser$$anonfun$conditionRecipes$4(this));
    }
    
    public Parsers.Parser<CsConditionalConfig> conditionConfig() {
        return (Parsers.Parser<CsConditionalConfig>)this.literal("if").$tilde$greater((Function0)new RecipeParser$$anonfun$conditionConfig.RecipeParser$$anonfun$conditionConfig$1(this)).$tilde((Function0)new RecipeParser$$anonfun$conditionConfig.RecipeParser$$anonfun$conditionConfig$2(this)).$tilde((Function0)new RecipeParser$$anonfun$conditionConfig.RecipeParser$$anonfun$conditionConfig$3(this)).$up$up((Function1)new RecipeParser$$anonfun$conditionConfig.RecipeParser$$anonfun$conditionConfig$4(this));
    }
    
    public Parsers.Parser<CsRecipeBlock> conditionBridge() {
        return (Parsers.Parser<CsRecipeBlock>)this.conditionRecipes().$up$up((Function1)new RecipeParser$$anonfun$conditionBridge.RecipeParser$$anonfun$conditionBridge$1(this));
    }
    
    public Parsers.Parser<RsCharAssign> charSpec() {
        return (Parsers.Parser<RsCharAssign>)this.recipeChar().$tilde((Function0)new RecipeParser$$anonfun$charSpec.RecipeParser$$anonfun$charSpec$1(this)).$tilde((Function0)new RecipeParser$$anonfun$charSpec.RecipeParser$$anonfun$charSpec$2(this)).$up$up((Function1)new RecipeParser$$anonfun$charSpec.RecipeParser$$anonfun$charSpec$3(this));
    }
    
    public Parsers.Parser<RsClassMacro> classMacro() {
        return (Parsers.Parser<RsClassMacro>)this.literal("def").$tilde$greater((Function0)new RecipeParser$$anonfun$classMacro.RecipeParser$$anonfun$classMacro$1(this)).$less$tilde((Function0)new RecipeParser$$anonfun$classMacro.RecipeParser$$anonfun$classMacro$2(this)).$tilde((Function0)new RecipeParser$$anonfun$classMacro.RecipeParser$$anonfun$classMacro$3(this)).$up$up((Function1)new RecipeParser$$anonfun$classMacro.RecipeParser$$anonfun$classMacro$4(this));
    }
    
    public Parsers.Parser<RsRecipeShaped> recipeShaped3x3() {
        return (Parsers.Parser<RsRecipeShaped>)this.recipeTriplet().$tilde((Function0)new RecipeParser$$anonfun$recipeShaped3x3.RecipeParser$$anonfun$recipeShaped3x3$1(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeShaped3x3.RecipeParser$$anonfun$recipeShaped3x3$2(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeShaped3x3.RecipeParser$$anonfun$recipeShaped3x3$3(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeShaped3x3.RecipeParser$$anonfun$recipeShaped3x3$4(this));
    }
    
    public Parsers.Parser<RsRecipeShaped> recipeShaped2x2() {
        return (Parsers.Parser<RsRecipeShaped>)this.recipeDuplet().$tilde((Function0)new RecipeParser$$anonfun$recipeShaped2x2.RecipeParser$$anonfun$recipeShaped2x2$1(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeShaped2x2.RecipeParser$$anonfun$recipeShaped2x2$2(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeShaped2x2.RecipeParser$$anonfun$recipeShaped2x2$3(this));
    }
    
    public Parsers.Parser<RsRecipeShaped> recipeShaped9() {
        return (Parsers.Parser<RsRecipeShaped>)this.recipeTriplet().$tilde((Function0)new RecipeParser$$anonfun$recipeShaped9.RecipeParser$$anonfun$recipeShaped9$1(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeShaped9.RecipeParser$$anonfun$recipeShaped9$2(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeShaped9.RecipeParser$$anonfun$recipeShaped9$3(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeShaped9.RecipeParser$$anonfun$recipeShaped9$4(this));
    }
    
    public Parsers.Parser<RsRecipeShapeless> recipeShapeless() {
        return (Parsers.Parser<RsRecipeShapeless>)this.literal("shapeless").$tilde$greater((Function0)new RecipeParser$$anonfun$recipeShapeless.RecipeParser$$anonfun$recipeShapeless$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$recipeShapeless.RecipeParser$$anonfun$recipeShapeless$2(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeShapeless.RecipeParser$$anonfun$recipeShapeless$3(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeShapeless.RecipeParser$$anonfun$recipeShapeless$4(this));
    }
    
    public Parsers.Parser<RsRecipeSmelting> recipeSmelting() {
        return (Parsers.Parser<RsRecipeSmelting>)this.literal("smelt").$tilde$greater((Function0)new RecipeParser$$anonfun$recipeSmelting.RecipeParser$$anonfun$recipeSmelting$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$recipeSmelting.RecipeParser$$anonfun$recipeSmelting$2(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeSmelting.RecipeParser$$anonfun$recipeSmelting$3(this)).$tilde((Function0)new RecipeParser$$anonfun$recipeSmelting.RecipeParser$$anonfun$recipeSmelting$4(this)).$up$up((Function1)new RecipeParser$$anonfun$recipeSmelting.RecipeParser$$anonfun$recipeSmelting$5(this));
    }
    
    public Parsers.Parser<RsRegOredict> regOreDict() {
        return (Parsers.Parser<RsRegOredict>)this.literal("regOreDict").$tilde$greater((Function0)new RecipeParser$$anonfun$regOreDict.RecipeParser$$anonfun$regOreDict$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$regOreDict.RecipeParser$$anonfun$regOreDict$2(this)).$tilde((Function0)new RecipeParser$$anonfun$regOreDict.RecipeParser$$anonfun$regOreDict$3(this)).$tilde((Function0)new RecipeParser$$anonfun$regOreDict.RecipeParser$$anonfun$regOreDict$4(this)).$up$up((Function1)new RecipeParser$$anonfun$regOreDict.RecipeParser$$anonfun$regOreDict$5(this));
    }
    
    public Parsers.Parser<CsClearRecipes> clearRecipes() {
        return (Parsers.Parser<CsClearRecipes>)this.literal("clearRecipes").$tilde$greater((Function0)new RecipeParser$$anonfun$clearRecipes.RecipeParser$$anonfun$clearRecipes$1(this)).$tilde$greater((Function0)new RecipeParser$$anonfun$clearRecipes.RecipeParser$$anonfun$clearRecipes$2(this)).$up$up((Function1)CsClearRecipes$.MODULE$);
    }
    
    public Parsers.Parser<RecipeStatement> recipeStatement() {
        return (Parsers.Parser<RecipeStatement>)this.charSpec().$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$1(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$2(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$3(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$4(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$5(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$6(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$7(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$8(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$9(this)).$bar((Function0)new RecipeParser$$anonfun$recipeStatement.RecipeParser$$anonfun$recipeStatement$10(this));
    }
    
    public Parsers.Parser<ConfigStatement> configStatement() {
        return (Parsers.Parser<ConfigStatement>)this.recipesTopBlock().$bar((Function0)new RecipeParser$$anonfun$configStatement.RecipeParser$$anonfun$configStatement$1(this)).$bar((Function0)new RecipeParser$$anonfun$configStatement.RecipeParser$$anonfun$configStatement$2(this)).$bar((Function0)new RecipeParser$$anonfun$configStatement.RecipeParser$$anonfun$configStatement$3(this));
    }
    
    public Parsers.Parser<List<ConfigStatement>> configStatements() {
        return (Parsers.Parser<List<ConfigStatement>>)this.configStatement().$times();
    }
    
    public Parsers.Parser<List<RecipeStatement>> recipeStatements() {
        return (Parsers.Parser<List<RecipeStatement>>)this.recipeStatement().$times();
    }
    
    public List<ConfigStatement> doParse(final java.io.Reader r) {
        final Parsers.ParseResult<List<ConfigStatement>> all = this.parseAll(this.configStatements(), r);
        if (all instanceof Parsers.Success) {
            final List res = (List)((Parsers.Success)all).result();
            return (List<ConfigStatement>)res;
        }
        final Option unapply = this.NoSuccess().unapply((Parsers.ParseResult)all);
        if (unapply.isEmpty()) {
            throw new MatchError((Object)all);
        }
        final String msg = (String)((Tuple2)unapply.get())._1();
        final Reader next = (Reader)((Tuple2)unapply.get())._2();
        throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Config parsing failed at %s: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { next.pos(), msg })));
    }
    
    public RecipeParser() {
        Parsers$class.$init$((Parsers)this);
        RegexParsers$class.$init$((RegexParsers)this);
        JavaTokenParsers$class.$init$((JavaTokenParsers)this);
        this.whiteSpace = new StringOps(Predef$.MODULE$.augmentString("(\\s|//.*|(?m)/\\*(\\*(?!/)|[^*])*\\*/)+")).r();
    }
}
