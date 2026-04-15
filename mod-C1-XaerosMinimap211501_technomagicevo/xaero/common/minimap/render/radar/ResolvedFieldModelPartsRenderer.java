// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import java.util.Map;
import java.util.Collection;
import java.lang.reflect.Field;
import net.minecraft.client.model.ModelRenderer;
import java.util.ArrayList;

public class ResolvedFieldModelPartsRenderer implements EntityIconModelFieldResolver.Listener
{
    private boolean justOne;
    private ArrayList<ModelRenderer> renderedModels;
    private ModelRenderer mainPart;
    private boolean zeroRotation;
    private ModelRenderDetectionElement mrde;
    private EntityIconModelPartsRenderer entityModelPartsRenderer;
    private boolean stop;
    
    public void prepare(final boolean justOne, final ArrayList<ModelRenderer> renderedModels, final ModelRenderer mainPart, final boolean zeroRotation, final ModelRenderDetectionElement mrde, final EntityIconModelPartsRenderer entityModelPartsRenderer) {
        this.justOne = justOne;
        this.renderedModels = renderedModels;
        this.mainPart = mainPart;
        this.zeroRotation = zeroRotation;
        this.mrde = mrde;
        this.entityModelPartsRenderer = entityModelPartsRenderer;
        this.stop = false;
    }
    
    @Override
    public boolean isFieldAllowed(final Field f) {
        try {
            f.getType().asSubclass(ModelRenderer.class);
        }
        catch (final ClassCastException cce) {
            try {
                f.getType().asSubclass(ModelRenderer[].class);
            }
            catch (final ClassCastException cce2) {
                try {
                    f.getType().asSubclass(Collection.class);
                }
                catch (final ClassCastException cce3) {
                    try {
                        f.getType().asSubclass(Map.class);
                    }
                    catch (final ClassCastException cce4) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public boolean shouldStop() {
        return this.stop;
    }
    
    @Override
    public void onFieldResolved(final Object[] resolved, final String matchedFilterElement) {
        final boolean justOne = this.justOne;
        final ArrayList<ModelRenderer> renderedModels = this.renderedModels;
        final boolean zeroRotation = this.zeroRotation;
        final ModelRenderDetectionElement mrde = this.mrde;
        final EntityIconModelPartsRenderer entityModelPartsRenderer = this.entityModelPartsRenderer;
        final ModelRenderer[] array;
        final ModelRenderer[] renderers = array = (ModelRenderer[])resolved;
        for (final ModelRenderer mr : array) {
            if (this.mainPart == null) {
                this.mainPart = mr;
            }
            entityModelPartsRenderer.renderPart(mr, renderedModels, this.mainPart, zeroRotation, mrde);
            if (justOne) {
                this.stop = true;
                break;
            }
        }
    }
    
    public ModelRenderer getMainPart() {
        return this.mainPart;
    }
}
