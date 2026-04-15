// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.customlocals;

import de.keksuccino.konkrete.localization.Locals;
import java.io.File;

public class CustomLocalsHandler
{
    public static final File CUSTOM_LOCALS_DIR;
    
    public static void loadLocalizations() {
        if (!CustomLocalsHandler.CUSTOM_LOCALS_DIR.exists()) {
            CustomLocalsHandler.CUSTOM_LOCALS_DIR.mkdirs();
        }
        for (final File f : CustomLocalsHandler.CUSTOM_LOCALS_DIR.listFiles()) {
            if (f.isDirectory()) {
                Locals.getLocalsFromDir(f.getPath());
            }
        }
    }
    
    static {
        CUSTOM_LOCALS_DIR = new File("config/fancymenu/custom_locals");
    }
}
