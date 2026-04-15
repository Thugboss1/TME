// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import org.lwjgl.opengl.GL30;
import net.optifine.reflect.Reflector;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.EXTFramebufferObject;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;

public class ShadersRender
{
    private static final nf END_PORTAL_TEXTURE;
    
    public static void setFrustrumPosition(final bxy frustum, final double x, final double y, final double z) {
        frustum.a(x, y, z);
    }
    
    public static void setupTerrain(final buy renderGlobal, final vg viewEntity, final double partialTicks, final bxy camera, final int frameCount, final boolean playerSpectator) {
        renderGlobal.a(viewEntity, partialTicks, camera, frameCount, playerSpectator);
    }
    
    public static void beginTerrainSolid() {
        if (Shaders.isRenderingWorld) {
            Shaders.fogEnabled = true;
            Shaders.useProgram(Shaders.ProgramTerrain);
        }
    }
    
    public static void beginTerrainCutoutMipped() {
        if (Shaders.isRenderingWorld) {
            Shaders.useProgram(Shaders.ProgramTerrain);
        }
    }
    
    public static void beginTerrainCutout() {
        if (Shaders.isRenderingWorld) {
            Shaders.useProgram(Shaders.ProgramTerrain);
        }
    }
    
    public static void endTerrain() {
        if (Shaders.isRenderingWorld) {
            Shaders.useProgram(Shaders.ProgramTexturedLit);
        }
    }
    
