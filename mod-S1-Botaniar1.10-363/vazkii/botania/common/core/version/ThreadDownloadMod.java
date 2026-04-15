// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.version;

import java.awt.Desktop;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import java.io.FileOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.resources.I18n;
import java.io.InputStream;

public class ThreadDownloadMod extends Thread
{
    private final String fileName;
    private byte[] buffer;
    private int bytesJustDownloaded;
    private InputStream webReader;
    
    public ThreadDownloadMod(final String fileName) {
        this.buffer = new byte[10240];
        this.setName("Botania Download File Thread");
        this.fileName = fileName;
        this.setDaemon(true);
        this.start();
    }
    
    @Override
    public void run() {
        try {
            final ITextComponent component = ITextComponent.Serializer.func_150699_a(I18n.func_135052_a("botania.versioning.startingDownload", new Object[] { this.fileName }));
            if (Minecraft.func_71410_x().field_71439_g != null) {
                Minecraft.func_71410_x().field_71439_g.func_145747_a(component);
            }
            VersionChecker.startedDownload = true;
            final String base = "https://botaniamod.net/";
            final String file = this.fileName.replaceAll(" ", "%20");
            URL url = new URL(base + "dl.php?file=" + file);
            try {
                url.openStream().close();
            }
            catch (final IOException ex) {}
            url = new URL(base + "files/" + file);
            this.webReader = url.openStream();
            final File dir = new File(".", "mods");
            final File f = new File(dir, this.fileName + ".dl");
            f.createNewFile();
            final FileOutputStream outputStream = new FileOutputStream(f.getAbsolutePath());
            while (true) {
                final int read = this.webReader.read(this.buffer);
                this.bytesJustDownloaded = read;
                if (read <= 0) {
                    break;
                }
                outputStream.write(this.buffer, 0, this.bytesJustDownloaded);
                this.buffer = new byte[10240];
            }
            outputStream.close();
            this.webReader.close();
            final File f2 = new File(dir, this.fileName);
            if (!f2.exists()) {
                f.renameTo(f2);
            }
            if (Minecraft.func_71410_x().field_71439_g != null) {
                Minecraft.func_71410_x().field_71439_g.func_145747_a(new TextComponentTranslation("botania.versioning.doneDownloading", new Object[] { this.fileName }).func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
            }
            Desktop.getDesktop().open(dir);
            VersionChecker.downloadedFile = true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            this.sendError();
        }
    }
    
    private void sendError() {
        if (Minecraft.func_71410_x().field_71439_g != null) {
            Minecraft.func_71410_x().field_71439_g.func_145747_a(new TextComponentTranslation("botania.versioning.error", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
        }
    }
}
