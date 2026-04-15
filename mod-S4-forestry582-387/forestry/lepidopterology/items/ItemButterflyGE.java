// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.items;

import forestry.api.lepidopterology.IButterflyGenome;
import com.google.common.base.Preconditions;
import forestry.lepidopterology.genetics.ButterflyDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.core.utils.Translator;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.api.genetics.IChromosomeType;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.core.ITextureManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.lepidopterology.IButterflyNursery;
import net.minecraft.block.state.IBlockState;
import forestry.core.utils.GeneticsUtil;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.utils.EntityUtil;
import forestry.lepidopterology.ModuleLepidopterology;
import forestry.lepidopterology.entities.EntityButterfly;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import forestry.api.genetics.ISpeciesType;
import forestry.core.config.Config;
import forestry.api.genetics.IIndividual;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import forestry.lepidopterology.genetics.ButterflyGenome;
import forestry.api.genetics.IAlleleSpecies;
import javax.annotation.Nullable;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.lepidopterology.IButterfly;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.api.lepidopterology.EnumFlutterType;
import java.util.Random;
import forestry.core.items.IColoredItem;
import forestry.api.core.ISpriteRegister;
import forestry.core.genetics.ItemGE;

public class ItemButterflyGE extends ItemGE implements ISpriteRegister, IColoredItem
{
    private static final Random rand;
    public static final String NBT_AGE = "Age";
    private final EnumFlutterType type;
    
    public ItemButterflyGE(final EnumFlutterType type) {
        super(Tabs.tabLepidopterology);
        this.type = type;
    }
    
    @Nullable
    @Override
    public IButterfly getIndividual(final ItemStack itemstack) {
        return ButterflyManager.butterflyRoot.getMember(itemstack);
    }
    
    @Override
    protected IAlleleSpecies getSpecies(final ItemStack itemStack) {
        return ButterflyGenome.getSpecies(itemStack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.addCreativeItems(subItems, true);
        }
    }
    
    public void addCreativeItems(final NonNullList<ItemStack> subItems, final boolean hideSecrets) {
        if (this.type == EnumFlutterType.COCOON) {
            for (int age = 0; age < 3; ++age) {
                for (final IIndividual individual : ButterflyManager.butterflyRoot.getIndividualTemplates()) {
                    if (hideSecrets && individual.isSecret() && !Config.isDebug) {
                        continue;
                    }
                    final ItemStack butterfly = ButterflyManager.butterflyRoot.getMemberStack(individual, this.type);
                    setAge(butterfly, age);
                    subItems.add((Object)butterfly);
                }
            }
        }
        else {
            for (final IIndividual individual2 : ButterflyManager.butterflyRoot.getIndividualTemplates()) {
                if (hideSecrets && individual2.isSecret() && !Config.isDebug) {
                    continue;
                }
                subItems.add((Object)ButterflyManager.butterflyRoot.getMemberStack(individual2, this.type));
            }
        }
    }
    
