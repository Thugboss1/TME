// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders.gui;

import net.optifine.shaders.ShadersTex;
import org.lwjgl.Sys;
import java.io.File;
import java.net.URI;
import java.io.IOException;
import java.util.Iterator;
import net.optifine.Lang;
import net.optifine.shaders.config.EnumShaderOption;
import net.optifine.shaders.Shaders;
import net.optifine.gui.TooltipProvider;
import net.optifine.gui.TooltipProviderEnumShaderOptions;
import net.optifine.gui.TooltipManager;

public class GuiShaders extends blk
{
    protected blk parentGui;
    protected String screenTitle;
    private TooltipManager tooltipManager;
    private int updateTimer;
    private GuiSlotShaders shaderList;
    private boolean saved;
    private static float[] QUALITY_MULTIPLIERS;
    private static String[] QUALITY_MULTIPLIER_NAMES;
    private static float[] HAND_DEPTH_VALUES;
    private static String[] HAND_DEPTH_NAMES;
    public static final int EnumOS_UNKNOWN = 0;
    public static final int EnumOS_WINDOWS = 1;
    public static final int EnumOS_OSX = 2;
    public static final int EnumOS_SOLARIS = 3;
    public static final int EnumOS_LINUX = 4;
    
    public GuiShaders(final blk par1GuiScreen, final bid par2GameSettings) {
        this.screenTitle = "Shaders";
        this.tooltipManager = new TooltipManager(this, new TooltipProviderEnumShaderOptions());
        this.updateTimer = -1;
        this.saved = false;
        this.parentGui = par1GuiScreen;
    }
    
