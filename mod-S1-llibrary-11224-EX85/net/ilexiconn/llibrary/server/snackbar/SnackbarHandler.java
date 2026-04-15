// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.snackbar;

import net.ilexiconn.llibrary.LLibrary;

public enum SnackbarHandler
{
    INSTANCE;
    
    public void showSnackbar(final Snackbar snackbar) {
        LLibrary.PROXY.showSnackbar(snackbar);
    }
}
