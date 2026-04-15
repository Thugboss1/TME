// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import appeng.api.util.AECableType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import appeng.api.util.AEColor;
import java.util.EnumMap;
import net.minecraft.client.renderer.vertex.VertexFormat;

class CableBuilder
{
    private final VertexFormat format;
    private final EnumMap<CableCoreType, EnumMap<AEColor, TextureAtlasSprite>> coreTextures;
    private final EnumMap<AECableType, EnumMap<AEColor, TextureAtlasSprite>> connectionTextures;
    private final SmartCableTextures smartCableTextures;
    
    CableBuilder(final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        this.format = format;
        this.coreTextures = new EnumMap<CableCoreType, EnumMap<AEColor, TextureAtlasSprite>>(CableCoreType.class);
        for (final CableCoreType type : CableCoreType.values()) {
            final EnumMap<AEColor, TextureAtlasSprite> colorTextures = new EnumMap<AEColor, TextureAtlasSprite>(AEColor.class);
            for (final AEColor color : AEColor.values()) {
                colorTextures.put(color, bakedTextureGetter.apply(type.getTexture(color)));
            }
            this.coreTextures.put(type, colorTextures);
        }
        this.connectionTextures = new EnumMap<AECableType, EnumMap<AEColor, TextureAtlasSprite>>(AECableType.class);
        for (final AECableType type2 : AECableType.VALIDCABLES) {
            final EnumMap<AEColor, TextureAtlasSprite> colorTextures = new EnumMap<AEColor, TextureAtlasSprite>(AEColor.class);
            for (final AEColor color : AEColor.values()) {
                colorTextures.put(color, bakedTextureGetter.apply(getConnectionTexture(type2, color)));
            }
            this.connectionTextures.put(type2, colorTextures);
        }
        this.smartCableTextures = new SmartCableTextures(bakedTextureGetter);
    }
    
    static ResourceLocation getConnectionTexture(final AECableType cableType, final AEColor color) {
        String textureFolder = null;
        switch (cableType) {
            case GLASS: {
                textureFolder = "parts/cable/glass/";
                break;
            }
            case COVERED: {
                textureFolder = "parts/cable/covered/";
                break;
            }
            case SMART: {
                textureFolder = "parts/cable/smart/";
                break;
            }
            case DENSE_COVERED: {
                textureFolder = "parts/cable/dense_covered/";
                break;
            }
            case DENSE_SMART: {
                textureFolder = "parts/cable/dense_smart/";
                break;
            }
            default: {
                throw new IllegalStateException("Cable type " + cableType + " does not support connections.");
            }
        }
        return new ResourceLocation("appliedenergistics2", textureFolder + color.name().toLowerCase());
    }
    
    public void addCableCore(final AECableType cableType, final AEColor color, final List<BakedQuad> quadsOut) {
        switch (cableType) {
            case GLASS: {
                this.addCableCore(CableCoreType.GLASS, color, quadsOut);
                break;
            }
            case COVERED:
            case SMART: {
                this.addCableCore(CableCoreType.COVERED, color, quadsOut);
                break;
            }
            case DENSE_COVERED:
            case DENSE_SMART: {
                this.addCableCore(CableCoreType.DENSE, color, quadsOut);
                break;
            }
        }
    }
    
    public void addCableCore(final CableCoreType coreType, final AEColor color, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.coreTextures.get(coreType).get(color);
        cubeBuilder.setTexture(texture);
        switch (coreType) {
            case GLASS: {
                cubeBuilder.addCube(6.0f, 6.0f, 6.0f, 10.0f, 10.0f, 10.0f);
                break;
            }
            case COVERED: {
                cubeBuilder.addCube(5.0f, 5.0f, 5.0f, 11.0f, 11.0f, 11.0f);
                break;
            }
            case DENSE: {
                cubeBuilder.addCube(3.0f, 3.0f, 3.0f, 13.0f, 13.0f, 13.0f);
                break;
            }
        }
    }
    
