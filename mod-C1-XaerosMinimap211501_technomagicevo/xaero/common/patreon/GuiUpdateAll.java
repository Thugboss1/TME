// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.patreon;

import java.nio.file.Path;
import java.util.ArrayList;
import org.apache.commons.codec.binary.Hex;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.security.DigestInputStream;
import java.io.BufferedInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.io.InputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.net.URISyntaxException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiYesNoCallback;
import java.util.List;
import net.minecraft.client.gui.GuiYesNo;

public class GuiUpdateAll extends GuiYesNo
{
    public GuiUpdateAll() {
        super((GuiYesNoCallback)null, "These mods are out-of-date: " + modListToNames(Patreon.getOutdatedMods()), (Patreon.getPatronPledge() >= 5) ? "Would you like to automatically update them?" : "Would you like to update them (open the mod pages)?", 0);
        Patreon.setNotificationDisplayed(true);
    }
    
    private static String modListToNames(final List<Object> list) {
        final StringBuilder builder = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            if (i != 0) {
                builder.append(", ");
            }
            builder.append(list.get(i).modName);
        }
        return builder.toString();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (Patreon.getPatronPledge() >= 5) {
            this.field_146292_n.add(new GuiButton(201, this.field_146294_l / 2 - 100, this.field_146295_m / 6 + 120, "Changelogs"));
        }
        this.field_146292_n.add(new GuiButton(202, this.field_146294_l / 2 - 100, this.field_146295_m / 6 + 144, "Don't show again for these updates"));
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        switch (button.field_146127_k) {
            case 0: {
                boolean shouldExit = false;
                if (Patreon.getPatronPledge() >= 5) {
                    for (final GuiButton b : this.field_146292_n) {
                        b.field_146124_l = false;
                    }
                    shouldExit = this.autoUpdate();
                }
                else {
                    shouldExit = true;
                    for (int i = 0; i < Patreon.getOutdatedMods().size(); ++i) {
                        final PatreonMod m = Patreon.getOutdatedMods().get(i);
                        try {
                            final Desktop d = Desktop.getDesktop();
                            d.browse(new URI(m.changelogLink));
                            if (m.modJar != null) {
                                d.open(m.modJar.getParentFile());
                            }
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                            shouldExit = false;
                        }
                    }
                }
                if (shouldExit) {
                    Minecraft.func_71410_x().func_71400_g();
                    break;
                }
                Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
                break;
            }
            case 1: {
                this.field_146297_k.func_147108_a((GuiScreen)null);
                break;
            }
            case 201: {
                for (int i = 0; i < Patreon.getOutdatedMods().size(); ++i) {
                    final PatreonMod mod = Patreon.getOutdatedMods().get(i);
                    try {
                        final Desktop d = Desktop.getDesktop();
                        d.browse(new URI(mod.changelogLink));
                    }
                    catch (final URISyntaxException e2) {
                        e2.printStackTrace();
                    }
                }
                break;
            }
            case 202: {
                for (int i = 0; i < Patreon.getOutdatedMods().size(); ++i) {
                    final PatreonMod mod = Patreon.getOutdatedMods().get(i);
                    if (mod.onVersionIgnore != null) {
                        mod.onVersionIgnore.run();
                    }
                }
                this.field_146297_k.func_147108_a((GuiScreen)null);
                break;
            }
        }
    }
    
    private static void download(final BufferedOutputStream output, final InputStream input, final boolean closeInput) throws IOException {
        final byte[] buffer = new byte[256];
        while (true) {
            final int read = input.read(buffer, 0, buffer.length);
            if (read < 0) {
                break;
            }
            output.write(buffer, 0, read);
        }
        output.flush();
        if (closeInput) {
            input.close();
        }
        output.close();
    }
    
    public boolean autoUpdate() {
        try {
            MessageDigest digestMD5;
            try {
                digestMD5 = MessageDigest.getInstance("MD5");
            }
            catch (final NoSuchAlgorithmException e1) {
                System.out.println("No algorithm for MD5.");
                return false;
            }
            final PatreonMod autoupdater = Patreon.getMods().get("autoupdater30");
            final String jarLink = autoupdater.changelogLink;
            final String jarMD5 = autoupdater.latestVersionLayout;
            final URL url = new URL(jarLink);
            final HttpURLConnection conn = (HttpURLConnection)url.openConnection();
            conn.setReadTimeout(900);
            conn.setConnectTimeout(900);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 5.1) AppleWebKit/535.11 (KHTML, like Gecko) Chrome/17.0.963.56 Safari/535.11");
            if (conn.getContentLengthLong() > 2097152L) {
                throw new IOException("Input too long to trust!");
            }
            InputStream input = conn.getInputStream();
            input = new BufferedInputStream(input);
            final DigestInputStream digestInput = new DigestInputStream(input, digestMD5);
            final BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(new File("./xaero_autoupdater.jar")));
            download(output, digestInput, true);
            final byte[] digest = digestMD5.digest();
            final String fileMD5 = Hex.encodeHexString(digest);
            if (!jarMD5.equals(fileMD5)) {
                System.out.println("Invalid autoupdater MD5: " + fileMD5);
                return false;
            }
            final ArrayList<String> command = new ArrayList<String>();
            final Path javaPath = new File(System.getProperty("java.home")).toPath().resolve("bin").resolve("java");
            command.add(javaPath.toString());
            command.add("-jar");
            command.add("./xaero_autoupdater.jar");
            command.add("6");
            command.add(Patreon.getUpdateLocation());
            for (int i = 0; i < Patreon.getOutdatedMods().size(); ++i) {
                final PatreonMod m = Patreon.getOutdatedMods().get(i);
                if (m.modJar != null) {
                    try {
                        command.add(m.modJar.getCanonicalPath());
                    }
                    catch (final Exception e2) {
                        command.add(m.modJar.getPath());
                    }
                    command.add(m.latestVersionLayout);
                    command.add(m.currentVersion.split("_")[1]);
                    command.add(m.latestVersion);
                    command.add(m.currentVersion.split("_")[0]);
                    command.add((m.md5 == null) ? "null" : m.md5);
                }
            }
            System.out.println(String.join(", ", command));
            Runtime.getRuntime().exec(command.toArray(new String[0]));
        }
        catch (final IOException e3) {
            e3.printStackTrace();
            return false;
        }
        return true;
    }
}
