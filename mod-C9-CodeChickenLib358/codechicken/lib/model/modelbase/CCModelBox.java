// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.modelbase;

import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.colour.Colour;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.render.CCQuad;

public class CCModelBox
{
    private final CCQuad[] quads;
    public final float posX1;
    public final float posY1;
    public final float posZ1;
    public final float posX2;
    public final float posY2;
    public final float posZ2;
    public String boxName;
    
    public CCModelBox(final CCModelRenderer renderer, final int textureX, final int textureY, final float xOffset, final float yOffset, final float zOffset, final int width, final int height, final int depth, final float scaleFactor) {
        this(renderer, textureX, textureY, xOffset, yOffset, zOffset, width, height, depth, scaleFactor, renderer.mirror);
    }
    
    public CCModelBox(final CCModelRenderer renderer, final int textureX, final int textureY, float xOffset, float yOffset, float zOffset, final int width, final int height, final int depth, final float scaleFactor, final boolean mirrored) {
        this.posX1 = xOffset;
        this.posY1 = yOffset;
        this.posZ1 = zOffset;
        this.posX2 = xOffset + width;
        this.posY2 = yOffset + height;
        this.posZ2 = zOffset + depth;
        this.quads = new CCQuad[6];
        float f = xOffset + width;
        float f2 = yOffset + height;
        float f3 = zOffset + depth;
        xOffset -= scaleFactor;
        yOffset -= scaleFactor;
        zOffset -= scaleFactor;
        f += scaleFactor;
        f2 += scaleFactor;
        f3 += scaleFactor;
        if (mirrored) {
            final float f4 = f;
            f = xOffset;
            xOffset = f4;
        }
        final Vertex5[] verts = { new Vertex5(xOffset, yOffset, zOffset, 0.0, 0.0), new Vertex5(f, yOffset, zOffset, 0.0, 8.0), new Vertex5(f, f2, zOffset, 8.0, 8.0), new Vertex5(xOffset, f2, zOffset, 8.0, 0.0), new Vertex5(xOffset, yOffset, f3, 0.0, 0.0), new Vertex5(f, yOffset, f3, 0.0, 8.0), new Vertex5(f, f2, f3, 8.0, 8.0), new Vertex5(xOffset, f2, f3, 8.0, 0.0) };
        this.quads[0] = this.setTextureCoords(new CCQuad(new Vertex5[] { verts[5], verts[1], verts[2], verts[6] }), textureX + depth + width, textureY + depth, textureX + depth + width + depth, textureY + depth + height, renderer.textureWidth, renderer.textureHeight);
        this.quads[1] = this.setTextureCoords(new CCQuad(new Vertex5[] { verts[0], verts[4], verts[7], verts[3] }), textureX, textureY + depth, textureX + depth, textureY + depth + height, renderer.textureWidth, renderer.textureHeight);
        this.quads[2] = this.setTextureCoords(new CCQuad(new Vertex5[] { verts[5], verts[4], verts[0], verts[1] }), textureX + depth, textureY, textureX + depth + width, textureY + depth, renderer.textureWidth, renderer.textureHeight);
        this.quads[3] = this.setTextureCoords(new CCQuad(new Vertex5[] { verts[2], verts[3], verts[7], verts[6] }), textureX + depth + width, textureY + depth, textureX + depth + width + width, textureY, renderer.textureWidth, renderer.textureHeight);
        this.quads[4] = this.setTextureCoords(new CCQuad(new Vertex5[] { verts[1], verts[0], verts[3], verts[2] }), textureX + depth, textureY + depth, textureX + depth + width, textureY + depth + height, renderer.textureWidth, renderer.textureHeight);
        this.quads[5] = this.setTextureCoords(new CCQuad(new Vertex5[] { verts[4], verts[5], verts[6], verts[7] }), textureX + depth + width + depth, textureY + depth, textureX + depth + width + depth + width, textureY + depth + height, renderer.textureWidth, renderer.textureHeight);
        for (final CCQuad quad : this.quads) {
            quad.computeNormals();
            this.fillQuadData(quad);
            if (mirrored) {
                this.flipQuad(quad);
            }
        }
    }
    
    private CCQuad setTextureCoords(final CCQuad quad, final int texCoordU1, final int texCoordV1, final int texCoordU2, final int texCoordV2, final double textureWidth, final double textureHeight) {
        final double f = 0.0 / textureWidth;
        final double f2 = 0.0 / textureHeight;
        quad.vertices[0].uv.set(texCoordU2 / textureWidth - f, texCoordV1 / textureHeight + f2);
        quad.vertices[1].uv.set(texCoordU1 / textureWidth + f, texCoordV1 / textureHeight + f2);
        quad.vertices[2].uv.set(texCoordU1 / textureWidth + f, texCoordV2 / textureHeight - f2);
        quad.vertices[2].uv.set(texCoordU2 / textureWidth - f, texCoordV2 / textureHeight - f2);
        return quad;
    }
    
    private CCQuad fillQuadData(final CCQuad quad) {
        final Colour[] colours = new Colour[quad.colours.length];
        for (int i = 0; i < quad.colours.length; ++i) {
            Colour colour = quad.colours[i];
            if (colour == null) {
                colour = new ColourRGBA(-1);
            }
            colours[i] = colour;
        }
        quad.colours = colours;
        final Integer[] lightMaps = new Integer[quad.lightMaps.length];
        for (int j = 0; j < quad.lightMaps.length; ++j) {
            Integer lightMap = quad.lightMaps[j];
            if (lightMap == null) {
                lightMap = 0;
            }
            lightMaps[j] = lightMap;
        }
        quad.lightMaps = lightMaps;
        return quad;
    }
    
    public CCQuad flipQuad(final CCQuad quad) {
        final Vertex5[] verts = { quad.vertices[3], quad.vertices[2], quad.vertices[1], quad.vertices[0] };
        quad.vertices = verts;
        return quad;
    }
    
    public CCQuad[] getQuads() {
        final CCQuad[] quads = new CCQuad[this.quads.length];
        for (int i = 0; i < quads.length; ++i) {
            quads[i] = this.quads[i].copy();
        }
        return quads;
    }
    
    public CCModelBox setBoxName(final String name) {
        this.boxName = name;
        return this;
    }
}
