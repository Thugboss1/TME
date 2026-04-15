// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.utils;

import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.net.URI;

public class ClientUtills
{
    public static void openLink(final String url) {
        try {
            final URI uri = new URI(url);
            final Class oclass = Class.forName("java.awt.Desktop");
            final Object object = oclass.getMethod("getDesktop", (Class[])new Class[0]).invoke(null, new Object[0]);
            oclass.getMethod("browse", URI.class).invoke(object, uri);
        }
        catch (final Throwable throwable) {
            LogHelperBC.error((Object)"Couldn't open link");
            throwable.printStackTrace();
        }
    }
}
