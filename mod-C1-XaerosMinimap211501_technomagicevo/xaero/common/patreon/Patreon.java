// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.patreon;

import java.security.PublicKey;
import java.security.Key;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.security.KeyFactory;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.client.entity.AbstractClientPlayer;
import java.io.FileReader;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.net.URLConnection;
import net.minecraft.client.Minecraft;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import xaero.common.patreon.decrypt.DecryptInputStream;
import java.io.IOException;
import java.net.URL;
import net.minecraft.util.ResourceLocation;
import java.io.File;
import javax.crypto.Cipher;
import java.util.ArrayList;
import java.util.HashMap;

public class Patreon
{
    private static HashMap<Integer, ArrayList<String>> patrons;
    private static boolean notificationDisplayed;
    private static boolean loaded;
    private static boolean showCapes;
    private static int patronPledge;
    private static String updateLocation;
    private static HashMap<String, Object> mods;
    private static ArrayList<Object> outdatedMods;
    private static Cipher cipher;
    private static int KEY_VERSION;
    private static String publicKeyString;
    private static File optionsFile;
    private static String rendersCapes;
    private static ResourceLocation cape1;
    private static ResourceLocation cape2;
    private static ResourceLocation cape3;
    private static ResourceLocation cape4;
    private static boolean pauseCapes;
    
    public static void checkPatreon() {
        synchronized (Patreon.patrons) {
            if (Patreon.loaded) {
                return;
            }
            loadSettings();
            String s = "http://data.chocolateminecraft.com/Versions_" + Patreon.KEY_VERSION + "/Patreon.txt";
            s = s.replaceAll(" ", "%20");
            try {
                final URL url = new URL(s);
                final URLConnection conn = url.openConnection();
                conn.setReadTimeout(900);
                conn.setConnectTimeout(900);
                if (conn.getContentLengthLong() > 524288L) {
                    throw new IOException("Input too long to trust!");
                }
                final BufferedReader reader = new BufferedReader(new InputStreamReader(new DecryptInputStream(conn.getInputStream(), Patreon.cipher)));
                int pledge = -1;
                String line;
                while ((line = reader.readLine()) != null && !line.equals("LAYOUTS")) {
                    if (line.startsWith("PATREON")) {
                        pledge = Integer.parseInt(line.substring(7));
                        Patreon.patrons.put(pledge, new ArrayList<String>());
                    }
                    else {
                        if (pledge == -1) {
                            continue;
                        }
                        final String[] args = line.split("\\t");
                        Patreon.patrons.get(pledge).add(args[0]);
                        if (!args[0].equalsIgnoreCase(Minecraft.func_71410_x().func_110432_I().func_148256_e().getName())) {
                            continue;
                        }
                        Patreon.patronPledge = pledge;
                    }
                }
                Patreon.updateLocation = reader.readLine();
                while ((line = reader.readLine()) != null) {
                    final String[] args = line.split("\\t");
                    Patreon.mods.put(args[0], new PatreonMod(args[0], args[1], args[2], args[3]));
                }
                reader.close();
            }
            catch (final Throwable e) {
                e.printStackTrace();
                Patreon.patrons.clear();
                Patreon.mods.clear();
            }
            finally {
                Patreon.loaded = true;
            }
        }
    }
    
    public static void addOutdatedMod(final Object mod) {
        synchronized (getOutdatedMods()) {
            getOutdatedMods().add(mod);
        }
    }
    
    public static int getPatronPledge(final String name) {
        final Integer[] keys = Patreon.patrons.keySet().toArray(new Integer[0]);
        for (int i = 0; i < keys.length; ++i) {
            if (Patreon.patrons.get(keys[i]).contains(name)) {
                return keys[i];
            }
        }
        return -1;
    }
    
