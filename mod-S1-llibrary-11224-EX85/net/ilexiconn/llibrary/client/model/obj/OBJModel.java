// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.obj;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class OBJModel
{
    private List<Shape> shapeList;
    private int vertexIndex;
    private int textureIndex;
    
    public OBJModel() {
        this.shapeList = new ArrayList<Shape>();
        this.vertexIndex = 1;
        this.textureIndex = 1;
    }
    
    public Shape addShape(final Shape shape) {
        this.shapeList.add(shape);
        return shape;
    }
    
    public int getVertexIndex() {
        return this.vertexIndex++;
    }
    
    public int getUVIndex() {
        return this.textureIndex++;
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        for (final Shape shape : this.shapeList) {
            for (final String l : shape.toString().split("\n")) {
                builder.append(l).append("\n");
            }
        }
        return builder.toString();
    }
}
