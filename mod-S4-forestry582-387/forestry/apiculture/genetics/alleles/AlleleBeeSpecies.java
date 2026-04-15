// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.apiculture.EnumBeeType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.core.utils.ItemStackUtil;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import forestry.api.genetics.IIndividual;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import java.util.Iterator;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeRoot;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import forestry.apiculture.genetics.JubilanceDefault;
import forestry.apiculture.genetics.DefaultBeeSpriteColourProvider;
import forestry.apiculture.genetics.DefaultBeeModelProvider;
import java.util.HashMap;
import forestry.api.genetics.IClassification;
import forestry.api.apiculture.IJubilanceProvider;
import forestry.api.apiculture.IBeeSpriteColourProvider;
import forestry.api.apiculture.IBeeModelProvider;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.core.genetics.alleles.AlleleSpecies;

public class AlleleBeeSpecies extends AlleleSpecies implements IAlleleBeeSpecies, IAlleleBeeSpeciesBuilder
{
    private final Map<ItemStack, Float> productChances;
    private final Map<ItemStack, Float> specialtyChances;
    private IBeeModelProvider beeModelProvider;
    private IBeeSpriteColourProvider beeSpriteColourProvider;
    private IJubilanceProvider jubilanceProvider;
    private boolean nocturnal;
    
    public AlleleBeeSpecies(final String modId, final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean dominant, final IClassification branch, final String binomial, final int primaryColor, final int secondaryColor) {
        super(modId, uid, unlocalizedName, authority, unlocalizedDescription, dominant, branch, binomial);
        this.productChances = new HashMap<ItemStack, Float>();
        this.specialtyChances = new HashMap<ItemStack, Float>();
        this.nocturnal = false;
        this.beeModelProvider = DefaultBeeModelProvider.instance;
        this.beeSpriteColourProvider = new DefaultBeeSpriteColourProvider(primaryColor, secondaryColor);
        this.jubilanceProvider = JubilanceDefault.instance;
    }
    
    @Override
    public IAlleleBeeSpecies build() {
        AlleleManager.alleleRegistry.registerAllele(this, EnumBeeChromosome.SPECIES);
        return this;
    }
    
    @Override
    public IBeeRoot getRoot() {
        return BeeManager.beeRoot;
    }
    
    @Override
    public IAlleleBeeSpeciesBuilder addProduct(final ItemStack product, final Float chance) {
        if (product.func_190926_b()) {
            throw new IllegalArgumentException("Tried to add empty product");
        }
        if (chance <= 0.0f || chance > 1.0f) {
            throw new IllegalArgumentException("chance must be in the range (0, 1]");
        }
        this.productChances.put(product, chance);
        return this;
    }
    
    @Override
    public IAlleleBeeSpeciesBuilder addSpecialty(final ItemStack specialty, final Float chance) {
        if (specialty.func_190926_b()) {
            throw new IllegalArgumentException("Tried to add empty specialty");
        }
        if (chance <= 0.0f || chance > 1.0f) {
            throw new IllegalArgumentException("chance must be in the range (0, 1]");
        }
        this.specialtyChances.put(specialty, chance);
        return this;
    }
    
    @Override
    public IAlleleBeeSpeciesBuilder setJubilanceProvider(final IJubilanceProvider provider) {
        this.jubilanceProvider = provider;
        return this;
    }
    
    @Override
    public IAlleleBeeSpeciesBuilder setNocturnal() {
        this.nocturnal = true;
        return this;
    }
    
    @Override
    public IAlleleBeeSpeciesBuilder setCustomBeeModelProvider(final IBeeModelProvider beeIconProvider) {
        this.beeModelProvider = beeIconProvider;
        return this;
    }
    
    @Override
    public IAlleleBeeSpeciesBuilder setCustomBeeSpriteColourProvider(final IBeeSpriteColourProvider beeIconColourProvider) {
        this.beeSpriteColourProvider = beeIconColourProvider;
        return this;
    }
    
    @Override
    public float getResearchSuitability(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return 0.0f;
        }
        for (final ItemStack stack : this.productChances.keySet()) {
            if (stack.func_77969_a(itemstack)) {
                return 1.0f;
            }
        }
        for (final ItemStack stack : this.specialtyChances.keySet()) {
            if (stack.func_77969_a(itemstack)) {
                return 1.0f;
            }
        }
        return super.getResearchSuitability(itemstack);
    }
    
    @Override
    public NonNullList<ItemStack> getResearchBounty(final World world, final GameProfile researcher, final IIndividual individual, final int bountyLevel) {
        final NonNullList<ItemStack> bounty = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        bounty.addAll((Collection)super.getResearchBounty(world, researcher, individual, bountyLevel));
        if (bountyLevel > 10) {
            for (final ItemStack stack : this.specialtyChances.keySet()) {
                bounty.add((Object)ItemStackUtil.copyWithRandomSize(stack, (int)(bountyLevel / 2.0f), world.field_73012_v));
            }
        }
        for (final ItemStack stack : this.productChances.keySet()) {
            bounty.add((Object)ItemStackUtil.copyWithRandomSize(stack, (int)(bountyLevel / 2.0f), world.field_73012_v));
        }
        return bounty;
    }
    
    @Override
    public boolean isNocturnal() {
        return this.nocturnal;
    }
    
    @Override
    public Map<ItemStack, Float> getProductChances() {
        return this.productChances;
    }
    
    @Override
    public Map<ItemStack, Float> getSpecialtyChances() {
        return this.specialtyChances;
    }
    
    @Override
    public boolean isJubilant(final IBeeGenome genome, final IBeeHousing housing) {
        return this.jubilanceProvider.isJubilant(this, genome, housing);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final Item item, final IModelManager manager) {
        this.beeModelProvider.registerModels(item, manager);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelResourceLocation getModel(final EnumBeeType type) {
        return this.beeModelProvider.getModel(type);
    }
    
    @Override
    public int getSpriteColour(final int renderPass) {
        return this.beeSpriteColourProvider.getSpriteColour(renderPass);
    }
}
