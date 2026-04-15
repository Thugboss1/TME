// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.config;

import java.io.PrintWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

@Deprecated
public abstract class ConfigTagParent
{
    private TreeMap<String, ConfigTag> childtags;
    public String comment;
    public int sortMode;
    public int newlinemode;
    
    public ConfigTagParent() {
        this.childtags = new TreeMap<String, ConfigTag>();
        this.sortMode = 0;
        this.newlinemode = 1;
    }
    
    public abstract void saveConfig();
    
    public abstract String getNameQualifier();
    
    public ConfigTagParent setComment(final String comment) {
        this.comment = comment;
        this.saveConfig();
        return this;
    }
    
    public ConfigTagParent setSortMode(final int mode) {
        this.sortMode = mode;
        this.saveConfig();
        return this;
    }
    
    public ConfigTagParent setNewLineMode(final int mode) {
        this.newlinemode = mode;
        for (final Map.Entry<String, ConfigTag> entry : this.childtags.entrySet()) {
            final ConfigTag tag = entry.getValue();
            if (this.newlinemode == 0) {
                tag.newline = false;
            }
            else if (this.newlinemode == 1) {
                tag.newline = tag.brace;
            }
            else {
                if (this.newlinemode != 2) {
                    continue;
                }
                tag.newline = true;
            }
        }
        this.saveConfig();
        return this;
    }
    
    public Map<String, ConfigTag> childTagMap() {
        return this.childtags;
    }
    
    public boolean hasChildTags() {
        return !this.childtags.isEmpty();
    }
    
    public boolean containsTag(final String tagname) {
        return this.getTag(tagname, false) != null;
    }
    
    public ConfigTag getNewTag(final String tagname) {
        return new ConfigTag(this, tagname);
    }
    
    public ConfigTag getTag(final String tagname, final boolean create) {
        final int dotpos = tagname.indexOf(".");
        final String basetagname = (dotpos == -1) ? tagname : tagname.substring(0, dotpos);
        ConfigTag basetag = this.childtags.get(basetagname);
        if (basetag == null) {
            if (!create) {
                return null;
            }
            basetag = this.getNewTag(basetagname);
            this.saveConfig();
        }
        if (dotpos == -1) {
            return basetag;
        }
        return basetag.getTag(tagname.substring(dotpos + 1), create);
    }
    
    public ConfigTag getTag(final String tagname) {
        return this.getTag(tagname, true);
    }
    
    public boolean removeTag(final String tagname) {
        final ConfigTag tag = this.getTag(tagname, false);
        if (tag == null) {
            return false;
        }
        final int dotpos = tagname.lastIndexOf(".");
        final String lastpart = (dotpos == -1) ? tagname : tagname.substring(dotpos + 1, tagname.length());
        if (tag.parent != null) {
            final boolean ret = tag.parent.childtags.remove(lastpart) != null;
            if (ret) {
                this.saveConfig();
            }
            return ret;
        }
        return false;
    }
    
    public void addChild(final ConfigTag tag) {
        this.childtags.put(tag.name, tag);
    }
    
    public <T extends ConfigTag> ArrayList<T> getSortedTagList() {
        final ArrayList<T> taglist = new ArrayList<T>(this.childtags.size());
        for (final Map.Entry<String, ConfigTag> tag : this.childtags.entrySet()) {
            taglist.add((T)tag.getValue());
        }
        taglist.sort(new TagOrderComparator(this.sortMode));
        return taglist;
    }
    
    public void loadChildren(final BufferedReader reader) {
        String comment = "";
        String bracequalifier = "";
        try {
            while (true) {
                final String line = ConfigFile.readLine(reader);
                if (line == null) {
                    break;
                }
                if (line.startsWith("#")) {
                    if (comment.equals("")) {
                        comment = line.substring(1);
                    }
                    else {
                        comment = comment + "\n" + line.substring(1);
                    }
                }
                else if (line.contains("=")) {
                    final String qualifiedname = line.substring(0, line.indexOf("="));
                    this.getTag(qualifiedname).onLoaded().setComment(comment).setValue(line.substring(line.indexOf("=") + 1));
                    comment = "";
                    bracequalifier = qualifiedname;
                }
                else if (line.equals("{")) {
                    this.getTag(bracequalifier).setComment(comment).useBraces().loadChildren(reader);
                    comment = "";
                    bracequalifier = "";
                }
                else {
                    if (line.equals("}")) {
                        break;
                    }
                    bracequalifier = line;
                }
            }
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void saveTagTree(final PrintWriter writer, final int tabs, final String bracequalifier) {
        boolean first = true;
        for (final ConfigTag tag : this.getSortedTagList()) {
            tag.save(writer, tabs, bracequalifier, first);
            first = false;
        }
    }
    
    public void writeComment(final PrintWriter writer, final int tabs) {
        if (this.comment != null && !this.comment.equals("")) {
            final String[] split;
            final String[] comments = split = this.comment.split("\n");
            for (final String comment1 : split) {
                ConfigFile.writeLine(writer, "#" + comment1, tabs);
            }
        }
    }
    
    public static class TagOrderComparator implements Comparator<ConfigTag>
    {
        int sortMode;
        
        public TagOrderComparator(final int sortMode) {
            this.sortMode = sortMode;
        }
        
        @Override
        public int compare(final ConfigTag o1, final ConfigTag o2) {
            if (o1.position != o2.position) {
                return this.compareInt(o1.position, o2.position);
            }
            if (o1.brace != o2.brace) {
                return o1.brace ? 1 : -1;
            }
            switch (this.sortMode) {
                case 1: {
                    if (o1.value.equals(o2.value)) {
                        return 0;
                    }
                    if (o1.value == null) {
                        return 1;
                    }
                    if (o2.value == null) {
                        return -1;
                    }
                    return o1.value.compareTo(o2.value);
                }
                default: {
                    return o1.name.compareTo(o2.name);
                }
            }
        }
        
        private int compareInt(final int a, final int b) {
            return (a == b) ? 0 : ((a < b) ? -1 : 1);
        }
    }
}
