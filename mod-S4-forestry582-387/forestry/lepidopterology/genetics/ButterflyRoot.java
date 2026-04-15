// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import java.util.ArrayList;
import net.minecraft.entity.EntityLiving;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IGenome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IDatabasePlugin;
import forestry.api.genetics.IAlyzerPlugin;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.world.storage.WorldSavedData;
import forestry.api.lepidopterology.ILepidopteristTracker;
import java.util.Collections;
import forestry.api.genetics.IMutation;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.lepidopterology.IButterflyGenome;
import forestry.api.lepidopterology.IButterflyNursery;
import forestry.core.utils.GeneticsUtil;
import forestry.core.utils.BlockUtil;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.lepidopterology.blocks.BlockRegistryLepidopterology;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.lepidopterology.tiles.TileCocoon;
import com.mojang.authlib.GameProfile;
import forestry.core.utils.EntityUtil;
import net.minecraft.util.math.BlockPos;
import forestry.lepidopterology.entities.EntityButterfly;
import net.minecraft.world.World;
import forestry.lepidopterology.items.ItemButterflyGE;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.ISpeciesType;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import forestry.lepidopterology.items.ItemRegistryLepidopterology;
import com.google.common.base.Preconditions;
import forestry.lepidopterology.ModuleLepidopterology;
import forestry.api.lepidopterology.EnumFlutterType;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.api.genetics.IAllele;
import java.util.Map;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.IButterflyMutation;
import forestry.api.lepidopterology.IButterfly;
import java.util.List;
import forestry.api.lepidopterology.IButterflyRoot;
import forestry.core.genetics.SpeciesRoot;

public class ButterflyRoot extends SpeciesRoot implements IButterflyRoot
{
    private static int butterflySpeciesCount;
    public static final String UID = "rootButterflies";
    private static final List<IButterfly> butterflyTemplates;
    private static final List<IButterflyMutation> butterflyMutations;
    
    @Override
    public String getUID() {
        return "rootButterflies";
    }
    
    @Override
    public Class<? extends IIndividual> getMemberClass() {
        return IButterfly.class;
    }
    
    @Override
    public int getSpeciesCount() {
        if (ButterflyRoot.butterflySpeciesCount < 0) {
            ButterflyRoot.butterflySpeciesCount = 0;
            for (final Map.Entry<String, IAllele> entry : AlleleManager.alleleRegistry.getRegisteredAlleles().entrySet()) {
                if (entry.getValue() instanceof IAlleleButterflySpecies && entry.getValue().isCounted()) {
                    ++ButterflyRoot.butterflySpeciesCount;
                }
            }
        }
        return ButterflyRoot.butterflySpeciesCount;
    }
    
    @Override
    public boolean isMember(final ItemStack stack) {
        return this.getType(stack) != null;
    }
    
    @Nullable
    @Override
    public EnumFlutterType getType(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final ItemRegistryLepidopterology butterflyItems = ModuleLepidopterology.getItems();
        Preconditions.checkNotNull((Object)butterflyItems);
        final Item item = stack.func_77973_b();
        if (butterflyItems.butterflyGE == item) {
            return EnumFlutterType.BUTTERFLY;
        }
        if (butterflyItems.serumGE == item) {
            return EnumFlutterType.SERUM;
        }
        if (butterflyItems.caterpillarGE == item) {
            return EnumFlutterType.CATERPILLAR;
        }
        if (butterflyItems.cocoonGE == item) {
            return EnumFlutterType.COCOON;
        }
        return null;
    }
    
    @Override
    public EnumFlutterType getIconType() {
        return EnumFlutterType.BUTTERFLY;
    }
    
    @Override
    public ISpeciesType[] getTypes() {
        return EnumFlutterType.values();
    }
    
    @Override
    public boolean isMember(final ItemStack stack, final ISpeciesType type) {
        return this.getType(stack) == type;
    }
    