    public static void beginTranslucent() {
        if (Shaders.isRenderingWorld) {
            if (Shaders.usedDepthBuffers >= 2) {
                bus.g(33995);
                Shaders.checkGLError("pre copy depth");
                GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, Shaders.renderWidth, Shaders.renderHeight);
                Shaders.checkGLError("copy depth");
                bus.g(33984);
            }
            Shaders.useProgram(Shaders.ProgramWater);
        }
    }
    
    public static void endTranslucent() {
        if (Shaders.isRenderingWorld) {
            Shaders.useProgram(Shaders.ProgramTexturedLit);
        }
    }
    
    public static void renderHand0(final buq er, final float par1, final int par2) {
        if (!Shaders.isShadowPass) {
            final boolean blockTranslucentMain = Shaders.isItemToRenderMainTranslucent();
            final boolean blockTranslucentOff = Shaders.isItemToRenderOffTranslucent();
            if (!blockTranslucentMain || !blockTranslucentOff) {
                Shaders.readCenterDepth();
                Shaders.beginHand(false);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                Shaders.setSkipRenderHands(blockTranslucentMain, blockTranslucentOff);
                er.renderHand(par1, par2, true, false, false);
                Shaders.endHand();
                Shaders.setHandsRendered(!blockTranslucentMain, !blockTranslucentOff);
                Shaders.setSkipRenderHands(false, false);
            }
        }
    }
    
    public static void renderHand1(final buq er, final float par1, final int par2) {
        if (!Shaders.isShadowPass && !Shaders.isBothHandsRendered()) {
            Shaders.readCenterDepth();
            bus.m();
            Shaders.beginHand(true);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            Shaders.setSkipRenderHands(Shaders.isHandRenderedMain(), Shaders.isHandRenderedOff());
            er.renderHand(par1, par2, true, false, true);
            Shaders.endHand();
            Shaders.setHandsRendered(true, true);
            Shaders.setSkipRenderHands(false, false);
        }
    }
    
    public static void renderItemFP(final buu itemRenderer, final float par1, final boolean renderTranslucent) {
        Shaders.setRenderingFirstPersonHand(true);
        bus.a(true);
        if (renderTranslucent) {
            bus.c(519);
            GL11.glPushMatrix();
            final IntBuffer drawBuffers = Shaders.activeDrawBuffers;
            Shaders.setDrawBuffers(Shaders.drawBuffersNone);
            Shaders.renderItemKeepDepthMask = true;
            itemRenderer.a(par1);
            Shaders.renderItemKeepDepthMask = false;
            Shaders.setDrawBuffers(drawBuffers);
            GL11.glPopMatrix();
        }
        bus.c(515);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        itemRenderer.a(par1);
        Shaders.setRenderingFirstPersonHand(false);
    }
    
    public static void renderFPOverlay(final buq er, final float par1, final int par2) {
        if (!Shaders.isShadowPass) {
            Shaders.beginFPOverlay();
            er.renderHand(par1, par2, false, true, false);
            Shaders.endFPOverlay();
        }
    }
    
    public static void beginBlockDamage() {
        if (Shaders.isRenderingWorld) {
            Shaders.useProgram(Shaders.ProgramDamagedBlock);
            if (Shaders.ProgramDamagedBlock.getId() == Shaders.ProgramTerrain.getId()) {
                Shaders.setDrawBuffers(Shaders.drawBuffersColorAtt0);
                bus.a(false);
            }
        }
    }
    
    public static void endBlockDamage() {
        if (Shaders.isRenderingWorld) {
            bus.a(true);
            Shaders.useProgram(Shaders.ProgramTexturedLit);
        }
    }
    
    public static void renderShadowMap(final buq entityRenderer, final int pass, final float partialTicks, final long finishTimeNano) {
        if (Shaders.usedShadowDepthBuffers > 0 && --Shaders.shadowPassCounter <= 0) {
            final bib mc = bib.z();
            mc.B.c("shadow pass");
            final buy renderGlobal = mc.g;
            Shaders.isShadowPass = true;
            Shaders.shadowPassCounter = Shaders.shadowPassInterval;
            Shaders.preShadowPassThirdPersonView = mc.t.aw;
            mc.t.aw = 1;
            Shaders.checkGLError("pre shadow");
            GL11.glMatrixMode(5889);
            GL11.glPushMatrix();
            GL11.glMatrixMode(5888);
            GL11.glPushMatrix();
            mc.B.c("shadow clear");
            EXTFramebufferObject.glBindFramebufferEXT(36160, Shaders.sfb);
            Shaders.checkGLError("shadow bind sfb");
            mc.B.c("shadow camera");
            entityRenderer.a(partialTicks, 2);
            Shaders.setCameraShadow(partialTicks);
            Shaders.checkGLError("shadow camera");
            Shaders.useProgram(Shaders.ProgramShadow);
            GL20.glDrawBuffers(Shaders.sfbDrawBuffers);
            Shaders.checkGLError("shadow drawbuffers");
            GL11.glReadBuffer(0);
            Shaders.checkGLError("shadow readbuffer");
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, Shaders.sfbDepthTextures.get(0), 0);
            if (Shaders.usedShadowColorBuffers != 0) {
                EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, Shaders.sfbColorTextures.get(0), 0);
            }
            Shaders.checkFramebufferStatus("shadow fb");
            GL11.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glClear((Shaders.usedShadowColorBuffers != 0) ? 16640 : 256);
            Shaders.checkGLError("shadow clear");
            mc.B.c("shadow frustum");
            final byb clippingHelper = ClippingHelperShadow.getInstance();
            mc.B.c("shadow culling");
            final bya frustum = new bya(clippingHelper);
            final vg viewEntity = mc.aa();
            final double viewPosX = viewEntity.M + (viewEntity.p - viewEntity.M) * partialTicks;
            final double viewPosY = viewEntity.N + (viewEntity.q - viewEntity.N) * partialTicks;
            final double viewPosZ = viewEntity.O + (viewEntity.r - viewEntity.O) * partialTicks;
            frustum.a(viewPosX, viewPosY, viewPosZ);
            bus.j(7425);
            bus.k();
            bus.c(515);
            bus.a(true);
            bus.a(true, true, true, true);
            bus.r();
            mc.B.c("shadow prepareterrain");
            mc.N().a(cdp.g);
            mc.B.c("shadow setupterrain");
            int frameCount = 0;
            frameCount = entityRenderer.aj++;
            renderGlobal.a(viewEntity, (double)partialTicks, (bxy)frustum, frameCount, mc.h.y());
            mc.B.c("shadow updatechunks");
            mc.B.c("shadow terrain");
            bus.n(5888);
            bus.G();
            bus.d();
            renderGlobal.a(amm.a, (double)partialTicks, 2, viewEntity);
            Shaders.checkGLError("shadow terrain solid");
            bus.e();
            renderGlobal.a(amm.b, (double)partialTicks, 2, viewEntity);
            Shaders.checkGLError("shadow terrain cutoutmipped");
            mc.N().b(cdp.g).b(false, false);
            renderGlobal.a(amm.c, (double)partialTicks, 2, viewEntity);
            Shaders.checkGLError("shadow terrain cutout");
            mc.N().b(cdp.g).a();
            bus.j(7424);
            bus.a(516, 0.1f);
            bus.n(5888);
            bus.H();
            bus.G();
            mc.B.c("shadow entities");
            if (Reflector.ForgeHooksClient_setRenderPass.exists()) {
                Reflector.callVoid(Reflector.ForgeHooksClient_setRenderPass, 0);
            }
            renderGlobal.a(viewEntity, (bxy)frustum, partialTicks);
            Shaders.checkGLError("shadow entities");
            bus.n(5888);
            bus.H();
            bus.a(true);
            bus.l();
            bus.q();
            bus.a(770, 771, 1, 0);
            bus.a(516, 0.1f);
            if (Shaders.usedShadowDepthBuffers >= 2) {
                bus.g(33989);
                Shaders.checkGLError("pre copy shadow depth");
                GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, Shaders.shadowMapWidth, Shaders.shadowMapHeight);
                Shaders.checkGLError("copy shadow depth");
                bus.g(33984);
            }
            bus.l();
            bus.a(true);
            mc.N().a(cdp.g);
            bus.j(7425);
            Shaders.checkGLError("shadow pre-translucent");
            GL20.glDrawBuffers(Shaders.sfbDrawBuffers);
            Shaders.checkGLError("shadow drawbuffers pre-translucent");
            Shaders.checkFramebufferStatus("shadow pre-translucent");
            if (Shaders.isRenderShadowTranslucent()) {
                mc.B.c("shadow translucent");
                renderGlobal.a(amm.d, (double)partialTicks, 2, viewEntity);
                Shaders.checkGLError("shadow translucent");
            }
            if (Reflector.ForgeHooksClient_setRenderPass.exists()) {
                bhz.b();
                Reflector.call(Reflector.ForgeHooksClient_setRenderPass, 1);
                renderGlobal.a(viewEntity, (bxy)frustum, partialTicks);
                Reflector.call(Reflector.ForgeHooksClient_setRenderPass, -1);
                bhz.a();
                Shaders.checkGLError("shadow entities 1");
            }
            bus.j(7424);
            bus.a(true);
            bus.q();
            bus.l();
            GL11.glFlush();
            Shaders.checkGLError("shadow flush");
            Shaders.isShadowPass = false;
            mc.t.aw = Shaders.preShadowPassThirdPersonView;
            mc.B.c("shadow postprocess");
            if (Shaders.hasGlGenMipmap) {
                if (Shaders.usedShadowDepthBuffers >= 1) {
                    if (Shaders.shadowMipmapEnabled[0]) {
                        bus.g(33988);
                        bus.i(Shaders.sfbDepthTextures.get(0));
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, Shaders.shadowFilterNearest[0] ? 9984 : 9987);
                    }
                    if (Shaders.usedShadowDepthBuffers >= 2 && Shaders.shadowMipmapEnabled[1]) {
                        bus.g(33989);
                        bus.i(Shaders.sfbDepthTextures.get(1));
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, Shaders.shadowFilterNearest[1] ? 9984 : 9987);
                    }
                    bus.g(33984);
                }
                if (Shaders.usedShadowColorBuffers >= 1) {
                    if (Shaders.shadowColorMipmapEnabled[0]) {
                        bus.g(33997);
                        bus.i(Shaders.sfbColorTextures.get(0));
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, Shaders.shadowColorFilterNearest[0] ? 9984 : 9987);
                    }
                    if (Shaders.usedShadowColorBuffers >= 2 && Shaders.shadowColorMipmapEnabled[1]) {
                        bus.g(33998);
                        bus.i(Shaders.sfbColorTextures.get(1));
                        GL30.glGenerateMipmap(3553);
                        GL11.glTexParameteri(3553, 10241, Shaders.shadowColorFilterNearest[1] ? 9984 : 9987);
                    }
                    bus.g(33984);
                }
            }
            Shaders.checkGLError("shadow postprocess");
            EXTFramebufferObject.glBindFramebufferEXT(36160, Shaders.dfb);
            GL11.glViewport(0, 0, Shaders.renderWidth, Shaders.renderHeight);
            Shaders.activeDrawBuffers = null;
            mc.N().a(cdp.g);
            Shaders.useProgram(Shaders.ProgramTerrain);
            GL11.glMatrixMode(5888);
            GL11.glPopMatrix();
            GL11.glMatrixMode(5889);
            GL11.glPopMatrix();
            GL11.glMatrixMode(5888);
            Shaders.checkGLError("shadow end");
        }
    }
    
    public static void preRenderChunkLayer(final amm blockLayerIn) {
        if (Shaders.isRenderBackFace(blockLayerIn)) {
            bus.r();
        }
        if (cii.f()) {
            GL11.glEnableClientState(32885);
            GL20.glEnableVertexAttribArray(Shaders.midTexCoordAttrib);
            GL20.glEnableVertexAttribArray(Shaders.tangentAttrib);
            GL20.glEnableVertexAttribArray(Shaders.entityAttrib);
        }
    }
    
    public static void postRenderChunkLayer(final amm blockLayerIn) {
        if (cii.f()) {
            GL11.glDisableClientState(32885);
            GL20.glDisableVertexAttribArray(Shaders.midTexCoordAttrib);
            GL20.glDisableVertexAttribArray(Shaders.tangentAttrib);
            GL20.glDisableVertexAttribArray(Shaders.entityAttrib);
        }
        if (Shaders.isRenderBackFace(blockLayerIn)) {
            bus.q();
        }
    }
    
    public static void setupArrayPointersVbo() {
        final int vertexSizeI = 14;
        GL11.glVertexPointer(3, 5126, 56, 0L);
        GL11.glColorPointer(4, 5121, 56, 12L);
        GL11.glTexCoordPointer(2, 5126, 56, 16L);
        cii.l(cii.r);
        GL11.glTexCoordPointer(2, 5122, 56, 24L);
        cii.l(cii.q);
        GL11.glNormalPointer(5120, 56, 28L);
        GL20.glVertexAttribPointer(Shaders.midTexCoordAttrib, 2, 5126, false, 56, 32L);
        GL20.glVertexAttribPointer(Shaders.tangentAttrib, 4, 5122, false, 56, 40L);
        GL20.glVertexAttribPointer(Shaders.entityAttrib, 3, 5122, false, 56, 48L);
    }
    
    public static void beaconBeamBegin() {
        Shaders.useProgram(Shaders.ProgramBeaconBeam);
    }
    
    public static void beaconBeamStartQuad1() {
    }
    
    public static void beaconBeamStartQuad2() {
    }
    
    public static void beaconBeamDraw1() {
    }
    
    public static void beaconBeamDraw2() {
        bus.l();
    }
    
    public static void renderEnchantedGlintBegin() {
        Shaders.useProgram(Shaders.ProgramArmorGlint);
    }
    
    public static void renderEnchantedGlintEnd() {
        if (Shaders.isRenderingWorld) {
            if (Shaders.isRenderingFirstPersonHand() && Shaders.isRenderBothHands()) {
                Shaders.useProgram(Shaders.ProgramHand);
            }
            else {
                Shaders.useProgram(Shaders.ProgramEntities);
            }
        }
        else {
            Shaders.useProgram(Shaders.ProgramNone);
        }
    }
    
    public static boolean renderEndPortal(final awg te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float offset) {
        if (!Shaders.isShadowPass && Shaders.activeProgram.getId() == 0) {
            return false;
        }
        bus.g();
        Config.getTextureManager().a(ShadersRender.END_PORTAL_TEXTURE);
        final bve tessellator = bve.a();
        final buk bufferbuilder = tessellator.c();
        bufferbuilder.a(7, cdy.a);
        final float col = 0.5f;
        final float r = col * 0.15f;
        final float g = col * 0.3f;
        final float b = col * 0.4f;
        final float u0 = 0.0f;
        final float u2 = 0.2f;
        final float v0 = u0;
        final float v2 = u2;
        final float dv;
        final float du = dv = System.currentTimeMillis() % 100000L / 100000.0f;
        final float dy = offset;
        final int lv;
        final int lu = lv = 240;
        if (te.a(fa.d)) {
            bufferbuilder.b(x, y, z + 1.0).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y, z + 1.0).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y + 1.0, z + 1.0).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y + 1.0, z + 1.0).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v0 + dv)).a(lu, lv).d();
        }
        if (te.a(fa.c)) {
            bufferbuilder.b(x, y + 1.0, z).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y + 1.0, z).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y, z).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y, z).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v2 + dv)).a(lu, lv).d();
        }
        if (te.a(fa.f)) {
            bufferbuilder.b(x + 1.0, y + 1.0, z).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y + 1.0, z + 1.0).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y, z + 1.0).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y, z).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v2 + dv)).a(lu, lv).d();
        }
        if (te.a(fa.e)) {
            bufferbuilder.b(x, y, z).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y, z + 1.0).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y + 1.0, z + 1.0).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y + 1.0, z).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v0 + dv)).a(lu, lv).d();
        }
        if (te.a(fa.a)) {
            bufferbuilder.b(x, y, z).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y, z).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y, z + 1.0).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y, z + 1.0).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v0 + dv)).a(lu, lv).d();
        }
        if (te.a(fa.b)) {
            bufferbuilder.b(x, y + dy, z + 1.0).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v0 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y + dy, z + 1.0).a(r, g, b, 1.0f).a((double)(u0 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x + 1.0, y + dy, z).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v2 + dv)).a(lu, lv).d();
            bufferbuilder.b(x, y + dy, z).a(r, g, b, 1.0f).a((double)(u2 + du), (double)(v0 + dv)).a(lu, lv).d();
        }
        tessellator.b();
        bus.f();
        return true;
    }
    
    static {
        END_PORTAL_TEXTURE = new nf("textures/entity/end_portal.png");
    }
}
