// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IPollinatable;
import forestry.api.genetics.ICheckPollinatable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IDatabasePlugin;
import forestry.api.genetics.IAlyzerPlugin;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IMutation;
import java.util.Collections;
import forestry.api.arboriculture.TreeManager;
import java.util.Locale;
import forestry.core.utils.Log;
import net.minecraft.world.storage.WorldSavedData;
import forestry.api.arboriculture.IArboristTracker;
import forestry.arboriculture.blocks.BlockFruitPod;
import net.minecraft.util.EnumFacing;
import forestry.arboriculture.tiles.TileFruitPod;
import net.minecraft.block.BlockHorizontal;
import forestry.core.utils.BlockUtil;
import forestry.api.arboriculture.IAlleleFruit;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.arboriculture.blocks.BlockRegistryArboriculture;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.block.properties.IProperty;
import forestry.arboriculture.blocks.BlockSapling;
import com.mojang.authlib.GameProfile;
import com.google.common.base.Preconditions;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileTreeContainer;
import forestry.arboriculture.tiles.TileSapling;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import forestry.arboriculture.items.ItemRegistryArboriculture;
import forestry.arboriculture.ModuleArboriculture;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.genetics.ISpeciesType;
import java.util.Iterator;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import java.util.HashMap;
import forestry.api.arboriculture.ILeafTickHandler;
import java.util.LinkedList;
import forestry.api.arboriculture.ITreeMutation;
import forestry.api.arboriculture.IFruitProvider;
import java.util.Collection;
import forestry.api.genetics.IFruitFamily;
import java.util.Map;
import forestry.api.arboriculture.ITree;
import java.util.List;
import javax.annotation.Nullable;
import forestry.api.arboriculture.ITreekeepingMode;
import forestry.api.arboriculture.ITreeRoot;
import forestry.core.genetics.SpeciesRoot;

public class TreeRoot extends SpeciesRoot implements ITreeRoot
{
    public static final String UID = "rootTrees";
    private static int treeSpeciesCount;
    @Nullable
    private static ITreekeepingMode activeTreekeepingMode;
    public static final List<ITree> treeTemplates;
    private final Map<IFruitFamily, Collection<IFruitProvider>> providersForFamilies;
    private final List<ITreekeepingMode> treekeepingModes;
    private static final List<ITreeMutation> treeMutations;
    private final LinkedList<ILeafTickHandler> leafTickHandlers;
    
    public TreeRoot() {
        this.providersForFamilies = new HashMap<IFruitFamily, Collection<IFruitProvider>>();
        this.treekeepingModes = new ArrayList<ITreekeepingMode>();
        this.leafTickHandlers = new LinkedList<ILeafTickHandler>();
        this.setResearchSuitability(new ItemStack(Blocks.field_150345_g, 1, 32767), 1.0f);
    }
    
    @Override
    public String getUID() {
        return "rootTrees";
    }
    
    @Override
    public Class<? extends IIndividual> getMemberClass() {
        return ITree.class;
    }
    
    @Override
    public int getSpeciesCount() {
        if (TreeRoot.treeSpeciesCount < 0) {
            TreeRoot.treeSpeciesCount = 0;
            for (final Map.Entry<String, IAllele> entry : AlleleManager.alleleRegistry.getRegisteredAlleles().entrySet()) {
                if (entry.getValue() instanceof IAlleleTreeSpecies && entry.getValue().isCounted()) {
                    ++TreeRoot.treeSpeciesCount;
                }
            }
        }
        return TreeRoot.treeSpeciesCount;
    }
    
    @Override
    public boolean isMember(final ItemStack itemstack) {
        return this.getType(itemstack) != null;
    }
    
    @Override
    public boolean isMember(final ItemStack stack, final ISpeciesType type) {
        return this.getType(stack) == type;
    }
    
    @Override
    public boolean isMember(final IIndividual individual) {
        return individual instanceof ITree;
    }
    
    @Nullable
    @Override
    public EnumGermlingType getType(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final ItemRegistryArboriculture items = ModuleArboriculture.getItems();
        final Item item = stack.func_77973_b();
        if (items.sapling == item) {
            return EnumGermlingType.SAPLING;
        }
        if (items.pollenFertile == item) {
            return EnumGermlingType.POLLEN;
        }
        return null;
    }
    
    @Override
    public EnumGermlingType getIconType() {
        return EnumGermlingType.SAPLING;
    }
    
    @Override
    public ISpeciesType[] getTypes() {
        return EnumGermlingType.values();
    }
    
    @Override
    public ITree getTree(final World world, final BlockPos pos) {
        return TileUtil.getResultFromTile((IBlockAccess)world, pos, TileSapling.class, TileTreeContainer::getTree);
    }
    
