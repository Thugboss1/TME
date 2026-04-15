// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.Predef$;
import scala.Predef;
import net.minecraft.client.renderer.vertex.VertexFormat;
import scala.collection.immutable.Map;

public final class VertexFormatHelper$
{
    public static final VertexFormatHelper$ MODULE$;
    private Map<VertexFormat, VertexFormatHelper> cache;
    
    static {
        new VertexFormatHelper$();
    }
    
    public Map<VertexFormat, VertexFormatHelper> cache() {
        return this.cache;
    }
    
    public void cache_$eq(final Map<VertexFormat, VertexFormatHelper> x$1) {
        this.cache = x$1;
    }
    
    public VertexFormatHelper get(final VertexFormat f) {
        VertexFormatHelper vertexFormatHelper;
        if (this.cache().isDefinedAt((Object)f)) {
            vertexFormatHelper = (VertexFormatHelper)this.cache().apply((Object)f);
        }
        else {
            final VertexFormatHelper helper = new VertexFormatHelper(f);
            this.cache_$eq((Map<VertexFormat, VertexFormatHelper>)this.cache().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)f), (Object)helper)));
            vertexFormatHelper = helper;
        }
        return vertexFormatHelper;
    }
    
    private VertexFormatHelper$() {
        MODULE$ = this;
        this.cache = (Map<VertexFormat, VertexFormatHelper>)Predef$.MODULE$.Map().empty();
    }
}
