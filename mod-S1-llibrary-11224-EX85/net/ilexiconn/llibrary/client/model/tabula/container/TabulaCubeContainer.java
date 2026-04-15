// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.container;

import java.util.ArrayList;
import java.util.List;

public class TabulaCubeContainer
{
    private String name;
    private String identifier;
    private String parentIdentifier;
    private int[] dimensions;
    private double[] position;
    private double[] offset;
    private double[] rotation;
    private double[] scale;
    private int[] txOffset;
    private boolean txMirror;
    private double mcScale;
    private double opacity;
    private boolean hidden;
    private List<TabulaCubeContainer> children;
    
    public TabulaCubeContainer(final String name, final String identifier, final String parentIdentifier, final int[] dimensions, final double[] position, final double[] offset, final double[] rotation, final double[] scale, final int[] textureOffset, final boolean textureMirror, final double opacity, final double mcScale, final boolean hidden) {
        this.dimensions = new int[3];
        this.position = new double[3];
        this.offset = new double[3];
        this.rotation = new double[3];
        this.scale = new double[3];
        this.txOffset = new int[2];
        this.mcScale = 1.0;
        this.opacity = 100.0;
        this.children = new ArrayList<TabulaCubeContainer>();
        this.name = name;
        this.identifier = identifier;
        this.parentIdentifier = parentIdentifier;
        this.dimensions = dimensions;
        this.position = position;
        this.offset = offset;
        this.rotation = rotation;
        this.scale = scale;
        this.txOffset = textureOffset;
        this.txMirror = textureMirror;
        this.opacity = opacity;
        this.mcScale = mcScale;
        this.hidden = hidden;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public String getParentIdentifier() {
        return this.parentIdentifier;
    }
    
    public int[] getDimensions() {
        return this.dimensions;
    }
    
    public double[] getPosition() {
        return this.position;
    }
    
    public double[] getOffset() {
        return this.offset;
    }
    
    public double[] getRotation() {
        return this.rotation;
    }
    
    public double[] getScale() {
        return this.scale;
    }
    
    public int[] getTextureOffset() {
        return this.txOffset;
    }
    
    public boolean isTextureMirrorEnabled() {
        return this.txMirror;
    }
    
    public double getMCScale() {
        return this.mcScale;
    }
    
    public double getOpacity() {
        return this.opacity;
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    public List<TabulaCubeContainer> getChildren() {
        return this.children;
    }
}
