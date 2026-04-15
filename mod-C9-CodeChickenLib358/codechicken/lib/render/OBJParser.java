// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import codechicken.lib.vec.ITransformation;
import java.util.Iterator;
import codechicken.lib.vec.uv.UV;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.List;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import codechicken.lib.vec.Vector3;
import java.util.ArrayList;
import java.util.HashMap;
import codechicken.lib.vec.RedundantTransformation;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.Minecraft;
import codechicken.lib.vec.Transformation;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OBJParser
{
    private static final Pattern vertPattern;
    private static final Pattern uvwPattern;
    private static final Pattern normalPattern;
    private static final Pattern polyPattern;
    public static final Matcher vertMatcher;
    public static final Matcher uvwMatcher;
    public static final Matcher normalMatcher;
    public static final Matcher polyMatcher;
    
    public static Map<String, CCModel> parseModels(final ResourceLocation res) {
        return parseModels(res, null);
    }
    
    public static Map<String, CCModel> parseModels(final ResourceLocation res, final Transformation coordSystem) {
        return parseModels(res, 4, coordSystem);
    }
    
    public static Map<String, CCModel> parseModels(final ResourceLocation res, final int vertexMode, final Transformation coordSystem) {
        try (final IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(res)) {
            return parseModels(resource.func_110527_b(), vertexMode, coordSystem);
        }
        catch (final Exception e) {
            throw new RuntimeException("failed to load model: " + res, e);
        }
    }
    
    public static Map<String, CCModel> parseModels(final InputStream input, final int vertexMode, Transformation coordSystem) throws IOException {
        if (coordSystem == null) {
            coordSystem = new RedundantTransformation();
        }
        final int vp = (vertexMode == 7) ? 4 : 3;
        final HashMap<String, CCModel> modelMap = new HashMap<String, CCModel>();
        final ArrayList<Vector3> verts = new ArrayList<Vector3>();
        final ArrayList<Vector3> uvs = new ArrayList<Vector3>();
        final ArrayList<Vector3> normals = new ArrayList<Vector3>();
        final ArrayList<int[]> polys = new ArrayList<int[]>();
        String modelName = "unnamed";
        final BufferedReader reader = new BufferedReader(new InputStreamReader(input));
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.replaceAll("\\s+", " ").trim();
            if (!line.startsWith("#")) {
                if (line.length() == 0) {
                    continue;
                }
                if (line.startsWith("v ")) {
                    assertMatch(OBJParser.vertMatcher, line);
                    final double[] values = parseDoubles(line.substring(2), " ");
                    illegalAssert(values.length >= 3, "Vertices must have x, y and z components");
                    final Vector3 vert = new Vector3(values[0], values[1], values[2]);
                    ((ITransformation<Vector3, Transformation>)coordSystem).apply(vert);
                    verts.add(vert);
                }
                else if (line.startsWith("vt ")) {
                    assertMatch(OBJParser.uvwMatcher, line);
                    final double[] values = parseDoubles(line.substring(3), " ");
                    illegalAssert(values.length >= 2, "Tex Coords must have u, and v components");
                    uvs.add(new Vector3(values[0], 1.0 - values[1], 0.0));
                }
                else if (line.startsWith("vn ")) {
                    assertMatch(OBJParser.normalMatcher, line);
                    final double[] values = parseDoubles(line.substring(3), " ");
                    illegalAssert(values.length >= 3, "Normals must have x, y and z components");
                    final Vector3 norm = new Vector3(values[0], values[1], values[2]).normalize();
                    coordSystem.applyN(norm);
                    normals.add(norm);
                }
                else {
                    if (line.startsWith("f ")) {
                        assertMatch(OBJParser.polyMatcher, line);
                        final String[] av = line.substring(2).split(" ");
                        illegalAssert(av.length >= 3, "Polygons must have at least 3 vertices");
                        final int[][] polyVerts = new int[av.length][3];
                        for (int i = 0; i < av.length; ++i) {
                            final String[] as = av[i].split("/");
                            for (int p = 0; p < as.length; ++p) {
                                if (as[p].length() > 0) {
                                    polyVerts[i][p] = Integer.parseInt(as[p]);
                                }
                            }
                        }
                        if (vp == 3) {
                            triangulate(polys, polyVerts);
                        }
                        else {
                            quadulate(polys, polyVerts);
                        }
                    }
                    if (!line.startsWith("g ")) {
                        continue;
                    }
                    if (!polys.isEmpty()) {
                        modelMap.put(modelName, CCModel.createModel(verts, uvs, normals, vertexMode, polys));
                        polys.clear();
                    }
                    modelName = line.substring(2);
                }
            }
        }
        if (!polys.isEmpty()) {
            modelMap.put(modelName, CCModel.createModel(verts, uvs, normals, vertexMode, polys));
        }
        return modelMap;
    }
    
    public static void exportObj(final Map<String, CCModel> models, final PrintWriter p) {
        final List<Vector3> verts = new ArrayList<Vector3>();
        final List<UV> uvs = new ArrayList<UV>();
        final List<Vector3> normals = new ArrayList<Vector3>();
        final List<int[]> polys = new ArrayList<int[]>();
        for (final Map.Entry<String, CCModel> e : models.entrySet()) {
            p.println("g " + e.getKey());
            final CCModel m = e.getValue();
            final int vStart = verts.size();
            final int uStart = uvs.size();
            final int nStart = normals.size();
            final boolean hasNormals = m.normals() != null;
            polys.clear();
            for (int i = 0; i < m.verts.length; ++i) {
                final int[] ia = new int[hasNormals ? 3 : 2];
                ia[0] = addIndex(verts, m.verts[i].vec);
                ia[1] = addIndex(uvs, m.verts[i].uv);
                if (hasNormals) {
                    ia[2] = addIndex(normals, m.normals()[i]);
                }
                polys.add(ia);
            }
            if (vStart < verts.size()) {
                p.println();
                for (int i = vStart; i < verts.size(); ++i) {
                    final Vector3 v = verts.get(i);
                    p.format("v %s %s %s\n", clean(v.x), clean(v.y), clean(v.z));
                }
            }
            if (uStart < uvs.size()) {
                p.println();
                for (int i = uStart; i < uvs.size(); ++i) {
                    final UV uv = uvs.get(i);
                    p.format("vt %s %s\n", clean(uv.u), clean(uv.v));
                }
            }
            if (nStart < normals.size()) {
                p.println();
                for (int i = nStart; i < normals.size(); ++i) {
                    final Vector3 n = normals.get(i);
                    p.format("vn %s %s %s\n", clean(n.x), clean(n.y), clean(n.z));
                }
            }
            p.println();
            for (int i = 0; i < polys.size(); ++i) {
                if (i % m.vp == 0) {
                    p.format("f", new Object[0]);
                }
                final int[] ia = polys.get(i);
                if (hasNormals) {
                    p.format(" %d/%d/%d", ia[0], ia[1], ia[2]);
                }
                else {
                    p.format(" %d/%d", ia[0], ia[1]);
                }
                if (i % m.vp == m.vp - 1) {
                    p.println();
                }
            }
        }
    }
    
    private static <T> int addIndex(final List<T> list, final T elem) {
        int i = list.indexOf(elem) + 1;
        if (i == 0) {
            list.add(elem);
            i = list.size();
        }
        return i;
    }
    
    private static String clean(final double d) {
        return (d == (int)d) ? Integer.toString((int)d) : Double.toString(d);
    }
    
    private static void assertMatch(final Matcher m, final String s) {
        m.reset(s);
        illegalAssert(m.matches(), "Malformed line: " + s);
    }
    
    private static void illegalAssert(final boolean b, final String err) {
        if (!b) {
            throw new IllegalArgumentException(err);
        }
    }
    
    private static double[] parseDoubles(final String s, final String token) {
        final String[] as = s.split(token);
        final double[] values = new double[as.length];
        for (int i = 0; i < as.length; ++i) {
            values[i] = Double.parseDouble(as[i]);
        }
        return values;
    }
    
    private static void triangulate(final List<int[]> polys, final int[][] polyVerts) {
        for (int i = 2; i < polyVerts.length; ++i) {
            polys.add(polyVerts[0]);
            polys.add(polyVerts[i]);
            polys.add(polyVerts[i - 1]);
        }
    }
    
    private static void quadulate(final List<int[]> polys, final int[][] polyVerts) {
        if (polyVerts.length == 4) {
            polys.add(polyVerts[0]);
            polys.add(polyVerts[3]);
            polys.add(polyVerts[2]);
            polys.add(polyVerts[1]);
        }
        else {
            for (int i = 2; i < polyVerts.length; ++i) {
                polys.add(polyVerts[0]);
                polys.add(polyVerts[i]);
                polys.add(polyVerts[i - 1]);
                polys.add(polyVerts[i - 1]);
            }
        }
    }
    
    static {
        vertPattern = Pattern.compile("v(?: ([\\d\\.+-]+))+");
        uvwPattern = Pattern.compile("vt(?: ([\\d\\.+-]+))+");
        normalPattern = Pattern.compile("vn(?: ([\\d\\.+-]+))+");
        polyPattern = Pattern.compile("f(?: ((?:\\d*)(?:/\\d*)?(?:/\\d*)?))+");
        vertMatcher = OBJParser.vertPattern.matcher("");
        uvwMatcher = OBJParser.uvwPattern.matcher("");
        normalMatcher = OBJParser.normalPattern.matcher("");
        polyMatcher = OBJParser.polyPattern.matcher("");
    }
}