    @Override
    public boolean isMember(final IIndividual individual) {
        return individual instanceof IButterfly;
    }
    
    @Override
    public IButterfly getMember(final ItemStack stack) {
        if (!this.isMember(stack) || stack.func_77978_p() == null) {
            return null;
        }
        return new Butterfly(stack.func_77978_p());
    }
    
    @Override
    public IButterfly getMember(final NBTTagCompound compound) {
        return new Butterfly(compound);
    }
    
    @Override
    public ItemStack getMemberStack(final IIndividual butterfly, final ISpeciesType type) {
        Preconditions.checkArgument(type instanceof EnumFlutterType);
        final ItemRegistryLepidopterology items = ModuleLepidopterology.getItems();
        Preconditions.checkNotNull((Object)items);
        Item butterflyItem = null;
        switch ((EnumFlutterType)type) {
            case SERUM: {
                butterflyItem = items.serumGE;
                break;
            }
            case CATERPILLAR: {
                butterflyItem = items.caterpillarGE;
                break;
            }
            case COCOON: {
                butterflyItem = items.cocoonGE;
                break;
            }
            default: {
                butterflyItem = items.butterflyGE;
                break;
            }
        }
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        butterfly.writeToNBT(nbttagcompound);
        final ItemStack stack = new ItemStack(butterflyItem);
        stack.func_77982_d(nbttagcompound);
        if (type == EnumFlutterType.CATERPILLAR) {
            ItemButterflyGE.setAge(stack, 0);
        }
        return stack;
    }
    
    public EntityButterfly spawnButterflyInWorld(final World world, final IButterfly butterfly, final double x, final double y, final double z) {
        return EntityUtil.spawnEntity(world, new EntityButterfly(world, butterfly, new BlockPos(x, y, z)), x, y, z);
    }
    
    @Override
    public BlockPos plantCocoon(final World world, final BlockPos coordinates, final IButterfly caterpillar, final GameProfile owner, final int age, final boolean createNursery) {
        if (caterpillar == null) {
            return BlockPos.field_177992_a;
        }
        final BlockRegistryLepidopterology blocks = ModuleLepidopterology.getBlocks();
        final BlockPos pos = this.getValidCocoonPos(world, coordinates, caterpillar, owner, createNursery);
        if (pos == BlockPos.field_177992_a) {
            return pos;
        }
        final IBlockState state = blocks.cocoon.func_176223_P();
        final boolean placed = world.func_175656_a(pos, state);
        if (!placed) {
            return BlockPos.field_177992_a;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (blocks.cocoon != block) {
            return BlockPos.field_177992_a;
        }
        final TileCocoon cocoon = TileUtil.getTile((IBlockAccess)world, pos, TileCocoon.class);
        if (cocoon == null) {
            world.func_175698_g(pos);
            return BlockPos.field_177992_a;
        }
        cocoon.setCaterpillar(caterpillar);
        cocoon.getOwnerHandler().setOwner(owner);
        cocoon.setAge(age);
        return pos;
    }
    
    private BlockPos getValidCocoonPos(final World world, final BlockPos pos, final IButterfly caterpillar, final GameProfile gameProfile, final boolean createNursery) {
        if (this.isPositionValid(world, pos.func_177977_b(), caterpillar, gameProfile, createNursery)) {
            return pos.func_177977_b();
        }
        for (int tries = 0; tries < 3; ++tries) {
            for (int y = 1; y < world.field_73012_v.nextInt(5); ++y) {
                final BlockPos coordinate = pos.func_177982_a(world.field_73012_v.nextInt(6) - 3, -y, world.field_73012_v.nextInt(6) - 3);
                if (this.isPositionValid(world, coordinate, caterpillar, gameProfile, createNursery)) {
                    return coordinate;
                }
            }
        }
        return BlockPos.field_177992_a;
    }
    
    public boolean isPositionValid(final World world, final BlockPos pos, final IButterfly caterpillar, final GameProfile gameProfile, final boolean createNursery) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (BlockUtil.canReplace(blockState, world, pos)) {
            final BlockPos nurseryPos = pos.func_177984_a();
            IButterflyNursery nursery = GeneticsUtil.getNursery(world, nurseryPos);
            if (this.isNurseryValid(nursery, caterpillar, gameProfile)) {
                return true;
            }
            if (createNursery && GeneticsUtil.canCreateNursery(world, nurseryPos)) {
                nursery = GeneticsUtil.getOrCreateNursery(gameProfile, world, nurseryPos, false);
                return this.isNurseryValid(nursery, caterpillar, gameProfile);
            }
        }
        return false;
    }
    