    public static void saveSettings() {
        try {
            final PrintWriter writer = new PrintWriter(new FileWriter(Patreon.optionsFile));
            writer.println("showCapes:" + isShowCapes());
            writer.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void loadSettings() {
        try {
            if (!Patreon.optionsFile.exists()) {
                saveSettings();
                return;
            }
            final BufferedReader reader = new BufferedReader(new FileReader(Patreon.optionsFile));
            String line;
            while ((line = reader.readLine()) != null) {
                final String[] args = line.split(":");
                if (args[0].equalsIgnoreCase("showCapes")) {
                    setShowCapes(args[1].equals("true"));
                }
            }
            reader.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static ResourceLocation getPlayerCape(final String modID, final AbstractClientPlayer playerEntity) {
        if (Patreon.pauseCapes || !Patreon.showCapes || !modID.equals(Patreon.rendersCapes)) {
            return null;
        }
        ResourceLocation cape = null;
        final int pledge = getPatronPledge(playerEntity.func_70005_c_());
        if (pledge == 2) {
            cape = Patreon.cape1;
        }
        else if (pledge == 5) {
            cape = Patreon.cape2;
        }
        else if (pledge == 10) {
            cape = Patreon.cape3;
        }
        else if (pledge == 50) {
            cape = Patreon.cape4;
        }
        if (cape == null) {
            return null;
        }
        Patreon.pauseCapes = true;
        final ResourceLocation realCape = playerEntity.func_110303_q();
        final boolean realIsWearing = playerEntity.func_175148_a(EnumPlayerModelParts.CAPE);
        Patreon.pauseCapes = false;
        if (realCape != null && realIsWearing) {
            return realCape;
        }
        return cape;
    }
    
    public static Boolean isWearingCape(final String modID, final AbstractClientPlayer playerEntity) {
        if (Patreon.pauseCapes || !Patreon.showCapes || !modID.equals(Patreon.rendersCapes)) {
            return null;
        }
        Patreon.pauseCapes = true;
        final ResourceLocation realCape = playerEntity.func_110303_q();
        final boolean realIsWearing = playerEntity.func_175148_a(EnumPlayerModelParts.CAPE);
        Patreon.pauseCapes = false;
        if (realIsWearing || realCape == null) {
            return realIsWearing;
        }
        final int pledge = getPatronPledge(playerEntity.func_70005_c_());
        return pledge >= 2;
    }
    
    public static ArrayList<Object> getOutdatedMods() {
        return Patreon.outdatedMods;
    }
    
    public static boolean needsNotification() {
        return !isNotificationDisplayed() && !Patreon.outdatedMods.isEmpty();
    }
    
    public static int getPatronPledge() {
        return Patreon.patronPledge;
    }
    
    public static void setPatronPledge(final int patronPledge) {
        Patreon.patronPledge = patronPledge;
    }
    
    public static String getPublicKeyString() {
        return Patreon.publicKeyString;
    }
    
    public static boolean isNotificationDisplayed() {
        return Patreon.notificationDisplayed;
    }
    
    public static void setNotificationDisplayed(final boolean notificationDisplayed) {
        Patreon.notificationDisplayed = notificationDisplayed;
    }
    
    public static HashMap<String, Object> getMods() {
        return Patreon.mods;
    }
    
    public static String getUpdateLocation() {
        return Patreon.updateLocation;
    }
    
    public static boolean isShowCapes() {
        return Patreon.showCapes;
    }
    
    public static void setShowCapes(final boolean showCapes) {
        Patreon.showCapes = showCapes;
    }
    
    public static int getKEY_VERSION() {
        return Patreon.KEY_VERSION;
    }
    
    public static String getRendersCapes() {
        return Patreon.rendersCapes;
    }
    
    public static void setRendersCapes(final String rendersCapes) {
        Patreon.rendersCapes = rendersCapes;
    }
    
    static {
        Patreon.patrons = new HashMap<Integer, ArrayList<String>>();
        Patreon.loaded = false;
        Patreon.showCapes = true;
        Patreon.patronPledge = -1;
        Patreon.mods = new HashMap<String, Object>();
        Patreon.outdatedMods = new ArrayList<Object>();
        Patreon.cipher = null;
        Patreon.KEY_VERSION = 2;
        Patreon.publicKeyString = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAqg2aSbG53XaP+1b8kcP2x3hukI5WRWI6W+SzrLCIpAErFZGzzhkPuIPEwAie1hK0i6gBuGE4H47pF7dfaL8w53NzxSqVLzRbgzIcCf0VIhW4PfAmyBFsTQcrGJZESSWCxyj6aG5ERSqEualXycum6/v2d9Ux5tXTElnJDttEr/cBB37dJBisjJjlzQeVtnS7VMD2/WVGSVsI5MRzEZT4WEW6b81DaJT9Hoy0nJIEIYEAxPYRNwOhEJahfFiOXcx0YWYGqeuuyKpBeKkkGc7VnTaQNaZtoUJPo7a2Dp/XRhJ/vCzixbymMnaPT+OVlnGGfXxM5z9nb8pp9hQfoGidsQIDAQAB";
        try {
            Patreon.cipher = Cipher.getInstance("RSA");
            final KeyFactory factory = KeyFactory.getInstance("RSA");
            final byte[] byteKey = Base64.getDecoder().decode(getPublicKeyString().getBytes());
            final X509EncodedKeySpec X509publicKey = new X509EncodedKeySpec(byteKey);
            final PublicKey publicKey = factory.generatePublic(X509publicKey);
            Patreon.cipher.init(2, publicKey);
        }
        catch (final Exception e) {
            Patreon.cipher = null;
            e.printStackTrace();
        }
        Patreon.optionsFile = new File("./config/xaeropatreon.txt");
        Patreon.rendersCapes = null;
        Patreon.cape1 = new ResourceLocation("xaeropatreon", "capes/cape1.png");
        Patreon.cape2 = new ResourceLocation("xaeropatreon", "capes/cape2.png");
        Patreon.cape3 = new ResourceLocation("xaeropatreon", "capes/cape3.png");
        Patreon.cape4 = new ResourceLocation("xaeropatreon", "capes/cape4.png");
        Patreon.pauseCapes = false;
    }
}
