// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.world.biome.Biome;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITreeRoot;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import com.google.common.base.Preconditions;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IMutation;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeMutation;

public class ExtraTreeMutation implements ITreeMutation
{
    private final int chance;
    private boolean isSecret;
    private final IAlleleTreeSpecies allele0;
    private final IAlleleTreeSpecies allele1;
    private final IAllele[] template;
    private float minTemperature;
    private float maxTemperature;
    private float minRainfall;
    private float maxRainfall;
    private float height;
    
    public ExtraTreeMutation(final IAlleleSpecies allele0, final IAlleleSpecies allele1, final IAlleleSpecies result, final int chance) {
        this((IAllele)allele0, (IAllele)allele1, TreeManager.treeRoot.getTemplate(result), chance);
    }
    
    public ExtraTreeMutation(final IAllele allele0, final IAllele allele1, final IAllele[] template, final int chance) {
        this.isSecret = false;
        this.minTemperature = 0.0f;
        this.maxTemperature = 2.0f;
        this.minRainfall = 0.0f;
        this.maxRainfall = 2.0f;
        this.height = -1.0f;
        this.allele0 = (IAlleleTreeSpecies)allele0;
        this.allele1 = (IAlleleTreeSpecies)allele1;
        this.template = template;
        this.chance = chance;
        TreeManager.treeRoot.registerMutation((IMutation)this);
    }
    
