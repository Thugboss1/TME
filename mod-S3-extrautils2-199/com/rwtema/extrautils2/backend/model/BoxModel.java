// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Collection;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.ArrayList;

public class BoxModel extends ArrayList<Box> implements IClientClearCache
{
    public static final float OVERLAP = 0.0f;
    public boolean renderAsNormalBlock;
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite sprite;
    public Box overrideBounds;
    private byte passableFlag;
    
    public BoxModel() {
    }
    
    public BoxModel(final Box newBox) {
        super(1);
        this.add(newBox);
    }
    
    public BoxModel(final float par1, final float par3, final float par5, final float par7, final float par9, final float par11) {
        super(1);
        this.add(new Box(par1, par3, par5, par7, par9, par11));
    }
    
    public static BoxModel newStandardBlock() {
        final Box t = new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        final BoxModel boxes = new BoxModel(t);
        boxes.renderAsNormalBlock = true;
        return boxes;
    }
    
    public static BoxModel newStandardBlock(final boolean dummy) {
        final BoxModel boxes = new BoxModel();
        boxes.renderAsNormalBlock = true;
        return boxes;
    }
    
    public static BoxModel newStandardBlock(final String texture) {
        final Box t = new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        t.texture = texture;
        final BoxModel boxes = new BoxModel(t);
        boxes.renderAsNormalBlock = true;
        return boxes;
    }
    
    public static BoxModel hollowBox(final float minX, final float minY, final float minZ, final float holeMinX, final float holeMinZ, final float holeMaxX, final float holeMaxZ, final float maxX, final float maxY, final float maxZ) {
        final BoxModel t = new BoxModel();
        t.add(new Box(minX, minY, minZ, holeMinX, maxY, maxZ));
        t.add(new Box(holeMinX, minY, minZ, holeMaxX, maxY, holeMinZ));
        t.add(new Box(holeMinX, minY, holeMaxZ, holeMaxX, maxY, maxZ));
        t.add(new Box(holeMaxX, minY, minZ, maxX, maxY, maxZ));
        return t;
    }
    
    public static Box boundingBox(final BoxModel models, final boolean collideOnly) {
        if (models == null) {
            return null;
        }
        if (models.overrideBounds != null) {
            if (collideOnly) {
                for (final Box box : models) {
                    if (!box.noCollide) {
                        return models.overrideBounds;
                    }
                }
                return null;
            }
            return models.overrideBounds;
        }
        else {
            if (models.isEmpty()) {
                return null;
            }
            Box bounds = null;
            for (final Box box2 : models) {
                if (collideOnly && box2.noCollide) {
                    continue;
                }
                if (bounds != null) {
                    bounds.increaseBounds(box2);
                }
                else {
                    bounds = new Box(box2);
                }
            }
            return bounds;
        }
    }
    
    public static BoxModel crossBoxModel() {
        final float size = 0.2f;
        final BoxModel model = new BoxModel();
        final BoxRotatable box1 = new BoxRotatable(0.5f, 0.0f, -size, 0.5f, 1.0f, 1.0f + size);
        box1.setInvisible(15);
        box1.rotate(1.0f, 1.0f, 0.5f, 0.5f, 0.5f, 0.0f, 1.0f, 0.0f);
        box1.setTextureBounds(new float[][] { null, null, null, null, { 0.0f, 0.0f, 16.0f, 16.0f }, { 0.0f, 0.0f, 16.0f, 16.0f } });
        ((ArrayList<BoxRotatable>)model).add(box1);
        final BoxRotatable box2 = new BoxRotatable(0.5f, 0.0f, -size, 0.5f, 1.0f, 1.0f + size);
        box2.setInvisible(15);
        box2.setTextureBounds(new float[][] { null, null, null, null, { 0.0f, 0.0f, 16.0f, 16.0f }, { 0.0f, 0.0f, 16.0f, 16.0f } });
        box2.rotate(1.0f, -1.0f, 0.5f, 0.5f, 0.5f, 0.0f, 1.0f, 0.0f);
        ((ArrayList<BoxRotatable>)model).add(box2);
        return model;
    }
    
    public AxisAlignedBB getAABB(final boolean collideOnly) {
        final Box box = boundingBox(this, collideOnly);
        return (box != null) ? new AxisAlignedBB((double)box.minX, (double)box.minY, (double)box.minZ, (double)box.maxX, (double)box.maxY, (double)box.maxZ) : null;
    }
    
    public Box addBoxOverlay(final float h) {
        return this.addBox(-h, -h, -h, 1.0f + h, 1.0f + h, 1.0f + h);
    }
    
    public Box addBoxI(final int par1, final int par3, final int par5, final int par7, final int par9, final int par11) {
        return this.addBox(par1 / 16.0f - 0.0f, par3 / 16.0f - 0.0f, par5 / 16.0f - 0.0f, par7 / 16.0f + 0.0f, par9 / 16.0f + 0.0f, par11 / 16.0f + 0.0f);
    }
    
