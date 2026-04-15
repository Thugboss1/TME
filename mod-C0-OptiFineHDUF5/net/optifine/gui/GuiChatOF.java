// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import net.optifine.shaders.Shaders;

public class GuiChatOF extends bkn
{
    private static final String CMD_RELOAD_SHADERS = "/reloadShaders";
    private static final String CMD_RELOAD_CHUNKS = "/reloadChunks";
    
    public GuiChatOF(final bkn guiChat) {
        super(bls.getGuiChatText(guiChat));
    }
    
    public void f(final String msg) {
        if (this.checkCustomCommand(msg)) {
            this.j.q.d().a(msg);
            return;
        }
        super.f(msg);
    }
    
    private boolean checkCustomCommand(String msg) {
        if (msg == null) {
            return false;
        }
        msg = msg.trim();
        if (msg.equals("/reloadShaders")) {
            if (Config.isShaders()) {
                Shaders.uninit();
                Shaders.loadShaderPack();
            }
            return true;
        }
        if (msg.equals("/reloadChunks")) {
            this.j.g.a();
            return true;
        }
        return false;
    }
    
    public void a(String... newCompletions) {
        final String prefix = bls.getGuiChatText((bkn)this);
        if ("/reloadShaders".startsWith(prefix)) {
            newCompletions = (String[])Config.addObjectToArray(newCompletions, "/reloadShaders");
        }
        if ("/reloadChunks".startsWith(prefix)) {
            newCompletions = (String[])Config.addObjectToArray(newCompletions, "/reloadChunks");
        }
        super.a(newCompletions);
    }
}
