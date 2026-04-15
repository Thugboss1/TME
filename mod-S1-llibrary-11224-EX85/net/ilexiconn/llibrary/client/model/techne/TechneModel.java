// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.techne;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import java.util.Enumeration;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.InputStreamReader;
import com.google.gson.JsonParser;
import net.ilexiconn.llibrary.LLibrary;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import org.apache.commons.io.IOUtils;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.ArrayList;
import java.io.File;
import java.util.List;

public class TechneModel
{
    private List<TechneCube> cubes;
    private float scaleX;
    private float scaleY;
    private float scaleZ;
    private int textureWidth;
    private int textureHeight;
    private String fileName;
    
    private TechneModel(final File file) {
        this.cubes = new ArrayList<TechneCube>();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.scaleZ = 1.0f;
        this.textureWidth = 64;
        this.textureHeight = 32;
        try {
            this.fileName = file.getName();
            final ZipFile zipFile = new ZipFile(file);
            InputStream stream = null;
            final Enumeration<? extends ZipEntry> entries = zipFile.entries();
            boolean xml = false;
            while (entries.hasMoreElements()) {
                final ZipEntry entry = (ZipEntry)entries.nextElement();
                if (!entry.getName().startsWith("model.")) {
                    continue;
                }
                xml = entry.getName().endsWith("xml");
                stream = zipFile.getInputStream(entry);
                break;
            }
            if (stream == null) {
                return;
            }
            final byte[] modelXml = IOUtils.toByteArray(stream);
            zipFile.close();
            final ByteArrayInputStream is = new ByteArrayInputStream(modelXml);
            if (xml) {
                final DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
                final DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
                final Document document = documentBuilder.parse(is);
                final NodeList nodeListModel = document.getElementsByTagName("Model");
                final NodeList nodes = nodeListModel.item(0).getChildNodes();
                for (int i = 0; i < nodes.getLength(); ++i) {
                    final Node node = nodes.item(i);
                    if (node.getNodeName().equals("GlScale")) {
                        final String[] scale = node.getTextContent().split(",");
                        this.scaleX = Float.parseFloat(scale[0]);
                        this.scaleY = Float.parseFloat(scale[1]);
                        this.scaleZ = Float.parseFloat(scale[2]);
                    }
                    if (node.getNodeName().equals("TextureSize")) {
                        final String[] textureSize = node.getTextContent().split(",");
                        this.textureWidth = Integer.parseInt(textureSize[0]);
                        this.textureHeight = Integer.parseInt(textureSize[1]);
                    }
                }
                final NodeList shapes = document.getElementsByTagName("Shape");
                for (int shapeIndex = 0; shapeIndex < shapes.getLength(); ++shapeIndex) {
                    final Node shape = shapes.item(shapeIndex);
                    final NamedNodeMap shapeAttributes = shape.getAttributes();
                    if (shapeAttributes == null) {
                        throw new RuntimeException("Cube " + (shapeIndex + 1) + " has no attributes");
                    }
                    final Node name = shapeAttributes.getNamedItem("name");
                    String shapeName = null;
                    if (name != null) {
                        shapeName = name.getNodeValue();
                    }
                    if (shapeName == null) {
                        shapeName = "cube " + (shapeIndex + 1);
                    }
                    try {
                        boolean mirrored = false;
                        String[] offset = new String[3];
                        String[] position = new String[3];
                        String[] rotation = new String[3];
                        String[] size = new String[3];
                        String[] textureOffset = new String[2];
                        final NodeList shapeChildren = shape.getChildNodes();
                        for (int childIndex = 0; childIndex < shapeChildren.getLength(); ++childIndex) {
                            final Node shapeChild = shapeChildren.item(childIndex);
                            final String shapeChildName = shapeChild.getNodeName();
                            String shapeChildValue = shapeChild.getTextContent();
                            if (shapeChildValue != null) {
                                shapeChildValue = shapeChildValue.trim();
                                final String s = shapeChildName;
                                switch (s) {
                                    case "IsMirrored": {
                                        mirrored = !shapeChildValue.equals("False");
                                        break;
                                    }
                                    case "Offset": {
                                        offset = shapeChildValue.split(",");
                                        break;
                                    }
                                    case "Position": {
                                        position = shapeChildValue.split(",");
                                        break;
                                    }
                                    case "Rotation": {
                                        rotation = shapeChildValue.split(",");
                                        break;
                                    }
                                    case "Size": {
                                        size = shapeChildValue.split(",");
                                        break;
                                    }
                                    case "TextureOffset": {
                                        textureOffset = shapeChildValue.split(",");
                                        break;
                                    }
                                }
                            }
                        }
                        final TechneCube cube = TechneCube.create(shapeName);
                        cube.setTexture(Integer.parseInt(textureOffset[0]), Integer.parseInt(textureOffset[1]));
                        cube.setTextureMirrored(mirrored);
                        cube.setOffset(Float.parseFloat(offset[0]), Float.parseFloat(offset[1]), Float.parseFloat(offset[2]));
                        cube.setDimensions(Integer.parseInt(size[0]), Integer.parseInt(size[1]), Integer.parseInt(size[2]));
                        cube.setPosition(Float.parseFloat(position[0]), Float.parseFloat(position[1]) - 23.4f, Float.parseFloat(position[2]));
                        cube.setRotation(Float.parseFloat(rotation[0]), Float.parseFloat(rotation[1]), Float.parseFloat(rotation[2]));
                        this.cubes.add(cube);
                    }
                    catch (final NumberFormatException e) {
                        LLibrary.LOGGER.error("Failed to parse techne cuboid", (Throwable)e);
                    }
                }
            }
            else {
                final JsonParser jsonParser = new JsonParser();
                final JsonReader reader = new JsonReader((Reader)new InputStreamReader(is));
                reader.setLenient(true);
                final JsonElement rootElement = jsonParser.parse(reader);
                final JsonObject techne = rootElement.getAsJsonObject().getAsJsonObject("Techne");
                final JsonArray models = techne.getAsJsonArray("Models");
                for (int i = 0; i < models.size(); ++i) {
                    final JsonElement modelEntryElement = models.get(i);
                    if (modelEntryElement.isJsonObject()) {
                        final JsonObject modelEntryObject = modelEntryElement.getAsJsonObject();
                        final JsonObject modelObject = modelEntryObject.getAsJsonObject("Model");
                        final JsonObject geometry = modelObject.getAsJsonObject("Geometry");
                        final JsonArray shapes2 = geometry.getAsJsonArray("Shape");
                        for (int shape2 = 0; shape2 < shapes2.size(); ++shape2) {
                            final JsonElement shapeElement = shapes2.get(shape2);
                            if (shapeElement.isJsonObject()) {
                                final JsonObject shapeObject = shapeElement.getAsJsonObject();
                                final TechneCube cube2 = TechneCube.create(shapeObject.get("@name").getAsString());
                                cube2.setTextureMirrored(shapeObject.get("IsMirrored").getAsBoolean());
                                final String[] offsets = shapeObject.get("Offset").getAsString().split(",");
                                cube2.setOffset(Float.parseFloat(offsets[0]), Float.parseFloat(offsets[1]), Float.parseFloat(offsets[2]));
                                final String[] positions = shapeObject.get("Position").getAsString().split(",");
                                cube2.setPosition(Float.parseFloat(positions[0]), Float.parseFloat(positions[1]), Float.parseFloat(positions[2]));
                                final String[] rotations = shapeObject.get("Rotation").getAsString().split(",");
                                cube2.setRotation(Float.parseFloat(rotations[0]), Float.parseFloat(rotations[1]), Float.parseFloat(rotations[2]));
                                final String[] sizes = shapeObject.get("Size").getAsString().split(",");
                                cube2.setDimensions(Integer.parseInt(sizes[0]), Integer.parseInt(sizes[1]), Integer.parseInt(sizes[2]));
                                final String[] textureOffset2 = shapeObject.get("TextureOffset").getAsString().split(",");
                                cube2.setTexture(Integer.parseInt(textureOffset2[0]), Integer.parseInt(textureOffset2[1]));
                                this.cubes.add(cube2);
                            }
                        }
                        break;
                    }
                }
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public static TechneModel fromFile(final File file) {
        return new TechneModel(file);
    }
    
    public List<TechneCube> getCubes() {
        return this.cubes;
    }
    
    public float getScaleX() {
        return this.scaleX;
    }
    
    public float getScaleY() {
        return this.scaleY;
    }
    
    public float getScaleZ() {
        return this.scaleZ;
    }
    
    public int getTextureWidth() {
        return this.textureWidth;
    }
    
    public int getTextureHeight() {
        return this.textureHeight;
    }
    
    public String getFileName() {
        return this.fileName;
    }
}
