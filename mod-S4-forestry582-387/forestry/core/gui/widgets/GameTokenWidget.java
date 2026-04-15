// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import forestry.core.utils.SoundUtil;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import forestry.core.gui.tooltips.ToolTip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import forestry.core.render.TextureManagerForestry;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import forestry.core.tiles.EscritoireGameToken;
import net.minecraft.init.Items;
import forestry.core.tiles.EscritoireGame;
import net.minecraft.item.ItemStack;

public class GameTokenWidget extends Widget
{
    private final ItemStack HIDDEN_TOKEN;
    private final EscritoireGame game;
    private final int index;
    
    public GameTokenWidget(final EscritoireGame game, final WidgetManager manager, final int xPos, final int yPos, final int index) {
        super(manager, xPos, yPos);
        this.HIDDEN_TOKEN = new ItemStack(Items.field_151122_aG);
        this.game = game;
        this.index = index;
    }
    
    @Nullable
    private EscritoireGameToken getToken() {
        return this.game.getToken(this.index);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int startX, final int startY) {
        final EscritoireGameToken token = this.getToken();
        if (token == null) {
            return;
        }
        final int tokenColour = token.getTokenColour();
        final float colorR = (tokenColour >> 16 & 0xFF) / 255.0f;
        final float colorG = (tokenColour >> 8 & 0xFF) / 255.0f;
        final float colorB = (tokenColour & 0xFF) / 255.0f;
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.manager.gui.textureFile);
        GlStateManager.func_179126_j();
        GlStateManager.func_179124_c(colorR, colorG, colorB);
        this.manager.gui.func_73729_b(startX + this.xPos, startY + this.yPos, 228, 0, 22, 22);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        ItemStack tokenStack = this.HIDDEN_TOKEN;
        if (token.isVisible()) {
            tokenStack = token.getTokenStack();
        }
        GuiUtil.drawItemStack(this.manager.gui, tokenStack, startX + this.xPos + 3, startY + this.yPos + 3);
        GlStateManager.func_179097_i();
        TextureManagerForestry.getInstance().bindGuiTextureMap();
        for (final String ident : this.getToken().getOverlayIcons()) {
            final TextureAtlasSprite icon = TextureManagerForestry.getInstance().getDefault(ident);
            this.manager.gui.func_175175_a(startX + this.xPos + 3, startY + this.yPos + 3, icon, 16, 16);
        }
        GlStateManager.func_179126_j();
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final EscritoireGameToken token = this.getToken();
        if (token == null || !token.isVisible()) {
            return null;
        }
        final ToolTip tooltip = new ToolTip();
        tooltip.add(token.getTooltip());
        return tooltip;
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        this.game.choose(this.index);
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(this.index, 0));
        SoundUtil.playButtonClick();
    }
}
