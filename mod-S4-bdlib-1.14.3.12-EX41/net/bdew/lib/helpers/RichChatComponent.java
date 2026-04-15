// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.helpers;

import net.minecraft.util.text.TextFormatting;
import scala.runtime.BoxedUnit;
import net.minecraft.util.text.Style;
import scala.Function1;
import net.minecraft.util.text.ITextComponent;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]3A!\u0001\u0002\u0001\u0017\t\t\"+[2i\u0007\"\fGoQ8na>tWM\u001c;\u000b\u0005\r!\u0011a\u00025fYB,'o\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0003\u0005\u0014\u0001\t\u0005\t\u0015!\u0003\u0015\u0003\u00051\bCA\u000b\u001d\u001b\u00051\"BA\f\u0019\u0003\u0011!X\r\u001f;\u000b\u0005eQ\u0012\u0001B;uS2T!a\u0007\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u000f\u0017\u00059IE+\u001a=u\u0007>l\u0007o\u001c8f]RDQa\b\u0001\u0005\u0002\u0001\na\u0001P5oSRtDCA\u0011$!\t\u0011\u0003!D\u0001\u0003\u0011\u0015\u0019b\u00041\u0001\u0015\u0011\u0015)\u0003\u0001\"\u0001'\u0003\u0011!\u0013-\u001c9\u0015\u0005Q9\u0003\"\u0002\u0015%\u0001\u0004!\u0012\u0001\u0002;iCRDQA\u000b\u0001\u0005\n-\n!\"\u00199qYf\u001cF/\u001f7f)\t!B\u0006C\u0003.S\u0001\u0007a&A\u0001g!\u0011iq&\r\u001b\n\u0005Ar!!\u0003$v]\u000e$\u0018n\u001c82!\t)\"'\u0003\u00024-\t)1\u000b^=mKB\u0011Q\"N\u0005\u0003m9\u0011A!\u00168ji\")\u0001\b\u0001C\u0001s\u0005A1/\u001a;D_2|'\u000f\u0006\u0002\u0015u!)1h\u000ea\u0001y\u0005\t1\r\u0005\u0002\u0016{%\u0011aH\u0006\u0002\u000f)\u0016DHOR8s[\u0006$H/\u001b8h\u0011\u0015\u0001\u0005\u0001\"\u0001B\u0003\u001d\u0019X\r\u001e\"pY\u0012$\"\u0001\u0006\"\t\u000b\r{\u0004\u0019\u0001#\u0002\u0003\t\u0004\"!D#\n\u0005\u0019s!a\u0002\"p_2,\u0017M\u001c\u0005\u0006\u0011\u0002!\t!S\u0001\ng\u0016$\u0018\n^1mS\u000e$\"\u0001\u0006&\t\u000b\r;\u0005\u0019\u0001#\t\u000b1\u0003A\u0011A'\u0002\u001bM,Go\u00142gkN\u001c\u0017\r^3e)\t!b\nC\u0003D\u0017\u0002\u0007A\tC\u0003Q\u0001\u0011\u0005\u0011+\u0001\ttKR\u001cFO]5lKRD'o\\;hQR\u0011AC\u0015\u0005\u0006\u0007>\u0003\r\u0001\u0012\u0005\u0006)\u0002!\t!V\u0001\u000eg\u0016$XK\u001c3fe2Lg.\u001a3\u0015\u0005Q1\u0006\"B\"T\u0001\u0004!\u0005")
public class RichChatComponent
{
    private final ITextComponent v;
    
    public ITextComponent $amp(final ITextComponent that) {
        return this.v.func_150257_a(that);
    }
    
    private ITextComponent applyStyle(final Function1<Style, BoxedUnit> f) {
        f.apply((Object)this.v.func_150256_b());
        return this.v;
    }
    
    public ITextComponent setColor(final TextFormatting c) {
        return this.applyStyle((Function1<Style, BoxedUnit>)new RichChatComponent$$anonfun$setColor.RichChatComponent$$anonfun$setColor$1(this, c));
    }
    
    public ITextComponent setBold(final boolean b) {
        return this.applyStyle((Function1<Style, BoxedUnit>)new RichChatComponent$$anonfun$setBold.RichChatComponent$$anonfun$setBold$1(this, b));
    }
    
    public ITextComponent setItalic(final boolean b) {
        return this.applyStyle((Function1<Style, BoxedUnit>)new RichChatComponent$$anonfun$setItalic.RichChatComponent$$anonfun$setItalic$1(this, b));
    }
    
    public ITextComponent setObfuscated(final boolean b) {
        return this.applyStyle((Function1<Style, BoxedUnit>)new RichChatComponent$$anonfun$setObfuscated.RichChatComponent$$anonfun$setObfuscated$1(this, b));
    }
    
    public ITextComponent setStrikethrough(final boolean b) {
        return this.applyStyle((Function1<Style, BoxedUnit>)new RichChatComponent$$anonfun$setStrikethrough.RichChatComponent$$anonfun$setStrikethrough$1(this, b));
    }
    
    public ITextComponent setUnderlined(final boolean b) {
        return this.applyStyle((Function1<Style, BoxedUnit>)new RichChatComponent$$anonfun$setUnderlined.RichChatComponent$$anonfun$setUnderlined$1(this, b));
    }
    
    public RichChatComponent(final ITextComponent v) {
        this.v = v;
    }
}