    @Nullable
    @Override
    public ITree getMember(final ItemStack itemstack) {
        if (!this.isMember(itemstack) || itemstack.func_77978_p() == null) {
            return null;
        }
        return new Tree(itemstack.func_77978_p());
    }
    
    @Override
    public ITree getMember(final NBTTagCompound compound) {
        return new Tree(compound);
    }
    
    @Override
    public ITree getTree(final World world, final ITreeGenome genome) {
        return new Tree(genome);
    }
    
    @Override
    public ItemStack getMemberStack(final IIndividual tree, final ISpeciesType type) {
        Preconditions.checkArgument(tree instanceof ITree, (Object)"individual is not a tree");
        Preconditions.checkArgument(type instanceof EnumGermlingType, (Object)"type is not an EnumGermlingType");
        final ItemRegistryArboriculture items = ModuleArboriculture.getItems();
        Item germlingItem = null;
        switch ((EnumGermlingType)type) {
            case SAPLING: {
                germlingItem = items.sapling;
                break;
            }
            case POLLEN: {
                germlingItem = items.pollenFertile;
                break;
            }
            default: {
                throw new RuntimeException("Cannot instantiate a tree of type " + type);
            }
        }
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        tree.writeToNBT(nbttagcompound);
        final ItemStack treeStack = new ItemStack(germlingItem);
        treeStack.func_77982_d(nbttagcompound);
        return treeStack;
    }
    
    @Override
    public boolean plantSapling(final World world, final ITree tree, final GameProfile owner, final BlockPos pos) {
        final BlockRegistryArboriculture blocks = ModuleArboriculture.getBlocks();
        final IBlockState state = blocks.saplingGE.func_176223_P().func_177226_a((IProperty)BlockSapling.TREE, (Comparable)tree.getGenome().getPrimary());
        final boolean placed = world.func_175656_a(pos, state);
        if (!placed) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        if (blocks.saplingGE != block) {
            return false;
        }
        final TileSapling sapling = TileUtil.getTile((IBlockAccess)world, pos, TileSapling.class);
        if (sapling == null) {
            world.func_175698_g(pos);
            return false;
        }
        sapling.setTree(tree.copy());
        sapling.getOwnerHandler().setOwner(owner);
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.SoundFXType.BLOCK_PLACE, pos, blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        return true;
    }
    
