// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraft.client.renderer.RenderItem;
import vazkii.botania.client.gui.lexicon.GuiLexiconEntry;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureManager;
import org.lwjgl.input.Mouse;
import net.minecraft.entity.EntityList;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class PageShedding extends PageEntity
{
    private static final ResourceLocation sheddingOverlay;
    private final ItemStack shedStack;
    private ItemStack tooltipStack;
    private boolean tooltipEntry;
    private static boolean mouseDownLastTick;
    
    public PageShedding(final String unlocalizedName, final String entity, final int size, final ItemStack shedStack) {
        super(unlocalizedName, entity, size);
        this.tooltipStack = ItemStack.field_190927_a;
        this.shedStack = shedStack;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        this.prepDummy();
        this.relativeMouseX = mx;
        this.relativeMouseY = my;
        final int stack_x = gui.getLeft() + gui.getWidth() / 2 - 8;
        final int stack_y = gui.getTop() + gui.getHeight() - 40 - 18 - 5;
        final int entity_scale = this.getEntityScale(this.size);
        final int entity_x = gui.getLeft() + gui.getWidth() / 2;
        final int entity_y = gui.getTop() + gui.getHeight() / 2 + MathHelper.func_76141_d(this.dummyEntity.field_70131_O * entity_scale / 2.0f) - 29;
        this.renderEntity(gui, this.dummyEntity, entity_x, entity_y, entity_scale, (float)(this.dummyEntity.field_70173_aa * 2));
        this.renderItem(gui, stack_x, stack_y, this.shedStack);
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        render.func_110577_a(PageShedding.sheddingOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        if (!this.tooltipStack.func_190926_b()) {
            final List<String> tooltipData = this.tooltipStack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
            final List<String> parsedTooltip = new ArrayList<String>();
            boolean first = true;
            for (String s_ : tooltipData) {
                final String s = s_;
                if (!first) {
                    s_ = TextFormatting.GRAY + s;
                }
                parsedTooltip.add(s_);
                first = false;
            }
            RenderHelper.renderTooltip(mx, my, parsedTooltip);
            final int tooltipY = 8 + tooltipData.size() * 11;
            if (this.tooltipEntry) {
                RenderHelper.renderTooltipOrange(mx, my + tooltipY, Collections.singletonList(TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.clickToRecipe", new Object[0])));
            }
        }
        else if (this.tooltipEntity) {
            final List<String> parsedTooltip2 = new ArrayList<String>();
            parsedTooltip2.add(EntityList.func_75621_b(this.dummyEntity));
            RenderHelper.renderTooltip(mx, my, parsedTooltip2);
        }
        this.tooltipStack = ItemStack.field_190927_a;
        final boolean b = false;
        this.tooltipEntity = b;
        this.tooltipEntry = b;
        GlStateManager.func_179084_k();
        PageShedding.mouseDownLastTick = Mouse.isButtonDown(0);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItem(final IGuiLexiconEntry gui, final int xPos, final int yPos, final ItemStack stack) {
        final RenderItem render = Minecraft.func_71410_x().func_175599_af();
        final boolean mouseDown = Mouse.isButtonDown(0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        net.minecraft.client.renderer.RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        render.func_180450_b(stack, xPos, yPos);
        render.func_175030_a(Minecraft.func_71410_x().field_71466_p, stack, xPos, yPos);
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
        if (this.relativeMouseX >= xPos && this.relativeMouseY >= yPos && this.relativeMouseX <= xPos + 16 && this.relativeMouseY <= yPos + 16) {
            this.tooltipStack = stack;
            final LexiconRecipeMappings.EntryData data = LexiconRecipeMappings.getDataForStack(this.tooltipStack);
            if (data != null && (data.entry != gui.getEntry() || data.page != gui.getPageOn())) {
                this.tooltipEntry = true;
                if (!PageShedding.mouseDownLastTick && mouseDown && GuiScreen.func_146272_n()) {
                    final GuiLexiconEntry newGui = new GuiLexiconEntry(data.entry, (GuiScreen)gui);
                    newGui.page = data.page;
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)newGui);
                }
            }
        }
        GlStateManager.func_179140_f();
    }
    
    @Override
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        list.add(this.shedStack);
        return list;
    }
    
    static {
        sheddingOverlay = new ResourceLocation("botania:textures/gui/sheddingOverlay.png");
        PageShedding.mouseDownLastTick = false;
    }
}
