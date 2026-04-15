// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import binnie.core.api.gui.IArea;
import binnie.core.gui.renderer.RenderUtil;
import forestry.api.genetics.IAlleleInteger;
import binnie.core.gui.geometry.Area;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.Minecraft;
import binnie.botany.api.BotanyAPI;
import forestry.api.genetics.IChromosomeType;
import binnie.core.util.I18N;
import binnie.botany.Botany;
import binnie.botany.api.genetics.IFlower;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import binnie.botany.api.genetics.EnumFlowerStage;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.api.genetics.IAlyzerPlugin;

public class FlowerAlyzerPlugin implements IAlyzerPlugin
{
    public static final FlowerAlyzerPlugin INSTANCE;
    public static final int COLUMN_0 = 12;
    public static final int COLUMN_1 = 90;
    public static final int COLUMN_2 = 155;
    private static final EnumFlowerChromosome[] firstPageChromosome;
    private static final EnumFlowerChromosome[] secondPageColorChromosome;
    private static final EnumFlowerChromosome[] secondPageToleranceChromosome;
    private static final int ROW_SIZE = 12;
    private static final int MARGIN = 10;
    private int lastTopOffset;
    private int guiLeft;
    private int guiTop;
    private final HashMap<String, ItemStack> iconStacks;
    
    public FlowerAlyzerPlugin() {
        this.iconStacks = new HashMap<String, ItemStack>();
        for (final FlowerDefinition def : FlowerDefinition.values()) {
            this.iconStacks.put(def.getSpecies().getUID(), def.getMemberStack(EnumFlowerStage.FLOWER));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void drawLine(final GuiScreen gui, final int xOffset, final String msg, final int color) {
        gui.field_146297_k.field_71466_p.func_78276_b(msg, this.guiLeft + xOffset, this.guiTop + this.lastTopOffset + 10, color);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawChromosome(final GuiScreen gui, final EnumFlowerChromosome chromosome, final IFlower flower) {
        this.drawLine(gui, 12, I18N.localise(String.format("%s.flowers.chromosome.%s.short", Botany.instance.getModId(), chromosome.getName())), 15658734);
        this.drawLine(gui, 90, I18N.localise(flower.getGenome().getActiveAllele((IChromosomeType)chromosome).getUnlocalizedName()), 15658734);
        this.drawLine(gui, 155, I18N.localise(flower.getGenome().getInactiveAllele((IChromosomeType)chromosome).getUnlocalizedName()), 15658734);
        this.lastTopOffset += 12;
    }
    
    public void newLine() {
        this.lastTopOffset += 12;
    }
    
    @SideOnly(Side.CLIENT)
    public void drawAnalyticsPage1(final GuiScreen gui, final ItemStack itemStack) {
        this.lastTopOffset = 10;
        this.guiLeft = (gui.field_146294_l - 246) / 2;
        this.guiTop = (gui.field_146295_m - 238) / 2;
        final IFlower flower = BotanyAPI.flowerRoot.getMember(itemStack);
        if (flower == null) {
            return;
        }
        final ItemStack renderP = this.getIconStacks().get(flower.getGenome().getPrimary().getUID());
        final ItemStack renderS = this.getIconStacks().get(flower.getGenome().getSecondary().getUID());
        gui.field_146297_k.field_71466_p.func_78276_b("Active", this.guiLeft + 10 + 90, this.guiTop + 10, 16777215);
        gui.field_146297_k.field_71466_p.func_78276_b("Inactive", this.guiLeft + 10 + 155, this.guiTop + 10, 16777215);
        if (renderP != null && renderS != null) {
            final RenderItem itemRender = Minecraft.func_71410_x().func_175599_af();
            itemRender.func_180450_b(renderP, this.guiLeft + 10 + 90, this.guiTop + 10 + 12);
            itemRender.func_180453_a(gui.field_146297_k.field_71466_p, renderP, this.guiLeft + 10 + 90, this.guiTop + 10 + 12, (String)null);
            itemRender.func_180450_b(renderS, this.guiLeft + 10 + 155, this.guiTop + 10 + 12);
            itemRender.func_180453_a(gui.field_146297_k.field_71466_p, renderS, this.guiLeft + 10 + 90, this.guiTop + 10 + 12, (String)null);
        }
        this.guiTop += 36;
        for (final EnumFlowerChromosome chromosom : FlowerAlyzerPlugin.firstPageChromosome) {
            this.drawChromosome(gui, chromosom, flower);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void drawAnalyticsPage2(final GuiScreen gui, final ItemStack itemStack) {
        this.lastTopOffset = 0;
        this.guiLeft = (gui.field_146294_l - 246) / 2;
        this.guiTop = (gui.field_146295_m - 238) / 2;
        final IFlower flower = BotanyAPI.flowerRoot.getMember(itemStack);
        if (flower == null) {
            return;
        }
        for (final EnumFlowerChromosome chromosome : FlowerAlyzerPlugin.secondPageColorChromosome) {
            this.drawChromosome(gui, chromosome, flower);
            RenderUtil.drawSolidRect(new Area(this.guiLeft + 90, this.guiTop + this.lastTopOffset + 10, 50, 10), ((IAlleleInteger)flower.getGenome().getActiveAllele((IChromosomeType)chromosome)).getValue());
            RenderUtil.drawSolidRect(new Area(this.guiLeft + 155, this.guiTop + this.lastTopOffset + 10, 50, 10), ((IAlleleInteger)flower.getGenome().getInactiveAllele((IChromosomeType)chromosome)).getValue());
            this.newLine();
        }
        for (final EnumFlowerChromosome chromosome : FlowerAlyzerPlugin.secondPageToleranceChromosome) {
            this.drawChromosome(gui, chromosome, flower);
            this.newLine();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void drawAnalyticsPage3(final GuiScreen gui, final ItemStack itemStack) {
    }
    
    public Map<String, ItemStack> getIconStacks() {
        return this.iconStacks;
    }
    
    public List<String> getHints() {
        return Collections.EMPTY_LIST;
    }
    
    static {
        INSTANCE = new FlowerAlyzerPlugin();
        firstPageChromosome = new EnumFlowerChromosome[] { EnumFlowerChromosome.SPECIES, EnumFlowerChromosome.SAPPINESS, EnumFlowerChromosome.TERRITORY, EnumFlowerChromosome.FERTILITY, EnumFlowerChromosome.EFFECT, EnumFlowerChromosome.LIFESPAN };
        secondPageColorChromosome = new EnumFlowerChromosome[] { EnumFlowerChromosome.PRIMARY, EnumFlowerChromosome.SECONDARY, EnumFlowerChromosome.STEM };
        secondPageToleranceChromosome = new EnumFlowerChromosome[] { EnumFlowerChromosome.TEMPERATURE_TOLERANCE, EnumFlowerChromosome.HUMIDITY_TOLERANCE, EnumFlowerChromosome.PH_TOLERANCE };
    }
}
