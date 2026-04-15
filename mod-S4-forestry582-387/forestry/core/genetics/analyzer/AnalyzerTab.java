// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.analyzer;

import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IDatabaseElement;
import net.minecraft.util.text.translation.I18n;
import java.util.Locale;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IDatabaseTab;

public enum AnalyzerTab implements IDatabaseTab
{
    ANALYZE {
        @Override
        public void createElements(final IDatabaseElement container, final IIndividual individual, final ItemStack itemStack) {
        }
        
        @Override
        public ItemStack getIconStack() {
            return new ItemStack((Item)ModuleCore.getItems().portableAlyzer);
        }
    };
    
    @Override
    public String getTooltip(final IIndividual individual) {
        return I18n.func_74838_a("for.gui.database.tab." + this.name().toLowerCase(Locale.ENGLISH) + ".name");
    }
}
