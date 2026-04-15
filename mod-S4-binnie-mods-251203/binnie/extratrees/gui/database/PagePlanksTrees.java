// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gui.database;

import forestry.api.arboriculture.ITreeGenome;
import java.util.Iterator;
import java.util.List;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.arboriculture.ITreeRoot;
import binnie.extratrees.machines.lumbermill.recipes.LumbermillRecipeManager;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.ISpeciesRoot;
import binnie.core.Binnie;
import forestry.api.arboriculture.TreeManager;
import java.util.ArrayList;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Collection;
import binnie.core.gui.database.ControlSpeciesBox;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.minecraft.Window;
import binnie.core.gui.database.WindowAbstractDatabase;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import binnie.core.gui.database.PageAbstract;

@SideOnly(Side.CLIENT)
public class PagePlanksTrees extends PageAbstract<ItemStack>
{
    public PagePlanksTrees(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
    }
    
    @Override
    public void onValueChanged(final ItemStack species) {
        this.deleteAllChildren();
        final WindowAbstractDatabase database = Window.get(this);
        new ControlText(this, new Area(0, 0, this.getSize().xPos(), 24), species.func_82833_r(), TextJustification.MIDDLE_CENTER);
        final Collection<IAlleleSpecies> trees = getTreesThatMakePlanks(species, database.isMaster(), database.getWorld(), database.getUsername());
        new ControlSpeciesBox(this, 4, 24, this.getSize().xPos() - 8, this.getSize().yPos() - 4 - 24).setOptions(trees);
    }
    
    private static Collection<IAlleleSpecies> getTreesThatMakePlanks(final ItemStack fruit, final boolean master, final World world, final GameProfile player) {
        if (fruit == null) {
            return new ArrayList<IAlleleSpecies>();
        }
        final ITreeRoot treeRoot = TreeManager.treeRoot;
        final IBreedingSystem system = Binnie.GENETICS.getSystem((ISpeciesRoot)treeRoot);
        final Collection<IAlleleSpecies> set = master ? system.getAllSpecies() : system.getDiscoveredSpecies(world, player);
        final List<IAlleleSpecies> found = new ArrayList<IAlleleSpecies>();
        for (final IAlleleSpecies species : set) {
            final IAlleleTreeSpecies tSpecies = (IAlleleTreeSpecies)species;
            final ITreeGenome genome = treeRoot.templateAsGenome(treeRoot.getTemplate((IAlleleSpecies)tSpecies));
            final IAlleleTreeSpecies treeSpecies = genome.getPrimary();
            final ItemStack woodStack = treeSpecies.getWoodProvider().getWoodStack();
            final ItemStack plankProduct = LumbermillRecipeManager.getPlankProduct(woodStack, world);
            if (!plankProduct.func_190926_b() && fruit.func_77969_a(plankProduct)) {
                found.add(species);
            }
        }
        return found;
    }
}
