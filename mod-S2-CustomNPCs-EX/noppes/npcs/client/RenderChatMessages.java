// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.ITextComponent;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import noppes.npcs.CustomNpcs;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.TreeMap;
import java.util.Map;
import noppes.npcs.IChatMessages;

public class RenderChatMessages implements IChatMessages
{
    private Map<Long, TextBlockClient> messages;
    private int boxLength;
    private float scale;
    private String lastMessage;
    private long lastMessageTime;
    
    public RenderChatMessages() {
        this.messages = new TreeMap<Long, TextBlockClient>();
        this.boxLength = 46;
        this.scale = 0.5f;
        this.lastMessage = "";
        this.lastMessageTime = 0L;
    }
    
    @Override
    public void addMessage(final String message, final EntityNPCInterface npc) {
        if (!CustomNpcs.EnableChatBubbles) {
            return;
        }
        final long time = System.currentTimeMillis();
        if (message.equals(this.lastMessage) && this.lastMessageTime + 5000L > time) {
            return;
        }
        final Map<Long, TextBlockClient> messages = new TreeMap<Long, TextBlockClient>(this.messages);
        messages.put(time, new TextBlockClient(message, this.boxLength * 4, true, new Object[] { Minecraft.func_71410_x().field_71439_g, npc }));
        if (messages.size() > 3) {
            messages.remove(messages.keySet().iterator().next());
        }
        this.messages = messages;
        this.lastMessage = message;
        this.lastMessageTime = time;
    }
    
    @Override
    public void renderMessages(final double par3, final double par5, final double par7, final float textscale, final boolean inRange) {
        final Map<Long, TextBlockClient> messages = this.getMessages();
        if (messages.isEmpty()) {
            return;
        }
        if (inRange) {
            this.render(par3, par5, par7, textscale, false);
        }
        this.render(par3, par5, par7, textscale, true);
    }
    
    private void render(final double par3, final double par5, final double par7, final float textscale, final boolean depth) {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final float var13 = 1.6f;
        final float var14 = 0.016666668f * var13;
        GlStateManager.func_179094_E();
        int size = 0;
        for (final TextBlockClient block : this.messages.values()) {
            size += block.lines.size();
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final int textYSize = (int)(size * font.field_78288_b * this.scale);
        GlStateManager.func_179109_b((float)par3 + 0.0f, (float)par5 + textYSize * textscale * var14, (float)par7);
        GlStateManager.func_179152_a(textscale, textscale, textscale);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-mc.func_175598_ae().field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(mc.func_175598_ae().field_78732_j, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(-var14, -var14, var14);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        if (depth) {
            GlStateManager.func_179126_j();
        }
        else {
            GlStateManager.func_179097_i();
        }
        final int black = depth ? -16777216 : 1426063360;
        final int white = depth ? -1140850689 : 1157627903;
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179090_x();
        GlStateManager.func_179089_o();
        this.drawRect(-this.boxLength - 2, -2, this.boxLength + 2, textYSize + 1, white, 0.11);
        this.drawRect(-this.boxLength - 1, -3, this.boxLength + 1, -2, black, 0.1);
        this.drawRect(-this.boxLength - 1, textYSize + 2, -1, textYSize + 1, black, 0.1);
        this.drawRect(3, textYSize + 2, this.boxLength + 1, textYSize + 1, black, 0.1);
        this.drawRect(-this.boxLength - 3, -1, -this.boxLength - 2, textYSize, black, 0.1);
        this.drawRect(this.boxLength + 3, -1, this.boxLength + 2, textYSize, black, 0.1);
        this.drawRect(-this.boxLength - 2, -2, -this.boxLength - 1, -1, black, 0.1);
        this.drawRect(this.boxLength + 2, -2, this.boxLength + 1, -1, black, 0.1);
        this.drawRect(-this.boxLength - 2, textYSize + 1, -this.boxLength - 1, textYSize, black, 0.1);
        this.drawRect(this.boxLength + 2, textYSize + 1, this.boxLength + 1, textYSize, black, 0.1);
        this.drawRect(0, textYSize + 1, 3, textYSize + 4, white, 0.11);
        this.drawRect(-1, textYSize + 4, 1, textYSize + 5, white, 0.11);
        this.drawRect(-1, textYSize + 1, 0, textYSize + 4, black, 0.1);
        this.drawRect(3, textYSize + 1, 4, textYSize + 3, black, 0.1);
        this.drawRect(2, textYSize + 3, 3, textYSize + 4, black, 0.1);
        this.drawRect(1, textYSize + 4, 2, textYSize + 5, black, 0.1);
        this.drawRect(-2, textYSize + 4, -1, textYSize + 5, black, 0.1);
        this.drawRect(-2, textYSize + 5, 1, textYSize + 6, black, 0.1);
        GlStateManager.func_179098_w();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
        int index = 0;
        for (final TextBlockClient block2 : this.messages.values()) {
            for (final ITextComponent chat : block2.lines) {
                final String message = chat.func_150254_d();
                font.func_78276_b(message, -font.func_78256_a(message) / 2, index * font.field_78288_b, black);
                ++index;
            }
        }
        GlStateManager.func_179129_p();
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179126_j();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    private void drawRect(int par0, int par1, int par2, int par3, final int par4, final double par5) {
        if (par0 < par2) {
            final int j1 = par0;
            par0 = par2;
            par2 = j1;
        }
        if (par1 < par3) {
            final int j1 = par1;
            par1 = par3;
            par3 = j1;
        }
        final float f = (par4 >> 24 & 0xFF) / 255.0f;
        final float f2 = (par4 >> 16 & 0xFF) / 255.0f;
        final float f3 = (par4 >> 8 & 0xFF) / 255.0f;
        final float f4 = (par4 & 0xFF) / 255.0f;
        final BufferBuilder tessellator = Tessellator.func_178181_a().func_178180_c();
        GlStateManager.func_179131_c(f2, f3, f4, f);
        tessellator.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        tessellator.func_181662_b((double)par0, (double)par3, par5).func_181675_d();
        tessellator.func_181662_b((double)par2, (double)par3, par5).func_181675_d();
        tessellator.func_181662_b((double)par2, (double)par1, par5).func_181675_d();
        tessellator.func_181662_b((double)par0, (double)par1, par5).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
    
    private Map<Long, TextBlockClient> getMessages() {
        final Map<Long, TextBlockClient> messages = new TreeMap<Long, TextBlockClient>();
        final long time = System.currentTimeMillis();
        for (final Map.Entry<Long, TextBlockClient> entry : this.messages.entrySet()) {
            if (time > entry.getKey() + 10000L) {
                continue;
            }
            messages.put(entry.getKey(), entry.getValue());
        }
        return this.messages = messages;
    }
}
