// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import javax.annotation.Nullable;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.IOException;
import de.teamlapen.vampirism.VampirismMod;
import java.net.ConnectException;
import com.google.common.io.ByteStreams;
import java.net.URL;
import java.util.Arrays;
import java.util.Random;

public class SupporterManager
{
    private static final String TAG = "SupporterManager";
    private static SupporterManager instance;
    private Supporter[][] supporters;
    
    public static SupporterManager getInstance() {
        return SupporterManager.instance;
    }
    
    private SupporterManager() {
        this.supporters = new Supporter[2][0];
    }
    
    public Supporter getRandomHunter(final Random rnd) {
        if (this.supporters[1].length > 0) {
            return this.supporters[1][rnd.nextInt(this.supporters[1].length)];
        }
        return new Supporter((String)null, (String)null, 0);
    }
    
    public Supporter getRandomVampire(final Random rnd) {
        if (this.supporters[0].length > 0) {
            return this.supporters[0][rnd.nextInt(this.supporters[0].length)];
        }
        return new Supporter((String)null, (String)null, 0);
    }
    
    public void initAsync() {
        final Thread thread = new Thread("vampirism:SupporterManager") {
            @Override
            public void run() {
                SupporterManager.this.init();
            }
        };
        thread.setDaemon(true);
        thread.start();
    }
    
    private String getDebugString() {
        return "Vampires: " + Arrays.toString(this.supporters[0]) + " Hunters: " + Arrays.toString(this.supporters[1]);
    }
    
    private void init() {
        Supporter[][] supporters = null;
        InputStream inputStream = null;
        try {
            inputStream = new URL("hhttp://maxanier.de/projects/vampirism/supporters.json").openStream();
            final String data = new String(ByteStreams.toByteArray(inputStream));
            inputStream.close();
            supporters = this.retrieveSupporter(data);
        }
        catch (final IOException e) {
            if (e instanceof ConnectException) {
                VampirismMod.log.e("SupporterManager", "Failed to connect to supporter url %s", "hhttp://maxanier.de/projects/vampirism/supporters.json");
            }
            else {
                VampirismMod.log.e("SupporterManager", e, "Failed to retrieve supporters from url", new Object[0]);
            }
        }
        Label_0149: {
            if (supporters != null) {
                if (!VampirismMod.inDev) {
                    break Label_0149;
                }
            }
            try {
                inputStream = VampirismMod.class.getResourceAsStream("/supporters.json");
                final String data = new String(ByteStreams.toByteArray(inputStream));
                inputStream.close();
                supporters = this.retrieveSupporter(data);
            }
            catch (final IOException e) {
                VampirismMod.log.e("SupporterManager", e, "Failed to retrieve supporters from resources", new Object[0]);
            }
        }
        if (supporters != null) {
            this.supporters = supporters;
            VampirismMod.log.d("SupporterManager", "Supporters %s", this.getDebugString());
        }
    }
    
    private Supporter parseSupporter(final JsonObject object) {
        String name = null;
        String texture = null;
        int type = 0;
        if (object.has("name")) {
            name = object.get("name").getAsString();
        }
        if (object.has("texture")) {
            texture = object.get("texture").getAsString();
        }
        if (object.has("type")) {
            type = object.get("type").getAsInt();
        }
        return new Supporter(name, texture, type);
    }
    
    @Nullable
    private Supporter[][] retrieveSupporter(final String data) {
        try {
            final Supporter[][] supporters = new Supporter[2][];
            final JsonElement main = new JsonParser().parse(data);
            final JsonArray vampires = main.getAsJsonObject().getAsJsonArray("vampires");
            supporters[0] = new Supporter[vampires.size()];
            for (int i = 0; i < supporters[0].length; ++i) {
                supporters[0][i] = this.parseSupporter(vampires.get(i).getAsJsonObject());
            }
            final JsonArray hunters = main.getAsJsonObject().getAsJsonArray("hunters");
            supporters[1] = new Supporter[hunters.size()];
            for (int j = 0; j < supporters[1].length; ++j) {
                supporters[1][j] = this.parseSupporter(hunters.get(j).getAsJsonObject());
            }
            return supporters;
        }
        catch (final JsonSyntaxException e) {
            VampirismMod.log.e("SupporterManager", (Throwable)e, "Failed to parse supporter list", new Object[0]);
            return null;
        }
    }
    
    static {
        SupporterManager.instance = new SupporterManager();
    }
    
    public class Supporter
    {
        @Nullable
        public final String textureName;
        @Nullable
        public final String senderName;
        public final int typeId;
        
        private Supporter(@Nullable final String senderName, final String textureName, final int typeId) {
            this.typeId = typeId;
            if (senderName != null && senderName.equals("null")) {
                this.senderName = null;
            }
            else {
                this.senderName = senderName;
            }
            this.textureName = textureName;
        }
        
        @Override
        public String toString() {
            return "[" + this.textureName + " as '" + this.senderName + "' (" + this.typeId + ")]";
        }
    }
}
