// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import net.minecraft.client.model.ModelBase;
import java.lang.reflect.Method;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.model.ModelBox;
import java.util.List;
import xaero.common.misc.Misc;
import net.minecraft.client.model.ModelRenderer;
import java.lang.reflect.Field;

public class EntityIconModelPartsRenderer
{
    private Field cubeListField;
    private Field childModelsField;
    
    public EntityIconModelPartsRenderer() {
        this.cubeListField = Misc.getFieldReflection(ModelRenderer.class, "field_78804_l", "cubeList");
        this.childModelsField = Misc.getFieldReflection(ModelRenderer.class, "field_78805_m", "childModels");
    }
    
    private List<ModelBox> getCubeList(final ModelRenderer modelRenderer) {
        return Misc.getReflectFieldValue(modelRenderer, this.cubeListField);
    }
    
    private List<ModelRenderer> getChildModels(final ModelRenderer modelRenderer) {
        return Misc.getReflectFieldValue(modelRenderer, this.childModelsField);
    }
    
    private boolean hasCubes(final ModelRenderer mr) {
        final List<ModelBox> mrCubeList = this.getCubeList(mr);
        if (mrCubeList != null && !mrCubeList.isEmpty()) {
            return true;
        }
        final List<ModelRenderer> mrChildren = this.getChildModels(mr);
        if (mrChildren != null) {
            for (final ModelRenderer child : mrChildren) {
                if (this.hasCubes(child)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public void renderPart(final ModelRenderer mr, final ArrayList<ModelRenderer> renderedModels, final ModelRenderer mainModelPart, final boolean zeroRotation, final ModelRenderDetectionElement mrde) {
        if (mr == null) {
            return;
        }
        if (renderedModels.contains(mr)) {
            return;
        }
        final ModelPartRenderDetectionInfo renderInfo = mrde.getModelPartRenderInfo(mr);
        if (renderInfo == null) {
            return;
        }
        if (!this.hasCubes(mr)) {
            return;
        }
        final float rotationPointBUX = mr.field_78800_c;
        final float rotationPointBUY = mr.field_78797_d;
        final float rotationPointBUZ = mr.field_78798_e;
        final float rotateAngleBUX = mr.field_78795_f;
        final float rotateAngleBUY = mr.field_78796_g;
        final float rotateAngleBUZ = mr.field_78808_h;
        final boolean showModelBU = mr.field_78806_j;
        final boolean isHiddenBU = mr.field_78807_k;
        final float centerPointX = mainModelPart.field_78800_c;
        float centerPointY = mainModelPart.field_78797_d;
        float centerPointZ = mainModelPart.field_78798_e;
        final List<ModelBox> mainCubeList = this.getCubeList(mainModelPart);
        if (mainCubeList != null && !mainCubeList.isEmpty()) {
            float biggestSize = 0.0f;
            ModelBox biggestCuboid = null;
            for (final ModelBox cuboid : mainCubeList) {
                final float size = Math.abs((cuboid.field_78248_d - cuboid.field_78252_a) * (cuboid.field_78249_e - cuboid.field_78250_b) * (cuboid.field_78246_f - cuboid.field_78251_c));
                if (size >= biggestSize) {
                    biggestCuboid = cuboid;
                    biggestSize = size;
                }
            }
            centerPointY += (biggestCuboid.field_78249_e + biggestCuboid.field_78250_b) / 2.0f;
            centerPointZ += (biggestCuboid.field_78246_f + biggestCuboid.field_78251_c) / 2.0f;
        }
        if (zeroRotation) {
            mr.field_78795_f = 0.0f;
            mr.field_78796_g = 0.0f;
            mr.field_78808_h = 0.0f;
        }
        mr.field_78806_j = true;
        mr.field_78807_k = false;
        GlStateManager.func_179131_c(renderInfo.red, renderInfo.green, renderInfo.blue, renderInfo.alpha);
        try {
            mr.func_78793_a(mr.field_78800_c - centerPointX, mr.field_78797_d - centerPointY, mr.field_78798_e - centerPointZ);
            mr.func_78785_a(0.0625f);
            renderedModels.add(mr);
        }
        catch (final Throwable t) {
            System.out.println("Exception when rendering entity part. " + mr);
        }
        while (GL11.glGetError() != 0) {}
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        mr.field_78800_c = rotationPointBUX;
        mr.field_78797_d = rotationPointBUY;
        mr.field_78798_e = rotationPointBUZ;
        if (zeroRotation) {
            mr.field_78795_f = rotateAngleBUX;
            mr.field_78796_g = rotateAngleBUY;
            mr.field_78808_h = rotateAngleBUZ;
        }
        mr.field_78806_j = showModelBU;
        mr.field_78807_k = isHiddenBU;
    }
    
    public ModelRenderer renderDeclaredMethod(final Method m, final ModelBase entityModel, final ArrayList<ModelRenderer> renderedModels, final ModelRenderer mainPart, final boolean zeroRotation, final ModelRenderDetectionElement mrde) {
        final Iterable<ModelRenderer> renderers = this.handleDeclaredMethod(m, entityModel);
        return this.renderPartsIterable(renderers, renderedModels, mainPart, zeroRotation, mrde);
    }
    
    public Iterable<ModelRenderer> handleDeclaredMethod(final Method m, final ModelBase entityModel) {
        if (m != null) {
            return Misc.getReflectMethodValue(entityModel, m, new Object[0]);
        }
        return null;
    }
    
    public ModelRenderer renderPartsIterable(final Iterable<ModelRenderer> parts, final ArrayList<ModelRenderer> renderedModels, ModelRenderer mainPart, final boolean zeroRotation, final ModelRenderDetectionElement mrde) {
        if (parts == null) {
            return mainPart;
        }
        final Iterator<ModelRenderer> partsIterator = parts.iterator();
        if (partsIterator.hasNext()) {
            if (mainPart == null) {
                mainPart = partsIterator.next();
                this.renderPart(mainPart, renderedModels, mainPart, zeroRotation, mrde);
            }
            while (partsIterator.hasNext()) {
                this.renderPart(partsIterator.next(), renderedModels, mainPart, zeroRotation, mrde);
            }
        }
        return mainPart;
    }
}
