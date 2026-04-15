// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.obj;

import java.util.Locale;
import org.lwjgl.util.vector.Vector3f;

public class Vertex
{
    private Vector3f position;
    private int index;
    
    public Vertex(final float x, final float y, final float z) {
        this(new Vector3f(x, y, z));
    }
    
    public Vertex(final Vector3f position) {
        this.position = position;
    }
    
    public void register(final OBJModel model) {
        this.index = model.getVertexIndex();
    }
    
    public Vector3f getPosition() {
        return this.position;
    }
    
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public String toString() {
        return "v " + String.format(Locale.US, "%.6f", this.position.x) + " " + String.format(Locale.US, "%.6f", this.position.y) + " " + String.format(Locale.US, "%.6f", this.position.z);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof Vertex) {
            final Vertex vertex = (Vertex)obj;
            return vertex.position.x == this.position.x && vertex.position.y == this.position.y && vertex.position.z == this.position.z;
        }
        return false;
    }
}
