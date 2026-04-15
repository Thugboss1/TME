// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.crafting.BlockCraftingUnit;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.Iterator;
import java.util.EnumSet;
import appeng.client.render.cablebus.CubeBuilder;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.block.model.IBakedModel;

abstract class CraftingCubeBakedModel implements IBakedModel
{
    private final VertexFormat format;
    private final TextureAtlasSprite ringCorner;
    private final TextureAtlasSprite ringHor;
    private final TextureAtlasSprite ringVer;
    
    CraftingCubeBakedModel(final VertexFormat format, final TextureAtlasSprite ringCorner, final TextureAtlasSprite ringHor, final TextureAtlasSprite ringVer) {
        this.format = format;
        this.ringCorner = ringCorner;
        this.ringHor = ringHor;
        this.ringVer = ringVer;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side == null) {
            return Collections.emptyList();
        }
        final EnumSet<EnumFacing> connections = getConnections(state);
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        final CubeBuilder builder = new CubeBuilder(this.format, quads);
        builder.setDrawFaces(EnumSet.of(side));
        this.addRing(builder, side, connections);
        float x2 = connections.contains(EnumFacing.EAST) ? 16.0f : 13.01f;
        float x3 = connections.contains(EnumFacing.WEST) ? 0.0f : 2.99f;
        float y2 = connections.contains(EnumFacing.UP) ? 16.0f : 13.01f;
        float y3 = connections.contains(EnumFacing.DOWN) ? 0.0f : 2.99f;
        float z2 = connections.contains(EnumFacing.SOUTH) ? 16.0f : 13.01f;
        float z3 = connections.contains(EnumFacing.NORTH) ? 0.0f : 2.99f;
        switch (side) {
            case DOWN:
            case UP: {
                y3 = 0.0f;
                y2 = 16.0f;
                break;
            }
            case NORTH:
            case SOUTH: {
                z3 = 0.0f;
                z2 = 16.0f;
                break;
            }
            case WEST:
            case EAST: {
                x3 = 0.0f;
                x2 = 16.0f;
                break;
            }
        }
        this.addInnerCube(side, state, builder, x3, y3, z3, x2, y2, z2);
        return quads;
    }
    
    private void addRing(final CubeBuilder builder, @Nullable final EnumFacing side, final EnumSet<EnumFacing> connections) {
        builder.setTexture(this.ringCorner);
        this.addCornerCap(builder, connections, side, EnumFacing.UP, EnumFacing.EAST, EnumFacing.NORTH);
        this.addCornerCap(builder, connections, side, EnumFacing.UP, EnumFacing.EAST, EnumFacing.SOUTH);
        this.addCornerCap(builder, connections, side, EnumFacing.UP, EnumFacing.WEST, EnumFacing.NORTH);
        this.addCornerCap(builder, connections, side, EnumFacing.UP, EnumFacing.WEST, EnumFacing.SOUTH);
        this.addCornerCap(builder, connections, side, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.NORTH);
        this.addCornerCap(builder, connections, side, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.SOUTH);
        this.addCornerCap(builder, connections, side, EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.NORTH);
        this.addCornerCap(builder, connections, side, EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.SOUTH);
        for (final EnumFacing a : EnumFacing.values()) {
            if (a != side) {
                if (a != side.func_176734_d()) {
                    if (side.func_176740_k() != EnumFacing.Axis.Y && (a == EnumFacing.NORTH || a == EnumFacing.EAST || a == EnumFacing.WEST || a == EnumFacing.SOUTH)) {
                        builder.setTexture(this.ringVer);
                    }
                    else if (side.func_176740_k() == EnumFacing.Axis.Y && (a == EnumFacing.EAST || a == EnumFacing.WEST)) {
                        builder.setTexture(this.ringVer);
                    }
                    else {
                        builder.setTexture(this.ringHor);
                    }
                    if (!connections.contains(a)) {
                        float x1 = 0.0f;
                        float y1 = 0.0f;
                        float z1 = 0.0f;
                        float x2 = 16.0f;
                        float y2 = 16.0f;
                        float z2 = 16.0f;
                        switch (a) {
                            case DOWN: {
                                y1 = 0.0f;
                                y2 = 3.0f;
                                break;
                            }
                            case UP: {
                                y1 = 13.0f;
                                y2 = 16.0f;
                                break;
                            }
                            case WEST: {
                                x1 = 0.0f;
                                x2 = 3.0f;
                                break;
                            }
                            case EAST: {
                                x1 = 13.0f;
                                x2 = 16.0f;
                                break;
                            }
                            case NORTH: {
                                z1 = 0.0f;
                                z2 = 3.0f;
                                break;
                            }
                            case SOUTH: {
                                z1 = 13.0f;
                                z2 = 16.0f;
                                break;
                            }
                        }
                        final EnumFacing perpendicular = a.func_176732_a(side.func_176740_k());
                        for (final EnumFacing cornerCandidate : EnumSet.of(perpendicular, perpendicular.func_176734_d())) {
                            if (!connections.contains(cornerCandidate)) {
                                switch (cornerCandidate) {
                                    case DOWN: {
                                        y1 = 3.0f;
                                        continue;
                                    }
                                    case UP: {
                                        y2 = 13.0f;
                                        continue;
                                    }
                                    case NORTH: {
                                        z1 = 3.0f;
                                        continue;
                                    }
                                    case SOUTH: {
                                        z2 = 13.0f;
                                        continue;
                                    }
                                    case WEST: {
                                        x1 = 3.0f;
                                        continue;
                                    }
                                    case EAST: {
                                        x2 = 13.0f;
                                        continue;
                                    }
                                }
                            }
                        }
                        builder.addCube(x1, y1, z1, x2, y2, z2);
                    }
                }
            }
        }
    }
    
    private void addCornerCap(final CubeBuilder builder, final EnumSet<EnumFacing> connections, final EnumFacing side, final EnumFacing down, final EnumFacing west, final EnumFacing north) {
        if (connections.contains(down) || connections.contains(west) || connections.contains(north)) {
            return;
        }
        if (side != down && side != west && side != north) {
            return;
        }
        final float x1 = (float)((west == EnumFacing.WEST) ? 0 : 13);
        final float y1 = (float)((down == EnumFacing.DOWN) ? 0 : 13);
        final float z1 = (float)((north == EnumFacing.NORTH) ? 0 : 13);
        final float x2 = (float)((west == EnumFacing.WEST) ? 3 : 16);
        final float y2 = (float)((down == EnumFacing.DOWN) ? 3 : 16);
        final float z2 = (float)((north == EnumFacing.NORTH) ? 3 : 16);
        builder.addCube(x1, y1, z1, x2, y2, z2);
    }
    
    private static EnumSet<EnumFacing> getConnections(@Nullable final IBlockState state) {
        if (!(state instanceof IExtendedBlockState)) {
            return EnumSet.noneOf(EnumFacing.class);
        }
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        final CraftingCubeState cubeState = (CraftingCubeState)extState.getValue((IUnlistedProperty)BlockCraftingUnit.STATE);
        if (cubeState == null) {
            return EnumSet.noneOf(EnumFacing.class);
        }
        return cubeState.getConnections();
    }
    
    protected abstract void addInnerCube(final EnumFacing p0, final IBlockState p1, final CubeBuilder p2, final float p3, final float p4, final float p5, final float p6, final float p7, final float p8);
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.ringCorner;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
