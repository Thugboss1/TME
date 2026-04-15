// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.obj;

import java.util.ArrayList;
import java.util.List;

public class Face
{
    private Shape parentShape;
    private List<Vertex> vertexList;
    private List<TextureCoords> textureCoordsList;
    
    public Face(final Shape shape) {
        this.vertexList = new ArrayList<Vertex>();
        this.textureCoordsList = new ArrayList<TextureCoords>();
        this.parentShape = shape;
    }
    
    public Face append(final Vertex vertex, final TextureCoords textureCoords) {
        this.vertexList.add(this.parentShape.addVertex(vertex));
        this.textureCoordsList.add(this.parentShape.addTexCoords(textureCoords));
        return this;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("f");
        for (int i = 0; i < this.vertexList.size(); ++i) {
            sb.append(" ").append(this.vertexList.get(i).getIndex()).append("/").append(this.textureCoordsList.get(i).getIndex());
        }
        return sb.toString();
    }
}
