// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

@Deprecated
public class DynamicObject<OBJ>
{
    private OBJ obj;
    
    public DynamicObject(final Class<OBJ> type) {
        this.reset((Class<? extends OBJ>)type);
    }
    
    public DynamicObject(final OBJ obj) {
        if (obj != null) {
            this.reset((Class<? extends OBJ>)obj.getClass());
        }
        this.obj = obj;
    }
    
    private void reset(final Class<? extends OBJ> type) {
        this.obj = null;
        if (String.class.isAssignableFrom(type)) {
            this.obj = (OBJ)"";
        }
        if (Byte.class.isAssignableFrom(type)) {
            this.obj = (OBJ)0;
        }
        if (Short.class.isAssignableFrom(type)) {
            this.obj = (OBJ)0;
        }
        if (Integer.class.isAssignableFrom(type)) {
            this.obj = (OBJ)Integer.valueOf(0);
        }
        if (Long.class.isAssignableFrom(type)) {
            this.obj = (OBJ)Long.valueOf(0L);
        }
        if (Float.class.isAssignableFrom(type)) {
            this.obj = (OBJ)Float.valueOf(0.0f);
        }
        if (Double.class.isAssignableFrom(type)) {
            this.obj = (OBJ)Double.valueOf(0.0);
        }
        if (Boolean.class.isAssignableFrom(type)) {
            this.obj = (OBJ)Boolean.valueOf(false);
        }
    }
    
    public OBJ get() {
        return this.obj;
    }
    
    public void set(final OBJ obj) {
        this.obj = obj;
    }
}
