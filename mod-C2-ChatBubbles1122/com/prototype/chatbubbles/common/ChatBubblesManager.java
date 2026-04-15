// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.chatbubbles.common;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.prototype.chatbubbles.common.message.Result;
import com.google.common.base.Strings;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.scoreboard.Team;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.prototype.chatbubbles.common.message.Message;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.text.ChatType;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import java.util.HashMap;
import com.prototype.chatbubbles.common.message.Messages;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public final class ChatBubblesManager
{
    private static final ResourceLocation CHAT_BUBBLE;
    private static final ResourceLocation CHAT_BUBBLE_TAIL;
    private static final Minecraft MINECRAFT;
    private static final int LINE_WIDTH = 4;
    private float r;
    private float g;
    private float b;
    public static final int MESSAGE_LIFE_TIME = 200;
    private final Logger logger;
    private final Map<String, Messages> map;
    
    public ChatBubblesManager(final Logger logger) {
        this.r = 0.0f;
        this.g = 0.0f;
        this.b = 0.0f;
        this.logger = logger;
        this.map = new HashMap<String, Messages>();
    }
    
    @SubscribeEvent
    public void onChatMessage(final ClientChatReceivedEvent event) {
        if (event.getType() == ChatType.SYSTEM) {
            this.addMessage(event.getMessage());
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            this.tick();
        }
    }
    
    @SubscribeEvent
    public void onrRenderPlayer(final RenderPlayerEvent.Post event) {
        try {
            final EntityPlayer player = event.getEntityPlayer();
            if (this.isRenderable((EntityLivingBase)player)) {
                final String name = player.func_70005_c_();
                if (name.length() > 0) {
                    this.r = (128.0f + name.charAt(0) % ' ' * 4) / 256.0f;
                }
                if (name.length() > 1) {
                    this.g = (128.0f + name.charAt(1) % ' ' * 4) / 256.0f;
                }
                if (name.length() > 2) {
                    this.b = (128.0f + name.charAt(2) % ' ' * 4) / 256.0f;
                }
                final int currentTime = ChatBubblesManager.MINECRAFT.field_71456_v.func_73834_c();
                final Messages playerMessages = this.getPlayerMessages(name);
                if (playerMessages != null && !playerMessages.isEmpty()) {
                    final List<Message> messageList = playerMessages.getMessages();
                    int lines = 2;
                    for (final Message message : messageList) {
                        final String[] messages = message.getMessages();
                        final float remainingTime = (float)(200 - (currentTime - message.getUpdateCounter()));
                        this.renderMessage(player, event.getX(), event.getY(), event.getZ(), messages, lines, remainingTime);
                        lines = lines + messages.length + 1;
                    }
                }
            }
        }
        catch (final Exception ex) {
            this.logger.error("Exception when render chat bubbles", (Throwable)ex);
        }
    }
    
    private void renderMessage(final EntityPlayer player, final double x, double y, final double z, final String[] messages, int lines, final float remainingTime) {
        final RenderManager renderManager = ChatBubblesManager.MINECRAFT.func_175598_ae();
        final FontRenderer fontRenderer = renderManager.func_78716_a();
        final float scaleFactor = 1.6f;
        final float scale = 0.02666667f;
        final float viewerYaw = renderManager.field_78735_i;
        final float viewerPitch = renderManager.field_78732_j;
        final boolean isThirdPersonFrontal = renderManager.field_78733_k.field_74320_O == 2;
        y += player.field_70131_O + 0.5f - (player.func_70093_af() ? 0.25f : 0.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
        GlStateManager.func_179137_b(x, y + 1.399999976158142, z);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(-viewerYaw, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((isThirdPersonFrontal ? -1 : 1) * viewerPitch, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179106_n();
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179152_a(-0.02666667f, -0.02666667f, 0.02666667f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        int maxWidth = 8;
        for (int t = messages.length - 1; t >= 0; --t) {
            final int width = fontRenderer.func_78256_a(messages[t]) / 2;
            if (width > maxWidth) {
                maxWidth = width;
            }
        }
        final int left = -maxWidth + 1;
        final int right = maxWidth;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final int top = -(lines + messages.length - 1) * 9 + 2;
        final int bottom = -lines * 9 + 6;
        float alphaFadeFactor = 1.0f;
        if (remainingTime < 20.0f) {
            alphaFadeFactor = remainingTime / 20.0f;
            alphaFadeFactor *= alphaFadeFactor;
        }
        GL11.glEnable(32823);
        GlStateManager.func_179136_a(1.0f, 5.0f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        this.drawBubble(1.0f, 1.0f, 1.0f, Math.min(alphaFadeFactor, 0.25f), (float)top, (float)bottom, (float)left, (float)right, tessellator, 5.0f);
        GlStateManager.func_179136_a(1.0f, 3.0f);
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
        this.drawBubble(this.r, this.g, this.b, alphaFadeFactor, (float)top, (float)bottom, (float)left, (float)right, tessellator, 3.0f);
        for (int t2 = messages.length - 1; t2 >= 0; --t2) {
            GlStateManager.func_179136_a(1.0f, 1.0f);
            GlStateManager.func_179097_i();
            final int offset = -lines * 9;
            alphaFadeFactor = Math.max(alphaFadeFactor, 0.016f);
            int textFade = (int)(alphaFadeFactor * 255.0f);
            final int textFadeBG = Math.min(textFade, 127) << 24;
            textFade <<= 24;
            fontRenderer.func_78276_b(messages[t2], -maxWidth, offset, textFadeBG);
            GlStateManager.func_179126_j();
            GlStateManager.func_179132_a(true);
            fontRenderer.func_78276_b(messages[t2], -maxWidth, offset, textFade);
            ++lines;
        }
        GL11.glDisable(32823);
        GlStateManager.func_179127_m();
        GlStateManager.func_179145_e();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179098_w();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    private boolean isRenderable(final EntityLivingBase entity) {
        final EntityPlayerSP entityplayersp = ChatBubblesManager.MINECRAFT.field_71439_g;
        final boolean flag = !entity.func_98034_c((EntityPlayer)entityplayersp);
        final double distanceSq = entityplayersp.func_70068_e((Entity)entity);
        final double maxDistance = entity.func_70093_af() ? 16.0 : 32.0;
        if (entity != entityplayersp) {
            final Team team = entity.func_96124_cp();
            final Team team2 = entityplayersp.func_96124_cp();
            if (team != null) {
                final Team.EnumVisible visible = team.func_178770_i();
                switch (visible) {
                    case ALWAYS: {
                        return flag;
                    }
                    case NEVER: {
                        return false;
                    }
                    case HIDE_FOR_OTHER_TEAMS: {
                        return (team2 == null) ? flag : (team.func_142054_a(team2) && (team.func_98297_h() || flag));
                    }
                    case HIDE_FOR_OWN_TEAM: {
                        return (team2 == null) ? flag : (!team.func_142054_a(team2) && flag);
                    }
                    default: {
                        return true;
                    }
                }
            }
        }
        return flag && distanceSq < maxDistance * maxDistance;
    }
    
    public void tick() {
        if (!this.map.isEmpty()) {
            final int time = ChatBubblesManager.MINECRAFT.field_71456_v.func_73834_c();
            this.map.entrySet().removeIf(entry -> {
                final Messages messages = entry.getValue();
                if (messages.isEmpty()) {
                    return true;
                }
                else {
                    final List<Message> messageList = messages.getMessages();
                    while (!messageList.isEmpty() && time - ((Message)messageList.get(messageList.size() - 1)).getUpdateCounter() >= 200) {
                        messageList.remove(messageList.size() - 1);
                    }
                    return messages.isEmpty();
                }
            });
        }
    }
    
    public void addMessage(final ITextComponent component) {
        final String message = component.func_150260_c();
        if (!Strings.isNullOrEmpty(message)) {
            final Result result = Messages.parseMessage(Messages.stripColor(message));
            if (result != null && ChatBubblesManager.MINECRAFT.field_71439_g != null && !ChatBubblesManager.MINECRAFT.field_71439_g.func_70005_c_().equals(result.getName())) {
                final Messages messages = this.map.computeIfAbsent(result.getName(), name -> new Messages());
                messages.add(result.toMessage(ChatBubblesManager.MINECRAFT.field_71456_v.func_73834_c()));
            }
        }
    }
    
    public Messages getPlayerMessages(final String name) {
        return this.map.get(name);
    }
    
    private void drawBubble(final float r, final float g, final float b, final float a, final float top, final float bottom, final float left, final float right, final Tessellator t, final float offset) {
        this.bindTexture(ChatBubblesManager.CHAT_BUBBLE);
        final BufferBuilder buffer = t.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0625, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0625, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(0.9375, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)top, 0.0).func_187315_a(0.9375, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)(left - 4.0f), (double)top, 0.0).func_187315_a(0.0, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(left - 4.0f), (double)bottom, 0.0).func_187315_a(0.0, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0625, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0625, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)right, (double)top, 0.0).func_187315_a(0.9375, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(0.9375, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(right + 4.0f), (double)bottom, 0.0).func_187315_a(1.0, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(right + 4.0f), (double)top, 0.0).func_187315_a(1.0, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)left, (double)(top - 4.0f), 0.0).func_187315_a(0.0625, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0625, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)top, 0.0).func_187315_a(0.9375, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)(top - 4.0f), 0.0).func_187315_a(0.9375, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0625, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)(bottom + 4.0f), 0.0).func_187315_a(0.0625, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(-2.0, (double)(bottom + 4.0f), 0.0).func_187315_a(0.5, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(-2.0, (double)bottom, 0.0).func_187315_a(0.5, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b(-2.0, (double)bottom, 0.0).func_187315_a(0.5, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(-2.0, (double)(bottom + 4.0f), 0.0).func_187315_a(0.5, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(6.0, (double)(bottom + 4.0f), 0.0).func_187315_a(0.625, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(6.0, (double)bottom, 0.0).func_187315_a(0.625, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b(6.0, (double)bottom, 0.0).func_187315_a(0.625, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(6.0, (double)(bottom + 4.0f), 0.0).func_187315_a(0.625, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)(bottom + 4.0f), 0.0).func_187315_a(0.9375, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(0.9375, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)(left - 4.0f), (double)(top - 4.0f), 0.0).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(left - 4.0f), (double)top, 0.0).func_187315_a(0.0, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0625, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)(top - 4.0f), 0.0).func_187315_a(0.0625, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)right, (double)(top - 4.0f), 0.0).func_187315_a(0.9375, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)top, 0.0).func_187315_a(0.9375, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(right + 4.0f), (double)top, 0.0).func_187315_a(1.0, 0.125).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(right + 4.0f), (double)(top - 4.0f), 0.0).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)(left - 4.0f), (double)bottom, 0.0).func_187315_a(0.0, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(left - 4.0f), (double)(bottom + 4.0f), 0.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)(bottom + 4.0f), 0.0).func_187315_a(0.0625, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0625, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(0.9375, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)right, (double)(bottom + 4.0f), 0.0).func_187315_a(0.9375, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(right + 4.0f), (double)(bottom + 4.0f), 0.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(right + 4.0f), (double)bottom, 0.0).func_187315_a(1.0, 0.875).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        GlStateManager.func_179136_a(1.0f, offset - 1.0f);
        this.bindTexture(ChatBubblesManager.CHAT_BUBBLE_TAIL);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b(-2.0, (double)(bottom + 4.0f), 0.0).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(-2.0, (double)(bottom + 4.0f + 8.0f), 0.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(6.0, (double)(bottom + 4.0f + 8.0f), 0.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(6.0, (double)(bottom + 4.0f), 0.0).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
    }
    
    private void bindTexture(final ResourceLocation location) {
        ChatBubblesManager.MINECRAFT.func_110434_K().func_110577_a(location);
    }
    
    public Logger getLogger() {
        return this.logger;
    }
    
    static {
        CHAT_BUBBLE = new ResourceLocation("chatbubbles", "textures/chatbubble.png");
        CHAT_BUBBLE_TAIL = new ResourceLocation("chatbubbles", "textures/chatbubbletail.png");
        MINECRAFT = Minecraft.func_71410_x();
    }
}
