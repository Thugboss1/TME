// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gui.database;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.IFruitProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.arboriculture.ILeafSpriteProvider;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.world.World;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.IAllele;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import binnie.core.util.I18N;
import forestry.api.genetics.ISpeciesRoot;
import binnie.core.Binnie;
import binnie.core.gui.controls.core.Control;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.ControlText;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.database.PageSpecies;

@SideOnly(Side.CLIENT)
public class PageSpeciesTreeGenome extends PageSpecies
{
    public PageSpeciesTreeGenome(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
    }
    
    @Override
    public void onValueChanged(final IAlleleSpecies species) {
        this.deleteAllChildren();
        final IAllele[] template = TreeManager.treeRoot.getTemplate(species.getUID());
        if (template == null) {
            return;
        }
        final ITree tree = TreeManager.treeRoot.templateAsIndividual(template);
        final ITreeGenome genome = tree.getGenome();
        final IAlleleTreeSpecies treeSpecies = genome.getPrimary();
        final int w = 144;
        final int h = 176;
        new ControlText(this, new Area(0, 4, 144, 16), this.getValue().toString(), TextJustification.MIDDLE_CENTER);
        final ControlScrollableContent scrollable = new ControlScrollableContent(this, 4, 20, 136, 152, 12);
        final Control contents = new Control(scrollable, 0, 0, 124, 152);
        final int tw = 124;
        final int w2 = 65;
        final int w3 = 74;
        int y = 0;
        final int th = 14;
        final int th2 = 18;
        final IBreedingSystem syst = Binnie.GENETICS.getSystem((ISpeciesRoot)TreeManager.treeRoot);
        new ControlText(contents, new Area(65, y, 74, 14), treeSpecies.getPlantType().toString(), TextJustification.MIDDLE_LEFT);
        y += 14;
        new ControlText(contents, new Area(0, y, 65, 14), I18N.localise("binniecore.gui.temperature.short") + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), treeSpecies.getTemperature().getName(), TextJustification.MIDDLE_LEFT);
        y += 14;
        final Minecraft minecraft = Minecraft.func_71410_x();
        final World world = (World)minecraft.field_71441_e;
        final TextureMap map = minecraft.func_147117_R();
        final ILeafSpriteProvider spriteProvider = treeSpecies.getLeafSpriteProvider();
        final TextureAtlasSprite leaf = map.func_110572_b(spriteProvider.getSprite(false, false).toString());
        final int leafColour = spriteProvider.getColor(false);
        new ControlText(contents, new Area(0, y, 65, 18), I18N.localise("extratrees.gui.database.leaves") + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlBlockIconDisplay(contents, 65, y, leaf).setColor(leafColour);
        final IFruitProvider fruitProvider = genome.getFruitProvider();
        final ResourceLocation fruitSprite = fruitProvider.getSprite(genome, (IBlockAccess)world, BlockPos.field_177992_a, 100);
        if (fruitSprite != null && !treeSpecies.getUID().equals("forestry.treeOak")) {
            final TextureAtlasSprite fruit = map.func_110572_b(fruitSprite.toString());
            final int fruitColour = fruitProvider.getColour(genome, (IBlockAccess)world, BlockPos.field_177992_a, 100);
            new ControlBlockIconDisplay(contents, 65, y, fruit).setColor(fruitColour);
        }
        y += 18;
        final Map<ItemStack, Float> products = fruitProvider.getProducts();
        final ItemStack log = treeSpecies.getWoodProvider().getWoodStack();
        if (log.func_190926_b()) {
            new ControlText(contents, new Area(0, y, 65, 18), I18N.localise("extratrees.gui.database.log") + " : ", TextJustification.MIDDLE_RIGHT);
            final ControlItemDisplay display = new ControlItemDisplay(contents, 65, y);
            display.setItemStack(log);
            display.setTooltip();
            y += 18;
        }
        new ControlText(contents, new Area(0, y, 65, 14), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.HEIGHT) + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), genome.getHeight() + "x", TextJustification.MIDDLE_LEFT);
        y += 14;
        new ControlText(contents, new Area(0, y, 65, 14), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.FERTILITY) + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), genome.getFertility() + "x", TextJustification.MIDDLE_LEFT);
        y += 14;
        final List<ItemStack> fruits = new ArrayList<ItemStack>(products.keySet());
        if (!fruits.isEmpty()) {
            new ControlText(contents, new Area(0, y, 65, 18), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.FRUITS) + " : ", TextJustification.MIDDLE_RIGHT);
            for (final ItemStack fruitw : fruits) {
                final ControlItemDisplay display2 = new ControlItemDisplay(contents, 65, y);
                display2.setItemStack(fruitw);
                display2.setTooltip();
                y += 18;
            }
        }
        new ControlText(contents, new Area(0, y, 65, 14), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.YIELD) + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), genome.getYield() + "x", TextJustification.MIDDLE_LEFT);
        y += 14;
        new ControlText(contents, new Area(0, y, 65, 14), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.SAPPINESS) + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), genome.getSappiness() + "x", TextJustification.MIDDLE_LEFT);
        y += 14;
        new ControlText(contents, new Area(0, y, 65, 14), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.MATURATION) + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), genome.getMaturationTime() + "x", TextJustification.MIDDLE_LEFT);
        y += 14;
        new ControlText(contents, new Area(0, y, 65, 14), syst.getChromosomeShortName((IChromosomeType)EnumTreeChromosome.GIRTH) + " : ", TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(65, y, 74, 14), genome.getGirth() + "x" + genome.getGirth(), TextJustification.MIDDLE_LEFT);
        y += 14;
        contents.setSize(new Point(contents.getSize().xPos(), y));
        scrollable.setScrollableContent(contents);
    }
}
