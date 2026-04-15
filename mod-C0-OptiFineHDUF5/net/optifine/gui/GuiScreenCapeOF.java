// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import com.mojang.authlib.exceptions.InvalidCredentialsException;
import net.optifine.Lang;
import java.net.URI;
import java.math.BigInteger;
import java.util.Random;

public class GuiScreenCapeOF extends GuiScreenOF
{
    private final blk parentScreen;
    private String title;
    private String message;
    private long messageHideTimeMs;
    private String linkUrl;
    private GuiButtonOF buttonCopyLink;
    
    public GuiScreenCapeOF(final blk parentScreenIn) {
        this.parentScreen = parentScreenIn;
    }
    
    public void b() {
        int i = 0;
        this.title = cey.a("of.options.capeOF.title", new Object[0]);
        i += 2;
        this.n.add(new GuiButtonOF(210, this.l / 2 - 155, this.m / 6 + 24 * (i >> 1), 150, 20, cey.a("of.options.capeOF.openEditor", new Object[0])));
        this.n.add(new GuiButtonOF(220, this.l / 2 - 155 + 160, this.m / 6 + 24 * (i >> 1), 150, 20, cey.a("of.options.capeOF.reloadCape", new Object[0])));
        i += 6;
        this.buttonCopyLink = new GuiButtonOF(230, this.l / 2 - 100, this.m / 6 + 24 * (i >> 1), 200, 20, cey.a("of.options.capeOF.copyEditorLink", new Object[0]));
        this.buttonCopyLink.m = (this.linkUrl != null);
        this.b((bja)this.buttonCopyLink);
        i += 4;
        this.n.add(new GuiButtonOF(200, this.l / 2 - 100, this.m / 6 + 24 * (i >> 1), cey.a("gui.done", new Object[0])));
    }
    
    protected void a(final bja button) {
        if (button.l) {
            if (button.k == 200) {
                this.j.a(this.parentScreen);
            }
            if (button.k == 210) {
                try {
                    final String userName = this.j.K().e().getName();
                    final String userId = this.j.K().e().getId().toString().replace("-", "");
                    final String accessToken = this.j.K().d();
                    final Random r1 = new Random();
                    final Random r2 = new Random(System.identityHashCode(new Object()));
                    final BigInteger random1Bi = new BigInteger(128, r1);
                    final BigInteger random2Bi = new BigInteger(128, r2);
                    final BigInteger serverBi = random1Bi.xor(random2Bi);
                    final String serverId = serverBi.toString(16);
                    this.j.X().joinServer(this.j.K().e(), accessToken, serverId);
                    final String urlStr = "https://optifine.net/capeChange?u=" + userId + "&n=" + userName + "&s=" + serverId;
                    final boolean opened = Config.openWebLink(new URI(urlStr));
                    if (opened) {
                        this.showMessage(Lang.get("of.message.capeOF.openEditor"), 10000L);
                    }
                    else {
                        this.showMessage(Lang.get("of.message.capeOF.openEditorError"), 10000L);
                        this.setLinkUrl(urlStr);
                    }
                }
                catch (final InvalidCredentialsException e) {
                    Config.showGuiMessage(cey.a("of.message.capeOF.error1", new Object[0]), cey.a("of.message.capeOF.error2", new Object[] { e.getMessage() }));
                    Config.warn("Mojang authentication failed");
                    Config.warn(e.getClass().getName() + ": " + e.getMessage());
                }
                catch (final Exception e2) {
                    Config.warn("Error opening OptiFine cape link");
                    Config.warn(e2.getClass().getName() + ": " + e2.getMessage());
                }
            }
            if (button.k == 220) {
                this.showMessage(Lang.get("of.message.capeOF.reloadCape"), 15000L);
                if (this.j.h != null) {
                    final long delayMs = 15000L;
                    final long reloadTimeMs = System.currentTimeMillis() + delayMs;
                    this.j.h.setReloadCapeTimeMs(reloadTimeMs);
                }
            }
            if (button.k == 230 && this.linkUrl != null) {
                e(this.linkUrl);
            }
        }
    }
    
    private void showMessage(final String msg, final long timeMs) {
        this.message = msg;
        this.messageHideTimeMs = System.currentTimeMillis() + timeMs;
        this.setLinkUrl(null);
    }
    
    public void a(final int mouseX, final int mouseY, final float partialTicks) {
        this.c();
        this.a(this.q, this.title, this.l / 2, 20, 16777215);
        if (this.message != null) {
            this.a(this.q, this.message, this.l / 2, this.m / 6 + 60, 16777215);
            if (System.currentTimeMillis() > this.messageHideTimeMs) {
                this.setLinkUrl(this.message = null);
            }
        }
        super.a(mouseX, mouseY, partialTicks);
    }
    
    public void setLinkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        this.buttonCopyLink.m = (linkUrl != null);
    }
}
