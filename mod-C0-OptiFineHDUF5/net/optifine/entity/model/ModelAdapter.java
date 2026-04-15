// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import java.util.List;
import java.util.ArrayList;

public abstract class ModelAdapter
{
    private Class entityClass;
    private String name;
    private float shadowSize;
    private String[] aliases;
    
    public ModelAdapter(final Class entityClass, final String name, final float shadowSize) {
        this.entityClass = entityClass;
        this.name = name;
        this.shadowSize = shadowSize;
    }
    
    public ModelAdapter(final Class entityClass, final String name, final float shadowSize, final String[] aliases) {
        this.entityClass = entityClass;
        this.name = name;
        this.shadowSize = shadowSize;
        this.aliases = aliases;
    }
    
    public Class getEntityClass() {
        return this.entityClass;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String[] getAliases() {
        return this.aliases;
    }
    
    public float getShadowSize() {
        return this.shadowSize;
    }
    
    public abstract bqf makeModel();
    
    public abstract brs getModelRenderer(final bqf p0, final String p1);
    
    public abstract String[] getModelRendererNames();
    
    public abstract IEntityRenderer makeEntityRender(final bqf p0, final float p1);
    
    public brs[] getModelRenderers(final bqf model) {
        final String[] names = this.getModelRendererNames();
        final List<brs> list = new ArrayList<brs>();
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            final brs mr = this.getModelRenderer(model, name);
            if (mr != null) {
                list.add(mr);
            }
        }
        final brs[] mrs = list.toArray(new brs[list.size()]);
        return mrs;
    }
}
