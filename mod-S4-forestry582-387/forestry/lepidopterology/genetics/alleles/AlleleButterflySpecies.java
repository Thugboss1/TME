// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics.alleles;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import forestry.api.genetics.ISpeciesType;
import forestry.api.lepidopterology.EnumFlutterType;
import net.minecraft.util.NonNullList;
import forestry.api.genetics.IIndividual;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.init.Items;
import java.util.Collection;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.lepidopterology.IButterflyRoot;
import forestry.api.genetics.IAllele;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import java.util.HashMap;
import java.util.HashSet;
import forestry.api.genetics.IClassification;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Set;
import java.awt.Color;
import forestry.api.lepidopterology.IAlleleButterflySpeciesBuilder;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.core.genetics.alleles.AlleleSpecies;

public class AlleleButterflySpecies extends AlleleSpecies implements IAlleleButterflySpecies, IAlleleButterflySpeciesBuilder
{
    private final String texture;
    private final Color serumColour;
    private float rarity;
    private float flightDistance;
    private boolean isActualNocturnal;
    private final Set<BiomeDictionary.Type> spawnBiomes;
    private final Map<ItemStack, Float> butterflyLoot;
    private final Map<ItemStack, Float> caterpillarLoot;
    
    public AlleleButterflySpecies(final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final String modID, final String texturePath, final boolean isDominant, final IClassification branch, final String binomial, final Color serumColour) {
        super(modID, uid, unlocalizedName, authority, unlocalizedDescription, isDominant, branch, binomial);
        this.rarity = 0.1f;
        this.flightDistance = 5.0f;
        this.isActualNocturnal = false;
        this.spawnBiomes = new HashSet<BiomeDictionary.Type>();
        this.butterflyLoot = new HashMap<ItemStack, Float>();
        this.caterpillarLoot = new HashMap<ItemStack, Float>();
        this.serumColour = serumColour;
        this.texture = texturePath;
    }
    
    @Override
    public IAlleleButterflySpecies build() {
        AlleleManager.alleleRegistry.registerAllele(this, EnumButterflyChromosome.SPECIES);
        return this;
    }
    
    @Override
    public IButterflyRoot getRoot() {
        return ButterflyManager.butterflyRoot;
    }
    
    @Override
    public AlleleButterflySpecies setRarity(final float rarity) {
        this.rarity = rarity;
        return this;
    }
    
    @Override
    public AlleleButterflySpecies setFlightDistance(final float flightDistance) {
        this.flightDistance = flightDistance;
        return this;
    }
    
    @Override
    public AlleleButterflySpecies setNocturnal() {
        this.isActualNocturnal = true;
        return this;
    }
    
    public AlleleButterflySpecies addSpawnBiomes(final Set<BiomeDictionary.Type> biomeTags) {
        this.spawnBiomes.addAll(biomeTags);
        return this;
    }
    
    public AlleleButterflySpecies addSpawnBiome(final BiomeDictionary.Type biomeTag) {
        this.spawnBiomes.add(biomeTag);
        return this;
    }
    
    @Override
    public String getEntityTexture() {
        return this.getModID() + ":" + "textures/entity" + "/" + this.texture + ".png";
    }
    
    @Override
    public String getItemTexture() {
        return this.getModID() + ":items/" + this.texture;
    }
    
    @Override
    public Set<BiomeDictionary.Type> getSpawnBiomes() {
        return this.spawnBiomes;
    }
    
    @Override
    public boolean strictSpawnMatch() {
        return false;
    }
    
    @Override
    public int getComplexity() {
        return (int)(1.35f / this.rarity * 1.5);
    }
    
    @Override
    public float getResearchSuitability(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return 0.0f;
        }
        if (itemstack.func_77973_b() == Items.field_151069_bo) {
            return 0.9f;
        }
        for (final ItemStack stack : this.butterflyLoot.keySet()) {
            if (stack.func_77969_a(itemstack)) {
                return 1.0f;
            }
        }
        for (final ItemStack stack : this.caterpillarLoot.keySet()) {
            if (stack.func_77969_a(itemstack)) {
                return 1.0f;
            }
        }
        return super.getResearchSuitability(itemstack);
    }
    
    @Override
    public NonNullList<ItemStack> getResearchBounty(final World world, final GameProfile researcher, final IIndividual individual, final int bountyLevel) {
        final ItemStack serum = this.getRoot().getMemberStack(individual.copy(), EnumFlutterType.SERUM);
        final NonNullList<ItemStack> bounty = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        bounty.add((Object)serum);
        return bounty;
    }
    
    @Override
    public boolean isSecret() {
        return this.rarity < 0.25f;
    }
    
    @Override
    public float getRarity() {
        return this.rarity;
    }
    
    @Override
    public float getFlightDistance() {
        return this.flightDistance;
    }
    
    @Override
    public boolean isNocturnal() {
        return this.isActualNocturnal;
    }
    
    @Override
    public Map<ItemStack, Float> getButterflyLoot() {
        return this.butterflyLoot;
    }
    
    @Override
    public Map<ItemStack, Float> getCaterpillarLoot() {
        return this.caterpillarLoot;
    }
    
    @Override
    public int getSpriteColour(final int renderPass) {
        if (renderPass > 0) {
            return this.serumColour.getRGB() & 0xFFFFFF;
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites() {
        final String spriteName = this.getItemTexture();
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        textureMap.func_174942_a(new ResourceLocation(spriteName));
    }
}