    public void b() {
        this.screenTitle = cey.a("of.options.shadersTitle", new Object[0]);
        if (Shaders.shadersConfig == null) {
            Shaders.loadConfig();
        }
        final int btnWidth = 120;
        final int btnHeight = 20;
        final int btnX = this.l - btnWidth - 10;
        final int baseY = 30;
        final int stepY = 20;
        final int shaderListWidth = this.l - btnWidth - 20;
        (this.shaderList = new GuiSlotShaders(this, shaderListWidth, this.m, baseY, this.m - 50, 16)).d(7, 8);
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.ANTIALIASING, btnX, 0 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.NORMAL_MAP, btnX, 1 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.SPECULAR_MAP, btnX, 2 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.RENDER_RES_MUL, btnX, 3 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.SHADOW_RES_MUL, btnX, 4 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.HAND_DEPTH_MUL, btnX, 5 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_HAND_LIGHT, btnX, 6 * stepY + baseY, btnWidth, btnHeight));
        this.n.add(new GuiButtonEnumShaderOption(EnumShaderOption.OLD_LIGHTING, btnX, 7 * stepY + baseY, btnWidth, btnHeight));
        final int btnFolderWidth = Math.min(150, shaderListWidth / 2 - 10);
        final int xFolder = shaderListWidth / 4 - btnFolderWidth / 2;
        final int yFolder = this.m - 25;
        this.n.add(new bja(201, xFolder, yFolder, btnFolderWidth - 22 + 1, btnHeight, Lang.get("of.options.shaders.shadersFolder")));
        this.n.add(new GuiButtonDownloadShaders(210, xFolder + btnFolderWidth - 22 - 1, yFolder));
        this.n.add(new bja(202, shaderListWidth / 4 * 3 - btnFolderWidth / 2, this.m - 25, btnFolderWidth, btnHeight, cey.a("gui.done", new Object[0])));
        this.n.add(new bja(203, btnX, this.m - 25, btnWidth, btnHeight, Lang.get("of.options.shaders.shaderOptions")));
        this.updateButtons();
    }
    
    public void updateButtons() {
        final boolean shaderActive = Config.isShaders();
        for (final bja button : this.n) {
            if (button.k != 201 && button.k != 202) {
                if (button.k == 210) {
                    continue;
                }
                if (button.k == EnumShaderOption.ANTIALIASING.ordinal()) {
                    continue;
                }
                button.l = shaderActive;
            }
        }
    }
    
    public void k() throws IOException {
        super.k();
        this.shaderList.p();
    }
    
    protected void a(final bja button) {
        if (!button.l) {
            return;
        }
        if (!(button instanceof GuiButtonEnumShaderOption)) {
            switch (button.k) {
                case 201: {
                    switch (getOSType()) {
                        case 2: {
                            try {
                                Runtime.getRuntime().exec(new String[] { "/usr/bin/open", Shaders.shaderPacksDir.getAbsolutePath() });
                                return;
                            }
                            catch (final IOException var7) {
                                var7.printStackTrace();
                                break;
                            }
                        }
                        case 1: {
                            final String var8 = String.format("cmd.exe /C start \"Open file\" \"%s\"", Shaders.shaderPacksDir.getAbsolutePath());
                            try {
                                Runtime.getRuntime().exec(var8);
                                return;
                            }
                            catch (final IOException var9) {
                                var9.printStackTrace();
                            }
                            break;
                        }
                    }
                    boolean var10 = false;
                    try {
                        final Class var11 = Class.forName("java.awt.Desktop");
                        final Object var12 = var11.getMethod("getDesktop", (Class[])new Class[0]).invoke(null, new Object[0]);
                        var11.getMethod("browse", URI.class).invoke(var12, new File(this.j.w, "shaderpacks").toURI());
                    }
                    catch (final Throwable var13) {
                        var13.printStackTrace();
                        var10 = true;
                    }
                    if (var10) {
                        Config.dbg("Opening via system class!");
                        Sys.openURL("file://" + Shaders.shaderPacksDir.getAbsolutePath());
                    }
                    return;
                }
                case 202: {
                    Shaders.storeConfig();
                    this.saved = true;
                    this.j.a(this.parentGui);
                    return;
                }
                case 203: {
                    final GuiShaderOptions gui = new GuiShaderOptions(this, Config.getGameSettings());
                    Config.getMinecraft().a((blk)gui);
                    return;
                }
                case 210: {
                    try {
                        final Class<?> oclass = Class.forName("java.awt.Desktop");
                        final Object object = oclass.getMethod("getDesktop", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                        oclass.getMethod("browse", URI.class).invoke(object, new URI("http://optifine.net/shaderPacks"));
                    }
                    catch (final Throwable throwable) {
                        throwable.printStackTrace();
                    }
                    break;
                }
            }
            this.shaderList.a(button);
            return;
        }
        final GuiButtonEnumShaderOption gbeso = (GuiButtonEnumShaderOption)button;
        switch (gbeso.getEnumShaderOption()) {
            case ANTIALIASING: {
                Shaders.nextAntialiasingLevel();
                Shaders.uninit();
                break;
            }
            case NORMAL_MAP: {
                Shaders.configNormalMap = !Shaders.configNormalMap;
                Shaders.uninit();
                this.j.A();
                break;
            }
            case SPECULAR_MAP: {
                Shaders.configSpecularMap = !Shaders.configSpecularMap;
                Shaders.uninit();
                this.j.A();
                break;
            }
            case RENDER_RES_MUL: {
                final float val = Shaders.configRenderResMul;
                final float[] values = GuiShaders.QUALITY_MULTIPLIERS;
                final String[] names = GuiShaders.QUALITY_MULTIPLIER_NAMES;
                int index = getValueIndex(val, values);
                if (s()) {
                    if (--index < 0) {
                        index = values.length - 1;
                    }
                }
                else if (++index >= values.length) {
                    index = 0;
                }
                Shaders.configRenderResMul = values[index];
                Shaders.uninit();
                Shaders.scheduleResize();
                break;
            }
            case SHADOW_RES_MUL: {
                final float val = Shaders.configShadowResMul;
                final float[] values = GuiShaders.QUALITY_MULTIPLIERS;
                final String[] names = GuiShaders.QUALITY_MULTIPLIER_NAMES;
                int index = getValueIndex(val, values);
                if (s()) {
                    if (--index < 0) {
                        index = values.length - 1;
                    }
                }
                else if (++index >= values.length) {
                    index = 0;
                }
                Shaders.configShadowResMul = values[index];
                Shaders.uninit();
                Shaders.scheduleResizeShadow();
                break;
            }
            case HAND_DEPTH_MUL: {
                final float val = Shaders.configHandDepthMul;
                final float[] values = GuiShaders.HAND_DEPTH_VALUES;
                final String[] names = GuiShaders.HAND_DEPTH_NAMES;
                int index = getValueIndex(val, values);
                if (s()) {
                    if (--index < 0) {
                        index = values.length - 1;
                    }
                }
                else if (++index >= values.length) {
                    index = 0;
                }
                Shaders.configHandDepthMul = values[index];
                Shaders.uninit();
                break;
            }
            case OLD_HAND_LIGHT: {
                Shaders.configOldHandLight.nextValue();
                Shaders.uninit();
                break;
            }
            case OLD_LIGHTING: {
                Shaders.configOldLighting.nextValue();
                Shaders.updateBlockLightLevel();
                Shaders.uninit();
                this.j.A();
                break;
            }
            case TWEAK_BLOCK_DAMAGE: {
                Shaders.configTweakBlockDamage = !Shaders.configTweakBlockDamage;
                break;
            }
            case CLOUD_SHADOW: {
                Shaders.configCloudShadow = !Shaders.configCloudShadow;
                break;
            }
            case TEX_MIN_FIL_B: {
                Shaders.configTexMinFilB = (Shaders.configTexMinFilB + 1) % 3;
                Shaders.configTexMinFilN = (Shaders.configTexMinFilS = Shaders.configTexMinFilB);
                button.j = "Tex Min: " + Shaders.texMinFilDesc[Shaders.configTexMinFilB];
                ShadersTex.updateTextureMinMagFilter();
                break;
            }
            case TEX_MAG_FIL_N: {
                Shaders.configTexMagFilN = (Shaders.configTexMagFilN + 1) % 2;
                button.j = "Tex_n Mag: " + Shaders.texMagFilDesc[Shaders.configTexMagFilN];
                ShadersTex.updateTextureMinMagFilter();
                break;
            }
            case TEX_MAG_FIL_S: {
                Shaders.configTexMagFilS = (Shaders.configTexMagFilS + 1) % 2;
                button.j = "Tex_s Mag: " + Shaders.texMagFilDesc[Shaders.configTexMagFilS];
                ShadersTex.updateTextureMinMagFilter();
                break;
            }
            case SHADOW_CLIP_FRUSTRUM: {
                Shaders.configShadowClipFrustrum = !Shaders.configShadowClipFrustrum;
                button.j = "ShadowClipFrustrum: " + toStringOnOff(Shaders.configShadowClipFrustrum);
                ShadersTex.updateTextureMinMagFilter();
                break;
            }
        }
        gbeso.updateButtonText();
    }
    
    public void m() {
        super.m();
        if (!this.saved) {
            Shaders.storeConfig();
        }
    }
    
    public void a(final int mouseX, final int mouseY, final float partialTicks) {
        this.c();
        this.shaderList.a(mouseX, mouseY, partialTicks);
        if (this.updateTimer <= 0) {
            this.shaderList.updateList();
            this.updateTimer += 20;
        }
        this.a(this.q, this.screenTitle + " ", this.l / 2, 15, 16777215);
        final String info = "OpenGL: " + Shaders.glVersionString + ", " + Shaders.glVendorString + ", " + Shaders.glRendererString;
        final int infoWidth = this.q.a(info);
        if (infoWidth < this.l - 5) {
            this.a(this.q, info, this.l / 2, this.m - 40, 8421504);
        }
        else {
            this.c(this.q, info, 5, this.m - 40, 8421504);
        }
        super.a(mouseX, mouseY, partialTicks);
        this.tooltipManager.drawTooltips(mouseX, mouseY, this.n);
    }
    
    public void e() {
        super.e();
        --this.updateTimer;
    }
    
    public bib getMc() {
        return this.j;
    }
    
    public void drawCenteredString(final String text, final int x, final int y, final int color) {
        this.a(this.q, text, x, y, color);
    }
    
    public static String toStringOnOff(final boolean value) {
        final String on = Lang.getOn();
        final String off = Lang.getOff();
        return value ? on : off;
    }
    
    public static String toStringAa(final int value) {
        if (value == 2) {
            return "FXAA 2x";
        }
        if (value == 4) {
            return "FXAA 4x";
        }
        return Lang.getOff();
    }
    
    public static String toStringValue(final float val, final float[] values, final String[] names) {
        final int index = getValueIndex(val, values);
        return names[index];
    }
    
    public static int getValueIndex(final float val, final float[] values) {
        for (int i = 0; i < values.length; ++i) {
            final float value = values[i];
            if (value >= val) {
                return i;
            }
        }
        return values.length - 1;
    }
    
    public static String toStringQuality(final float val) {
        return toStringValue(val, GuiShaders.QUALITY_MULTIPLIERS, GuiShaders.QUALITY_MULTIPLIER_NAMES);
    }
    
    public static String toStringHandDepth(final float val) {
        return toStringValue(val, GuiShaders.HAND_DEPTH_VALUES, GuiShaders.HAND_DEPTH_NAMES);
    }
    
    public static int getOSType() {
        final String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) {
            return 1;
        }
        if (osName.contains("mac")) {
            return 2;
        }
        if (osName.contains("solaris")) {
            return 3;
        }
        if (osName.contains("sunos")) {
            return 3;
        }
        if (osName.contains("linux")) {
            return 4;
        }
        if (osName.contains("unix")) {
            return 4;
        }
        return 0;
    }
    
    static {
        GuiShaders.QUALITY_MULTIPLIERS = new float[] { 0.5f, 0.70710677f, 1.0f, 1.4142135f, 2.0f };
        GuiShaders.QUALITY_MULTIPLIER_NAMES = new String[] { "0.5x", "0.7x", "1x", "1.5x", "2x" };
        GuiShaders.HAND_DEPTH_VALUES = new float[] { 0.0625f, 0.125f, 0.25f };
        GuiShaders.HAND_DEPTH_NAMES = new String[] { "0.5x", "1x", "2x" };
    }
}