    public static void init() {
        final IAlleleTreeSpecies lemon = (IAlleleTreeSpecies)getVanilla("Lemon");
        new ExtraTreeMutation(getVanilla("Cherry"), (IAlleleSpecies)lemon, (IAlleleSpecies)ETTreeDefinition.KeyLime.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.KeyLime.getSpecies(), (IAlleleSpecies)lemon, (IAlleleSpecies)ETTreeDefinition.FingerLime.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Cherry"), (IAlleleSpecies)lemon, (IAlleleSpecies)ETTreeDefinition.Pomelo.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Pomelo.getSpecies(), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.Manderin.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Pomelo.getSpecies(), (IAlleleSpecies)lemon, (IAlleleSpecies)ETTreeDefinition.Citron.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Manderin.getSpecies(), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.Kumquat.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Pomelo.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Manderin.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Orange.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Citron.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Manderin.getSpecies(), (IAlleleSpecies)ETTreeDefinition.BuddhaHand.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Kumquat.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Manderin.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Tangerine.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Kumquat.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Manderin.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Satsuma.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Pomelo.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Orange.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Grapefruit.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Pomelo.getSpecies(), (IAlleleSpecies)ETTreeDefinition.KeyLime.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Lime.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Oak"), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.OrchardApple.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.OrchardApple.getSpecies(), getVanilla("Maple"), (IAlleleSpecies)ETTreeDefinition.SweetCrabapple.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.OrchardApple.getSpecies(), (IAlleleSpecies)ETTreeDefinition.SweetCrabapple.getSpecies(), (IAlleleSpecies)ETTreeDefinition.FloweringCrabapple.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.OrchardApple.getSpecies(), getVanilla("Birch"), (IAlleleSpecies)ETTreeDefinition.PrairieCrabapple.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Plum"), (IAlleleSpecies)ETTreeDefinition.OrchardApple.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Blackthorn.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Plum"), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.CherryPlum.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Plum"), getVanilla("Chestnut"), (IAlleleSpecies)ETTreeDefinition.Peach.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Plum"), (IAlleleSpecies)ETTreeDefinition.Peach.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Nectarine.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Plum"), (IAlleleSpecies)ETTreeDefinition.Peach.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Apricot.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Plum"), getVanilla("Walnut"), (IAlleleSpecies)ETTreeDefinition.Almond.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Lime"), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.WildCherry.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Willow"), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.SourCherry.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Ebony"), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.BlackCherry.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Balsa"), getVanilla("Jungle"), (IAlleleSpecies)ETTreeDefinition.Banana.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Banana.getSpecies(), getVanilla("Kapok"), (IAlleleSpecies)ETTreeDefinition.RedBanana.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Banana.getSpecies(), getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Plantain.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Birch"), getVanilla("Oak"), (IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Birch"), (IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Aspen.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Aspen.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Rowan.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Aspen.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Hazel.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Rowan.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Hawthorn.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Aspen.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Elder.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Rowan.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Holly.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Willow"), (IAlleleSpecies)ETTreeDefinition.Aspen.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Sallow.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), getVanilla("Birch"), (IAlleleSpecies)ETTreeDefinition.Pecan.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), getVanilla("Spruce"), (IAlleleSpecies)ETTreeDefinition.CopperBeech.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Lime"), getVanilla("Spruce"), (IAlleleSpecies)ETTreeDefinition.Ash.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Ash.getSpecies(), getVanilla("Birch"), (IAlleleSpecies)ETTreeDefinition.Whitebeam.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Ash.getSpecies(), getVanilla("Pine"), (IAlleleSpecies)ETTreeDefinition.Elm.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Ash.getSpecies(), getVanilla("Larch"), (IAlleleSpecies)ETTreeDefinition.Hornbeam.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Ash.getSpecies(), getVanilla("Maple"), (IAlleleSpecies)ETTreeDefinition.Sycamore.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Larch"), getVanilla("Spruce"), (IAlleleSpecies)ETTreeDefinition.Yew.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Larch"), (IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.BalsamFir.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Pine"), (IAlleleSpecies)ETTreeDefinition.BalsamFir.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Fir.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Pine"), (IAlleleSpecies)ETTreeDefinition.Fir.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Hemlock.getSpecies(), 10).setHeight(80);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Fir.getSpecies(), getVanilla("Larch"), (IAlleleSpecies)ETTreeDefinition.Cedar.getSpecies(), 10).setHeight(60);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Fir.getSpecies(), getVanilla("Spruce"), (IAlleleSpecies)ETTreeDefinition.DouglasFir.getSpecies(), 10).setHeight(60);
        new ExtraTreeMutation(getVanilla("Pine"), getVanilla("Spruce"), (IAlleleSpecies)ETTreeDefinition.Cypress.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Pine"), getVanilla("Spruce"), (IAlleleSpecies)ETTreeDefinition.LoblollyPine.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Walnut"), getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.Butternut.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Walnut"), getVanilla("Oak"), (IAlleleSpecies)ETTreeDefinition.AcornOak.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Olive.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Maple"), getVanilla("Lime"), (IAlleleSpecies)ETTreeDefinition.RedMaple.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Maple"), getVanilla("Larch"), (IAlleleSpecies)ETTreeDefinition.Sweetgum.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Balsa"), getVanilla("Lime"), (IAlleleSpecies)ETTreeDefinition.Locust.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Balsa"), getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Iroko.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.OrchardApple.getSpecies(), getVanilla("Birch"), (IAlleleSpecies)ETTreeDefinition.Pear.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Ebony"), getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.OldFustic.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.OldFustic.getSpecies(), getVanilla("Kapok"), (IAlleleSpecies)ETTreeDefinition.OsangeOrange.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Ebony"), getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Brazilwood.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Brazilwood.getSpecies(), getVanilla("Kapok"), (IAlleleSpecies)ETTreeDefinition.Purpleheart.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Ebony"), getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Rosewood.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Rosewood.getSpecies(), getVanilla("Kapok"), (IAlleleSpecies)ETTreeDefinition.Logwood.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Wenge"), getVanilla("Lime"), (IAlleleSpecies)ETTreeDefinition.Gingko.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Beech.getSpecies(), getVanilla("Jungle"), (IAlleleSpecies)ETTreeDefinition.Brazilnut.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Balsa"), getVanilla("Jungle"), (IAlleleSpecies)ETTreeDefinition.RoseGum.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.RoseGum.getSpecies(), getVanilla("Mahogony"), (IAlleleSpecies)ETTreeDefinition.SwampGum.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Coffee.getSpecies(), getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Clove.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Cherry"), getVanilla("Jungle"), (IAlleleSpecies)ETTreeDefinition.Coffee.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Holly.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Box.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Hemlock.getSpecies(), getVanilla("Jungle"), (IAlleleSpecies)ETTreeDefinition.MonkeyPuzzle.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.RoseGum.getSpecies(), getVanilla("Balsa"), (IAlleleSpecies)ETTreeDefinition.RainbowGum.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.RoseGum.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Brazilwood.getSpecies(), (IAlleleSpecies)ETTreeDefinition.PinkIvory.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.Elder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Raspberry.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Cherry"), (IAlleleSpecies)ETTreeDefinition.Elder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Redcurrant.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.BlackCherry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Redcurrant.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Blackcurrant.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.BlackCherry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Raspberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Blackberry.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Blackberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Raspberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Blueberry.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Blackberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.CherryPlum.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Cranberry.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Raspberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Fir.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Juniper.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Raspberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Lime.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Gooseberry.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Raspberry.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Orange.getSpecies(), (IAlleleSpecies)ETTreeDefinition.GoldenRaspberry.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Rosewood.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Cinnamon.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Balsa"), (IAlleleSpecies)ETTreeDefinition.Brazilnut.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Coconut.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Teak"), getVanilla("Oak"), (IAlleleSpecies)ETTreeDefinition.Cashew.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Wenge"), getVanilla("Oak"), (IAlleleSpecies)ETTreeDefinition.Avocado.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Clove.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Nutmeg.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Teak"), (IAlleleSpecies)ETTreeDefinition.Clove.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Allspice.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Allspice.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Clove.getSpecies(), (IAlleleSpecies)ETTreeDefinition.StarAnise.getSpecies(), 10);
        new ExtraTreeMutation(getVanilla("Jungle"), (IAlleleSpecies)ETTreeDefinition.Orange.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Mango.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.StarAnise.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Mango.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Starfruit.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Hazel.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Gingko.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Candlenut.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Hazel.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Gingko.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Chilli.getSpecies(), 10);
        new ExtraTreeMutation((IAlleleSpecies)ETTreeDefinition.Hazel.getSpecies(), (IAlleleSpecies)ETTreeDefinition.Alder.getSpecies(), (IAlleleSpecies)ETTreeDefinition.DwarfHazel.getSpecies(), 10);
    }
    
    public static IAlleleSpecies getVanilla(final String uid) {
        final String forestryUid = "forestry.tree" + uid;
        final IAllele allele = AlleleManager.alleleRegistry.getAllele(forestryUid);
        Preconditions.checkArgument(allele != null);
        Preconditions.checkArgument(allele instanceof IAlleleSpecies, "No Forestry species with uid: %s", (Object)forestryUid);
        return (IAlleleSpecies)allele;
    }
    
    public ExtraTreeMutation setIsSecret() {
        this.isSecret = true;
        return this;
    }
    
    public ExtraTreeMutation setTemperature(final float minTemperature, final float maxTemperature) {
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        return this;
    }
    
    public ExtraTreeMutation setRainfall(final float minRainfall, final float maxRainfall) {
        this.minRainfall = minRainfall;
        this.maxRainfall = maxRainfall;
        return this;
    }
    
    public ExtraTreeMutation setTemperatureRainfall(final float minTemperature, final float maxTemperature, final float minRainfall, final float maxRainfall) {
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.minRainfall = minRainfall;
        this.maxRainfall = maxRainfall;
        return this;
    }
    
    public ExtraTreeMutation setHeight(final int minHeight) {
        this.height = (float)minHeight;
        return this;
    }
    
    public IAlleleTreeSpecies getAllele0() {
        return this.allele0;
    }
    
    public IAlleleTreeSpecies getAllele1() {
        return this.allele1;
    }
    
    public float getBaseChance() {
        return (float)this.chance;
    }
    
    public IAllele[] getTemplate() {
        return this.template;
    }
    
    public boolean isPartner(final IAllele allele) {
        return this.allele0.getUID().equals(allele.getUID()) || this.allele1.getUID().equals(allele.getUID());
    }
    
    public IAllele getPartner(final IAllele allele) {
        if (this.allele0.getUID().equals(allele.getUID())) {
            return (IAllele)this.allele1;
        }
        return (IAllele)this.allele0;
    }
    
    public boolean isSecret() {
        return this.isSecret;
    }
    
    public Collection<String> getSpecialConditions() {
        final List<String> conditions = new ArrayList<String>();
        if (this.height > 0.0f) {
            conditions.add("Minimum height from bedrock of " + this.height);
        }
        return conditions;
    }
    
    public ITreeRoot getRoot() {
        return TreeManager.treeRoot;
    }
    
    public float getChance(final World world, final BlockPos pos, final IAlleleTreeSpecies allele0, final IAlleleTreeSpecies allele1, final ITreeGenome genome0, final ITreeGenome genome1) {
        final int processedChance = this.chance;
        final Biome biome = world.func_180494_b(pos);
        if (biome.func_185353_n() < this.minTemperature || biome.func_185353_n() > this.maxTemperature) {
            return 0.0f;
        }
        if (biome.func_76727_i() < this.minRainfall || biome.func_76727_i() > this.maxRainfall) {
            return 0.0f;
        }
        if (this.height > 0.0f && pos.func_177956_o() < this.height) {
            return 0.0f;
        }
        if (this.allele0.getUID().equals(allele0.getUID()) && this.allele1.getUID().equals(allele1.getUID())) {
            return (float)processedChance;
        }
        if (this.allele1.getUID().equals(allele0.getUID()) && this.allele0.getUID().equals(allele1.getUID())) {
            return (float)processedChance;
        }
        return 0.0f;
    }
}
