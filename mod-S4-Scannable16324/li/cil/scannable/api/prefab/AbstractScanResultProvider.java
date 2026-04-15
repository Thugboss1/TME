// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.api.prefab;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.google.common.base.Strings;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import li.cil.scannable.api.scanning.ScanResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import li.cil.scannable.api.scanning.ScanResultProvider;

public abstract class AbstractScanResultProvider implements ScanResultProvider
{
    protected EntityPlayer player;
    protected Vec3d center;
    protected float radius;
    
    @Override
    public int getEnergyCost(final EntityPlayer player, final ItemStack module) {
        return 50;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialize(final EntityPlayer player, final Collection<ItemStack> modules, final Vec3d center, final float radius, final int scanTicks) {
        this.player = player;
        this.center = center;
        this.radius = radius;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean isValid(final ScanResult result) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void reset() {
        this.player = null;
        this.center = null;
        this.radius = 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    protected static void renderQuad(final float width, final float height) {
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        drawTexturedQuad(width, height, buffer);
        t.func_78381_a();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void renderIconLabel(final double posX, final double posY, final double posZ, final float yaw, final float pitch, final Vec3d lookVec, final Vec3d viewerEyes, final float displayDistance, final Vec3d resultPos, final ResourceLocation icon, @Nullable final String label) {
        final Vec3d toResult = resultPos.func_178788_d(viewerEyes);
        final float distance = (float)toResult.func_72433_c();
        final float lookDirDot = (float)lookVec.func_72430_b(toResult.func_72432_b());
        final float sqLookDirDot = lookDirDot * lookDirDot;
        final float sq2LookDirDot = sqLookDirDot * sqLookDirDot;
        final float focusScale = MathHelper.func_76131_a(sq2LookDirDot * sq2LookDirDot + 0.005f, 0.5f, 1.0f);
        final float scale = distance * focusScale * 0.005f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(resultPos.field_72450_a, resultPos.field_72448_b, resultPos.field_72449_c);
        GlStateManager.func_179137_b(-posX, -posY, -posZ);
        GlStateManager.func_179114_b(-yaw, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(pitch, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(-scale, -scale, scale);
        if (lookDirDot > 0.999f && !Strings.isNullOrEmpty(label)) {
            String text;
            if (displayDistance > 0.0f) {
                text = I18n.func_135052_a("gui.scannable.overlay.entity_details", new Object[] { label, MathHelper.func_76123_f(displayDistance) });
            }
            else {
                text = label;
            }
            final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
            final int width = fontRenderer.func_78256_a(text) + 16;
            GlStateManager.func_179090_x();
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(width / 2), 0.0f, 0.0f);
            GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.6f);
            renderQuad((float)width, (float)(fontRenderer.field_78288_b + 5));
            GlStateManager.func_179121_F();
            GlStateManager.func_179098_w();
            fontRenderer.func_175065_a(text, 12.0f, -4.0f, -1, true);
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(icon);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        renderQuad(16.0f, 16.0f);
        GlStateManager.func_179121_F();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawTexturedQuad(final float width, final float height, final BufferBuilder buffer) {
        buffer.func_181662_b((double)(-width / 2.0f), (double)(height / 2.0f), 0.0).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b((double)(width / 2.0f), (double)(height / 2.0f), 0.0).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b((double)(width / 2.0f), (double)(-height / 2.0f), 0.0).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b((double)(-width / 2.0f), (double)(-height / 2.0f), 0.0).func_187315_a(0.0, 0.0).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawCube(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ, final BufferBuilder buffer) {
        drawPlaneNegX(minX, minY, maxY, minZ, maxZ, buffer);
        drawPlanePosX(maxX, minY, maxY, minZ, maxZ, buffer);
        drawPlaneNegY(minY, minX, maxX, minZ, maxZ, buffer);
        drawPlanePosY(maxY, minX, maxX, minZ, maxZ, buffer);
        drawPlaneNegZ(minZ, minX, maxX, minY, maxY, buffer);
        drawPlanePosZ(maxZ, minX, maxX, minY, maxY, buffer);
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawCube(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        drawPlaneNegX(minX, minY, maxY, minZ, maxZ, r, g, b, a * 0.9f, buffer);
        drawPlanePosX(maxX, minY, maxY, minZ, maxZ, r, g, b, a * 0.9f, buffer);
        drawPlaneNegY(minY, minX, maxX, minZ, maxZ, r, g, b, a * 0.8f, buffer);
        drawPlanePosY(maxY, minX, maxX, minZ, maxZ, r, g, b, a * 1.1f, buffer);
        drawPlaneNegZ(minZ, minX, maxX, minY, maxY, r, g, b, a, buffer);
        drawPlanePosZ(maxZ, minX, maxX, minY, maxY, r, g, b, a, buffer);
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlaneNegX(final double x, final double minY, final double maxY, final double minZ, final double maxZ, final BufferBuilder buffer) {
        buffer.func_181662_b(x, minY, minZ).func_181675_d();
        buffer.func_181662_b(x, minY, maxZ).func_181675_d();
        buffer.func_181662_b(x, maxY, maxZ).func_181675_d();
        buffer.func_181662_b(x, maxY, minZ).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlaneNegX(final double x, final double minY, final double maxY, final double minZ, final double maxZ, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        buffer.func_181662_b(x, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlanePosX(final double x, final double minY, final double maxY, final double minZ, final double maxZ, final BufferBuilder buffer) {
        buffer.func_181662_b(x, minY, minZ).func_181675_d();
        buffer.func_181662_b(x, maxY, minZ).func_181675_d();
        buffer.func_181662_b(x, maxY, maxZ).func_181675_d();
        buffer.func_181662_b(x, minY, maxZ).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlanePosX(final double x, final double minY, final double maxY, final double minZ, final double maxZ, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        buffer.func_181662_b(x, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(x, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlaneNegY(final double y, final double minX, final double maxX, final double minZ, final double maxZ, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, y, minZ).func_181675_d();
        buffer.func_181662_b(maxX, y, minZ).func_181675_d();
        buffer.func_181662_b(maxX, y, maxZ).func_181675_d();
        buffer.func_181662_b(minX, y, maxZ).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlaneNegY(final double y, final double minX, final double maxX, final double minZ, final double maxZ, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, y, minZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, y, minZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, y, maxZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(minX, y, maxZ).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlanePosY(final double y, final double minX, final double maxX, final double minZ, final double maxZ, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, y, minZ).func_181675_d();
        buffer.func_181662_b(minX, y, maxZ).func_181675_d();
        buffer.func_181662_b(maxX, y, maxZ).func_181675_d();
        buffer.func_181662_b(maxX, y, minZ).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlanePosY(final double y, final double minX, final double maxX, final double minZ, final double maxZ, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, y, minZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(minX, y, maxZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, y, maxZ).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, y, minZ).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlaneNegZ(final double z, final double minX, final double maxX, final double minY, final double maxY, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, minY, z).func_181675_d();
        buffer.func_181662_b(minX, maxY, z).func_181675_d();
        buffer.func_181662_b(maxX, maxY, z).func_181675_d();
        buffer.func_181662_b(maxX, minY, z).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlaneNegZ(final double z, final double minX, final double maxX, final double minY, final double maxY, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, minY, z).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(minX, maxY, z).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, maxY, z).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, minY, z).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlanePosZ(final double z, final double minX, final double maxX, final double minY, final double maxY, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, minY, z).func_181675_d();
        buffer.func_181662_b(maxX, minY, z).func_181675_d();
        buffer.func_181662_b(maxX, maxY, z).func_181675_d();
        buffer.func_181662_b(minX, maxY, z).func_181675_d();
    }
    
    @SideOnly(Side.CLIENT)
    protected static void drawPlanePosZ(final double z, final double minX, final double maxX, final double minY, final double maxY, final float r, final float g, final float b, final float a, final BufferBuilder buffer) {
        buffer.func_181662_b(minX, minY, z).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, minY, z).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(maxX, maxY, z).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(minX, maxY, z).func_181666_a(r, g, b, a).func_181675_d();
    }
}
