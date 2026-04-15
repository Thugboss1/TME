// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.tiles;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.biome.Biome;
import forestry.api.lepidopterology.IButterflyGenome;
import forestry.api.arboriculture.EnumFruitFamily;
import forestry.api.genetics.IFruitFamily;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.core.network.PacketBufferForestry;
import forestry.arboriculture.network.PacketRipeningUpdate;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketTileStream;
import forestry.apiculture.ModuleApiculture;
import forestry.api.genetics.IIndividual;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.ColourUtil;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.arboriculture.IFruitProvider;
import net.minecraft.world.IBlockAccess;
import forestry.api.arboriculture.ITreekeepingMode;
import java.util.Iterator;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ILeafTickHandler;
import forestry.arboriculture.ModuleArboriculture;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import forestry.api.arboriculture.ITree;
import forestry.api.lepidopterology.ButterflyManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IEffectData;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import forestry.arboriculture.network.IRipeningPacketReceiver;
import forestry.api.lepidopterology.IButterflyNursery;
import forestry.api.genetics.IFruitBearer;
import forestry.api.genetics.IPollinatable;

public class TileLeaves extends TileTreeContainer implements IPollinatable, IFruitBearer, IButterflyNursery, IRipeningPacketReceiver
{
    private int colourFruits;
    @Nullable
    private ResourceLocation fruitSprite;
    @Nullable
    private IAlleleTreeSpecies species;
    @Nullable
    private IButterfly caterpillar;
    private boolean isFruitLeaf;
    private boolean checkFruit;
    private boolean isPollinatedState;
    private int ripeningTime;
    private short ripeningPeriod;
    private int maturationTime;
    private int damage;
    private IEffectData[] effectData;
    private boolean checkedForConversionToDefaultLeaves;
    private static final short hasFruitFlag = 1;
    private static final short isPollinatedFlag = 2;
    
