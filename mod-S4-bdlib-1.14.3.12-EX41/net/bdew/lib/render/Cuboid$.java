// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.MatchError;
import net.bdew.lib.render.primitive.List4;
import net.bdew.lib.render.primitive.Quad;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Map;
import scala.Function1;
import scala.collection.immutable.List$;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import net.bdew.lib.render.primitive.TQuad;
import scala.collection.immutable.List;
import net.minecraftforge.common.model.ITransformation;
import net.bdew.lib.render.primitive.Texture;
import net.bdew.lib.render.primitive.Vertex;
import net.minecraftforge.common.model.TRSRTransformation;

public final class Cuboid$
{
    public static final Cuboid$ MODULE$;
    private final TRSRTransformation identity;
    
    static {
        new Cuboid$();
    }
    
    private TRSRTransformation identity() {
        return this.identity;
    }
    
    public List<TQuad> cuboidAsList(final Vertex v1, final Vertex v2, final Texture texture, final ITransformation trans, final int tint) {
        return (List<TQuad>)Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).toList().map((Function1)new Cuboid$$anonfun$cuboidAsList.Cuboid$$anonfun$cuboidAsList$1(v1, v2, texture, trans, tint), List$.MODULE$.canBuildFrom());
    }
    
    public ITransformation cuboidAsList$default$4() {
        return (ITransformation)this.identity();
    }
    
    public int cuboidAsList$default$5() {
        return -1;
    }
    
    public Map<EnumFacing, TQuad> cuboidAsMap(final Vertex v1, final Vertex v2, final Texture texture, final ITransformation trans, final int tint) {
        return (Map<EnumFacing, TQuad>)((TraversableOnce)Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).toList().map((Function1)new Cuboid$$anonfun$cuboidAsMap.Cuboid$$anonfun$cuboidAsMap$1(v1, v2, texture, trans, tint), List$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
    }
    
    public ITransformation cuboidAsMap$default$4() {
        return (ITransformation)this.identity();
    }
    
    public int cuboidAsMap$default$5() {
        return -1;
    }
    
    public TQuad face(final Vertex v1, final Vertex v2, final EnumFacing f, final Texture texture, final ITransformation trans, final int tint) {
        final Quad qual$1 = this.face(v1, v2, f);
        final Texture x$1 = texture;
        final int x$2 = tint;
        final boolean x$3 = qual$1.withTexture$default$3();
        final boolean x$4 = qual$1.withTexture$default$4();
        return qual$1.withTexture(x$1, x$2, x$3, x$4).applyTransformation(trans);
    }
    
    public Quad face(final Vertex v1, final Vertex v2, final EnumFacing f) {
        Quad quad;
        if (EnumFacing.SOUTH.equals(f)) {
            quad = new Quad(new List4<Vertex>(new Vertex(v1.x(), v2.y(), v2.z()), new Vertex(v1.x(), v1.y(), v2.z()), new Vertex(v2.x(), v1.y(), v2.z()), new Vertex(v2.x(), v2.y(), v2.z())), f);
        }
        else if (EnumFacing.NORTH.equals(f)) {
            quad = new Quad(new List4<Vertex>(new Vertex(v2.x(), v2.y(), v1.z()), new Vertex(v2.x(), v1.y(), v1.z()), new Vertex(v1.x(), v1.y(), v1.z()), new Vertex(v1.x(), v2.y(), v1.z())), f);
        }
        else if (EnumFacing.EAST.equals(f)) {
            quad = new Quad(new List4<Vertex>(new Vertex(v2.x(), v2.y(), v2.z()), new Vertex(v2.x(), v1.y(), v2.z()), new Vertex(v2.x(), v1.y(), v1.z()), new Vertex(v2.x(), v2.y(), v1.z())), f);
        }
        else if (EnumFacing.WEST.equals(f)) {
            quad = new Quad(new List4<Vertex>(new Vertex(v1.x(), v2.y(), v1.z()), new Vertex(v1.x(), v1.y(), v1.z()), new Vertex(v1.x(), v1.y(), v2.z()), new Vertex(v1.x(), v2.y(), v2.z())), f);
        }
        else if (EnumFacing.UP.equals(f)) {
            quad = new Quad(new List4<Vertex>(new Vertex(v1.x(), v2.y(), v1.z()), new Vertex(v1.x(), v2.y(), v2.z()), new Vertex(v2.x(), v2.y(), v2.z()), new Vertex(v2.x(), v2.y(), v1.z())), f);
        }
        else {
            if (!EnumFacing.DOWN.equals(f)) {
                throw new MatchError((Object)f);
            }
            quad = new Quad(new List4<Vertex>(new Vertex(v1.x(), v1.y(), v2.z()), new Vertex(v1.x(), v1.y(), v1.z()), new Vertex(v2.x(), v1.y(), v1.z()), new Vertex(v2.x(), v1.y(), v2.z())), f);
        }
        return quad;
    }
    
    public ITransformation face$default$5() {
        return (ITransformation)this.identity();
    }
    
    public int face$default$6() {
        return -1;
    }
    
    private Cuboid$() {
        MODULE$ = this;
        this.identity = TRSRTransformation.identity();
    }
}
