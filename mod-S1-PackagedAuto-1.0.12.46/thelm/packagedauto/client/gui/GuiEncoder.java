// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import thelm.packagedauto.api.MiscUtil;
import thelm.packagedauto.integration.jei.PackagedAutoJEIPlugin;
import thelm.packagedauto.network.packet.PacketLoadRecipeList;
import thelm.packagedauto.network.packet.PacketSaveRecipeList;
import thelm.packagedauto.network.packet.PacketCycleRecipeType;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketSetPatternIndex;
import thelm.packagedauto.network.PacketHandler;
import java.util.Iterator;
import java.awt.Color;
import thelm.packagedauto.api.IRecipeType;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiButton;
import thelm.packagedauto.tile.TileEncoder;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.container.ContainerEncoder;

public class GuiEncoder extends GuiContainerTileBase<ContainerEncoder>
{
    public static final ResourceLocation BACKGROUND;
    
    public GuiEncoder(final ContainerEncoder container) {
        super(container);
        this.field_146999_f = 258;
        this.field_147000_g = 314;
    }
    
    @Override
    protected ResourceLocation getBackgroundTexture() {
        return GuiEncoder.BACKGROUND;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        for (int patternSlots = ((TileEncoder)((ContainerEncoder)this.container).tile).patternInventories.length, i = 0; i < patternSlots; ++i) {
            this.func_189646_b((GuiButton)new GuiButtonPatternSlot(i, this.field_147003_i + 29 + i % 10 * 18, this.field_147009_r + ((patternSlots > 10) ? 16 : 25) + i / 10 * 18));
        }
        this.func_189646_b((GuiButton)new GuiButtonRecipeType(0, this.field_147003_i + 204, this.field_147009_r + 74));
        this.func_189646_b((GuiButton)new GuiButtonSavePatterns(0, this.field_147003_i + 213, this.field_147009_r + 16, I18n.func_74838_a("tile.packagedauto.encoder.save")));
        this.func_189646_b((GuiButton)new GuiButtonLoadPatterns(0, this.field_147003_i + 213, this.field_147009_r + 34, I18n.func_74838_a("tile.packagedauto.encoder.load")));
        if (Loader.isModLoaded("jei")) {
            this.func_189646_b((GuiButton)new GuiButtonShowRecipesJEI(0, this.field_147003_i + 172, this.field_147009_r + 129));
        }
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        final IRecipeType recipeType = ((ContainerEncoder)this.container).patternInventory.recipeType;
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                final Color color = recipeType.getSlotColor(i * 9 + j);
                GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
                func_146110_a(this.field_147003_i + 8 + j * 18, this.field_147009_r + 57 + i * 18, 258.0f, 0.0f, 16, 16, 512.0f, 512.0f);
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final Color color = recipeType.getSlotColor(81 + i * 3 + j);
                GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.0f);
                func_146110_a(this.field_147003_i + 198 + j * 18, this.field_147009_r + 111 + i * 18, 258.0f, 0.0f, 16, 16, 512.0f, 512.0f);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final String s = ((ContainerEncoder)this.container).inventory.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(((ContainerEncoder)this.container).playerInventory.func_145748_c_().func_150260_c(), ((ContainerEncoder)this.container).getPlayerInvX(), ((ContainerEncoder)this.container).getPlayerInvY() - 11, 4210752);
        final String str = this.field_146289_q.func_78269_a(((ContainerEncoder)this.container).patternInventory.recipeType.getLocalizedNameShort(), 86);
        this.field_146289_q.func_78276_b(str, 212 - this.field_146289_q.func_78256_a(str) / 2, 64, 4210752);
        for (final GuiButton guibutton : this.field_146292_n) {
            if (guibutton.func_146115_a()) {
                guibutton.func_146111_b(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
                break;
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof GuiButtonPatternSlot) {
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSetPatternIndex(button.field_146127_k));
            ((TileEncoder)((ContainerEncoder)this.container).tile).setPatternIndex(button.field_146127_k);
            ((ContainerEncoder)this.container).setupSlots();
        }
        if (button instanceof GuiButtonRecipeType) {
            final boolean reverse = func_146272_n();
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketCycleRecipeType(reverse));
            ((ContainerEncoder)this.container).patternInventory.cycleRecipeType(reverse);
            ((ContainerEncoder)this.container).setupSlots();
        }
        if (button instanceof GuiButtonSavePatterns) {
            final boolean single = func_146272_n();
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSaveRecipeList(single));
        }
        if (button instanceof GuiButtonLoadPatterns) {
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketLoadRecipeList());
            ((TileEncoder)((ContainerEncoder)this.container).tile).loadRecipeList();
            ((ContainerEncoder)this.container).setupSlots();
        }
        if (button instanceof GuiButtonShowRecipesJEI) {
            MiscUtil.conditionalRunnable(() -> true, () -> () -> {
                final IRecipeType recipeType = ((ContainerEncoder)this.container).patternInventory.recipeType;
                if (recipeType != null) {
                    PackagedAutoJEIPlugin.showCategories(recipeType.getJEICategories());
                }
            }, () -> () -> {}).run();
        }
    }
    
    static {
        BACKGROUND = new ResourceLocation("packagedauto:textures/gui/encoder.png");
    }
    
    class GuiButtonPatternSlot extends GuiButton
    {
        GuiButtonPatternSlot(final int buttonId, final int x, final int y) {
            super(buttonId, x, y, 18, 18, "");
        }
        
        protected int func_146114_a(final boolean mouseOver) {
            if (((TileEncoder)((ContainerEncoder)GuiEncoder.this.container).tile).patternIndex == this.field_146127_k) {
                return 2;
            }
            return super.func_146114_a(mouseOver);
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            for (int i = 81; i < 90; ++i) {
                final ItemStack stack = (ItemStack)((TileEncoder)((ContainerEncoder)GuiEncoder.this.container).tile).patternInventories[this.field_146127_k].stacks.get(i);
                if (!stack.func_190926_b()) {
                    RenderHelper.func_74520_c();
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    mc.func_175599_af().func_175042_a(stack, this.field_146128_h + 1, this.field_146129_i + 1);
                    RenderHelper.func_74518_a();
                    break;
                }
            }
        }
        
        public void func_146111_b(final int mouseX, final int mouseY) {
            GuiEncoder.this.func_146279_a(I18n.func_74837_a("tile.packagedauto.encoder.pattern_slot", new Object[] { String.format("%02d", this.field_146127_k) }), mouseX, mouseY);
        }
    }
    
    class GuiButtonRecipeType extends GuiButton
    {
        GuiButtonRecipeType(final int buttonId, final int x, final int y) {
            super(buttonId, x, y, 18, 18, "");
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            final IRecipeType recipeType = ((ContainerEncoder)GuiEncoder.this.container).patternInventory.recipeType;
            if (recipeType != null) {
                final Object rep = recipeType.getRepresentation();
                if (rep instanceof TextureAtlasSprite) {
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
                    this.func_175175_a(this.field_146128_h + 1, this.field_146129_i + 1, (TextureAtlasSprite)rep, 16, 16);
                }
                if (rep instanceof ItemStack) {
                    RenderHelper.func_74520_c();
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    mc.func_175599_af().func_175042_a((ItemStack)rep, this.field_146128_h + 1, this.field_146129_i + 1);
                    RenderHelper.func_74518_a();
                }
            }
        }
        
        public void func_146111_b(final int mouseX, final int mouseY) {
            GuiEncoder.this.func_146279_a(I18n.func_74838_a("tile.packagedauto.encoder.change_recipe_type"), mouseX, mouseY);
        }
    }
    
    class GuiButtonSavePatterns extends GuiButton
    {
        GuiButtonSavePatterns(final int buttonId, final int x, final int y, final String text) {
            super(buttonId, x, y, 38, 18, text);
        }
        
        public void func_146111_b(final int mouseX, final int mouseY) {
            if (GuiScreen.func_146272_n()) {
                GuiEncoder.this.func_146279_a(I18n.func_74838_a("tile.packagedauto.encoder.save_single"), mouseX, mouseY);
            }
        }
    }
    
    class GuiButtonLoadPatterns extends GuiButton
    {
        GuiButtonLoadPatterns(final int buttonId, final int x, final int y, final String text) {
            super(buttonId, x, y, 38, 18, text);
        }
    }
    
    class GuiButtonShowRecipesJEI extends GuiButton
    {
        GuiButtonShowRecipesJEI(final int buttonId, final int x, final int y) {
            super(buttonId, x, y, 22, 16, "");
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            if (this.field_146125_m) {
                this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
                this.func_146119_b(mc, mouseX, mouseY);
            }
        }
        
        public void func_146111_b(final int mouseX, final int mouseY) {
            final IRecipeType recipeType = ((ContainerEncoder)GuiEncoder.this.container).patternInventory.recipeType;
            if (recipeType != null && !recipeType.getJEICategories().isEmpty()) {
                GuiEncoder.this.func_146279_a(I18n.func_74838_a("jei.tooltip.show.recipes"), mouseX, mouseY);
            }
        }
    }
}
