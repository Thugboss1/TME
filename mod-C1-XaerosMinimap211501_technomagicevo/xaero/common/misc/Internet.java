// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.misc;

import java.security.PublicKey;
import java.security.Key;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.security.KeyFactory;
import java.net.URLConnection;
import xaero.common.patreon.Patreon;
import xaero.common.settings.ModSettings;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import xaero.common.patreon.decrypt.DecryptInputStream;
import java.io.IOException;
import java.net.URL;
import xaero.common.IXaeroMinimap;
import javax.crypto.Cipher;

public class Internet
{
    public static Cipher cipher;
    
    public static void checkModVersion(final IXaeroMinimap modMain) {
        String s = modMain.getVersionsURL();
        s = s.replaceAll(" ", "%20");
        try {
            if (Internet.cipher == null) {
                throw new Exception("Cipher instance is null!");
            }
            final URL url = new URL(s);
            final URLConnection conn = url.openConnection();
            conn.setReadTimeout(900);
            conn.setConnectTimeout(900);
            if (conn.getContentLengthLong() > 524288L) {
                throw new IOException("Input too long to trust!");
            }
            final BufferedReader reader = new BufferedReader(new InputStreamReader(new DecryptInputStream(conn.getInputStream(), Internet.cipher), "UTF8"));
            String line = reader.readLine();
            if (line != null) {
                modMain.setMessage("§e§l" + line);
            }
            line = reader.readLine();
            if (line != null) {
                modMain.setNewestUpdateID(Integer.parseInt(line));
            }
            boolean versionFound = false;
            final String[] current = modMain.getVersionID().split("_");
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("data_widget") && line.length() > 11) {
                    modMain.getWidgetLoader().loadWidget(line.substring(12));
                }
                else {
                    if (!ModSettings.updateNotification || modMain.getNewestUpdateID() == ModSettings.ignoreUpdate) {
                        modMain.setOutdated(false);
                        break;
                    }
                    if (line.equals(modMain.getVersionID())) {
                        modMain.setOutdated(false);
                        break;
                    }
                    if (Patreon.getPatronPledge() < 5) {
                        continue;
                    }
                    if (versionFound) {
                        if (line.startsWith("meta;")) {
                            final String[] metadata = line.substring(5).split(";");
                            modMain.setLatestVersionMD5(metadata[0]);
                        }
                        versionFound = false;
                    }
                    if (!line.startsWith(current[0] + "_")) {
                        continue;
                    }
                    final String[] args = line.split("_");
                    if (args.length != current.length) {
                        continue;
                    }
                    boolean sameType = true;
                    if (current.length > 2) {
                        for (int i = 2; i < current.length && sameType; ++i) {
                            if (!args[i].equals(current[i])) {
                                sameType = false;
                            }
                        }
                    }
                    if (!sameType) {
                        continue;
                    }
                    modMain.setLatestVersion(args[1]);
                    versionFound = true;
                }
            }
            reader.close();
        }
        catch (final Throwable e) {
            e.printStackTrace();
            modMain.setOutdated(false);
        }
    }
    
    static {
        Internet.cipher = null;
        try {
            Internet.cipher = Cipher.getInstance("RSA");
            final KeyFactory factory = KeyFactory.getInstance("RSA");
            final byte[] byteKey = Base64.getDecoder().decode(Patreon.getPublicKeyString().getBytes());
            final X509EncodedKeySpec X509publicKey = new X509EncodedKeySpec(byteKey);
            final PublicKey publicKey = factory.generatePublic(X509publicKey);
            Internet.cipher.init(2, publicKey);
        }
        catch (final Exception e) {
            Internet.cipher = null;
            e.printStackTrace();
        }
    }
}
