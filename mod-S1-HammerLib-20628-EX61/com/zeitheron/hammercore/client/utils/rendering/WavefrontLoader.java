// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.rendering;

import java.util.Arrays;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.HashMap;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector3f;
import java.util.Scanner;
import java.io.InputStream;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.client.resource.VanillaResourceType;
import com.zeitheron.hammercore.api.events.ResourceManagerReloadEvent;
import org.lwjgl.util.vector.Vector2f;
import java.util.function.Function;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber({ Side.CLIENT })
public class WavefrontLoader
{
    public static IVertexConsumer VC_OPENGL;
    public static IVertexConsumer VC_OPENGL_FLIP_UV;
    public static final Map<ResourceLocation, WavefrontMeshProvider> MESH_PROVIDERS;
    public static final Map<ResourceLocation, WavefrontMesh> LOADED_MESHES;
    
    public static WavefrontMeshProvider getMeshProvider(final ResourceLocation path) {
        return getMeshProvider(path, 1.0f);
    }
    
    public static WavefrontMeshProvider getMeshProvider(final ResourceLocation path, final float scale) {
        return WavefrontLoader.MESH_PROVIDERS.computeIfAbsent(new ResourceLocation(path.toString() + scale), rl0 -> new WavefrontMeshProvider(() -> WavefrontLoader.LOADED_MESHES.computeIfAbsent(path, rl -> {
            try {
                final IResource res = Minecraft.func_71410_x().func_110442_L().func_110536_a(path);
                try {
                    loadModel(res.func_110527_b(), scale);
                    return;
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (res != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                res.close();
                            }
                            catch (final Throwable t3) {
                                t2.addSuppressed(t3);
                            }
                        }
                        else {
                            res.close();
                        }
                    }
                }
            }
            catch (final IOException ioe) {
                ioe.printStackTrace();
                return null;
            }
        })));
    }
    
    public static Function<Vector2f, Vector2f> transformUVToSprite(final TextureAtlasSprite sprite) {
        return (Function<Vector2f, Vector2f>)(uv -> new Vector2f(sprite.func_94214_a((double)(uv.x * 16.0f)), sprite.func_94207_b((double)(uv.y * 16.0f))));
    }
    
    @SubscribeEvent
    public static void reloadResources(final ResourceManagerReloadEvent e) {
        if (e.isType((IResourceType)VanillaResourceType.MODELS)) {
            WavefrontLoader.LOADED_MESHES.clear();
        }
    }
    
    public static WavefrontMesh loadModel(final InputStream stream, final float scale) {
        return loadModel(new Scanner(stream), scale);
    }
    
    public static WavefrontMesh loadModel(final Scanner sc, final float scale) {
        final WavefrontMesh model = new WavefrontMesh();
        while (sc.hasNextLine()) {
            final String ln = sc.nextLine();
            if (ln != null && !ln.equals("")) {
                if (ln.startsWith("#")) {
                    continue;
                }
                final String[] split = ln.split(" ");
                final String s = split[0];
                switch (s) {
                    case "v": {
                        model.getVertices().add(new Vector3f(Float.parseFloat(split[1]) * scale, Float.parseFloat(split[2]) * scale, Float.parseFloat(split[3]) * scale));
                        continue;
                    }
                    case "vn": {
                        model.getNormals().add(new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])));
                        continue;
                    }
                    case "vt": {
                        model.getTextureCoordinates().add(new Vector2f(Float.parseFloat(split[1]), Float.parseFloat(split[2])));
                        continue;
                    }
                    case "f": {
                        model.getFaces().add(new Face(new int[] { Integer.parseInt(split[1].split("/")[0]), Integer.parseInt(split[2].split("/")[0]), Integer.parseInt(split[3].split("/")[0]) }, new int[] { Integer.parseInt(split[1].split("/")[1]), Integer.parseInt(split[2].split("/")[1]), Integer.parseInt(split[3].split("/")[1]) }, new int[] { Integer.parseInt(split[1].split("/")[2]), Integer.parseInt(split[2].split("/")[2]), Integer.parseInt(split[3].split("/")[2]) }));
                        continue;
                    }
                    case "s": {
                        model.setSmoothShadingEnabled(!ln.contains("off"));
                        continue;
                    }
                }
            }
        }
        sc.close();
        return model;
    }
    
    static {
        WavefrontLoader.VC_OPENGL = ((pos, tex, normal) -> {
            GL11.glNormal3f(normal.getX(), normal.getY(), normal.getZ());
            GL11.glTexCoord2f(tex.getX(), tex.getY());
            GL11.glVertex3f(pos.getX(), pos.getY(), pos.getZ());
            return;
        });
        WavefrontLoader.VC_OPENGL_FLIP_UV = ((pos, tex, normal) -> {
            GL11.glNormal3f(normal.getX(), normal.getY(), normal.getZ());
            GL11.glTexCoord2f(tex.getX(), 1.0f - tex.getY());
            GL11.glVertex3f(pos.getX(), pos.getY(), pos.getZ());
            return;
        });
        MESH_PROVIDERS = new HashMap<ResourceLocation, WavefrontMeshProvider>();
        LOADED_MESHES = new HashMap<ResourceLocation, WavefrontMesh>();
    }
    
    public static class WavefrontMeshProvider implements ISimpleRenderable
    {
        final Supplier<WavefrontMesh> meshSupplier;
        Consumer<WavefrontMesh> customHandler;
        boolean normalizeCenter;
        Vec3d center;
        
        public WavefrontMeshProvider(final Supplier<WavefrontMesh> meshSupplier) {
            this.normalizeCenter = false;
            this.meshSupplier = meshSupplier;
        }
        
        public WavefrontMeshProvider(final WavefrontMeshProvider origin) {
            this.normalizeCenter = false;
            this.meshSupplier = origin.meshSupplier;
            this.normalizeCenter = origin.normalizeCenter;
            if (origin.center != null) {
                this.center = new Vec3d(origin.center.field_72450_a, origin.center.field_72448_b, origin.center.field_72449_c);
            }
            this.customHandler = origin.customHandler;
        }
        
        public WavefrontMeshProvider withCustomHandler(final Consumer<WavefrontMesh> handler) {
            final WavefrontMeshProvider prov = new WavefrontMeshProvider(this);
            prov.customHandler = ((this.customHandler != null) ? this.customHandler.andThen(handler) : handler);
            return prov;
        }
        
        public WavefrontMeshProvider centered() {
            final WavefrontMeshProvider prov = new WavefrontMeshProvider(this);
            prov.normalizeCenter = true;
            return prov;
        }
        
        public WavefrontMeshProvider center(final Vec3d center) {
            final WavefrontMeshProvider prov = new WavefrontMeshProvider(this);
            prov.center = center;
            prov.normalizeCenter = true;
            return prov;
        }
        
        public WavefrontMesh getMesh() {
            final WavefrontMesh mesh = this.meshSupplier.get();
            if (this.normalizeCenter) {
                final Vector3f modelCenter = mesh.getModelCenter();
                if (this.center != null) {
                    mesh.offsetVertices(new Vector3f((float)this.center.field_72450_a - modelCenter.x, (float)this.center.field_72448_b - modelCenter.y, (float)this.center.field_72449_c - modelCenter.z));
                }
                else {
                    mesh.offsetVertices(new Vector3f(-modelCenter.x, -modelCenter.y, -modelCenter.z));
                }
            }
            if (this.customHandler != null) {
                this.customHandler.accept(mesh);
            }
            return mesh;
        }
        
        @Override
        public void render(@Nullable final Map<String, Object> properties) {
            final WavefrontMesh m = this.getMesh();
            if (m != null) {
                m.render(properties);
            }
        }
    }
    
    public static class WavefrontMesh implements ISimpleRenderable
    {
        private final UUID UNIQUE_ID;
        private final List<Vector3f> vertices;
        private final List<Vector2f> textureCoords;
        private final List<Vector3f> normals;
        private final List<Face> faces;
        private boolean enableSmoothShading;
        private Function<Vector2f, Vector2f> uvTransform;
        
        public WavefrontMesh() {
            this(new ArrayList<Vector3f>(), new ArrayList<Vector2f>(), new ArrayList<Vector3f>(), new ArrayList<Face>(), true);
        }
        
        public WavefrontMesh(final List<Vector3f> vertices, final List<Vector2f> textureCoords, final List<Vector3f> normals, final List<Face> faces, final boolean enableSmoothShading) {
            this.UNIQUE_ID = UUID.randomUUID();
            this.vertices = vertices;
            this.textureCoords = textureCoords;
            this.normals = normals;
            this.faces = faces;
            this.enableSmoothShading = enableSmoothShading;
        }
        
        public UUID getUniqueId() {
            return this.UNIQUE_ID;
        }
        
        public void enableStates() {
            if (this.isSmoothShadingEnabled()) {
                GL11.glShadeModel(7425);
            }
            else {
                GL11.glShadeModel(7424);
            }
        }
        
        public boolean hasTextureCoordinates() {
            return this.getTextureCoordinates().size() > 0;
        }
        
        public boolean hasNormals() {
            return this.getNormals().size() > 0;
        }
        
        public List<Vector3f> getVertices() {
            return this.vertices;
        }
        
        public List<Vector2f> getTextureCoordinates() {
            return this.textureCoords;
        }
        
        public List<Vector3f> getNormals() {
            return this.normals;
        }
        
        public List<Face> getFaces() {
            return this.faces;
        }
        
        public void offsetVertices(final Vector3f by) {
            for (final Vector3f vector3f : this.vertices) {
                final Vector3f vertex = vector3f;
                vector3f.x += by.x;
                final Vector3f vector3f2 = vertex;
                vector3f2.y += by.y;
                final Vector3f vector3f3 = vertex;
                vector3f3.z += by.z;
            }
        }
        
        public Vector3f getModelCenter() {
            float avgX = 0.0f;
            float avgY = 0.0f;
            float avgZ = 0.0f;
            final int total = this.vertices.size();
            for (final Vector3f vertex : this.vertices) {
                avgX += vertex.x;
                avgY += vertex.y;
                avgZ += vertex.z;
            }
            return (total == 0) ? new Vector3f(0.0f, 0.0f, 0.0f) : new Vector3f(avgX / total, avgY / total, avgZ / total);
        }
        
        public boolean isSmoothShadingEnabled() {
            return this.enableSmoothShading;
        }
        
        public void setSmoothShadingEnabled(final boolean isSmoothShadingEnabled) {
            this.enableSmoothShading = isSmoothShadingEnabled;
        }
        
        public WavefrontMesh withUVTransformation(final Function<Vector2f, Vector2f> uvTransform) {
            if (uvTransform == null) {
                return this;
            }
            if (this.uvTransform != null) {
                this.uvTransform = this.uvTransform.andThen((Function<? super Vector2f, ? extends Vector2f>)uvTransform);
            }
            else {
                this.uvTransform = uvTransform;
            }
            return this;
        }
        
        public void renderVertices(final boolean flipUV) {
            final Tessellator tess = Tessellator.func_178181_a();
            final BufferBuilder builder = tess.func_178180_c();
            builder.func_181668_a(4, DefaultVertexFormats.field_181710_j);
            this.pipeVertices(builder, flipUV);
            tess.func_78381_a();
        }
        
        public void renderVerticesGL(final boolean flipUV) {
            GL11.glMaterialf(1028, 5633, 120.0f);
            GL11.glBegin(4);
            this.pipeVertices(flipUV ? WavefrontLoader.VC_OPENGL_FLIP_UV : WavefrontLoader.VC_OPENGL);
            GL11.glEnd();
        }
        
        public void pipeVertices(final BufferBuilder builder, final boolean flipUV) {
            this.pipeVertices((pos, tex, normal) -> builder.func_181662_b((double)pos.getX(), (double)pos.getY(), (double)pos.getZ()).func_187315_a((double)tex.getX(), flipUV ? ((double)(1.0f - tex.getY())) : ((double)tex.getY())).func_181663_c(normal.getX(), normal.getY(), normal.getZ()));
        }
        
        public void pipeVertices(final IVertexConsumer consumer) {
            final Function<Vector2f, Vector2f> uvt = (Function<Vector2f, Vector2f>)((this.uvTransform != null) ? this.uvTransform : (v -> v));
            this.uvTransform = null;
            for (final Face face : this.getFaces()) {
                consumer.consumeVertex(this.getVertices().get(face.getVertices()[0] - 1), uvt.apply(this.getTextureCoordinates().get(face.getTextureCoords()[0] - 1)), this.getNormals().get(face.getNormals()[0] - 1));
                consumer.consumeVertex(this.getVertices().get(face.getVertices()[1] - 1), uvt.apply(this.getTextureCoordinates().get(face.getTextureCoords()[1] - 1)), this.getNormals().get(face.getNormals()[1] - 1));
                consumer.consumeVertex(this.getVertices().get(face.getVertices()[2] - 1), uvt.apply(this.getTextureCoordinates().get(face.getTextureCoords()[2] - 1)), this.getNormals().get(face.getNormals()[2] - 1));
            }
        }
        
        @Override
        public void render(@Nullable final Map<String, Object> properties) {
            if (properties != null && properties.containsKey("uvTransformer")) {
                this.withUVTransformation(Cast.cast(properties.get("uvTransformer"), Function.class));
            }
            final Boolean bool = (properties == null) ? Boolean.valueOf(true) : Cast.cast(properties.getOrDefault("flipUV", true), Boolean.class);
            this.renderVerticesGL(bool == null || bool);
        }
    }
    
    public static class Face
    {
        private final int[] vertexIndices;
        private final int[] normalIndices;
        private final int[] textureCoordinateIndices;
        
        public Face(final int[] vertexIndices, final int[] textureCoordinateIndices, final int[] normalIndices) {
            this.vertexIndices = vertexIndices;
            this.normalIndices = normalIndices;
            this.textureCoordinateIndices = textureCoordinateIndices;
        }
        
        public boolean hasNormals() {
            return this.normalIndices != null;
        }
        
        public boolean hasTextureCoords() {
            return this.textureCoordinateIndices != null;
        }
        
        public int[] getVertices() {
            return this.vertexIndices;
        }
        
        public int[] getTextureCoords() {
            return this.textureCoordinateIndices;
        }
        
        public int[] getNormals() {
            return this.normalIndices;
        }
        
        @Override
        public String toString() {
            return String.format("Face[vertexIndices:%s,normalIndices:%s,textureCoordinateIndices:%s]", Arrays.toString(this.vertexIndices), Arrays.toString(this.normalIndices), Arrays.toString(this.textureCoordinateIndices));
        }
    }
    
    public interface IVertexConsumer
    {
        void consumeVertex(final Vector3f p0, final Vector2f p1, final Vector3f p2);
    }
}
