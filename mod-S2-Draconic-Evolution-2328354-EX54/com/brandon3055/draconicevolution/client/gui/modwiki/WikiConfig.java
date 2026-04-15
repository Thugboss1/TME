// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki;

import java.io.IOException;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import com.brandon3055.brandonscore.utils.Utils;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import java.io.File;

public class WikiConfig
{
    public static File configJSON;
    public static volatile int NAV_WINDOW;
    public static volatile int CONTENT_WINDOW;
    public static volatile int MENU_BAR;
    public static volatile int NAV_TEXT;
    public static volatile int TEXT_COLOUR;
    public static volatile String docLocation;
    public static boolean drawEditInfo;
    public static volatile boolean editMode;
    
    public static void initialize(final File wikiFolder) {
        WikiConfig.configJSON = new File(wikiFolder, "options.json");
        if (!WikiConfig.configJSON.exists()) {
            save();
        }
        load();
    }
    
    public static void load() {
        try {
            final JsonReader reader = new JsonReader((Reader)new FileReader(WikiConfig.configJSON));
            reader.beginObject();
            while (reader.hasNext()) {
                final String nextName;
                final String name = nextName = reader.nextName();
                switch (nextName) {
                    case "colourNavWindow": {
                        WikiConfig.NAV_WINDOW = Utils.parseHex(reader.nextString());
                        continue;
                    }
                    case "colourContentWindow": {
                        WikiConfig.CONTENT_WINDOW = Utils.parseHex(reader.nextString());
                        continue;
                    }
                    case "colourMenuBar": {
                        WikiConfig.MENU_BAR = Utils.parseHex(reader.nextString());
                        continue;
                    }
                    case "colourNavText": {
                        WikiConfig.NAV_TEXT = Utils.parseHex(reader.nextString());
                        continue;
                    }
                    case "colourText2": {
                        WikiConfig.TEXT_COLOUR = Utils.parseHex(reader.nextString());
                        continue;
                    }
                    case "editMode": {
                        WikiConfig.editMode = reader.nextBoolean();
                        continue;
                    }
                    case "editTarget": {
                        WikiConfig.docLocation = reader.nextString();
                        continue;
                    }
                    default: {
                        reader.skipValue();
                        continue;
                    }
                }
            }
            reader.endObject();
            reader.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void save() {
        try {
            final JsonWriter writer = new JsonWriter((Writer)new FileWriter(WikiConfig.configJSON));
            writer.setIndent("\t");
            writer.beginObject();
            writer.name("colourNavWindow").value(Integer.toHexString(WikiConfig.NAV_WINDOW));
            writer.name("colourContentWindow").value(Integer.toHexString(WikiConfig.CONTENT_WINDOW));
            writer.name("colourMenuBar").value(Integer.toHexString(WikiConfig.MENU_BAR));
            writer.name("colourNavText").value(Integer.toHexString(WikiConfig.NAV_TEXT));
            writer.name("colourText2").value(Integer.toHexString(WikiConfig.TEXT_COLOUR));
            writer.name("editMode").value(WikiConfig.editMode);
            writer.name("editTarget").value(WikiConfig.docLocation);
            writer.endObject();
            writer.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    static {
        WikiConfig.NAV_WINDOW = -12828863;
        WikiConfig.CONTENT_WINDOW = -12828863;
        WikiConfig.MENU_BAR = -12828863;
        WikiConfig.NAV_TEXT = 65535;
        WikiConfig.TEXT_COLOUR = 9211020;
        WikiConfig.docLocation = "[CONFIG]";
        WikiConfig.drawEditInfo = true;
        WikiConfig.editMode = false;
    }
}
