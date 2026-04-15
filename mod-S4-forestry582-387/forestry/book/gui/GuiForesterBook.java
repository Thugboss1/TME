// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui;

import java.util.Collections;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.text.TextFormatting;
import forestry.book.gui.buttons.GuiButtonBack;
import net.minecraft.client.gui.GuiButton;
import forestry.book.gui.buttons.GuiButtonPage;
import forestry.api.book.IForesterBook;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.IGuiSizable;
import forestry.core.gui.GuiWindow;

@SideOnly(Side.CLIENT)
public abstract class GuiForesterBook extends GuiWindow implements IGuiSizable
{
    public static final ResourceLocation TEXTURE;
    static final int LEFT_PAGE_START_X = 16;
    static final int RIGHT_PAGE_START_X = 132;
    static final int PAGE_START_Y = 12;
    static final int LEFT_PAGE_START_Y = 25;
    static final int RIGHT_PAGE_START_Y = 12;
    public static final int PAGE_WIDTH = 108;
    public static final int PAGE_HEIGHT = 155;
    private static final int X_SIZE = 256;
    private static final int Y_SIZE = 181;
    @Nullable
    private static GuiForesterBook guiScreen;
    protected final IForesterBook book;
    
    protected GuiForesterBook(final IForesterBook book) {
        super(256, 181);
        this.book = book;
        setGuiScreen(this);
    }
    
    public IForesterBook getBook() {
        return this.book;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        if (this.hasButtons()) {
            final GuiButtonPage leftButton = (GuiButtonPage)this.func_189646_b((GuiButton)new GuiButtonPage(0, this.guiLeft + 24, this.guiTop + 181 - 20, true));
            final GuiButtonPage rightButton = (GuiButtonPage)this.func_189646_b((GuiButton)new GuiButtonPage(1, this.guiLeft + 256 - 44, this.guiTop + 181 - 20, false));
            final GuiButtonBack backButton = (GuiButtonBack)this.func_189646_b((GuiButton)new GuiButtonBack(2, this.guiLeft + 128 - 12, this.guiTop + 181 - 20));
            this.initButtons(leftButton, rightButton, backButton);
        }
    }
    
    protected boolean hasButtons() {
        return true;
    }
    
    protected void initButtons(final GuiButtonPage leftButton, final GuiButtonPage rightButton, final GuiButtonBack backButton) {
    }
    
    @Override
    public boolean func_73868_f() {
        return false;
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        final TextureManager manager = this.field_146297_k.field_71446_o;
        manager.func_110577_a(GuiForesterBook.TEXTURE);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, 256, 181);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        final boolean unicode = this.field_146289_q.func_82883_a();
        this.field_146289_q.func_78264_a(true);
        this.func_73732_a(this.field_146289_q, TextFormatting.UNDERLINE + this.getTitle(), this.guiLeft + 16 + 52, this.guiTop + 12, 13882323);
        this.drawText();
        this.field_146289_q.func_78264_a(unicode);
        this.drawTooltips(mouseX, mouseY);
    }
    
    @Override
    protected void drawTooltips(final int mouseX, final int mouseY) {
        super.drawTooltips(mouseX, mouseY);
        final InventoryPlayer playerInv = this.field_146297_k.field_71439_g.field_71071_by;
        if (playerInv.func_70445_o().func_190926_b()) {
            final List<String> tooltip = this.getTooltip(mouseX, mouseY);
            if (!tooltip.isEmpty()) {
                final ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k);
                GuiUtils.drawHoveringText((List)tooltip, mouseX, mouseY, scaledresolution.func_78326_a(), scaledresolution.func_78328_b(), -1, this.field_146289_q);
            }
        }
    }
    
    protected void drawText() {
    }
    
    protected List<String> getTooltip(final int mouseX, final int mouseY) {
        return Collections.emptyList();
    }
    
    protected abstract String getTitle();
    
    @Nullable
    public static GuiForesterBook getGuiScreen() {
        return GuiForesterBook.guiScreen;
    }
    
    public static void setGuiScreen(@Nullable final GuiForesterBook guiScreen) {
        GuiForesterBook.guiScreen = guiScreen;
    }
    
    static {
        TEXTURE = new ResourceLocation("forestry", "textures/gui/almanac/almanac.png");
    }
}
