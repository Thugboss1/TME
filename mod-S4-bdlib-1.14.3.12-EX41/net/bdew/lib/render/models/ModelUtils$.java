// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import scala.collection.GenTraversableOnce;
import scala.collection.JavaConversions$;
import scala.Function1;
import scala.collection.immutable.List$;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.collection.immutable.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public final class ModelUtils$
{
    public static final ModelUtils$ MODULE$;
    
    static {
        new ModelUtils$();
    }
    
    public List<BakedQuad> getAllQuads(final IBakedModel model, final IBlockState bs) {
        return (List<BakedQuad>)((List)Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).toList().flatMap((Function1)new ModelUtils$$anonfun$getAllQuads.ModelUtils$$anonfun$getAllQuads$1(model, bs), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)JavaConversions$.MODULE$.asScalaBuffer(model.func_188616_a(bs, (EnumFacing)null, 0L)), List$.MODULE$.canBuildFrom());
    }
    
    private ModelUtils$() {
        MODULE$ = this;
    }
}
