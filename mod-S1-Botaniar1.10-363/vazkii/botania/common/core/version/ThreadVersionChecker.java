// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.version;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class ThreadVersionChecker extends Thread
{
    public ThreadVersionChecker() {
        this.setName("Botania Version Checker Thread");
        this.setDaemon(true);
        this.start();
    }
    
    @Override
    public void run() {
        try {
            final URL url = new URL("https://raw.githubusercontent.com/Vazkii/Botania/master/version/1.12.2.txt");
            final BufferedReader r = new BufferedReader(new InputStreamReader(url.openStream()));
            VersionChecker.onlineVersion = r.readLine();
            r.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        VersionChecker.doneChecking = true;
    }
}
