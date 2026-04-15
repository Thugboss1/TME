// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraft.client.renderer.RenderItem;
import vazkii.botania.client.gui.lexicon.GuiLexiconEntry;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.api.lexicon.ILexicon;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import java.util.Iterator;
import org.lwjgl.input.Mouse;
import java.util.Arrays;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.common.eventhandler.Event;
import java.util.List;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.helper.RenderHelper;
import java.util.function.Function;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.LexiconPage;

public class PageRecipe extends LexiconPage
{
    int relativeMouseX;
    int relativeMouseY;
    ItemStack tooltipStack;
    ItemStack tooltipContainerStack;
    boolean tooltipEntry;
    static boolean mouseDownLastTick;
    
    public PageRecipe(final String unlocalizedName) {
        super(unlocalizedName);
        this.tooltipStack = ItemStack.field_190927_a;
        this.tooltipContainerStack = ItemStack.field_190927_a;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        this.renderRecipe(gui, this.relativeMouseX = mx, this.relativeMouseY = my);
        final int width = gui.getWidth() - 30;
        final int height = gui.getHeight();
        final int x = gui.getLeft() + 16;
        final int y = gui.getTop() + height - 40;
        PageText.renderText(x, y, width, height, this.getUnlocalizedName());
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
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            final int tooltipHeight = tooltipData.size() * 10 + 2;
            final int tooltipWidth = parsedTooltip.stream().map((Function<? super Object, ? extends Integer>)font::func_78256_a).max((a, b) -> a - b).orElse(0);
            final int rmx = mx + 12;
            final int rmy = my - 12;
            RenderHelper.renderTooltip(mx, my, parsedTooltip);
            GlStateManager.func_179097_i();
            MinecraftForge.EVENT_BUS.post((Event)new RenderTooltipEvent.PostBackground(this.tooltipStack, (List)parsedTooltip, rmx, rmy, font, tooltipWidth, tooltipHeight));
            MinecraftForge.EVENT_BUS.post((Event)new RenderTooltipEvent.PostText(this.tooltipStack, (List)parsedTooltip, rmx, rmy, font, tooltipWidth, tooltipHeight));
            GlStateManager.func_179126_j();
            int tooltipY = 8 + tooltipData.size() * 11;
            if (this.tooltipEntry) {
                RenderHelper.renderTooltipOrange(mx, my + tooltipY, Collections.singletonList(TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.clickToRecipe", new Object[0])));
                tooltipY += 18;
            }
            if (!this.tooltipContainerStack.func_190926_b()) {
                RenderHelper.renderTooltipGreen(mx, my + tooltipY, Arrays.asList(TextFormatting.AQUA + I18n.func_135052_a("botaniamisc.craftingContainer", new Object[0]), this.tooltipContainerStack.func_82833_r()));
            }
        }
        final ItemStack field_190927_a = ItemStack.field_190927_a;
        this.tooltipContainerStack = field_190927_a;
        this.tooltipStack = field_190927_a;
        this.tooltipEntry = false;
        GlStateManager.func_179084_k();
        PageRecipe.mouseDownLastTick = Mouse.isButtonDown(0);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItemAtAngle(final IGuiLexiconEntry gui, float angle, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        final ItemStack workStack = stack.func_77946_l();
        if (workStack.func_77952_i() == 32767 || workStack.func_77952_i() == -1) {
            workStack.func_77964_b(0);
        }
        angle -= 90.0f;
        final int radius = 32;
        final double xPos = gui.getLeft() + Math.cos(angle * 3.141592653589793 / 180.0) * radius + gui.getWidth() / 2 - 8.0;
        final double yPos = gui.getTop() + Math.sin(angle * 3.141592653589793 / 180.0) * radius + 53.0;
        this.renderItem(gui, xPos, yPos, workStack, false);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItemAtGridPos(final IGuiLexiconEntry gui, final int x, final int y, ItemStack stack, final boolean accountForContainer) {
        if (stack.func_190926_b()) {
            return;
        }
        stack = stack.func_77946_l();
        if (stack.func_77952_i() == 32767) {
            stack.func_77964_b(0);
        }
        final int xPos = gui.getLeft() + x * 29 + 7 + ((y == 0 && x == 3) ? 10 : 0);
        final int yPos = gui.getTop() + y * 29 + 24 - ((y == 0) ? 7 : 0);
        final ItemStack stack2 = stack.func_77946_l();
        if (stack2.func_77952_i() == -1) {
            stack2.func_77964_b(0);
        }
        this.renderItem(gui, xPos, yPos, stack2, accountForContainer);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItem(final IGuiLexiconEntry gui, final double xPos, final double yPos, final ItemStack stack, final boolean accountForContainer) {
        final RenderItem render = Minecraft.func_71410_x().func_175599_af();
        final boolean mouseDown = Mouse.isButtonDown(0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        net.minecraft.client.renderer.RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(xPos, yPos, 0.0);
        render.func_180450_b(stack, 0, 0);
        render.func_175030_a(Minecraft.func_71410_x().field_71466_p, stack, 0, 0);
        GlStateManager.func_179121_F();
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
        final int xpi = (int)xPos;
        final int ypi = (int)yPos;
        if (this.relativeMouseX >= xpi && this.relativeMouseY >= ypi && this.relativeMouseX <= xpi + 16 && this.relativeMouseY <= ypi + 16) {
            this.tooltipStack = stack;
            final LexiconRecipeMappings.EntryData data = LexiconRecipeMappings.getDataForStack(this.tooltipStack);
            final ItemStack book = PlayerHelper.getFirstHeldItemClass((EntityPlayer)Minecraft.func_71410_x().field_71439_g, ILexicon.class);
            if (data != null && (data.entry != gui.getEntry() || data.page != gui.getPageOn()) && book != null && ((ILexicon)book.func_77973_b()).isKnowledgeUnlocked(book, data.entry.getKnowledgeType())) {
                this.tooltipEntry = true;
                if (!PageRecipe.mouseDownLastTick && mouseDown && GuiScreen.func_146272_n()) {
                    final GuiLexiconEntry newGui = new GuiLexiconEntry(data.entry, (GuiScreen)gui);
                    newGui.page = data.page;
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)newGui);
                }
            }
            else {
                this.tooltipEntry = false;
            }
            if (accountForContainer) {
                final ItemStack containerStack = stack.func_77973_b().getContainerItem(stack);
                if (!containerStack.func_190926_b()) {
                    this.tooltipContainerStack = containerStack;
                }
            }
        }
        GlStateManager.func_179140_f();
    }
    
    static {
        PageRecipe.mouseDownLastTick = false;
    }
}
