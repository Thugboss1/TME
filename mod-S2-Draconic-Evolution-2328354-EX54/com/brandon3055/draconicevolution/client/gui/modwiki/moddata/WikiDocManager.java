// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.LinkedHashMap;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import java.io.FileNotFoundException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.Transformer;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.TransformerFactory;
import org.w3c.dom.Node;
import java.io.IOException;
import java.io.FilenameFilter;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import java.io.OutputStream;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.commons.io.IOUtils;
import java.io.FileOutputStream;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.handlers.FileHandler;
import org.w3c.dom.Document;
import java.util.List;
import java.util.Map;
import java.io.File;
import net.minecraft.util.ResourceLocation;

public class WikiDocManager
{
    public static final ResourceLocation piDoc;
    public static final String ATTRIB_DOC_REV = "docRevision";
    public static final String ATTRIB_MODID = "modid";
    public static final String ATTRIB_MOD_NAME = "modName";
    public static final String ATTRIB_LANG = "lang";
    public static final String ATTRIB_BRANCH_NAME = "name";
    public static final String ATTRIB_BRANCH_ID = "branchId";
    public static final String ATTRIB_BRANCH_CATEGORY = "category";
    public static final String ATTRIB_ICON_TYPE = "iconType";
    public static final String ATTRIB_ICON = "icon";
    public static final String ATTRIB_TYPE = "type";
    public static final String ICON_TYPE_OFF = "off";
    public static final String ICON_TYPE_STACK = "stack";
    public static final String ELEMENT_MOD = "mod";
    public static final String ELEMENT_ENTRY = "entry";
    public static final String ELEMENT_CONTENT = "content";
    public static File wikiFolder;
    public static File modDocsFolder;
    public static Map<String, ModDocContainer> modDocMap;
    public static List<String> loadedCategories;
    public static Map<Document, File> documentToFileMap;
    public static ModDocContainer projectIntelContainer;
    
    public static void clearCategories() {
        WikiDocManager.loadedCategories.clear();
        WikiDocManager.loadedCategories.add("wiki.cat.item");
        WikiDocManager.loadedCategories.add("wiki.cat.block");
        WikiDocManager.loadedCategories.add("wiki.cat.mob");
        WikiDocManager.loadedCategories.add("wiki.cat.worldGen");
        WikiDocManager.loadedCategories.add("wiki.cat.dimension");
    }
    
    public static void initialize() {
        (WikiDocManager.wikiFolder = new File(FileHandler.brandon3055Folder, "ProjectIntelligence")).mkdirs();
        initFiles();
        loadDocsFromDisk();
        WikiDownloadManager.downloadManifest();
    }
    
