// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata;

import org.xml.sax.SAXException;
import java.io.IOException;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import com.brandon3055.draconicevolution.utils.LogHelper;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

@Deprecated
public class ModContentList
{
    public String lang;
    public int docRevision;
    public String modid;
    public String modName;
    public List<ContributorEntry> contributors;
    public List<ModContentPage> modDataEntries;
    
    public ModContentList(final String modid) {
        this.contributors = new LinkedList<ContributorEntry>();
        this.modDataEntries = new LinkedList<ModContentPage>();
        this.modid = modid;
    }
    
    public void loadFromXML(final File xmlFile) throws ParserConfigurationException, IOException, SAXException {
        this.contributors.clear();
        this.modDataEntries.clear();
        final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        final DocumentBuilder builder = docFactory.newDocumentBuilder();
        final Element mod = builder.parse(xmlFile).getDocumentElement();
        this.modid = mod.getAttribute("modid");
        this.modName = mod.getAttribute("modName");
        this.lang = mod.getAttribute("lang");
        try {
            this.docRevision = Integer.parseInt(mod.getAttribute("docRevision"));
        }
        catch (final NumberFormatException e) {
            e.printStackTrace();
            this.docRevision = 0;
        }
        final NodeList nodeList = mod.getElementsByTagName("contributor");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            final Node node = nodeList.item(i);
            final NamedNodeMap map = node.getAttributes();
            final Node name = map.getNamedItem("name");
            if (name != null) {
                Node ign = map.getNamedItem("ign");
                if (ign == null) {
                    ign = name;
                }
                final Node role = map.getNamedItem("role");
                String roleS = "";
                if (role != null) {
                    roleS = role.getNodeValue();
                }
                final ContributorEntry contributor = new ContributorEntry(name.getNodeValue(), ign.getNodeValue(), roleS, node.getTextContent());
                this.contributors.add(contributor);
            }
        }
        final NodeList entryList = mod.getElementsByTagName("entry");
        for (int entryIndex = 0; entryIndex < entryList.getLength(); ++entryIndex) {
            final Element entry = (Element)entryList.item(entryIndex);
            final ModContentPage dataEntry = new ModContentPage();
            dataEntry.loadData(entry);
            LogHelper.dev(dataEntry);
            this.modDataEntries.add(dataEntry);
        }
    }
    
    public void writeToXML(final File xml) {
    }
}
