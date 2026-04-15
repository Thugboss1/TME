// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model;

import codechicken.lib.vec.uv.UVTransformation;
import codechicken.lib.util.VertexDataUtils;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.lib.colour.Colour;
import codechicken.lib.colour.ColourRGBA;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;

public class PlanarFaceBakery
{
    public static BakedQuad bakeFace(final EnumFacing face, final TextureAtlasSprite sprite) {
        return bakeFace(face, sprite, DefaultVertexFormats.field_176599_b);
    }
    
    public static BakedQuad bakeFace(final EnumFacing face, final TextureAtlasSprite sprite, final VertexFormat format) {
        return bakeFace(face, sprite, format, -1);
    }
    
    public static BakedQuad bakeFace(final EnumFacing face, final TextureAtlasSprite sprite, final VertexFormat format, final int colour) {
        return bakeFace(face, sprite, format, new ColourRGBA(colour));
    }
    
    public static BakedQuad bakeFace(final EnumFacing face, final TextureAtlasSprite sprite, final VertexFormat format, final Colour colour) {
        final UVTransformation t = new IconTransformation(sprite);
        final double x1 = Cuboid6.full.min.x;
        final double x2 = Cuboid6.full.max.x;
        final double y1 = Cuboid6.full.min.y;
        final double y2 = Cuboid6.full.max.y;
        final double z1 = Cuboid6.full.min.z;
        final double z2 = Cuboid6.full.max.z;
        switch (face) {
            case DOWN: {
                final double u1 = x1;
                final double v1 = z1;
                final double u2 = x2;
                final double v2 = z2;
                final Vertex5 vert1 = new Vertex5(x1, y1, z2, u1, v2);
                final Vertex5 vert2 = new Vertex5(x1, y1, z1, u1, v1);
                final Vertex5 vert3 = new Vertex5(x2, y1, z1, u2, v1);
                final Vertex5 vert4 = new Vertex5(x2, y1, z2, u2, v2);
                return VertexDataUtils.buildQuad(format, sprite, face, colour, t, vert1, vert2, vert3, vert4);
            }
            case UP: {
                final double u1 = x1;
                final double v1 = z1;
                final double u2 = x2;
                final double v2 = z2;
                final Vertex5 vert1 = new Vertex5(x2, y2, z2, u2, v2);
                final Vertex5 vert2 = new Vertex5(x2, y2, z1, u2, v1);
                final Vertex5 vert3 = new Vertex5(x1, y2, z1, u1, v1);
                final Vertex5 vert4 = new Vertex5(x1, y2, z2, u1, v2);
                return VertexDataUtils.buildQuad(format, sprite, face, colour, t, vert1, vert2, vert3, vert4);
            }
            case NORTH: {
                final double u1 = 1.0 - x1;
                final double v1 = 1.0 - y2;
                final double u2 = 1.0 - x2;
                final double v2 = 1.0 - y1;
                final Vertex5 vert1 = new Vertex5(x1, y1, z1, u1, v2);
                final Vertex5 vert2 = new Vertex5(x1, y2, z1, u1, v1);
                final Vertex5 vert3 = new Vertex5(x2, y2, z1, u2, v1);
                final Vertex5 vert4 = new Vertex5(x2, y1, z1, u2, v2);
                return VertexDataUtils.buildQuad(format, sprite, face, colour, t, vert1, vert2, vert3, vert4);
            }
            case SOUTH: {
                final double u1 = x1;
                final double v1 = 1.0 - y2;
                final double u2 = x2;
                final double v2 = 1.0 - y1;
                final Vertex5 vert1 = new Vertex5(x2, y1, z2, u2, v2);
                final Vertex5 vert2 = new Vertex5(x2, y2, z2, u2, v1);
                final Vertex5 vert3 = new Vertex5(x1, y2, z2, u1, v1);
                final Vertex5 vert4 = new Vertex5(x1, y1, z2, u1, v2);
                return VertexDataUtils.buildQuad(format, sprite, face, colour, t, vert1, vert2, vert3, vert4);
            }
            case WEST: {
                final double u1 = z1;
                final double v1 = 1.0 - y2;
                final double u2 = z2;
                final double v2 = 1.0 - y1;
                final Vertex5 vert1 = new Vertex5(x1, y1, z2, u2, v2);
                final Vertex5 vert2 = new Vertex5(x1, y2, z2, u2, v1);
                final Vertex5 vert3 = new Vertex5(x1, y2, z1, u1, v1);
                final Vertex5 vert4 = new Vertex5(x1, y1, z1, u1, v2);
                return VertexDataUtils.buildQuad(format, sprite, face, colour, t, vert1, vert2, vert3, vert4);
            }
            case EAST: {
                final double u1 = 1.0 - z1;
                final double v1 = 1.0 - y2;
                final double u2 = 1.0 - z2;
                final double v2 = 1.0 - y1;
                final Vertex5 vert1 = new Vertex5(x2, y1, z1, u1, v2);
                final Vertex5 vert2 = new Vertex5(x2, y2, z1, u1, v1);
                final Vertex5 vert3 = new Vertex5(x2, y2, z2, u2, v1);
                final Vertex5 vert4 = new Vertex5(x2, y1, z2, u2, v2);
                return VertexDataUtils.buildQuad(format, sprite, face, colour, t, vert1, vert2, vert3, vert4);
            }
            default: {
                return null;
            }
        }
    }
}