    @Override
    public boolean setFruitBlock(final World world, final ITreeGenome genome, final IAlleleFruit allele, final float yield, final BlockPos pos) {
        final BlockRegistryArboriculture blocks = ModuleArboriculture.getBlocks();
        final EnumFacing facing = BlockUtil.getValidPodFacing(world, pos);
        if (facing != null) {
            final BlockFruitPod fruitPod = blocks.getFruitPod(allele);
            if (fruitPod != null) {
                final IBlockState state = fruitPod.func_176223_P().func_177226_a((IProperty)BlockHorizontal.field_185512_D, (Comparable)facing);
                final boolean placed = world.func_175656_a(pos, state);
                if (placed) {
                    final Block block = world.func_180495_p(pos).func_177230_c();
                    if (fruitPod == block) {
                        final TileFruitPod pod = TileUtil.getTile((IBlockAccess)world, pos, TileFruitPod.class);
                        if (pod != null) {
                            pod.setProperties(genome, allele, yield);
                            world.func_175704_b(pos, pos);
                            return true;
                        }
                        world.func_175698_g(pos);
                        return false;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public ITreeGenome templateAsGenome(final IAllele[] template) {
        return new TreeGenome(this.templateAsChromosomes(template));
    }
    
    @Override
    public ITreeGenome templateAsGenome(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new TreeGenome(this.templateAsChromosomes(templateActive, templateInactive));
    }
    
    @Override
    public ITree templateAsIndividual(final IAllele[] template) {
        return new Tree(this.templateAsGenome(template));
    }
    
    @Override
    public ITree templateAsIndividual(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new Tree(this.templateAsGenome(templateActive, templateInactive));
    }
    
    @Override
    public IArboristTracker getBreedingTracker(final World world, @Nullable final GameProfile player) {
        final String filename = "ArboristTracker." + ((player == null) ? "common" : player.getId());
        ArboristTracker tracker = (ArboristTracker)world.func_72943_a((Class)ArboristTracker.class, filename);
        if (tracker == null) {
            tracker = new ArboristTracker(filename);
            world.func_72823_a(filename, (WorldSavedData)tracker);
        }
        tracker.setUsername(player);
        tracker.setWorld(world);
        return tracker;
    }
    
    @Override
    public List<ITreekeepingMode> getTreekeepingModes() {
        return this.treekeepingModes;
    }
    
    @Override
    public ITreekeepingMode getTreekeepingMode(final World world) {
        if (TreeRoot.activeTreekeepingMode != null) {
            return TreeRoot.activeTreekeepingMode;
        }
        final IArboristTracker tracker = this.getBreedingTracker(world, null);
        final String modeName = tracker.getModeName();
        final ITreekeepingMode mode = this.getTreekeepingMode(modeName);
        Preconditions.checkNotNull((Object)mode);
        this.setTreekeepingMode(world, mode);
        Log.debug("Set Treekeeping mode for a world to " + mode, new Object[0]);
        return TreeRoot.activeTreekeepingMode;
    }
    
    @Override
    public void registerTreekeepingMode(final ITreekeepingMode mode) {
        this.treekeepingModes.add(mode);
    }
    
    @Override
    public void setTreekeepingMode(final World world, final ITreekeepingMode mode) {
        TreeRoot.activeTreekeepingMode = mode;
        this.getBreedingTracker(world, null).setModeName(mode.getName());
    }
    
    @Override
    public ITreekeepingMode getTreekeepingMode(final String name) {
        for (final ITreekeepingMode mode : this.treekeepingModes) {
            if (mode.getName().equals(name) || mode.getName().equals(name.toLowerCase(Locale.ENGLISH))) {
                return mode;
            }
        }
        Log.debug("Failed to find a Treekeeping mode called '%s', reverting to fallback.", new Object[0]);
        return this.treekeepingModes.get(0);
    }
    
    @Override
    public List<ITree> getIndividualTemplates() {
        return TreeRoot.treeTemplates;
    }
    
    @Override
    public void registerTemplate(final String identifier, final IAllele[] template) {
        TreeRoot.treeTemplates.add(new Tree(TreeManager.treeRoot.templateAsGenome(template)));
        this.speciesTemplates.put(identifier, template);
    }
    
    @Override
    public IAllele[] getDefaultTemplate() {
        return TreeDefinition.Oak.getTemplate();
    }
    
    @Override
    public List<ITreeMutation> getMutations(final boolean shuffle) {
        if (shuffle) {
            Collections.shuffle(TreeRoot.treeMutations);
        }
        return TreeRoot.treeMutations;
    }
    
    @Override
    public void registerMutation(final IMutation mutation) {
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getTemplate()[0].getUID())) {
            return;
        }
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getAllele0().getUID())) {
            return;
        }
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getAllele1().getUID())) {
            return;
        }
        TreeRoot.treeMutations.add((ITreeMutation)mutation);
    }
    
    @Override
    public void registerLeafTickHandler(final ILeafTickHandler handler) {
        this.leafTickHandlers.add(handler);
    }
    
    @Override
    public Collection<ILeafTickHandler> getLeafTickHandlers() {
        return this.leafTickHandlers;
    }
    
    @Override
    public IChromosomeType[] getKaryotype() {
        return EnumTreeChromosome.values();
    }
    
    @Override
    public IChromosomeType getSpeciesChromosomeType() {
        return EnumTreeChromosome.SPECIES;
    }
    
    @Override
    public IAlyzerPlugin getAlyzerPlugin() {
        return TreeAlyzerPlugin.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IDatabasePlugin getSpeciesPlugin() {
        return TreePlugin.INSTANCE;
    }
    
    @Override
    public ICheckPollinatable createPollinatable(final IIndividual individual) {
        Preconditions.checkArgument(individual instanceof ITree, (Object)"individual must be a tree");
        return new CheckPollinatableTree((ITree)individual);
    }
    
    @Nullable
    @Override
    public IPollinatable tryConvertToPollinatable(@Nullable final GameProfile owner, final World world, final BlockPos pos, final IIndividual individual) {
        Preconditions.checkArgument(individual instanceof ITree, (Object)"pollen must be an instance of ITree");
        final ITree pollen = (ITree)individual;
        if (pollen.setLeaves(world, owner, pos)) {
            return TileUtil.getTile((IBlockAccess)world, pos, IPollinatable.class);
        }
        return null;
    }
    
    @Override
    public Collection<IFruitProvider> getFruitProvidersForFruitFamily(final IFruitFamily fruitFamily) {
        if (this.providersForFamilies.isEmpty()) {
            final Collection<IAlleleFruit> fruitAlleles = (Collection<IAlleleFruit>)AlleleManager.alleleRegistry.getRegisteredAlleles(EnumTreeChromosome.FRUITS);
            for (final IAlleleFruit alleleFruit : fruitAlleles) {
                final IFruitProvider fruitProvider = alleleFruit.getProvider();
                final Collection<IFruitProvider> fruitProviders = this.providersForFamilies.computeIfAbsent(fruitProvider.getFamily(), k -> new ArrayList());
                fruitProviders.add(fruitProvider);
            }
        }
        return this.providersForFamilies.computeIfAbsent(fruitFamily, k -> new ArrayList());
    }
    
    static {
        TreeRoot.treeSpeciesCount = -1;
        treeTemplates = new ArrayList<ITree>();
        treeMutations = new ArrayList<ITreeMutation>();
    }
}
