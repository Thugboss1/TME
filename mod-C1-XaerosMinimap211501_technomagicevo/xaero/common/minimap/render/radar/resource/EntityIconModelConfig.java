// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar.resource;

import java.util.ArrayList;

public class EntityIconModelConfig
{
    public float baseScale;
    public float rotationY;
    public float rotationX;
    public float rotationZ;
    public float offsetX;
    public float offsetY;
    public boolean modelPartsRotationReset;
    public Boolean renderingFullModel;
    public ArrayList<String> modelMainPartFieldAliases;
    public ArrayList<String> modelPartsFields;
    public ArrayList<ArrayList<String>> modelRootPath;
    public boolean layersAllowed;
    
    public EntityIconModelConfig() {
        this.baseScale = 1.0f;
        this.modelPartsRotationReset = true;
        this.layersAllowed = true;
    }
}
