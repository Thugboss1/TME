// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.obj;

import java.util.Iterator;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Matrix3f;
import java.util.ArrayList;
import java.util.List;

public class Shape
{
    private String name;
    private OBJModel model;
    private List<Face> faceList;
    private List<Vertex> vertexList;
    private List<TextureCoords> textureCoordsList;
    
    public Shape(final OBJModel parent, final String name) {
        this.faceList = new ArrayList<Face>();
        this.vertexList = new ArrayList<Vertex>();
        this.textureCoordsList = new ArrayList<TextureCoords>();
        this.model = parent;
        this.name = name;
    }
    
    public Matrix3f rotationMatrix(float angle, final float x, final float y, final float z) {
        angle *= 0.017453292f;
        final Vector3f axis = new Vector3f(x, y, z);
        axis.normalise();
        final float s = (float)Math.sin(angle);
        final float c = (float)Math.cos(angle);
        final float oc = 1.0f - c;
        final Matrix3f mat = new Matrix3f();
        mat.m00 = oc * axis.x * axis.x + c;
        mat.m01 = oc * axis.x * axis.y - axis.z * s;
        mat.m02 = oc * axis.z * axis.x + axis.y * s;
        mat.m10 = oc * axis.x * axis.y + axis.z * s;
        mat.m11 = oc * axis.y * axis.y + c;
        mat.m12 = oc * axis.y * axis.z - axis.x * s;
        mat.m20 = oc * axis.z * axis.x - axis.y * s;
        mat.m21 = oc * axis.y * axis.z + axis.x * s;
        mat.m22 = oc * axis.z * axis.z + c;
        return mat;
    }
    
    public Face addFace(final Face face) {
        this.faceList.add(face);
        return face;
    }
    
    public Vertex addVertex(final Vertex vertex) {
        for (final Vertex v : this.vertexList) {
            if (v.equals(vertex)) {
                return v;
            }
        }
        this.vertexList.add(vertex);
        vertex.register(this.model);
        return vertex;
    }
    
    public TextureCoords addTexCoords(final TextureCoords textureCoords) {
        for (final TextureCoords t : this.textureCoordsList) {
            if (t.equals(textureCoords)) {
                return t;
            }
        }
        this.textureCoordsList.add(textureCoords);
        textureCoords.register(this.model);
        return textureCoords;
    }
    
    public void translate(final Vector3f translationVector) {
        for (final Vertex vertex : this.vertexList) {
            Vector3f.add(vertex.getPosition(), translationVector, vertex.getPosition());
        }
    }
    
    public void scale(final Vector3f scaleVector) {
        for (final Vertex vertex : this.vertexList) {
            final Vector3f position = vertex.getPosition();
            position.x *= scaleVector.x;
            final Vector3f position2 = vertex.getPosition();
            position2.y *= scaleVector.y;
            final Vector3f position3 = vertex.getPosition();
            position3.z *= scaleVector.z;
        }
    }
    
    public void rotate(final float angle, final float x, final float y, final float z) {
        final Matrix3f rotationMatrix = this.rotationMatrix(angle, x, y, z);
        for (final Vertex vertex : this.vertexList) {
            Matrix3f.transform(rotationMatrix, vertex.getPosition(), vertex.getPosition());
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("o ").append(this.name).append("\n");
        for (final Vertex vertex : this.vertexList) {
            builder.append(vertex.toString()).append("\n");
        }
        for (final TextureCoords textureCoords : this.textureCoordsList) {
            builder.append(textureCoords.toString()).append("\n");
        }
        for (final Face face : this.faceList) {
            builder.append(face.toString()).append("\n");
        }
        return builder.toString();
    }
}