    private boolean isNurseryValid(@Nullable final IButterflyNursery nursery, final IButterfly caterpillar, final GameProfile gameProfile) {
        return nursery != null && nursery.canNurse(caterpillar);
    }
    
    @Override
    public boolean isMated(final ItemStack stack) {
        final IButterfly butterfly = this.getMember(stack);
        return butterfly != null && butterfly.getMate() != null;
    }
    
    @Override
    public IButterfly templateAsIndividual(final IAllele[] template) {
        return new Butterfly(this.templateAsGenome(template));
    }
    
    @Override
    public IButterfly templateAsIndividual(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new Butterfly(this.templateAsGenome(templateActive, templateInactive));
    }
    
    @Override
    public IButterflyGenome templateAsGenome(final IAllele[] template) {
        return new ButterflyGenome(this.templateAsChromosomes(template));
    }
    
    @Override
    public IButterflyGenome templateAsGenome(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new ButterflyGenome(this.templateAsChromosomes(templateActive, templateInactive));
    }
    
    @Override
    public List<IButterfly> getIndividualTemplates() {
        return ButterflyRoot.butterflyTemplates;
    }
    
    @Override
    public IAllele[] getDefaultTemplate() {
        return MothDefinition.Brimstone.getTemplate();
    }
    
    @Override
    public void registerTemplate(final String identifier, final IAllele[] template) {
        ButterflyRoot.butterflyTemplates.add(ButterflyManager.butterflyRoot.templateAsIndividual(template));
        this.speciesTemplates.put(identifier, template);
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
        ButterflyRoot.butterflyMutations.add((IButterflyMutation)mutation);
    }
    
    @Override
    public List<IButterflyMutation> getMutations(final boolean shuffle) {
        if (shuffle) {
            Collections.shuffle(ButterflyRoot.butterflyMutations);
        }
        return ButterflyRoot.butterflyMutations;
    }
    
    @Override
    public ILepidopteristTracker getBreedingTracker(final World world, @Nullable final GameProfile player) {
        final String filename = "LepidopteristTracker." + ((player == null) ? "common" : player.getId());
        LepidopteristTracker tracker = (LepidopteristTracker)world.func_72943_a((Class)LepidopteristTracker.class, filename);
        if (tracker == null) {
            tracker = new LepidopteristTracker(filename);
            world.func_72823_a(filename, (WorldSavedData)tracker);
        }
        tracker.setUsername(player);
        tracker.setWorld(world);
        return tracker;
    }
    
    @Override
    public IChromosomeType[] getKaryotype() {
        return EnumButterflyChromosome.values();
    }
    
    @Override
    public IChromosomeType getSpeciesChromosomeType() {
        return EnumButterflyChromosome.SPECIES;
    }
    
    @Override
    public IAlyzerPlugin getAlyzerPlugin() {
        return FlutterlyzerPlugin.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IDatabasePlugin getSpeciesPlugin() {
        return ButterflyPlugin.INSTANCE;
    }
    
    static {
        ButterflyRoot.butterflySpeciesCount = -1;
        butterflyTemplates = new ArrayList<IButterfly>();
        butterflyMutations = new ArrayList<IButterflyMutation>();
    }
}
