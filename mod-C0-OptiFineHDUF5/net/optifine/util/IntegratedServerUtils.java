// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import java.util.UUID;

public class IntegratedServerUtils
{
    public static oo getWorldServer() {
        final bib mc = Config.getMinecraft();
        final amu world = (amu)mc.f;
        if (world == null) {
            return null;
        }
        if (!mc.D()) {
            return null;
        }
        final chd is = mc.F();
        if (is == null) {
            return null;
        }
        final aym wp = world.s;
        if (wp == null) {
            return null;
        }
        final ayn wd = wp.q();
        try {
            final oo ws = is.a(wd.a());
            return ws;
        }
        catch (final NullPointerException e) {
            return null;
        }
    }
    
    public static vg getEntity(final UUID uuid) {
        final oo ws = getWorldServer();
        if (ws == null) {
            return null;
        }
        final vg e = ws.a(uuid);
        return e;
    }
    
    public static avj getTileEntity(final et pos) {
        final oo ws = getWorldServer();
        if (ws == null) {
            return null;
        }
        final axw chunk = ws.r().a(pos.p() >> 4, pos.r() >> 4);
        if (chunk == null) {
            return null;
        }
        final avj te = chunk.a(pos, axw.a.c);
        return te;
    }
}
