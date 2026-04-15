// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple6;
import scala.Option;
import scala.Serializable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import scala.runtime.AbstractFunction6;

public final class TQuad$ extends AbstractFunction6<List4<TVertex>, EnumFacing, TextureAtlasSprite, Object, Object, Object, TQuad> implements Serializable
{
    public static final TQuad$ MODULE$;
    
    static {
        new TQuad$();
    }
    
    public final String toString() {
        return "TQuad";
    }
    
    public TQuad apply(final List4<TVertex> vertexes, final EnumFacing face, final TextureAtlasSprite sprite, final int tint, final boolean shading, final boolean diffuseLighting) {
        return new TQuad(vertexes, face, sprite, tint, shading, diffuseLighting);
    }
    
    public Option<Tuple6<List4<TVertex>, EnumFacing, TextureAtlasSprite, Object, Object, Object>> unapply(final TQuad x$0) {
        return (Option<Tuple6<List4<TVertex>, EnumFacing, TextureAtlasSprite, Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple6((Object)x$0.vertexes(), (Object)x$0.face(), (Object)x$0.sprite(), (Object)BoxesRunTime.boxToInteger(x$0.tint()), (Object)BoxesRunTime.boxToBoolean(x$0.shading()), (Object)BoxesRunTime.boxToBoolean(x$0.diffuseLighting()))));
    }
    
    public int apply$default$4() {
        return -1;
    }
    
    public boolean apply$default$5() {
        return true;
    }
    
    public boolean apply$default$6() {
        return true;
    }
    
    public int $lessinit$greater$default$4() {
        return -1;
    }
    
    public boolean $lessinit$greater$default$5() {
        return true;
    }
    
    public boolean $lessinit$greater$default$6() {
        return true;
    }
    
    private Object readResolve() {
        return TQuad$.MODULE$;
    }
    
    private TQuad$() {
        MODULE$ = this;
    }
}