    public TileLeaves() {
        this.checkFruit = true;
        this.ripeningPeriod = 32766;
        this.effectData = new IEffectData[2];
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.ripeningTime = nbttagcompound.func_74765_d("RT");
        this.damage = nbttagcompound.func_74762_e("ENC");
        this.isFruitLeaf = nbttagcompound.func_74767_n("FL");
        this.checkFruit = !nbttagcompound.func_150297_b("FL", 99);
        if (nbttagcompound.func_74764_b("CATER")) {
            this.maturationTime = nbttagcompound.func_74762_e("CATMAT");
            this.caterpillar = ButterflyManager.butterflyRoot.getMember(nbttagcompound.func_74775_l("CATER"));
        }
        final ITree tree = this.getTree();
        if (tree != null) {
            this.setTree(tree);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbtTagCompound) {
        nbtTagCompound = super.func_189515_b(nbtTagCompound);
        nbtTagCompound.func_74768_a("RT", this.getRipeningTime());
        nbtTagCompound.func_74768_a("ENC", this.damage);
        nbtTagCompound.func_74757_a("FL", this.isFruitLeaf);
        if (this.caterpillar != null) {
            nbtTagCompound.func_74768_a("CATMAT", this.maturationTime);
            final NBTTagCompound caterpillarNbt = new NBTTagCompound();
            this.caterpillar.writeToNBT(caterpillarNbt);
            nbtTagCompound.func_74782_a("CATER", (NBTBase)caterpillarNbt);
        }
        return nbtTagCompound;
    }
    
    @Override
    public void onBlockTick(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        final ITree tree = this.getTree();
        if (tree == null) {
            return;
        }
        final ITreeGenome genome = tree.getGenome();
        final IAlleleTreeSpecies primary = genome.getPrimary();
        if (!this.checkedForConversionToDefaultLeaves) {
            if (this.shouldConvertToDefaultLeaves()) {
                IBlockState defaultLeaves = null;
                if (this.isFruitLeaf) {
                    defaultLeaves = ModuleArboriculture.getBlocks().getDefaultLeavesFruit(primary.getUID());
                }
                if (defaultLeaves == null) {
                    defaultLeaves = ModuleArboriculture.getBlocks().getDefaultLeaves(primary.getUID());
                }
                worldIn.func_175656_a(this.func_174877_v(), defaultLeaves);
                return;
            }
            this.checkedForConversionToDefaultLeaves = true;
        }
        final boolean isDestroyed = isDestroyed(tree, this.damage);
        for (final ILeafTickHandler tickHandler : primary.getRoot().getLeafTickHandlers()) {
            if (tickHandler.onRandomLeafTick(tree, this.field_145850_b, rand, this.func_174877_v(), isDestroyed)) {
                return;
            }
        }
        if (isDestroyed) {
            return;
        }
        if (this.damage > 0) {
            --this.damage;
        }
        if (this.hasFruit() && this.getRipeningTime() < this.ripeningPeriod) {
            final ITreekeepingMode treekeepingMode = TreeManager.treeRoot.getTreekeepingMode(this.field_145850_b);
            final float sappinessModifier = treekeepingMode.getSappinessModifier(genome, 1.0f);
            final float sappiness = genome.getSappiness() * sappinessModifier;
            if (rand.nextFloat() < sappiness) {
                ++this.ripeningTime;
                this.sendNetworkUpdateRipening();
            }
        }
        if (this.caterpillar != null) {
            this.matureCaterpillar();
        }
        this.effectData = tree.doEffect(this.effectData, this.field_145850_b, this.func_174877_v());
    }
    
    private boolean shouldConvertToDefaultLeaves() {
        if (this.getOwnerHandler().getOwner() == null) {
            final ITree tree = this.getTree();
            return tree != null && tree.getGenome().matchesTemplateGenome();
        }
        return false;
    }
    
    @Override
    public void setTree(final ITree tree) {
        final ITree oldTree = this.getTree();
        super.setTree(tree);
        final ITreeGenome genome = tree.getGenome();
        this.species = genome.getPrimary();
        if (oldTree != null && !tree.equals(oldTree)) {
            this.checkFruit = true;
        }
        if (tree.canBearFruit() && this.checkFruit && this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            final IFruitProvider fruitProvider = genome.getFruitProvider();
            if (fruitProvider.isFruitLeaf(genome, this.field_145850_b, this.func_174877_v())) {
                this.isFruitLeaf = (fruitProvider.getFruitChance(genome, this.field_145850_b, this.func_174877_v()) >= this.field_145850_b.field_73012_v.nextFloat());
            }
        }
        if (this.isFruitLeaf) {
            final IFruitProvider fruitProvider = genome.getFruitProvider();
            if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
                this.fruitSprite = fruitProvider.getSprite(genome, (IBlockAccess)this.field_145850_b, this.func_174877_v(), this.getRipeningTime());
            }
            this.ripeningPeriod = (short)tree.getGenome().getFruitProvider().getRipeningPeriod();
        }
        else if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
            this.fruitSprite = null;
        }
        this.func_70296_d();
    }
    
    private static boolean isDestroyed(@Nullable final ITree tree, final int damage) {
        return tree != null && damage > tree.getResilience();
    }
    
    public boolean isPollinated() {
        final ITree tree = this.getTree();
        return tree != null && !isDestroyed(tree, this.damage) && tree.getMate() != null;
    }
    
    @SideOnly(Side.CLIENT)
    public int getFoliageColour(final EntityPlayer player) {
        final boolean showPollinated = this.isPollinatedState && GeneticsUtil.hasNaturalistEye(player);
        final int baseColor = this.getLeafSpriteProvider().getColor(showPollinated);
        final ITree tree = this.getTree();
        if (isDestroyed(tree, this.damage)) {
            return ColourUtil.addRGBComponents(baseColor, 92, 61, 0);
        }
        if (this.caterpillar != null) {
            return ColourUtil.multiplyRGBComponents(baseColor, 1.5f);
        }
        return baseColor;
    }
    
    public int getFruitColour() {
        if (this.colourFruits == 0 && this.hasFruit()) {
            this.colourFruits = this.determineFruitColour();
        }
        return this.colourFruits;
    }
    
    private int determineFruitColour() {
        ITree tree = this.getTree();
        if (tree == null) {
            tree = TreeDefinition.Cherry.getIndividual();
        }
        final ITreeGenome genome = tree.getGenome();
        final IFruitProvider fruit = genome.getFruitProvider();
        return fruit.getColour(genome, (IBlockAccess)this.field_145850_b, this.func_174877_v(), this.getRipeningTime());
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getLeaveSprite(final boolean fancy) {
        final ILeafSpriteProvider leafSpriteProvider = this.getLeafSpriteProvider();
        return leafSpriteProvider.getSprite(this.isPollinatedState, fancy);
    }
    
    @SideOnly(Side.CLIENT)
    private ILeafSpriteProvider getLeafSpriteProvider() {
        if (this.species != null) {
            return this.species.getLeafSpriteProvider();
        }
        final IAlleleTreeSpecies oakSpecies = TreeDefinition.Oak.getIndividual().getGenome().getPrimary();
        return oakSpecies.getLeafSpriteProvider();
    }
    
    @Nullable
    public ResourceLocation getFruitSprite() {
        return this.fruitSprite;
    }
    
    public int getRipeningTime() {
        return this.ripeningTime;
    }
    
    public EnumPlantType getPlantType() {
        final ITree tree = this.getTree();
        if (tree == null) {
            return EnumPlantType.Plains;
        }
        return tree.getGenome().getPrimary().getPlantType();
    }
    
    public boolean canMateWith(final IIndividual individual) {
        if (individual instanceof ITree) {
            final ITree tree = this.getTree();
            return tree != null && tree.getMate() == null && (ModuleApiculture.doSelfPollination || !tree.isGeneticEqual(individual));
        }
        return false;
    }
    
    @Override
    public void mateWith(final IIndividual individual) {
        if (individual instanceof ITree) {
            final ITree tree = this.getTree();
            if (tree == null || this.field_145850_b == null) {
                return;
            }
            tree.mate((ITree)individual);
            if (!this.field_145850_b.field_72995_K) {
                this.sendNetworkUpdate();
            }
        }
    }
    
    public ITree getPollen() {
        return this.getTree();
    }
    
    public String getUnlocalizedName() {
        final ITree tree = this.getTree();
        if (tree == null) {
            return "for.leaves.corrupted";
        }
        return tree.getGenome().getPrimary().getUnlocalizedName();
    }
    
    private void sendNetworkUpdate() {
        NetworkUtil.sendNetworkPacket(new PacketTileStream((T)this), this.field_174879_c, this.field_145850_b);
    }
    
    private void sendNetworkUpdateRipening() {
        final int newColourFruits = this.determineFruitColour();
        if (newColourFruits == this.colourFruits) {
            return;
        }
        this.colourFruits = newColourFruits;
        final PacketRipeningUpdate ripeningUpdate = new PacketRipeningUpdate(this);
        NetworkUtil.sendNetworkPacket(ripeningUpdate, this.field_174879_c, this.field_145850_b);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        byte leafState = 0;
        final boolean hasFruit = this.hasFruit();
        if (this.isPollinated()) {
            leafState |= 0x2;
        }
        if (hasFruit) {
            leafState |= 0x1;
        }
        data.writeByte((int)leafState);
        if (hasFruit) {
            final String fruitAlleleUID = this.getTree().getGenome().getActiveAllele(EnumTreeChromosome.FRUITS).getUID();
            final int colourFruits = this.getFruitColour();
            data.func_180714_a(fruitAlleleUID);
            data.writeInt(colourFruits);
        }
    }
    
    @Override
    public void readData(final PacketBufferForestry data) {
        final String speciesUID = data.readString();
        final byte leafState = data.readByte();
        this.isFruitLeaf = ((leafState & 0x1) > 0);
        this.isPollinatedState = ((leafState & 0x2) > 0);
        String fruitAlleleUID = null;
        if (this.isFruitLeaf) {
            fruitAlleleUID = data.readString();
            this.colourFruits = data.readInt();
        }
        final IAllele[] treeTemplate = TreeManager.treeRoot.getTemplate(speciesUID);
        if (treeTemplate != null) {
            if (fruitAlleleUID != null) {
                final IAllele fruitAllele = AlleleManager.alleleRegistry.getAllele(fruitAlleleUID);
                if (fruitAllele instanceof IAlleleFruit) {
                    treeTemplate[EnumTreeChromosome.FRUITS.ordinal()] = fruitAllele;
                }
            }
            final ITree tree = TreeManager.treeRoot.templateAsIndividual(treeTemplate);
            if (this.isPollinatedState) {
                tree.mate(tree);
            }
            this.setTree(tree);
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
    }
    
    @Override
    public void fromRipeningPacket(final int newColourFruits) {
        if (newColourFruits == this.colourFruits) {
            return;
        }
        this.colourFruits = newColourFruits;
        this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
    }
    
    @Override
    public NonNullList<ItemStack> pickFruit(final ItemStack tool) {
        final ITree tree = this.getTree();
        if (tree == null || !this.hasFruit()) {
            return (NonNullList<ItemStack>)NonNullList.func_191196_a();
        }
        final NonNullList<ItemStack> produceStacks = tree.produceStacks(this.field_145850_b, this.func_174877_v(), this.getRipeningTime());
        this.ripeningTime = 0;
        this.sendNetworkUpdateRipening();
        return produceStacks;
    }
    
    @Override
    public IFruitFamily getFruitFamily() {
        final ITree tree = this.getTree();
        if (tree == null) {
            return EnumFruitFamily.NONE;
        }
        return tree.getGenome().getFruitProvider().getFamily();
    }
    
    @Override
    public float getRipeness() {
        if (this.ripeningPeriod == 0) {
            return 1.0f;
        }
        if (this.getTree() == null) {
            return 0.0f;
        }
        return this.getRipeningTime() / (float)this.ripeningPeriod;
    }
    
    @Override
    public boolean hasFruit() {
        return this.isFruitLeaf && !isDestroyed(this.getTree(), this.damage);
    }
    
    @Override
    public void addRipeness(final float add) {
        if (this.getTree() == null || !this.isFruitLeaf || this.getRipeningTime() >= this.ripeningPeriod) {
            return;
        }
        this.ripeningTime += (int)(this.ripeningPeriod * add);
        this.sendNetworkUpdateRipening();
    }
    
    @Nullable
    public String getSpeciesUID() {
        if (this.species == null) {
            return null;
        }
        return this.species.getUID();
    }
    
    private void matureCaterpillar() {
        if (this.caterpillar == null) {
            return;
        }
        ++this.maturationTime;
        final ITree tree = this.getTree();
        final boolean wasDestroyed = isDestroyed(tree, this.damage);
        this.damage += this.caterpillar.getGenome().getMetabolism();
        final IButterflyGenome caterpillarGenome = this.caterpillar.getGenome();
        final int caterpillarMatureTime = Math.round(caterpillarGenome.getLifespan() / (float)(caterpillarGenome.getFertility() * 2));
        if (this.maturationTime >= caterpillarMatureTime) {
            ButterflyManager.butterflyRoot.plantCocoon(this.field_145850_b, this.field_174879_c.func_177977_b(), this.getCaterpillar(), this.getOwnerHandler().getOwner(), 0, false);
            this.setCaterpillar(null);
        }
        else if (!wasDestroyed && isDestroyed(tree, this.damage)) {
            this.sendNetworkUpdate();
        }
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    @Nullable
    @Override
    public IButterfly getCaterpillar() {
        return this.caterpillar;
    }
    
    @Override
    public IIndividual getNanny() {
        return this.getTree();
    }
    
    @Override
    public void setCaterpillar(@Nullable final IButterfly caterpillar) {
        this.maturationTime = 0;
        this.caterpillar = caterpillar;
        this.sendNetworkUpdate();
    }
    
    @Override
    public boolean canNurse(final IButterfly caterpillar) {
        final ITree tree = this.getTree();
        return !isDestroyed(tree, this.damage) && this.caterpillar == null;
    }
    
    public Biome getBiome() {
        return this.field_145850_b.func_180494_b(this.field_174879_c);
    }
    
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromBiome(this.getBiome(), this.field_174879_c);
    }
    
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getBiome().func_76727_i());
    }
    
    @Override
    public World getWorldObj() {
        return this.field_145850_b;
    }
}
