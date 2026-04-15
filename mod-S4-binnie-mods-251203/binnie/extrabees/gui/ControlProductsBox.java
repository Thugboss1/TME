// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.gui;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IAllele;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.ArrayList;
import binnie.core.BinnieCore;
import forestry.api.apiculture.BeeManager;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.api.gui.IWidget;
import javax.annotation.Nullable;
import forestry.api.apiculture.IAlleleBeeSpecies;
import binnie.core.gui.controls.listbox.ControlListBox;

public class ControlProductsBox extends ControlListBox<Product>
{
    @Nullable
    private IAlleleBeeSpecies species;
    private final Type type;
    
    public ControlProductsBox(final IWidget parent, final int x, final int y, final int width, final int height, final Type type) {
        super(parent, x, y, width, height, 12);
        this.type = type;
    }
    
    @Override
    public IWidget createOption(final Product value, final int y) {
        return new ControlProductsItem(((ControlScrollableContent<ControlList<Product>>)this).getContent(), value, y);
    }
    
    public void setSpecies(final IAlleleBeeSpecies species) {
        if (species == this.species || (this.species = species) == null) {
            return;
        }
        final IAllele[] template = BeeManager.beeRoot.getTemplate(species.getUID());
        if (template == null) {
            return;
        }
        final IBeeGenome genome = BeeManager.beeRoot.templateAsGenome(template);
        final float speed = genome.getSpeed();
        final float modeSpeed = BeeManager.beeRoot.getBeekeepingMode(BinnieCore.getBinnieProxy().getWorld()).getBeeModifier().getProductionModifier(genome, 1.0f);
        final List<Product> strings = new ArrayList<Product>();
        if (this.type == Type.PRODUCTS) {
            for (final Map.Entry<ItemStack, Float> entry : species.getProductChances().entrySet()) {
                strings.add(new Product(entry.getKey(), speed * modeSpeed * entry.getValue()));
            }
        }
        else {
            for (final Map.Entry<ItemStack, Float> entry : species.getSpecialtyChances().entrySet()) {
                strings.add(new Product(entry.getKey(), speed * modeSpeed * entry.getValue()));
            }
        }
        this.setOptions(strings);
    }
    
    enum Type
    {
        PRODUCTS, 
        SPECIALTIES;
    }
    
    static class Product
    {
        private final ItemStack item;
        private final float chance;
        
        public Product(final ItemStack item, final float chance) {
            this.item = item;
            this.chance = chance;
        }
        
        public ItemStack getItem() {
            return this.item;
        }
        
        public float getChance() {
            return this.chance;
        }
    }
}
