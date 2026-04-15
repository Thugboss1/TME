// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.gui;

import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001e3Q!\u0001\u0002\u0002\u0002-\u0011ABU3dSB,w+\u001b3hKRT!a\u0001\u0003\u0002\u0007\u001d,\u0018N\u0003\u0002\u0006\r\u00059!.Z5cK\u0016\u001c(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g\u0011!\u0019\u0002A!b\u0001\n\u0003!\u0012!\u0001=\u0016\u0003U\u0001\"!\u0004\f\n\u0005]q!aA%oi\"A\u0011\u0004\u0001B\u0001B\u0003%Q#\u0001\u0002yA!A1\u0004\u0001BC\u0002\u0013\u0005A#A\u0001z\u0011!i\u0002A!A!\u0002\u0013)\u0012AA=!\u0011!y\u0002A!b\u0001\n\u0003!\u0012!A<\t\u0011\u0005\u0002!\u0011!Q\u0001\nU\t!a\u001e\u0011\t\u0011\r\u0002!Q1A\u0005\u0002Q\t\u0011\u0001\u001b\u0005\tK\u0001\u0011\t\u0011)A\u0005+\u0005\u0011\u0001\u000e\t\u0005\u0006O\u0001!\t\u0001K\u0001\u0007y%t\u0017\u000e\u001e \u0015\u000b%ZC&\f\u0018\u0011\u0005)\u0002Q\"\u0001\u0002\t\u000bM1\u0003\u0019A\u000b\t\u000bm1\u0003\u0019A\u000b\t\u000b}1\u0003\u0019A\u000b\t\u000b\r2\u0003\u0019A\u000b\t\u000bA\u0002a\u0011A\u0019\u0002\t\u0011\u0014\u0018m\u001e\u000b\u0004eU:\u0004CA\u00074\u0013\t!dB\u0001\u0003V]&$\b\"\u0002\u001c0\u0001\u0004)\u0012AA7y\u0011\u0015At\u00061\u0001\u0016\u0003\ti\u0017\u0010C\u0003;\u0001\u0019\u00051(A\u0004dY&\u001c7.\u001a3\u0015\u0007qz\u0004\t\u0005\u0002\u000e{%\u0011aH\u0004\u0002\b\u0005>|G.Z1o\u0011\u00151\u0014\b1\u0001\u0016\u0011\u0015A\u0014\b1\u0001\u0016\u0011\u0015\u0011\u0005A\"\u0001D\u0003)9W\r\u001e+p_2$\u0018\u000e\u001d\u000b\u0004\t^C\u0006cA#N!:\u0011ai\u0013\b\u0003\u000f*k\u0011\u0001\u0013\u0006\u0003\u0013*\ta\u0001\u0010:p_Rt\u0014\"A\b\n\u00051s\u0011a\u00029bG.\fw-Z\u0005\u0003\u001d>\u0013A\u0001T5ti*\u0011AJ\u0004\t\u0003#Rs!!\u0004*\n\u0005Ms\u0011A\u0002)sK\u0012,g-\u0003\u0002V-\n11\u000b\u001e:j]\u001eT!a\u0015\b\t\u000bY\n\u0005\u0019A\u000b\t\u000ba\n\u0005\u0019A\u000b")
public abstract class RecipeWidget
{
    private final int x;
    private final int y;
    private final int w;
    private final int h;
    
    public int x() {
        return this.x;
    }
    
    public int y() {
        return this.y;
    }
    
    public int w() {
        return this.w;
    }
    
    public int h() {
        return this.h;
    }
    
    public abstract void draw(final int p0, final int p1);
    
    public abstract boolean clicked(final int p0, final int p1);
    
    public abstract List<String> getTooltip(final int p0, final int p1);
    
    public RecipeWidget(final int x, final int y, final int w, final int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }
}