    public Box addBoxI(final int par1, final int par3, final int par5, final int par7, final int par9, final int par11, final String texture) {
        return this.addBox(par1 / 16.0f - 0.0f, par3 / 16.0f - 0.0f, par5 / 16.0f - 0.0f, par7 / 16.0f + 0.0f, par9 / 16.0f + 0.0f, par11 / 16.0f + 0.0f).setTexture(texture);
    }
    
    public Box addBox(final float par1, final float par3, final float par5, final float par7, final float par9, final float par11, final String texture) {
        return this.addBox(par1, par3, par5, par7, par9, par11).setTexture(texture);
    }
    
    public Box addBox(final float par1, final float par3, final float par5, final float par7, final float par9, final float par11) {
        final Box b = new Box(par1, par3, par5, par7, par9, par11);
        this.add(b);
        return b;
    }
    
    public BoxModel rotateToSide(final EnumFacing dir) {
        for (final Box box : this) {
            box.rotateToSide(dir);
        }
        return this;
    }
    
    public BoxModel rotateY(final EnumFacing side) {
        switch (side) {
            case EAST: {
                this.rotateY(1);
                break;
            }
            case SOUTH: {
                this.rotateY(2);
                break;
            }
            case WEST: {
                this.rotateY(3);
                break;
            }
        }
        return this;
    }
    
    public BoxModel rotateY(final int numRotations) {
        for (final Box box : this) {
            box.rotateY(numRotations);
        }
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public MutableModel loadIntoMutable(final MutableModel result, final BlockRenderLayer layer) {
        result.clear();
        result.ambientOcclusion = true;
        result.isGui3D = true;
        for (final Box box : this) {
            if (result.tex == null) {
                result.tex = box.getTex();
            }
            if (layer != null && box.layer != layer) {
                continue;
            }
            for (final EnumFacing facing : EnumFacing.values()) {
                final List<BakedQuad> bakedQuads = box.getQuads(facing);
                if (bakedQuads != null) {
                    if (box.isFlush(facing)) {
                        ((ArrayList)result.sidedQuads.get(facing.func_176745_a())).addAll(bakedQuads);
                    }
                    else {
                        result.generalQuads.addAll(bakedQuads);
                    }
                }
            }
            final List<BakedQuad> bakedQuads2 = box.getQuads(null);
            if (bakedQuads2 == null) {
                continue;
            }
            result.generalQuads.addAll(bakedQuads2);
        }
        return result;
    }
    
    public BoxModel setTextures(final Object... objects) {
        for (final Box box : this) {
            box.setTextureSides(objects);
        }
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTex() {
        if (this.sprite != null) {
            return this.sprite;
        }
        for (final Box box : this) {
            if ((this.sprite = box.getTex()) != null) {
                CachedRenderers.register(this);
                return this.sprite;
            }
        }
        return Textures.MISSING_SPRITE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientClear() {
        this.sprite = null;
    }
    
    public boolean isFullCube() {
        return this.renderAsNormalBlock;
    }
    
    public BoxModel setTexture(final String s) {
        for (final Box box : this) {
            box.setTexture(s);
        }
        return this;
    }
    
    public BoxModel setLayer(final BlockRenderLayer layer) {
        for (final Box box : this) {
            box.setLayer(layer);
        }
        return this;
    }
    
    public AxisAlignedBB getAABB(final BlockPos pos, final boolean collideOnly) {
        final AxisAlignedBB aabb = this.getAABB(collideOnly);
        if (aabb == null) {
            return null;
        }
        return aabb.func_72317_d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
    }
    
    public boolean getPassable() {
        if (this.passableFlag == 0) {
            this.passableFlag = 2;
            for (final Box box : this) {
                if (box.noCollide) {
                    continue;
                }
                if (box.maxY > 0.5) {
                    this.passableFlag = 1;
                    break;
                }
            }
        }
        return this.passableFlag == 2;
    }
    
    public BoxModel copy() {
        final BoxModel model = new BoxModel();
        model.renderAsNormalBlock = this.renderAsNormalBlock;
        model.overrideBounds = this.overrideBounds;
        model.passableFlag = this.passableFlag;
        for (final Box box : this) {
            model.add(box.copy());
        }
        return model;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
        for (final Box box : this) {
            Textures.register(box.texture);
            Textures.register(box.textureSide);
        }
    }
    
    public void moveToCenterForInventoryRendering() {
        final Box bounds = boundingBox(this, false);
        final float dx = 0.5f - (bounds.maxX + bounds.minX) / 2.0f;
        final float dy = 0.0f - bounds.minY;
        final float dz = 0.5f - (bounds.maxZ + bounds.minZ) / 2.0f;
        if (dx != 0.0f || dz != 0.0f || dy != 0.0f) {
            for (final Box box : this) {
                box.setRenderOffset(dx, dy, dz);
            }
        }
    }
}
