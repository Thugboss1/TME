// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model.anim;

import net.optifine.expr.IExpression;
import net.optifine.entity.model.CustomModelRenderer;
import net.optifine.entity.model.ModelAdapter;

public class ModelResolver implements IModelResolver
{
    private ModelAdapter modelAdapter;
    private bqf model;
    private CustomModelRenderer[] customModelRenderers;
    private brs thisModelRenderer;
    private brs partModelRenderer;
    private IRenderResolver renderResolver;
    
    public ModelResolver(final ModelAdapter modelAdapter, final bqf model, final CustomModelRenderer[] customModelRenderers) {
        this.modelAdapter = modelAdapter;
        this.model = model;
        this.customModelRenderers = customModelRenderers;
        final Class entityClass = modelAdapter.getEntityClass();
        if (avj.class.isAssignableFrom(entityClass)) {
            this.renderResolver = new RenderResolverTileEntity();
        }
        else {
            this.renderResolver = new RenderResolverEntity();
        }
    }
    
    @Override
    public IExpression getExpression(final String name) {
        final IExpression mv = this.getModelVariable(name);
        if (mv != null) {
            return mv;
        }
        final IExpression param = this.renderResolver.getParameter(name);
        if (param != null) {
            return param;
        }
        return null;
    }
    
    @Override
    public brs getModelRenderer(final String name) {
        if (name == null) {
            return null;
        }
        if (name.indexOf(":") >= 0) {
            final String[] parts = Config.tokenize(name, ":");
            brs mr = this.getModelRenderer(parts[0]);
            for (int i = 1; i < parts.length; ++i) {
                final String part = parts[i];
                final brs mrSub = mr.getChildDeep(part);
                if (mrSub == null) {
                    return null;
                }
                mr = mrSub;
            }
            return mr;
        }
        if (this.thisModelRenderer != null && name.equals("this")) {
            return this.thisModelRenderer;
        }
        if (this.partModelRenderer != null && name.equals("part")) {
            return this.partModelRenderer;
        }
        final brs mrPart = this.modelAdapter.getModelRenderer(this.model, name);
        if (mrPart != null) {
            return mrPart;
        }
        for (int j = 0; j < this.customModelRenderers.length; ++j) {
            final CustomModelRenderer cmr = this.customModelRenderers[j];
            final brs mr2 = cmr.getModelRenderer();
            if (name.equals(mr2.getId())) {
                return mr2;
            }
            final brs mrChild = mr2.getChildDeep(name);
            if (mrChild != null) {
                return mrChild;
            }
        }
        return null;
    }
    
    @Override
    public ModelVariableFloat getModelVariable(final String name) {
        final String[] parts = Config.tokenize(name, ".");
        if (parts.length != 2) {
            return null;
        }
        final String modelName = parts[0];
        final String varName = parts[1];
        final brs mr = this.getModelRenderer(modelName);
        if (mr == null) {
            return null;
        }
        final ModelVariableType varType = ModelVariableType.parse(varName);
        if (varType == null) {
            return null;
        }
        return new ModelVariableFloat(name, mr, varType);
    }
    
    public void setPartModelRenderer(final brs partModelRenderer) {
        this.partModelRenderer = partModelRenderer;
    }
    
    public void setThisModelRenderer(final brs thisModelRenderer) {
        this.thisModelRenderer = thisModelRenderer;
    }
}
