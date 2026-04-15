// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.modelbase;

import codechicken.lib.render.CCQuad;
import codechicken.lib.vec.Scale;
import java.util.Collections;
import codechicken.lib.vec.Vertex5;
import java.util.Iterator;
import codechicken.lib.vec.TransformationList;
import java.util.Collection;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Translation;
import codechicken.lib.vec.Transformation;
import java.util.LinkedList;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.vec.uv.UV;
import com.google.common.collect.Lists;
import java.util.List;
import codechicken.lib.render.CCModel;

public class CCModelRenderer
{
    public float textureWidth;
    public float textureHeight;
    private int textureOffsetX;
    private int textureOffsetY;
    public float rotationPointX;
    public float rotationPointY;
    public float rotationPointZ;
    public float rotateAngleX;
    public float rotateAngleY;
    public float rotateAngleZ;
    public boolean mirror;
    public boolean showModel;
    public boolean isHidden;
    private CCModel compiledModel;
    public boolean compiled;
    public List<CCModelBox> cubeList;
    public List<CCModelRenderer> childModels;
    public final String boxName;
    private final CCModelBase baseModel;
    public float offsetX;
    public float offsetY;
    public float offsetZ;
    
    public CCModelRenderer(final CCModelBase model, final String boxNameIn) {
        this.textureWidth = 64.0f;
        this.textureHeight = 32.0f;
        this.showModel = true;
        this.cubeList = Lists.newArrayList();
        this.baseModel = model;
        model.boxList.add(this);
        this.boxName = boxNameIn;
        this.setTextureSize(model.textureWidth, model.textureHeight);
    }
    
    public CCModelRenderer(final CCModelBase model) {
        this(model, null);
    }
    
    public CCModelRenderer(final CCModelBase model, final int texOffX, final int texOffY) {
        this(model);
        this.setTextureOffset(texOffX, texOffY);
    }
    
    public void addChild(final CCModelRenderer renderer) {
        if (this.childModels == null) {
            this.childModels = Lists.newArrayList();
        }
        this.childModels.add(renderer);
    }
    
    public CCModelRenderer setTextureOffset(final int x, final int y) {
        this.textureOffsetX = x;
        this.textureOffsetY = y;
        return this;
    }
    
    public CCModelRenderer addBox(String partName, final float offX, final float offY, final float offZ, final int width, final int height, final int depth) {
        partName = this.boxName + "." + partName;
        final UV textureOffset = this.baseModel.getTextureOffset(partName);
        this.setTextureOffset((int)textureOffset.u, (int)textureOffset.v);
        this.cubeList.add(new CCModelBox(this, this.textureOffsetX, this.textureOffsetY, offX, offY, offZ, width, height, depth, 0.0f).setBoxName(partName));
        return this;
    }
    
    public CCModelRenderer addBox(final float offX, final float offY, final float offZ, final int width, final int height, final int depth) {
        this.cubeList.add(new CCModelBox(this, this.textureOffsetX, this.textureOffsetY, offX, offY, offZ, width, height, depth, 0.0f));
        return this;
    }
    
    public CCModelRenderer addBox(final float offX, final float offY, final float offZ, final int width, final int height, final int depth, final boolean mirrored) {
        this.cubeList.add(new CCModelBox(this, this.textureOffsetX, this.textureOffsetY, offX, offY, offZ, width, height, depth, 0.0f, mirrored));
        return this;
    }
    
    public void addBox(final float offX, final float offY, final float offZ, final int width, final int height, final int depth, final float scaleFactor) {
        this.cubeList.add(new CCModelBox(this, this.textureOffsetX, this.textureOffsetY, offX, offY, offZ, width, height, depth, scaleFactor));
    }
    
    public void setRotationPoint(final float rotationPointXIn, final float rotationPointYIn, final float rotationPointZIn) {
        this.rotationPointX = rotationPointXIn;
        this.rotationPointY = rotationPointYIn;
        this.rotationPointZ = rotationPointZIn;
    }
    
    public void render(final float scale, final BufferBuilder buffer) {
    }
    
    public CCModel bake(final float scale) {
        if (!this.isHidden && this.showModel) {
            if (!this.compiled) {
                this.compileModel(scale);
            }
            final LinkedList<Transformation> transforms = new LinkedList<Transformation>();
            final LinkedList<CCModel> finalModelElements = new LinkedList<CCModel>();
            transforms.add(new Translation(this.offsetX, this.offsetY, this.offsetZ));
            if (this.rotateAngleX == 0.0f && this.rotateAngleY == 0.0f && this.rotateAngleZ == 0.0f) {
                if (this.rotationPointX == 0.0f && this.rotationPointY == 0.0f && this.rotationPointZ == 0.0f) {
                    finalModelElements.add(this.compiledModel.copy());
                    if (this.childModels != null) {
                        for (final CCModelRenderer modelRenderer : this.childModels) {
                            finalModelElements.add(modelRenderer.bake(scale).copy());
                        }
                    }
                }
                else {
                    transforms.add(new Translation(this.rotationPointX * scale, this.rotationPointY * scale, this.rotationPointZ * scale));
                    finalModelElements.add(this.compiledModel.copy());
                    if (this.childModels != null) {
                        for (final CCModelRenderer modelRenderer : this.childModels) {
                            finalModelElements.add(modelRenderer.bake(scale).copy());
                        }
                    }
                }
            }
            else {
                transforms.add(new Translation(this.rotationPointX * scale, this.rotationPointY * scale, this.rotationPointZ * scale));
                if (this.rotateAngleZ != 0.0f) {
                    transforms.add(new Rotation(this.rotateAngleZ, new Vector3(0.0, 0.0, 1.0).normalize()));
                }
                if (this.rotateAngleY != 0.0f) {
                    transforms.add(new Rotation(this.rotateAngleY, new Vector3(0.0, 1.0, 0.0).normalize()));
                }
                if (this.rotateAngleX != 0.0f) {
                    transforms.add(new Rotation(this.rotateAngleZ, new Vector3(1.0, 0.0, 0.0).normalize()));
                }
                finalModelElements.add(this.compiledModel.copy());
                if (this.childModels != null) {
                    for (final CCModelRenderer modelRenderer : this.childModels) {
                        finalModelElements.add(modelRenderer.bake(scale).copy());
                    }
                }
            }
            return CCModel.combine(finalModelElements).apply(new TransformationList((Transformation[])transforms.toArray(new Transformation[transforms.size()])));
        }
        return CCModel.newModel(7);
    }
    
    private CCModel compileModel(final float scale) {
        if (this.compiled) {
            return this.compiledModel;
        }
        final CCModel model = CCModel.newModel(7);
        final LinkedList<Vertex5> vertices = new LinkedList<Vertex5>();
        for (final CCModelBox box : this.cubeList) {
            for (final CCQuad quad : box.getQuads()) {
                Collections.addAll(vertices, quad.vertices);
            }
        }
        model.verts = vertices.toArray(new Vertex5[vertices.size()]);
        model.computeNormals();
        this.compiledModel = model.copy().apply(new Scale(scale));
        this.compiled = true;
        return this.compiledModel;
    }
    
    public CCModelRenderer setTextureSize(final int textureWidthIn, final int textureHeightIn) {
        this.textureWidth = (float)textureWidthIn;
        this.textureHeight = (float)textureHeightIn;
        return this;
    }
}
