// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.world.World;
import codechicken.lib.data.MCDataOutput;
import java.io.IOException;
import com.brandon3055.draconicevolution.integration.ModHelper;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffect;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.api.fusioncrafting.ICraftingInjector;
import com.brandon3055.draconicevolution.client.render.effect.RenderEnergyBolt;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.Gui;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntryWrapper;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.draconicevolution.api.OreDictHelper;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import java.util.LinkedList;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import java.util.Random;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffectRenderer;
import net.minecraft.client.gui.GuiButton;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.inventory.ContainerFusionCraftingCore;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

@SideOnly(Side.CLIENT)
public class GuiFusionCraftingCore extends ModularGuiContainer<ContainerFusionCraftingCore>
{
    private final EntityPlayer player;
    private final TileFusionCraftingCore tile;
    private IFusionRecipe currentRecipe;
    private IFusionRecipe lastRecipe;
    private String canCraft;
    private GuiButton startCrafting;
    private GuiEffectRenderer guiEffectRenderer;
    private Random rand;
    private int[] boltStats;
    
    public GuiFusionCraftingCore(final EntityPlayer player, final TileFusionCraftingCore tile) {
        super((Container)new ContainerFusionCraftingCore(player, tile));
        this.currentRecipe = null;
        this.lastRecipe = null;
        this.canCraft = "";
        this.guiEffectRenderer = new GuiEffectRenderer();
        this.rand = new Random();
        this.boltStats = new int[] { 0, 0, 0, 0, 0, 0 };
        this.player = player;
        this.tile = tile;
        this.field_146999_f = 180;
        this.field_147000_g = 200;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.startCrafting = new StartButton(0, this.field_146294_l / 2 - 40, this.field_147009_r + 93, 80, 14, I18n.func_135052_a("gui.de.button.start", new Object[0])));
        this.startCrafting.field_146125_m = false;
        this.initRecipeComponents();
    }
    
    public void initRecipeComponents() {
        this.manager.removeByGroup("RECIPE_ELEMENTS");
        if (this.currentRecipe == null) {
            return;
        }
        final List ingredients = this.currentRecipe.getRecipeIngredients();
        final int nColumns = (ingredients.size() > 16) ? 4 : 2;
        final LinkedList<MGuiList> iColumns = new LinkedList<MGuiList>();
        for (int i = 0; i < nColumns; ++i) {
            final int x = (nColumns == 2) ? (15 + i * 130) : (6 + i % 2 * 19 + i / 2 * 129);
            final MGuiList list = new MGuiList((IModularGui)this, this.guiLeft() + x, this.guiTop() + 8, 20, 98).setScrollingEnabled(false);
            list.addChild((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, list.xPos, list.yPos - 1, list.xSize, list.ySize + 2).setBorderColour(-5635841).setFillColour(0));
            final MGuiList list2 = list;
            final MGuiList list3 = list;
            final int n = 0;
            list3.bottomPadding = n;
            list2.topPadding = n;
            iColumns.add((MGuiList)this.addElement((MGuiElementBase)list));
        }
        int i = 0;
        for (final Object ingredient : ingredients) {
            final ItemStack ingredStack = OreDictHelper.resolveObject(ingredient);
            final MGuiList column = iColumns.get((iColumns.size() == 4) ? (i % 4) : (i % 2));
            column.addEntry((MGuiListEntry)new MGuiListEntryWrapper((IModularGui)this, (MGuiElementBase)new MGuiStackIcon((IModularGui)this, 0, 0, 16, 16, new StackReference(ingredStack)).setDrawHoverHighlight(true)));
            column.sortEvenSpacing(true);
            ++i;
        }
        this.manager.initElements();
    }
    
    private MGuiElementBase addElement(final MGuiElementBase elementBase) {
        return this.manager.add(elementBase.addToGroup("RECIPE_ELEMENTS"));
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GuiHelper.drawGuiBaseBackground((Gui)this, this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g);
        GuiHelper.drawColouredRect(this.field_147003_i + 3, this.field_147009_r + 3, this.field_146999_f - 6, 110, -16711681);
        GuiHelper.drawColouredRect(this.field_147003_i + 4, this.field_147009_r + 4, this.field_146999_f - 8, 108, -16777216);
        if (this.currentRecipe != null && this.canCraft != null && this.canCraft.equals("true")) {
            GuiHelper.drawColouredRect(this.field_147003_i + this.field_146999_f / 2 - 10, this.field_147009_r + 24, 20, 64, -16711681);
            GuiHelper.drawColouredRect(this.field_147003_i + this.field_146999_f / 2 - 9, this.field_147009_r + 25, 18, 62, -16777216);
        }
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.fusionCraftingCore.name", new Object[0]), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 5, 65535);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture("textures/gui/fusion_crafting.png");
        GuiHelper.drawPlayerSlots((Gui)this, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 115, true);
        if (this.currentRecipe == null || this.canCraft == null || !this.canCraft.equals("true")) {
            this.func_73729_b(this.field_147003_i + this.field_146999_f / 2 - 9, this.field_147009_r + 25, 138, 0, 18, 18);
            if (this.tile.func_70301_a(1) != null) {
                this.func_73729_b(this.field_147003_i + this.field_146999_f / 2 - 9, this.field_147009_r + 69, 138, 0, 18, 18);
            }
        }
        if (this.currentRecipe != null) {
            GuiHelper.drawStack2D(this.currentRecipe.getRecipeOutput(this.tile.getStackInCore(0)), this.field_146297_k, this.field_147003_i + this.field_146999_f / 2 - 8, this.field_147009_r + 70, 16.0f);
            if (this.tile.isCrafting.value && this.tile.craftingStage.value > 0) {
                GlStateManager.func_179132_a(false);
                double charge = this.tile.craftingStage.value / 1000.0;
                if (charge > 1.0) {
                    charge = 1.0;
                }
                final int size = (int)((1.0 - charge) * 98.0);
                RenderEnergyBolt.renderBoltBetween(new Vec3D((double)(this.field_147003_i + 16 + this.boltStats[0]), (double)(this.field_147009_r + 106), 0.0), new Vec3D((double)(this.field_147003_i + 16 + this.boltStats[1]), (double)(this.field_147009_r + 8 + size), 0.0), 1.0, charge * 10.0, 10, this.boltStats[2], true);
                RenderEnergyBolt.renderBoltBetween(new Vec3D((double)(this.field_147003_i + 16 + this.boltStats[3]), (double)(this.field_147009_r + 106), 0.0), new Vec3D((double)(this.field_147003_i + 16 + this.boltStats[4]), (double)(this.field_147009_r + 8 + size), 0.0), 1.0, charge * 10.0, 10, this.boltStats[5], true);
                RenderEnergyBolt.renderBoltBetween(new Vec3D((double)(this.field_147003_i + this.field_146999_f - 34 + this.boltStats[0]), (double)(this.field_147009_r + 106), 0.0), new Vec3D((double)(this.field_147003_i + this.field_146999_f - 34 + this.boltStats[1]), (double)(this.field_147009_r + 8 + size), 0.0), 1.0, charge * 10.0, 10, this.boltStats[2], true);
                RenderEnergyBolt.renderBoltBetween(new Vec3D((double)(this.field_147003_i + this.field_146999_f - 34 + this.boltStats[3]), (double)(this.field_147009_r + 106), 0.0), new Vec3D((double)(this.field_147003_i + this.field_146999_f - 34 + this.boltStats[4]), (double)(this.field_147009_r + 8 + size), 0.0), 1.0, charge * 10.0, 10, this.boltStats[5], true);
                GlStateManager.func_179132_a(true);
            }
            if (this.tile.isCrafting.value && this.tile.craftingStage.value >= 0) {
                final int state = this.tile.craftingStage.value;
                final String status = (state > 1000) ? I18n.func_135052_a("gui.fusionCrafting.crafting.info", new Object[0]) : I18n.func_135052_a("gui.fusionCrafting.charging.info", new Object[0]);
                final double d = (state > 1000) ? ((state - 1000.0f) / 1000.0) : (state / 1000.0);
                String progress = (int)(d * 100.0) + "%";
                if (state < 1000 && func_146272_n()) {
                    long totalCharge = 0L;
                    for (final ICraftingInjector pedestal : this.tile.getInjectors()) {
                        if (pedestal.getStackInPedestal().func_190926_b()) {
                            continue;
                        }
                        totalCharge += pedestal.getInjectorCharge();
                    }
                    final long averageCharge = totalCharge / this.currentRecipe.getRecipeIngredients().size();
                    final double percentage = averageCharge / (double)this.currentRecipe.getIngredientEnergyCost();
                    progress = (int)(percentage * 100000.0) / 1000.0 + "%";
                }
                this.func_73732_a(this.field_146289_q, status + ": " + TextFormatting.GOLD + progress, this.field_146294_l / 2, this.field_147009_r + 95, (state < 1000) ? 65280 : 65535);
            }
        }
        super.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        final boolean hasNoRecipe = this.currentRecipe == null;
        this.currentRecipe = RecipeManager.FUSION_REGISTRY.findRecipe(this.tile, this.player.field_70170_p, this.tile.func_174877_v());
        if (this.currentRecipe != null) {
            this.canCraft = this.currentRecipe.canCraft(this.tile, this.player.field_70170_p, this.tile.func_174877_v());
            if (hasNoRecipe || this.currentRecipe != this.lastRecipe) {
                this.lastRecipe = this.currentRecipe;
                this.initRecipeComponents();
            }
        }
        else if (!hasNoRecipe) {
            this.manager.removeByGroup("RECIPE_ELEMENTS");
        }
        final GuiButton startCrafting = this.startCrafting;
        final GuiButton startCrafting2 = this.startCrafting;
        final boolean b = this.currentRecipe != null && this.canCraft != null && this.canCraft.equals("true") && !this.tile.craftingInProgress();
        startCrafting2.field_146125_m = b;
        startCrafting.field_146124_l = b;
        if (this.currentRecipe != null && this.canCraft != null && this.canCraft.equals("true")) {
            final int centerX = this.field_147003_i + this.field_146999_f / 2;
            final int centerY = this.field_147009_r + this.field_147000_g / 2 - 45;
            for (final MGuiElementBase element : this.manager.getElements()) {
                if (element instanceof MGuiList) {
                    for (final MGuiElementBase item : ((MGuiList)element).listEntries) {
                        if (this.rand.nextInt(10) == 0) {
                            final double xPos = item.xPos + this.rand.nextDouble() * 16.0;
                            final double yPos = item.yPos + this.rand.nextDouble() * 16.0;
                            final double ty = centerY + (-20.0 + this.rand.nextDouble() * 40.0);
                            this.guiEffectRenderer.addEffect((GuiEffect)new EnergyEffect(this.player.field_70170_p, xPos, yPos, centerX, ty, 0));
                        }
                    }
                }
            }
            if (this.tile.craftingStage.value > 1000) {
                final double xPos2 = centerX - 8 + this.rand.nextDouble() * 16.0;
                final double yTop = this.field_147009_r + 35 - 8 + this.rand.nextDouble() * 16.0;
                this.guiEffectRenderer.addEffect((GuiEffect)new EnergyEffect(this.player.field_70170_p, xPos2, yTop, centerX, this.field_147009_r + 78, 1));
            }
            this.guiEffectRenderer.updateEffects();
        }
        else {
            this.guiEffectRenderer.clearEffects();
        }
        this.boltStats[0] = (int)(this.rand.nextDouble() * 18.0);
        this.boltStats[1] = (int)(this.rand.nextDouble() * 18.0);
        this.boltStats[2] = this.rand.nextInt();
        this.boltStats[3] = (int)(this.rand.nextDouble() * 18.0);
        this.boltStats[4] = (int)(this.rand.nextDouble() * 18.0);
        this.boltStats[5] = this.rand.nextInt();
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        if (this.currentRecipe != null) {
            if (this.canCraft != null && !this.canCraft.equals("true")) {
                if (this.canCraft.equals("tierLow")) {
                    GuiHelper.drawCenteredString(this.field_146289_q, I18n.func_135052_a("gui.fusionCrafting.tierLow.info", new Object[0]), this.field_146999_f / 2, 95, 11141375, false);
                }
                else if (this.canCraft.equals("outputObstructed")) {
                    GuiHelper.drawCenteredString(this.field_146289_q, I18n.func_135052_a("gui.fusionCrafting.outputObstructed.info", new Object[0]), this.field_146999_f / 2, 95, 11141375, false);
                }
                else {
                    GlStateManager.func_179109_b(0.0f, 0.0f, 600.0f);
                    GuiHelper.drawColouredRect(5, 88, this.field_146999_f - 10, 20, -65536);
                    GuiHelper.drawColouredRect(6, 89, this.field_146999_f - 12, 18, -16777216);
                    GuiHelper.drawCenteredSplitString(this.field_146289_q, I18n.func_135052_a(this.canCraft, new Object[0]), this.field_146999_f / 2, 90, this.field_146999_f - 10, 11141375, false);
                    GlStateManager.func_179109_b(0.0f, 0.0f, -600.0f);
                }
            }
        }
        else if (ModHelper.isJEIInstalled) {
            GuiHelper.drawBorderedRect(81, 45, 18, 22, 1, -15724528, -13619152);
            this.field_146289_q.func_175065_a("R", 87.0f, 52.0f, 10526880, false);
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.guiEffectRenderer.renderEffects(partialTicks);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        this.tile.sendPacketToServer(output -> {}, button.field_146127_k);
    }
    
    public static class EnergyEffect extends GuiEffect
    {
        private final double xTarget;
        private final double yTarget;
        private final int type;
        
        public EnergyEffect(final World world, final double xCoord, final double yCoord, final double xTarget, final double yTarget, final int type) {
            super(world, xCoord, yCoord, 0.0, 0.0);
            this.xTarget = xTarget;
            this.yTarget = yTarget;
            this.type = type;
            final double n = 0.0;
            this.motionY = n;
            this.motionX = n;
            this.particleMaxAge = 12;
            this.particleScale = 1.0f;
            this.particleTextureIndexY = 1;
            if (type == 1) {
                this.particleRed = 0.0f;
                this.particleGreen = 0.8f;
                this.particleBlue = 1.0f;
                this.particleMaxAge = 21;
            }
        }
        
        public boolean isTransparent() {
            return true;
        }
        
        public void onUpdate() {
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            if (this.particleAge++ >= this.particleMaxAge || Utils.getDistanceAtoB(new Vec3D(this.posX, this.posY, 0.0), new Vec3D(this.xTarget, this.yTarget, 0.0)) < -10.0) {
                this.setExpired();
            }
            if (this.particleMaxAge - this.particleAge < 10) {
                final float d = (this.particleMaxAge - this.particleAge) / 10.0f;
                this.particleScale = d * 1.0f;
            }
            if (this.type == 1 && this.particleMaxAge - this.particleAge < 2) {
                this.particleScale = 3.0f;
            }
            this.particleTextureIndexX = this.rand.nextInt(5);
            final Vec3D dir = Vec3D.getDirectionVec(new Vec3D(this.posX, this.posY, 0.0), new Vec3D(this.xTarget, this.yTarget, 0.0));
            final double speed = (this.type == 0) ? 5.0 : 3.0;
            this.motionX = dir.x * speed;
            this.motionY = dir.y * speed;
            this.moveEntity(this.motionX, this.motionY);
        }
        
        public void renderParticle(final float partialTicks) {
            ResourceHelperDE.bindTexture("textures/particle/particles.png");
            final float minU = this.particleTextureIndexX / 8.0f;
            final float maxU = minU + 0.125f;
            final float minV = this.particleTextureIndexY / 8.0f;
            final float maxV = minV + 0.125f;
            final float scale = 8.0f * this.particleScale;
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder vertexbuffer = tessellator.func_178180_c();
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            final float renderX = (float)(this.prevPosX + (this.posX - this.prevPosX) * partialTicks);
            final float renderY = (float)(this.prevPosY + (this.posY - this.prevPosY) * partialTicks);
            vertexbuffer.func_181662_b((double)(renderX - 1.0f * scale), (double)(renderY - 1.0f * scale), 0.0).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX - 1.0f * scale), (double)(renderY + 1.0f * scale), 0.0).func_187315_a((double)maxU, (double)minV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX + 1.0f * scale), (double)(renderY + 1.0f * scale), 0.0).func_187315_a((double)minU, (double)minV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
            vertexbuffer.func_181662_b((double)(renderX + 1.0f * scale), (double)(renderY - 1.0f * scale), 0.0).func_187315_a((double)minU, (double)maxV).func_181666_a(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha).func_181675_d();
            tessellator.func_78381_a();
        }
    }
    
    public class StartButton extends GuiButton
    {
        public StartButton(final int buttonId, final int x, final int y, final int width, final int height, final String text) {
            super(buttonId, x, y, width, height, text);
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float pt) {
            if (this.field_146125_m) {
                this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
                final int back = -16777216;
                GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 1, this.field_146120_f - 2, this.field_146121_g - 2, back);
                final int border = this.field_146123_n ? -16737895 : -7864133;
                GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, this.field_146120_f, 1, border);
                GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i + this.field_146121_g - 1, this.field_146120_f, 1, border);
                GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, 1, this.field_146121_g, border);
                GuiHelper.drawColouredRect(this.field_146128_h + this.field_146120_f - 1, this.field_146129_i, 1, this.field_146121_g, border);
                GuiHelper.drawCenteredString(mc.field_71466_p, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + this.field_146121_g / 2 - mc.field_71466_p.field_78288_b / 2, 16777215, false);
            }
        }
        
        public void drawToolTips(final Minecraft mc, final int mouseX, final int mouseY) {
        }
        
        public void func_146113_a(final SoundHandler soundHandlerIn) {
            super.func_146113_a(soundHandlerIn);
        }
    }
}