    public boolean onEntityItemUpdate(final EntityItem entityItem) {
        if (this.type != EnumFlutterType.BUTTERFLY) {
            return false;
        }
        if (entityItem.field_70170_p.field_72995_K || entityItem.field_70173_aa < 80) {
            return false;
        }
        if (ItemButterflyGE.rand.nextInt(24) != 0) {
            return false;
        }
        final IButterfly butterfly = ButterflyManager.butterflyRoot.getMember(entityItem.func_92059_d());
        if (butterfly == null) {
            return false;
        }
        if (!butterfly.canTakeFlight(entityItem.field_70170_p, entityItem.field_70165_t, entityItem.field_70163_u, entityItem.field_70161_v)) {
            return false;
        }
        if (entityItem.field_70170_p.func_72907_a((Class)EntityButterfly.class) > ModuleLepidopterology.entityConstraint) {
            return false;
        }
        EntityUtil.spawnEntity(entityItem.field_70170_p, new EntityButterfly(entityItem.field_70170_p, butterfly, entityItem.func_180425_c()), entityItem.field_70165_t, entityItem.field_70163_u, entityItem.field_70161_v);
        if (!entityItem.func_92059_d().func_190926_b()) {
            entityItem.func_92059_d().func_190918_g(1);
        }
        else {
            entityItem.func_70106_y();
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        switch (this.type) {
            case CATERPILLAR: {
                manager.registerItemModel(item, 0, "caterpillar");
                break;
            }
            case BUTTERFLY: {
                manager.registerItemModel(item, 0, "butterflyGE");
                break;
            }
            case COCOON: {
                manager.registerItemModel(item, (ItemMeshDefinition)new CocoonMeshDefinition());
                for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
                    if (allele instanceof IAlleleButterflyCocoon) {
                        for (int age = 0; age < 3; ++age) {
                            ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)((IAlleleButterflyCocoon)allele).getCocoonItemModel(age) });
                        }
                    }
                }
                break;
            }
            default: {
                manager.registerItemModel(item, 0, "liquids/jar");
                break;
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final IButterfly flutter = ButterflyManager.butterflyRoot.getMember(stack);
        final IBlockState blockState = world.func_180495_p(pos);
        if (this.type == EnumFlutterType.COCOON) {
            pos = ButterflyManager.butterflyRoot.plantCocoon(world, pos, flutter, player.func_146103_bH(), getAge(stack), true);
            if (pos != BlockPos.field_177992_a) {
                final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.SoundFXType.BLOCK_PLACE, pos, blockState);
                NetworkUtil.sendNetworkPacket(packet, pos, world);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                return EnumActionResult.SUCCESS;
            }
            return EnumActionResult.PASS;
        }
        else {
            if (this.type != EnumFlutterType.CATERPILLAR) {
                return EnumActionResult.PASS;
            }
            final IButterflyNursery nursery = GeneticsUtil.getOrCreateNursery(player.func_146103_bH(), world, pos, true);
            if (nursery == null) {
                return EnumActionResult.PASS;
            }
            if (!nursery.canNurse(flutter)) {
                return EnumActionResult.PASS;
            }
            nursery.setCaterpillar(flutter);
            final PacketFXSignal packet2 = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, blockState);
            NetworkUtil.sendNetworkPacket(packet2, pos, world);
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
    }
    
    public static void setAge(final ItemStack cocoon, final int age) {
        if (cocoon.func_190926_b()) {
            return;
        }
        if (ButterflyManager.butterflyRoot.getType(cocoon) != EnumFlutterType.COCOON) {
            return;
        }
        NBTTagCompound tagCompound = cocoon.func_77978_p();
        if (tagCompound == null) {
            cocoon.func_77982_d(tagCompound = new NBTTagCompound());
        }
        tagCompound.func_74768_a("Age", age);
    }
    
    public static int getAge(final ItemStack cocoon) {
        if (cocoon.func_190926_b()) {
            return 0;
        }
        if (ButterflyManager.butterflyRoot.getType(cocoon) != EnumFlutterType.COCOON) {
            return 0;
        }
        final NBTTagCompound tagCompound = cocoon.func_77978_p();
        if (tagCompound == null) {
            return 0;
        }
        return tagCompound.func_74762_e("Age");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final ITextureManager manager) {
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles(EnumButterflyChromosome.SPECIES)) {
            if (allele instanceof IAlleleButterflySpecies) {
                ((IAlleleButterflySpecies)allele).registerSprites();
            }
        }
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        if (itemstack.func_77978_p() == null) {
            return super.func_77653_i(itemstack);
        }
        final IButterfly individual = ButterflyManager.butterflyRoot.getMember(itemstack);
        final String customKey = "for.butterflies.custom." + this.type.getName() + "." + individual.getGenome().getPrimary().getUnlocalizedName().replace("butterflies.species.", "");
        if (Translator.canTranslateToLocal(customKey)) {
            return Translator.translateToLocal(customKey);
        }
        final String grammar = Translator.translateToLocal("for.butterflies.grammar." + this.type.getName());
        final String speciesString = individual.getDisplayName();
        final String typeString = Translator.translateToLocal("for.butterflies.grammar." + this.type.getName() + ".type");
        return grammar.replaceAll("%SPECIES", speciesString).replaceAll("%TYPE", typeString);
    }
    
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        if (stack.func_77978_p() != null) {
            final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(stack);
            if (individual != null) {
                final IAlleleSpecies species = individual.getGenome().getPrimary();
                return species.getSpriteColour(tintIndex);
            }
        }
        return 16777215;
    }
    
    static {
        rand = new Random();
    }
    
    private static class CocoonMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack itemstack) {
            final NBTTagCompound tagCompound = itemstack.func_77978_p();
            IButterflyGenome genome;
            int age;
            if (tagCompound == null) {
                genome = ButterflyDefinition.CabbageWhite.getGenome();
                age = 0;
            }
            else {
                if (!tagCompound.func_74764_b("Age")) {
                    tagCompound.func_74768_a("Age", 0);
                }
                age = tagCompound.func_74762_e("Age");
                final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(itemstack);
                Preconditions.checkNotNull((Object)individual);
                genome = (IButterflyGenome)individual.getGenome();
            }
            return genome.getCocoon().getCocoonItemModel(age);
        }
    }
}
