// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import scala.runtime.BoxesRunTime;
import scala.runtime.AbstractFunction4;
import scala.Serializable;
import scala.Function2;
import scala.collection.LinearSeqOptimized;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import scala.Function4;

public final class ModelProcessing$
{
    public static final ModelProcessing$ MODULE$;
    private final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> NOOP;
    
    static {
        new ModelProcessing$();
    }
    
    public Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> NOOP() {
        return this.NOOP;
    }
    
    public Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> combine(final scala.collection.immutable.List<Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>> list) {
        return (Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>)(list.isEmpty() ? this.NOOP() : ((list.length() == 1) ? list.head() : ((Function4)((LinearSeqOptimized)list.tail()).foldLeft(list.head(), (Function2)new ModelProcessing$$anonfun$combine.ModelProcessing$$anonfun$combine$1()))));
    }
    
    private ModelProcessing$() {
        MODULE$ = this;
        this.NOOP = (Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>)new Serializable() {
            public final List<BakedQuad> apply(final IBlockState x$2, final EnumFacing x$3, final long x$4, final List<BakedQuad> l) {
                return l;
            }
        };
    }
}
