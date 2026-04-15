// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.runtime.BoxesRunTime;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001q2A!\u0001\u0002\u0001\u0017\t\u0019\u0012J\u001c;feB|G.\u0019;fIR+\u0007\u0010^;sK*\u00111\u0001B\u0001\u0004OVL'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u0019I\u0001\"!\u0004\t\u000e\u00039Q\u0011aD\u0001\u0006g\u000e\fG.Y\u0005\u0003#9\u0011a!\u00118z%\u00164\u0007CA\n\u0015\u001b\u0005\u0011\u0011BA\u000b\u0003\u0005\u001d!V\r\u001f;ve\u0016D\u0001b\u0006\u0001\u0003\u0006\u0004%\t\u0001G\u0001\bi\u0016DH/\u001e:f+\u0005\u0011\u0002\u0002\u0003\u000e\u0001\u0005\u0003\u0005\u000b\u0011\u0002\n\u0002\u0011Q,\u0007\u0010^;sK\u0002B\u0001\u0002\b\u0001\u0003\u0002\u0003\u0006I!H\u0001\u0005e\u0016\u001cG\u000f\u0005\u0002\u001fC9\u00111cH\u0005\u0003A\t\tq\u0001]1dW\u0006<W-\u0003\u0002#G\t!!+Z2u\u0015\t\u0001#\u0001C\u0003&\u0001\u0011\u0005a%\u0001\u0004=S:LGO\u0010\u000b\u0004O!J\u0003CA\n\u0001\u0011\u00159B\u00051\u0001\u0013\u0011\u0015aB\u00051\u0001\u001e\u0011\u0015Y\u0003\u0001\"\u0001-\u0003\u0011\u0011\u0017N\u001c3\u0015\u00035\u0002\"!\u0004\u0018\n\u0005=r!\u0001B+oSRDQ!\r\u0001\u0005\u0002I\n!!^\u0019\u0016\u0003M\u0002\"!\u0004\u001b\n\u0005Ur!!\u0002$m_\u0006$\b\"B\u001c\u0001\t\u0003\u0011\u0014AA;3\u0011\u0015I\u0004\u0001\"\u00013\u0003\t1\u0018\u0007C\u0003<\u0001\u0011\u0005!'\u0001\u0002we\u0001")
public class InterpolatedTexture implements Texture
{
    private final Texture texture;
    private final BaseRect<Object> rect;
    
    public Texture texture() {
        return this.texture;
    }
    
    @Override
    public void bind() {
        this.texture().bind();
    }
    
    @Override
    public float u1() {
        return BoxesRunTime.unboxToFloat(this.rect.x1()) * (this.texture().u2() - this.texture().u1()) + this.texture().u1();
    }
    
    @Override
    public float u2() {
        return BoxesRunTime.unboxToFloat(this.rect.x2()) * (this.texture().u2() - this.texture().u1()) + this.texture().u1();
    }
    
    @Override
    public float v1() {
        return BoxesRunTime.unboxToFloat(this.rect.y1()) * (this.texture().v2() - this.texture().v1()) + this.texture().v1();
    }
    
    @Override
    public float v2() {
        return BoxesRunTime.unboxToFloat(this.rect.y2()) * (this.texture().v2() - this.texture().v1()) + this.texture().v1();
    }
    
    public InterpolatedTexture(final Texture texture, final BaseRect<Object> rect) {
        this.texture = texture;
        this.rect = rect;
    }
}