    public void addGlassConnection(final EnumFacing facing, final AEColor cableColor, final AECableType connectionType, final boolean cableBusAdjacent, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        cubeBuilder.setDrawFaces((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)facing)));
        if (connectionType != AECableType.GLASS && !cableBusAdjacent) {
            final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.COVERED).get(cableColor);
            cubeBuilder.setTexture(texture);
            this.addBigCoveredCableSizedCube(facing, cubeBuilder);
        }
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.GLASS).get(cableColor);
        cubeBuilder.setTexture(texture);
        switch (facing) {
            case DOWN: {
                cubeBuilder.addCube(6.0f, 0.0f, 6.0f, 10.0f, 6.0f, 10.0f);
                break;
            }
            case EAST: {
                cubeBuilder.addCube(10.0f, 6.0f, 6.0f, 16.0f, 10.0f, 10.0f);
                break;
            }
            case NORTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 0.0f, 10.0f, 10.0f, 6.0f);
                break;
            }
            case SOUTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 10.0f, 10.0f, 10.0f, 16.0f);
                break;
            }
            case UP: {
                cubeBuilder.addCube(6.0f, 10.0f, 6.0f, 10.0f, 16.0f, 10.0f);
                break;
            }
            case WEST: {
                cubeBuilder.addCube(0.0f, 6.0f, 6.0f, 6.0f, 10.0f, 10.0f);
                break;
            }
        }
    }
    
    public void addStraightGlassConnection(final EnumFacing facing, final AEColor cableColor, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        cubeBuilder.setDrawFaces((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)facing, (E)facing.func_176734_d())));
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.GLASS).get(cableColor);
        cubeBuilder.setTexture(texture);
        switch (facing) {
            case DOWN:
            case UP: {
                cubeBuilder.addCube(6.0f, 0.0f, 6.0f, 10.0f, 16.0f, 10.0f);
                break;
            }
            case NORTH:
            case SOUTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 0.0f, 10.0f, 10.0f, 16.0f);
                break;
            }
            case EAST:
            case WEST: {
                cubeBuilder.addCube(0.0f, 6.0f, 6.0f, 16.0f, 10.0f, 10.0f);
                break;
            }
        }
    }
    
    public void addConstrainedGlassConnection(final EnumFacing facing, final AEColor cableColor, final int distanceFromEdge, final List<BakedQuad> quadsOut) {
        if (distanceFromEdge >= 6) {
            return;
        }
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.GLASS).get(cableColor);
        cubeBuilder.setTexture(texture);
        switch (facing) {
            case DOWN: {
                cubeBuilder.addCube(6.0f, (float)distanceFromEdge, 6.0f, 10.0f, 6.0f, 10.0f);
                break;
            }
            case EAST: {
                cubeBuilder.addCube(10.0f, 6.0f, 6.0f, (float)(16 - distanceFromEdge), 10.0f, 10.0f);
                break;
            }
            case NORTH: {
                cubeBuilder.addCube(6.0f, 6.0f, (float)distanceFromEdge, 10.0f, 10.0f, 6.0f);
                break;
            }
            case SOUTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 10.0f, 10.0f, 10.0f, (float)(16 - distanceFromEdge));
                break;
            }
            case UP: {
                cubeBuilder.addCube(6.0f, 10.0f, 6.0f, 10.0f, (float)(16 - distanceFromEdge), 10.0f);
                break;
            }
            case WEST: {
                cubeBuilder.addCube((float)distanceFromEdge, 6.0f, 6.0f, 6.0f, 10.0f, 10.0f);
                break;
            }
        }
    }
    
    public void addCoveredConnection(final EnumFacing facing, final AEColor cableColor, final AECableType connectionType, final boolean cableBusAdjacent, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        cubeBuilder.setDrawFaces((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)facing)));
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.COVERED).get(cableColor);
        cubeBuilder.setTexture(texture);
        if (connectionType != AECableType.GLASS && !cableBusAdjacent) {
            this.addBigCoveredCableSizedCube(facing, cubeBuilder);
        }
        addCoveredCableSizedCube(facing, cubeBuilder);
    }
    
    public void addStraightCoveredConnection(final EnumFacing facing, final AEColor cableColor, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.COVERED).get(cableColor);
        cubeBuilder.setTexture(texture);
        setStraightCableUVs(cubeBuilder, facing, 5, 11);
        addStraightCoveredCableSizedCube(facing, cubeBuilder);
    }
    
    private static void setStraightCableUVs(final CubeBuilder cubeBuilder, final EnumFacing facing, final int x, final int y) {
        switch (facing) {
            case DOWN:
            case UP: {
                cubeBuilder.setCustomUv(EnumFacing.NORTH, (float)x, 0.0f, (float)y, (float)x);
                cubeBuilder.setCustomUv(EnumFacing.EAST, (float)x, 0.0f, (float)y, (float)x);
                cubeBuilder.setCustomUv(EnumFacing.SOUTH, (float)x, 0.0f, (float)y, (float)x);
                cubeBuilder.setCustomUv(EnumFacing.WEST, (float)x, 0.0f, (float)y, (float)x);
                break;
            }
            case EAST:
            case WEST: {
                cubeBuilder.setCustomUv(EnumFacing.UP, 0.0f, (float)x, (float)x, (float)y);
                cubeBuilder.setCustomUv(EnumFacing.DOWN, 0.0f, (float)x, (float)x, (float)y);
                cubeBuilder.setCustomUv(EnumFacing.NORTH, 0.0f, (float)x, (float)x, (float)y);
                cubeBuilder.setCustomUv(EnumFacing.SOUTH, 0.0f, (float)x, (float)x, (float)y);
                break;
            }
            case NORTH:
            case SOUTH: {
                cubeBuilder.setCustomUv(EnumFacing.UP, (float)x, 0.0f, (float)y, (float)x);
                cubeBuilder.setCustomUv(EnumFacing.DOWN, (float)x, 0.0f, (float)y, (float)x);
                cubeBuilder.setCustomUv(EnumFacing.EAST, 0.0f, (float)x, (float)x, (float)y);
                cubeBuilder.setCustomUv(EnumFacing.WEST, 0.0f, (float)x, (float)x, (float)y);
                break;
            }
        }
    }
    
    public void addConstrainedCoveredConnection(final EnumFacing facing, final AEColor cableColor, final int distanceFromEdge, final List<BakedQuad> quadsOut) {
        if (distanceFromEdge >= 5) {
            return;
        }
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.COVERED).get(cableColor);
        cubeBuilder.setTexture(texture);
        addCoveredCableSizedCube(facing, distanceFromEdge, cubeBuilder);
    }
    
    public void addSmartConnection(final EnumFacing facing, final AEColor cableColor, final AECableType connectionType, final boolean cableBusAdjacent, final int channels, final List<BakedQuad> quadsOut) {
        if (connectionType == AECableType.COVERED || connectionType == AECableType.GLASS) {
            this.addCoveredConnection(facing, cableColor, connectionType, cableBusAdjacent, quadsOut);
            return;
        }
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        cubeBuilder.setDrawFaces((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)facing)));
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.SMART).get(cableColor);
        cubeBuilder.setTexture(texture);
        final TextureAtlasSprite oddChannel = this.smartCableTextures.getOddTextureForChannels(channels);
        final TextureAtlasSprite evenChannel = this.smartCableTextures.getEvenTextureForChannels(channels);
        if (connectionType != AECableType.GLASS && !cableBusAdjacent) {
            this.addBigCoveredCableSizedCube(facing, cubeBuilder);
            cubeBuilder.setRenderFullBright(true);
            cubeBuilder.setTexture(oddChannel);
            cubeBuilder.setColorRGB(cableColor.blackVariant);
            this.addBigCoveredCableSizedCube(facing, cubeBuilder);
            cubeBuilder.setTexture(evenChannel);
            cubeBuilder.setColorRGB(cableColor.whiteVariant);
            this.addBigCoveredCableSizedCube(facing, cubeBuilder);
            cubeBuilder.setRenderFullBright(false);
            cubeBuilder.setTexture(texture);
        }
        addCoveredCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setRenderFullBright(true);
        cubeBuilder.setTexture(oddChannel);
        cubeBuilder.setColorRGB(cableColor.blackVariant);
        addCoveredCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setTexture(evenChannel);
        cubeBuilder.setColorRGB(cableColor.whiteVariant);
        addCoveredCableSizedCube(facing, cubeBuilder);
    }
    
    public void addStraightSmartConnection(final EnumFacing facing, final AEColor cableColor, final int channels, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.SMART).get(cableColor);
        cubeBuilder.setTexture(texture);
        setStraightCableUVs(cubeBuilder, facing, 5, 11);
        addStraightCoveredCableSizedCube(facing, cubeBuilder);
        final TextureAtlasSprite oddChannel = this.smartCableTextures.getOddTextureForChannels(channels);
        final TextureAtlasSprite evenChannel = this.smartCableTextures.getEvenTextureForChannels(channels);
        cubeBuilder.setRenderFullBright(true);
        cubeBuilder.setTexture(oddChannel);
        cubeBuilder.setColorRGB(cableColor.blackVariant);
        addStraightCoveredCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setTexture(evenChannel);
        cubeBuilder.setColorRGB(cableColor.whiteVariant);
        addStraightCoveredCableSizedCube(facing, cubeBuilder);
    }
    
    public void addConstrainedSmartConnection(final EnumFacing facing, final AEColor cableColor, final int distanceFromEdge, final int channels, final List<BakedQuad> quadsOut) {
        if (distanceFromEdge >= 5) {
            return;
        }
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.SMART).get(cableColor);
        cubeBuilder.setTexture(texture);
        addCoveredCableSizedCube(facing, distanceFromEdge, cubeBuilder);
        final TextureAtlasSprite oddChannel = this.smartCableTextures.getOddTextureForChannels(channels);
        final TextureAtlasSprite evenChannel = this.smartCableTextures.getEvenTextureForChannels(channels);
        cubeBuilder.setRenderFullBright(true);
        cubeBuilder.setTexture(oddChannel);
        cubeBuilder.setColorRGB(cableColor.blackVariant);
        addCoveredCableSizedCube(facing, distanceFromEdge, cubeBuilder);
        cubeBuilder.setTexture(evenChannel);
        cubeBuilder.setColorRGB(cableColor.whiteVariant);
        addCoveredCableSizedCube(facing, distanceFromEdge, cubeBuilder);
    }
    
    public void addDenseCoveredConnection(final EnumFacing facing, final AEColor cableColor, final AECableType connectionType, final boolean cableBusAdjacent, final List<BakedQuad> quadsOut) {
        if (connectionType == AECableType.COVERED || connectionType == AECableType.SMART || connectionType == AECableType.GLASS) {
            this.addCoveredConnection(facing, cableColor, connectionType, cableBusAdjacent, quadsOut);
            return;
        }
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        cubeBuilder.setDrawFaces((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)facing)));
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.DENSE_COVERED).get(cableColor);
        cubeBuilder.setTexture(texture);
        addDenseCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setRenderFullBright(false);
        cubeBuilder.setTexture(texture);
    }
    
    public void addDenseSmartConnection(final EnumFacing facing, final AEColor cableColor, final AECableType connectionType, final boolean cableBusAdjacent, int channels, final List<BakedQuad> quadsOut) {
        if (connectionType == AECableType.SMART) {
            this.addSmartConnection(facing, cableColor, connectionType, cableBusAdjacent, channels, quadsOut);
            return;
        }
        if (connectionType == AECableType.COVERED || connectionType == AECableType.GLASS) {
            this.addCoveredConnection(facing, cableColor, connectionType, cableBusAdjacent, quadsOut);
            return;
        }
        if (connectionType == AECableType.DENSE_COVERED) {
            this.addDenseCoveredConnection(facing, cableColor, connectionType, cableBusAdjacent, quadsOut);
            return;
        }
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        cubeBuilder.setDrawFaces((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)facing)));
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.DENSE_SMART).get(cableColor);
        cubeBuilder.setTexture(texture);
        addDenseCableSizedCube(facing, cubeBuilder);
        channels = (channels + 3) / 4;
        final TextureAtlasSprite oddChannel = this.smartCableTextures.getOddTextureForChannels(channels);
        final TextureAtlasSprite evenChannel = this.smartCableTextures.getEvenTextureForChannels(channels);
        cubeBuilder.setRenderFullBright(true);
        cubeBuilder.setTexture(oddChannel);
        cubeBuilder.setColorRGB(cableColor.blackVariant);
        addDenseCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setTexture(evenChannel);
        cubeBuilder.setColorRGB(cableColor.whiteVariant);
        addDenseCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setRenderFullBright(false);
        cubeBuilder.setTexture(texture);
    }
    
    public void addStraightDenseCoveredConnection(final EnumFacing facing, final AEColor cableColor, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.DENSE_COVERED).get(cableColor);
        cubeBuilder.setTexture(texture);
        setStraightCableUVs(cubeBuilder, facing, 5, 11);
        addStraightDenseCableSizedCube(facing, cubeBuilder);
    }
    
    public void addStraightDenseSmartConnection(final EnumFacing facing, final AEColor cableColor, int channels, final List<BakedQuad> quadsOut) {
        final CubeBuilder cubeBuilder = new CubeBuilder(this.format, quadsOut);
        final TextureAtlasSprite texture = (TextureAtlasSprite)this.connectionTextures.get(AECableType.DENSE_SMART).get(cableColor);
        cubeBuilder.setTexture(texture);
        setStraightCableUVs(cubeBuilder, facing, 5, 11);
        addStraightDenseCableSizedCube(facing, cubeBuilder);
        channels = (channels + 3) / 4;
        final TextureAtlasSprite oddChannel = this.smartCableTextures.getOddTextureForChannels(channels);
        final TextureAtlasSprite evenChannel = this.smartCableTextures.getEvenTextureForChannels(channels);
        cubeBuilder.setRenderFullBright(true);
        cubeBuilder.setTexture(oddChannel);
        cubeBuilder.setColorRGB(cableColor.blackVariant);
        addStraightDenseCableSizedCube(facing, cubeBuilder);
        cubeBuilder.setTexture(evenChannel);
        cubeBuilder.setColorRGB(cableColor.whiteVariant);
        addStraightDenseCableSizedCube(facing, cubeBuilder);
    }
    
    private static void addDenseCableSizedCube(final EnumFacing facing, final CubeBuilder cubeBuilder) {
        switch (facing) {
            case DOWN: {
                cubeBuilder.addCube(4.0f, 0.0f, 4.0f, 12.0f, 5.0f, 12.0f);
                break;
            }
            case EAST: {
                cubeBuilder.addCube(11.0f, 4.0f, 4.0f, 16.0f, 12.0f, 12.0f);
                break;
            }
            case NORTH: {
                cubeBuilder.addCube(4.0f, 4.0f, 0.0f, 12.0f, 12.0f, 5.0f);
                break;
            }
            case SOUTH: {
                cubeBuilder.addCube(4.0f, 4.0f, 11.0f, 12.0f, 12.0f, 16.0f);
                break;
            }
            case UP: {
                cubeBuilder.addCube(4.0f, 11.0f, 4.0f, 12.0f, 16.0f, 12.0f);
                break;
            }
            case WEST: {
                cubeBuilder.addCube(0.0f, 4.0f, 4.0f, 5.0f, 12.0f, 12.0f);
                break;
            }
        }
    }
    
    private static void addStraightDenseCableSizedCube(final EnumFacing facing, final CubeBuilder cubeBuilder) {
        switch (facing) {
            case DOWN:
            case UP: {
                cubeBuilder.setUvRotation(EnumFacing.EAST, 3);
                cubeBuilder.addCube(3.0f, 0.0f, 3.0f, 13.0f, 16.0f, 13.0f);
                cubeBuilder.setUvRotation(EnumFacing.EAST, 0);
                break;
            }
            case EAST:
            case WEST: {
                cubeBuilder.setUvRotation(EnumFacing.SOUTH, 3);
                cubeBuilder.setUvRotation(EnumFacing.NORTH, 3);
                cubeBuilder.addCube(0.0f, 3.0f, 3.0f, 16.0f, 13.0f, 13.0f);
                cubeBuilder.setUvRotation(EnumFacing.SOUTH, 0);
                cubeBuilder.setUvRotation(EnumFacing.NORTH, 0);
                break;
            }
            case NORTH:
            case SOUTH: {
                cubeBuilder.setUvRotation(EnumFacing.EAST, 3);
                cubeBuilder.setUvRotation(EnumFacing.WEST, 3);
                cubeBuilder.addCube(3.0f, 3.0f, 0.0f, 13.0f, 13.0f, 16.0f);
                cubeBuilder.setUvRotation(EnumFacing.EAST, 0);
                cubeBuilder.setUvRotation(EnumFacing.WEST, 0);
                break;
            }
        }
    }
    
    private static void addCoveredCableSizedCube(final EnumFacing facing, final CubeBuilder cubeBuilder) {
        switch (facing) {
            case DOWN: {
                cubeBuilder.addCube(6.0f, 0.0f, 6.0f, 10.0f, 5.0f, 10.0f);
                break;
            }
            case EAST: {
                cubeBuilder.addCube(11.0f, 6.0f, 6.0f, 16.0f, 10.0f, 10.0f);
                break;
            }
            case NORTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 0.0f, 10.0f, 10.0f, 5.0f);
                break;
            }
            case SOUTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 11.0f, 10.0f, 10.0f, 16.0f);
                break;
            }
            case UP: {
                cubeBuilder.addCube(6.0f, 11.0f, 6.0f, 10.0f, 16.0f, 10.0f);
                break;
            }
            case WEST: {
                cubeBuilder.addCube(0.0f, 6.0f, 6.0f, 5.0f, 10.0f, 10.0f);
                break;
            }
        }
    }
    
    private static void addStraightCoveredCableSizedCube(final EnumFacing facing, final CubeBuilder cubeBuilder) {
        switch (facing) {
            case DOWN:
            case UP: {
                cubeBuilder.setUvRotation(EnumFacing.EAST, 3);
                cubeBuilder.addCube(5.0f, 0.0f, 5.0f, 11.0f, 16.0f, 11.0f);
                cubeBuilder.setUvRotation(EnumFacing.EAST, 0);
                break;
            }
            case EAST:
            case WEST: {
                cubeBuilder.setUvRotation(EnumFacing.SOUTH, 3);
                cubeBuilder.setUvRotation(EnumFacing.NORTH, 3);
                cubeBuilder.addCube(0.0f, 5.0f, 5.0f, 16.0f, 11.0f, 11.0f);
                cubeBuilder.setUvRotation(EnumFacing.SOUTH, 0);
                cubeBuilder.setUvRotation(EnumFacing.NORTH, 0);
                break;
            }
            case NORTH:
            case SOUTH: {
                cubeBuilder.setUvRotation(EnumFacing.EAST, 3);
                cubeBuilder.setUvRotation(EnumFacing.WEST, 3);
                cubeBuilder.addCube(5.0f, 5.0f, 0.0f, 11.0f, 11.0f, 16.0f);
                cubeBuilder.setUvRotation(EnumFacing.EAST, 0);
                cubeBuilder.setUvRotation(EnumFacing.WEST, 0);
                break;
            }
        }
    }
    
    private static void addCoveredCableSizedCube(final EnumFacing facing, final int distanceFromEdge, final CubeBuilder cubeBuilder) {
        switch (facing) {
            case DOWN: {
                cubeBuilder.addCube(6.0f, (float)distanceFromEdge, 6.0f, 10.0f, 5.0f, 10.0f);
                break;
            }
            case EAST: {
                cubeBuilder.addCube(11.0f, 6.0f, 6.0f, (float)(16 - distanceFromEdge), 10.0f, 10.0f);
                break;
            }
            case NORTH: {
                cubeBuilder.addCube(6.0f, 6.0f, (float)distanceFromEdge, 10.0f, 10.0f, 5.0f);
                break;
            }
            case SOUTH: {
                cubeBuilder.addCube(6.0f, 6.0f, 11.0f, 10.0f, 10.0f, (float)(16 - distanceFromEdge));
                break;
            }
            case UP: {
                cubeBuilder.addCube(6.0f, 11.0f, 6.0f, 10.0f, (float)(16 - distanceFromEdge), 10.0f);
                break;
            }
            case WEST: {
                cubeBuilder.addCube((float)distanceFromEdge, 6.0f, 6.0f, 5.0f, 10.0f, 10.0f);
                break;
            }
        }
    }
    
    private void addBigCoveredCableSizedCube(final EnumFacing facing, final CubeBuilder cubeBuilder) {
        switch (facing) {
            case DOWN: {
                cubeBuilder.addCube(5.0f, 0.0f, 5.0f, 11.0f, 4.0f, 11.0f);
                break;
            }
            case EAST: {
                cubeBuilder.addCube(12.0f, 5.0f, 5.0f, 16.0f, 11.0f, 11.0f);
                break;
            }
            case NORTH: {
                cubeBuilder.addCube(5.0f, 5.0f, 0.0f, 11.0f, 11.0f, 4.0f);
                break;
            }
            case SOUTH: {
                cubeBuilder.addCube(5.0f, 5.0f, 12.0f, 11.0f, 11.0f, 16.0f);
                break;
            }
            case UP: {
                cubeBuilder.addCube(5.0f, 12.0f, 5.0f, 11.0f, 16.0f, 11.0f);
                break;
            }
            case WEST: {
                cubeBuilder.addCube(0.0f, 5.0f, 5.0f, 4.0f, 11.0f, 11.0f);
                break;
            }
        }
    }
    
    public static List<ResourceLocation> getTextures() {
        final List<ResourceLocation> locations = new ArrayList<ResourceLocation>();
        for (final CableCoreType coreType : CableCoreType.values()) {
            for (final AEColor color : AEColor.values()) {
                locations.add(coreType.getTexture(color));
            }
        }
        for (final AECableType cableType : AECableType.VALIDCABLES) {
            for (final AEColor color : AEColor.values()) {
                locations.add(getConnectionTexture(cableType, color));
            }
        }
        Collections.addAll(locations, SmartCableTextures.SMART_CHANNELS_TEXTURES);
        return locations;
    }
    
    public TextureAtlasSprite getCoreTexture(final CableCoreType coreType, final AEColor color) {
        return (TextureAtlasSprite)this.coreTextures.get(coreType).get(color);
    }
}
