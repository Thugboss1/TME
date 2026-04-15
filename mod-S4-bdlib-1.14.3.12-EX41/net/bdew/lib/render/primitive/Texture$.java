// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.Serializable;

public final class Texture$ implements Serializable
{
    public static final Texture$ MODULE$;
    
    static {
        new Texture$();
    }
    
    public Texture apply(final TextureAtlasSprite sprite) {
        return this.apply(sprite, new UV(0.0f, 0.0f), new UV(16.0f, 16.0f));
    }
    
    public Texture apply(final TextureAtlasSprite sprite, final UV uv1, final UV uv2) {
        return new Texture(sprite, new List4<UV>(new UV(uv1.u(), uv1.v()), new UV(uv1.u(), uv2.v()), new UV(uv2.u(), uv2.v()), new UV(uv2.u(), uv1.v())));
    }
    
    public Texture apply(final TextureAtlasSprite sprite, final List4<UV> uv) {
        return new Texture(sprite, uv);
    }
    
    public Option<Tuple2<TextureAtlasSprite, List4<UV>>> unapply(final Texture x$0) {
        return (Option<Tuple2<TextureAtlasSprite, List4<UV>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.sprite(), (Object)x$0.uv())));
    }
    
    private Object readResolve() {
        return Texture$.MODULE$;
    }
    
    private Texture$() {
        MODULE$ = this;
    }
}
