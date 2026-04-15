// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.update;

import net.minecraft.client.renderer.BufferBuilder;
import java.awt.image.BufferedImage;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.ilexiconn.llibrary.client.ClientProxy;
import net.minecraft.util.StringUtils;
import net.ilexiconn.llibrary.server.update.UpdateContainer;
import net.minecraft.client.renderer.Tessellator;
import net.ilexiconn.llibrary.server.update.UpdateHandler;
import java.util.HashMap;
import org.lwjgl.util.vector.Vector2f;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.GuiScrollingList;

@SideOnly(Side.CLIENT)
public class ModUpdateListGUI extends GuiScrollingList
{
    private ModUpdateGUI parent;
    private Map<Integer, ResourceLocation> cachedLogo;
    private Map<Integer, Vector2f> cachedLogoDimensions;
    
    public ModUpdateListGUI(final ModUpdateGUI parent, final int width) {
        super(parent.field_146297_k, width, parent.field_146295_m, 32, parent.field_146295_m - 55, 10, 35, parent.field_146294_l, parent.field_146295_m);
        this.parent = parent;
        this.cachedLogo = new HashMap<Integer, ResourceLocation>();
        this.cachedLogoDimensions = new HashMap<Integer, Vector2f>();
    }
    
    protected int getSize() {
        return UpdateHandler.INSTANCE.getOutdatedModList().size();
    }
    
    protected void elementClicked(final int index, final boolean doubleClick) {
        this.parent.selectModIndex(index);
    }
    
    protected boolean isSelected(final int index) {
        return this.parent.modIndexSelected(index);
    }
    
    protected void drawBackground() {
        this.parent.func_146276_q_();
    }
    
    protected int getContentHeight() {
        return this.getSize() * 35 + 1;
    }
    
    protected void drawSlot(final int idx, final int right, final int top, final int height, final Tessellator tess) {
        final UpdateContainer updateContainer = UpdateHandler.INSTANCE.getOutdatedModList().get(idx);
        final String name = StringUtils.func_76338_a(updateContainer.getModContainer().getName());
        final String version = StringUtils.func_76338_a(updateContainer.getLatestVersion().getVersionString());
        final FontRenderer font = ClientProxy.MINECRAFT.field_71466_p;
        if (!this.cachedLogo.containsKey(idx)) {
            final BufferedImage icon = updateContainer.getIcon();
            if (icon != null) {
                this.cachedLogo.put(idx, ClientProxy.MINECRAFT.func_110434_K().func_110578_a("mod_icon", new DynamicTexture(icon)));
                this.cachedLogoDimensions.put(idx, new Vector2f((float)icon.getWidth(), (float)icon.getHeight()));
            }
        }
        final boolean hasIcon = this.cachedLogo.containsKey(idx);
        font.func_78276_b(font.func_78269_a(name, this.listWidth - 10), hasIcon ? (this.left + 36) : (this.left + 6), top + 7, 16777215);
        font.func_78276_b(font.func_78269_a(version, this.listWidth - 10), hasIcon ? (this.left + 36) : (this.left + 6), top + 17, 13421772);
        if (hasIcon) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            ClientProxy.MINECRAFT.field_71446_o.func_110577_a((ResourceLocation)this.cachedLogo.get(idx));
            final float scaleX = this.cachedLogoDimensions.get(idx).getX() / 32.0f;
            final float scaleY = this.cachedLogoDimensions.get(idx).getY() / 32.0f;
            float scale = 1.0f;
            if (scaleX > 1.0f || scaleY > 1.0f) {
                scale = 1.0f / Math.max(scaleX, scaleY);
            }
            final float iconWidth = this.cachedLogoDimensions.get(idx).getX() * scale;
            final float iconHeight = this.cachedLogoDimensions.get(idx).getY() * scale;
            final int offset = 12;
            final BufferBuilder renderer = tess.func_178180_c();
            renderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            renderer.func_181662_b((double)offset, (double)(top + iconHeight), 0.0).func_187315_a(0.0, 1.0).func_181675_d();
            renderer.func_181662_b((double)(offset + iconWidth), (double)(top + iconHeight), 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            renderer.func_181662_b((double)(offset + iconWidth), (double)top, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
            renderer.func_181662_b((double)offset, (double)top, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
            tess.func_78381_a();
        }
    }
    
    public int getWidth() {
        return this.listWidth;
    }
    
    public int getRight() {
        return this.right;
    }
}
