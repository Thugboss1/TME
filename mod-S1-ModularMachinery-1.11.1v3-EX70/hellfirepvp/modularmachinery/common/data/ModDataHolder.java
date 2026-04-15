// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.data;

import java.util.Iterator;
import java.nio.file.FileSystem;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.nio.file.Path;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.IOException;
import hellfirepvp.modularmachinery.ModularMachinery;
import java.nio.file.FileSystems;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.io.File;

public class ModDataHolder
{
    private File mainDir;
    private File machineryDir;
    private File recipeDir;
    private boolean requiresDefaultMachinery;
    
    public void setup(final File configDir) {
        this.mainDir = new File(configDir, "modularmachinery");
        if (!this.mainDir.exists()) {
            this.requiresDefaultMachinery = true;
            this.mainDir.mkdirs();
        }
        this.machineryDir = new File(this.mainDir, "machinery");
        if (!this.machineryDir.exists()) {
            this.machineryDir.mkdirs();
        }
        this.recipeDir = new File(this.mainDir, "recipes");
        if (!this.recipeDir.exists()) {
            this.recipeDir.mkdirs();
        }
        Config.loadFrom(new File(this.mainDir, "modularmachinery.cfg"));
    }
    
    public boolean requiresDefaultMachinery() {
        final boolean old = this.requiresDefaultMachinery;
        this.requiresDefaultMachinery = false;
        return old;
    }
    
    public File getMachineryDirectory() {
        return this.machineryDir;
    }
    
    public File getRecipeDirectory() {
        return this.recipeDir;
    }
    
    public void copyDefaultMachinery() {
        this.copy("default_machinery", this.machineryDir);
        this.copy("default_recipes", this.recipeDir);
        final File defaultVariableDir = new File(this.machineryDir, "variables");
        if (!defaultVariableDir.exists()) {
            defaultVariableDir.mkdirs();
        }
        this.copy("default_variables", defaultVariableDir);
    }
    
    private void copy(final String assetDirFrom, final File directoryTo) {
        ModContainer thisMod = Loader.instance().getIndexedModList().get("modularmachinery");
        if (thisMod == null) {
            final ModContainer active = Loader.instance().activeModContainer();
            if (active != null && active.getModId().equalsIgnoreCase("modularmachinery")) {
                thisMod = active;
            }
        }
        if (thisMod == null) {
            return;
        }
        FileSystem fs = null;
        try {
            final File modSource = thisMod.getSource();
            Path root = null;
            Label_0182: {
                if (modSource.isFile()) {
                    try {
                        fs = FileSystems.newFileSystem(modSource.toPath(), null);
                        root = fs.getPath("/assets/modularmachinery/" + assetDirFrom, new String[0]);
                        break Label_0182;
                    }
                    catch (final IOException e) {
                        ModularMachinery.log.error("Error loading FileSystem from jar: ", (Throwable)e);
                        return;
                    }
                }
                if (modSource.isDirectory()) {
                    root = modSource.toPath().resolve("assets/modularmachinery/" + assetDirFrom);
                }
            }
            if (root == null || !Files.exists(root, new LinkOption[0])) {
                return;
            }
            Iterator<Path> itr;
            try {
                itr = Files.walk(root, new FileVisitOption[0]).iterator();
            }
            catch (final IOException e2) {
                ModularMachinery.log.error("Error iterating through " + assetDirFrom + " Skipping copying default setup!", (Throwable)e2);
                return;
            }
            while (itr != null && itr.hasNext()) {
                final Path filePath = itr.next();
                if (!filePath.getFileName().toString().endsWith(".json")) {
                    continue;
                }
                final File target = new File(directoryTo, filePath.getFileName().toString());
                try (final FileOutputStream fos = new FileOutputStream(target)) {
                    Files.copy(filePath, fos);
                }
                catch (final Exception exc) {
                    ModularMachinery.log.error("Couldn't copy file from " + filePath);
                }
            }
        }
        finally {
            IOUtils.closeQuietly((Closeable)fs);
        }
    }
}
