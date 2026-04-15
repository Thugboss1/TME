// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore;

import java.util.Iterator;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ICrashCallable;

class CrashUtil implements ICrashCallable
{
    public String call() {
        final StringBuilder sb = new StringBuilder();
        sb.append("\n\t\tDependent Mods:");
        int f = 0;
        for (final ModContainer mc : Loader.instance().getActiveModList()) {
            for (final ArtifactVersion av : mc.getRequirements()) {
                if (av.getLabel().equals("hammercore")) {
                    sb.append("\n\t\t\t-").append(mc.getName()).append(" (").append(mc.getModId()).append(") @ ").append(mc.getVersion());
                    ++f;
                    break;
                }
            }
        }
        if (f == 0) {
            sb.append(" None.");
        }
        sb.append("\n");
        return sb.toString();
    }
    
    public String getLabel() {
        return "HammerCore Debug Information";
    }
}