    public static void initFiles() {
        try {
            final IResource piResource = Minecraft.func_71410_x().func_110442_L().func_110536_a(WikiDocManager.piDoc);
            final File piXML = new File(WikiDocManager.wikiFolder, "projectintelligence.xml");
            final InputStream is = piResource.func_110527_b();
            final OutputStream os = new FileOutputStream(piXML);
            IOUtils.copy(is, os);
            is.close();
            os.close();
            final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            final DocumentBuilder builder = docFactory.newDocumentBuilder();
            final Document document = builder.parse(piXML);
            final Element mod = document.getDocumentElement();
            final String modid = mod.getAttribute("modid");
            final String lang = mod.getAttribute("lang");
            WikiDocManager.projectIntelContainer = new ModDocContainer(modid, mod, lang);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        WikiConfig.initialize(WikiDocManager.wikiFolder);
        if (!WikiConfig.docLocation.equals("[CONFIG]")) {
            WikiDocManager.modDocsFolder = new File(WikiConfig.docLocation);
            if (WikiDocManager.modDocsFolder.isDirectory() || WikiDocManager.modDocsFolder.mkdirs()) {
                return;
            }
            LogHelper.error("Specified docs folder [%s] does not exist and could not be created. Using config folder instead.", WikiDocManager.modDocsFolder.isDirectory());
        }
        (WikiDocManager.modDocsFolder = new File(WikiDocManager.wikiFolder, "ModDocs")).mkdirs();
    }
    
    public static void loadDocsFromDisk() {
        WikiDocManager.modDocMap.clear();
        WikiDocManager.documentToFileMap.clear();
        clearCategories();
        final File[] modFolders = WikiDocManager.modDocsFolder.listFiles();
        if (modFolders == null || modFolders.length == 0) {
            LogHelper.error((Object)"Did not find any mod docs in the selected docs folder.");
            return;
        }
        for (final File modFolder : modFolders) {
            if (!modFolder.isDirectory()) {
                if (!modFolder.getName().equals("manifest.json")) {
                    LogHelper.warn((Object)("Found unknown file in Mod Doc folder. " + modFolder));
                }
            }
            else {
                LogHelper.dev((Object)("Checking for mod documentation in " + modFolder));
                final File[] files = modFolder.listFiles(new FilenameFilter() {
                    @Override
                    public boolean accept(final File dir, final String name) {
                        return name != null && name.endsWith(".xml");
                    }
                });
                if (files == null || files.length == 0) {
                    LogHelper.warn((Object)("Found empty mod doc folder " + modFolder));
                }
                else {
                    for (final File xml : files) {
                        try {
                            final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
                            final DocumentBuilder builder = docFactory.newDocumentBuilder();
                            final Document document = builder.parse(xml);
                            final Element mod = document.getDocumentElement();
                            final String modid = mod.getAttribute("modid");
                            final String lang = mod.getAttribute("lang");
                            addModDoc(modid, lang, mod);
                            WikiDocManager.documentToFileMap.put(document, xml);
                        }
                        catch (final Exception e) {
                            LogHelper.error((Object)("Encountered a problem while loading mod documentation file " + xml));
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }
    
    public static void addModDoc(final String modid, final String lang, final Element modElement) {
        if (!WikiDocManager.modDocMap.containsKey(modid)) {
            WikiDocManager.modDocMap.put(modid, new ModDocContainer(modid, modElement, lang));
        }
        else {
            WikiDocManager.modDocMap.get(modid).addModDocForLang(lang, modElement);
        }
    }
    
    public static void createNewModEntry(final String modid, final String modName, final String lang) throws Exception {
        final File modFolder = new File(WikiDocManager.modDocsFolder, modName);
        modFolder.mkdir();
        final String modFileName = modid + "-" + lang + ".xml";
        final File modXML = new File(modFolder, modFileName);
        if (modXML.exists()) {
            throw new IOException("Mod file already exists. [" + modXML + "]\n If this file is invalid or broken please delete it manually before continuing ");
        }
        if (!modXML.createNewFile()) {
            throw new IOException("An unknown error prevented the mod XML from being created [" + modXML + "]");
        }
        final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        final DocumentBuilder builder = docFactory.newDocumentBuilder();
        final Document document = builder.newDocument();
        final Element modElement = document.createElement("mod");
        document.appendChild(modElement);
        modElement.setAttribute("modid", modid);
        modElement.setAttribute("modName", modName);
        modElement.setAttribute("lang", lang);
        modElement.setAttribute("docRevision", "0");
        writeXMLToFile(document, modXML);
        addModDoc(modid, lang, modElement);
        reload(false, true, true);
    }
    
    public static void writeXMLToFile(final Document document, final File modFile) throws TransformerException, FileNotFoundException {
        final TransformerFactory tFactory = TransformerFactory.newInstance();
        final Transformer transformer = tFactory.newTransformer();
        transformer.setOutputProperty("indent", "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        final DOMSource source = new DOMSource(document);
        final StreamResult result = new StreamResult(new FileOutputStream(modFile));
        transformer.transform(source, result);
        WikiDocManager.documentToFileMap.put(document, modFile);
    }
    
    public static void saveChanges(final Document document) throws TransformerException, FileNotFoundException {
        final File xml = WikiDocManager.documentToFileMap.get(document);
        if (xml == null) {
            throw new FileNotFoundException("The file for this doc was not found in the cache...");
        }
        writeXMLToFile(document, xml);
    }
    
    public static void reload(final boolean fromDisk, final boolean reloadTree, final boolean reloadGui) {
        if (fromDisk) {
            loadDocsFromDisk();
        }
        if (GuiModWiki.activeInstance == null) {
            return;
        }
        if (reloadTree && GuiModWiki.activeInstance.wikiDataTree != null) {
            GuiModWiki.activeInstance.wikiDataTree.reloadData();
        }
        if (reloadGui && GuiModWiki.activeInstance.wikiList != null) {
            GuiModWiki.activeInstance.wikiList.reloadList();
        }
    }
    
    static {
        piDoc = new ResourceLocation(DraconicEvolution.MOD_PREFIX + "projectintelligence.xml");
        WikiDocManager.modDocMap = new LinkedHashMap<String, ModDocContainer>();
        WikiDocManager.loadedCategories = new LinkedList<String>();
        WikiDocManager.documentToFileMap = new HashMap<Document, File>();
    }
}
