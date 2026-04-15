// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.client.Minecraft;
import scala.runtime.BoxesRunTime;
import net.minecraft.util.ResourceLocation;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00194A!\u0001\u0002\u0001\u0017\t11\u000b\u001d:ji\u0016T!a\u0001\u0003\u0002\u0007\u001d,\u0018N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0004\u00011\u0011\u0002CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0005\u0002\u0014)5\t!!\u0003\u0002\u0016\u0005\t9A+\u001a=ukJ,\u0007\u0002C\f\u0001\u0005\u000b\u0007I\u0011\u0001\r\u0002\u0011I,7o\\;sG\u0016,\u0012!\u0007\t\u00035}i\u0011a\u0007\u0006\u00039u\tA!\u001e;jY*\u0011a\u0004C\u0001\n[&tWm\u0019:bMRL!\u0001I\u000e\u0003!I+7o\\;sG\u0016dunY1uS>t\u0007\u0002\u0003\u0012\u0001\u0005\u0003\u0005\u000b\u0011B\r\u0002\u0013I,7o\\;sG\u0016\u0004\u0003\u0002\u0003\u0013\u0001\u0005\u0003\u0005\u000b\u0011B\u0013\u0002\u0003I\u0004\"AJ\u0015\u000f\u0005M9\u0013B\u0001\u0015\u0003\u0003\u001d\u0001\u0018mY6bO\u0016L!AK\u0016\u0003\tI+7\r\u001e\u0006\u0003Q\tA\u0001\"\f\u0001\u0003\u0002\u0003\u0006IAL\u0001\u0006g\u000e\fG.\u001a\t\u0003\u001b=J!\u0001\r\b\u0003\u0007%sG\u000fC\u00033\u0001\u0011\u00051'\u0001\u0004=S:LGO\u0010\u000b\u0005iU2t\u0007\u0005\u0002\u0014\u0001!)q#\ra\u00013!)A%\ra\u0001K!9Q&\rI\u0001\u0002\u0004q\u0003bB\u001d\u0001\u0005\u0004%\tAO\u0001\u0005e\u0016\u001cG/F\u0001<!\r\u0019BHP\u0005\u0003{\t\u0011\u0001BQ1tKJ+7\r\u001e\t\u0003\u001b}J!\u0001\u0011\b\u0003\u000b\u0019cw.\u0019;\t\r\t\u0003\u0001\u0015!\u0003<\u0003\u0015\u0011Xm\u0019;!\u0011\u0015!\u0005\u0001\"\u0001F\u0003\t)\u0018'F\u0001?\u0011\u00159\u0005\u0001\"\u0001F\u0003\t)(\u0007C\u0003J\u0001\u0011\u0005Q)\u0001\u0002wc!)1\n\u0001C\u0001\u000b\u0006\u0011aO\r\u0005\u0006\u001b\u0002!\tAT\u0001\u0005E&tG\rF\u0001P!\ti\u0001+\u0003\u0002R\u001d\t!QK\\5u\u000f\u001d\u0019&!!A\t\u0002Q\u000baa\u00159sSR,\u0007CA\nV\r\u001d\t!!!A\t\u0002Y\u001b\"!\u0016\u0007\t\u000bI*F\u0011\u0001-\u0015\u0003QCqAW+\u0012\u0002\u0013\u00051,A\u000e%Y\u0016\u001c8/\u001b8ji\u0012:'/Z1uKJ$C-\u001a4bk2$HeM\u000b\u00029*\u0012a&X\u0016\u0002=B\u0011q\fZ\u0007\u0002A*\u0011\u0011MY\u0001\nk:\u001c\u0007.Z2lK\u0012T!a\u0019\b\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002fA\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3")
public class Sprite implements Texture
{
    private final ResourceLocation resource;
    private final BaseRect<Object> rect;
    
    public static int $lessinit$greater$default$3() {
        return Sprite$.MODULE$.$lessinit$greater$default$3();
    }
    
    public ResourceLocation resource() {
        return this.resource;
    }
    
    public BaseRect<Object> rect() {
        return this.rect;
    }
    
    @Override
    public float u1() {
        return BoxesRunTime.unboxToFloat(this.rect().x1());
    }
    
    @Override
    public float u2() {
        return BoxesRunTime.unboxToFloat(this.rect().x2());
    }
    
    @Override
    public float v1() {
        return BoxesRunTime.unboxToFloat(this.rect().y1());
    }
    
    @Override
    public float v2() {
        return BoxesRunTime.unboxToFloat(this.rect().y2());
    }
    
    @Override
    public void bind() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.resource());
    }
    
    public Sprite(final ResourceLocation resource, final BaseRect<Object> r, final int scale) {
        this.resource = resource;
        this.rect = package$.MODULE$.Rect(BoxesRunTime.unboxToFloat(r.x()) / scale, BoxesRunTime.unboxToFloat(r.y()) / scale, BoxesRunTime.unboxToFloat(r.w()) / scale, BoxesRunTime.unboxToFloat(r.h()) / scale);
    }
}
