// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.container;

import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;

public class TabulaModelContainer
{
    private String modelName;
    private String authorName;
    private int projVersion;
    private String[] metadata;
    private double[] scale;
    private int textureWidth;
    private int textureHeight;
    private List<TabulaCubeGroupContainer> cubeGroups;
    private List<TabulaCubeContainer> cubes;
    private List<TabulaAnimationContainer> anims;
    private int cubeCount;
    
    public TabulaModelContainer(final String name, final String author, final int textureWidth, final int textureHeight, final List<TabulaCubeContainer> cubes, final int projectVersion) {
        this.scale = new double[] { 1.0, 1.0, 1.0 };
        this.cubeGroups = new ArrayList<TabulaCubeGroupContainer>();
        this.cubes = new ArrayList<TabulaCubeContainer>();
        this.anims = new ArrayList<TabulaAnimationContainer>();
        this.modelName = name;
        this.authorName = author;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        (this.cubes = cubes).forEach(this::incrementCubeCount);
        this.projVersion = projectVersion;
    }
    
    private void incrementCubeCount(final TabulaCubeContainer cube) {
        ++this.cubeCount;
        cube.getChildren().forEach(this::incrementCubeCount);
    }
    
    public String getName() {
        return this.modelName;
    }
    
    public String getAuthor() {
        return this.authorName;
    }
    
    public int getProjectVersion() {
        return this.projVersion;
    }
    
    public String[] getMetadata() {
        return this.metadata;
    }
    
    public int getTextureWidth() {
        return this.textureWidth;
    }
    
    public int getTextureHeight() {
        return this.textureHeight;
    }
    
    public double[] getScale() {
        return this.scale;
    }
    
    public List<TabulaCubeGroupContainer> getCubeGroups() {
        return this.cubeGroups;
    }
    
    public List<TabulaCubeContainer> getCubes() {
        return this.cubes;
    }
    
    public List<TabulaAnimationContainer> getAnimations() {
        return this.anims;
    }
    
    public int getCubeCount() {
        return this.cubeCount;
    }
}
