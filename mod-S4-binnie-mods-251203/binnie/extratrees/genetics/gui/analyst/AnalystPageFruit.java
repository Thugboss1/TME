// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import java.util.Iterator;
import java.lang.reflect.Field;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.arboriculture.ITreeGenome;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import net.minecraft.init.Items;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IFruitFamily;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import java.util.Collections;
import java.util.Map;
import forestry.arboriculture.FruitProviderPod;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import binnie.core.util.UniqueItemStackSet;
import binnie.core.util.I18N;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.TreeManager;
import binnie.core.Binnie;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.genetics.api.analyst.IAnalystManager;
import forestry.api.arboriculture.ITree;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class AnalystPageFruit extends Control implements ITitledWidget
{
    public AnalystPageFruit(final IWidget parent, final IArea area, final ITree ind, final IAnalystManager analystManager) {
        super(parent, area);
        this.setColor(13382400);
        final ITreeGenome genome = ind.getGenome();
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        final IBreedingSystem treeSystem = Binnie.GENETICS.getSystem((ISpeciesRoot)TreeManager.treeRoot);
        final String yieldAlleleName = treeSystem.getAlleleName((IChromosomeType)EnumTreeChromosome.YIELD, ind.getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.YIELD));
        new ControlTextCentered(this, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.fruit.yield") + ": " + yieldAlleleName).setColor(this.getColor());
        y += 20;
        final Collection<ItemStack> products = new UniqueItemStackSet();
        final Collection<ItemStack> specialties = new UniqueItemStackSet();
        final Collection<ItemStack> wiid = new UniqueItemStackSet();
        products.addAll(ind.getProducts().keySet());
        specialties.addAll(ind.getSpecialties().keySet());
        try {
            if (ind.getGenome().getFruitProvider() instanceof FruitProviderPod) {
                final FruitProviderPod pod = (FruitProviderPod)ind.getGenome().getFruitProvider();
                final Field f = FruitProviderPod.class.getDeclaredField("drops");
                f.setAccessible(true);
                Collections.addAll((Collection<? super Object>)products, ((Map)f.get(pod)).keySet().toArray(new ItemStack[0]));
            }
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
        if (products.size() > 0) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.fruit.natural")).setColor(this.getColor());
            y += 10;
            final int w = products.size() * 18 - 2;
            final int i = 0;
            for (final ItemStack stack : products) {
                final ControlItemDisplay d = new ControlItemDisplay(this, (this.getWidth() - w) / 2 + 18 * i, y);
                d.setTooltip();
                d.setItemStack(stack);
            }
            y += 26;
        }
        if (specialties.size() > 0) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.fruit.specialty")).setColor(this.getColor());
            y += 10;
            final int w = products.size() * 18 - 2;
            final int i = 0;
            for (final ItemStack stack : specialties) {
                final ControlItemDisplay d = new ControlItemDisplay(this, (this.getWidth() - w) / 2 + 18 * i, y);
                d.setTooltip();
                d.setItemStack(stack);
            }
            y += 26;
        }
        final Collection<ItemStack> allProducts = new UniqueItemStackSet();
        allProducts.addAll(products);
        allProducts.addAll(specialties);
        final Collection<ItemStack> refinedProducts = new UniqueItemStackSet();
        refinedProducts.addAll(analystManager.getAllProductsAndFluids(allProducts));
        if (refinedProducts.size() > 0) {
            y = analystManager.drawRefined(this, I18N.localise("genetics.gui.analyst.fruit.refined"), y, refinedProducts);
            y += 8;
        }
        if (products.size() == 0 && specialties.size() == 0) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.fruit.noFruits")).setColor(this.getColor());
            y += 28;
        }
        new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.fruit.possible")).setColor(this.getColor());
        y += 12;
        final Collection<IAllele> fruitAlleles = Binnie.GENETICS.getChromosomeMap((ISpeciesRoot)TreeManager.treeRoot).get(EnumTreeChromosome.FRUITS);
        for (final IFruitFamily fam : ind.getGenome().getPrimary().getSuitableFruit()) {
            final Collection<ItemStack> stacks = new UniqueItemStackSet();
            for (final IAllele a : fruitAlleles) {
                if (((IAlleleFruit)a).getProvider().getFamily() == fam) {
                    stacks.addAll(((IAlleleFruit)a).getProvider().getProducts().keySet());
                    stacks.addAll(((IAlleleFruit)a).getProvider().getSpecialty().keySet());
                    try {
                        if (a.getUID().contains("fruitCocoa")) {
                            stacks.add(new ItemStack(Items.field_151100_aR, 1, 3));
                        }
                        else {
                            if (!(((IAlleleFruit)a).getProvider() instanceof FruitProviderPod)) {
                                continue;
                            }
                            final FruitProviderPod pod2 = (FruitProviderPod)((IAlleleFruit)a).getProvider();
                            final Field field = FruitProviderPod.class.getDeclaredField("drops");
                            field.setAccessible(true);
                            Collections.addAll((Collection<? super Object>)stacks, ((Map)field.get(pod2)).keySet().toArray(new ItemStack[0]));
                        }
                    }
                    catch (final IllegalAccessException | NoSuchFieldException e2) {
                        throw new RuntimeException(e2);
                    }
                }
            }
            y = analystManager.drawRefined(this, TextFormatting.ITALIC + fam.getName(), y, stacks);
            y += 2;
        }
        this.setSize(new Point(this.getWidth(), y + 8));
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.fruit.title");
    }
}
