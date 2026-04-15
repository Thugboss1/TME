// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import forestry.api.genetics.IPollinatable;
import forestry.api.genetics.ICheckPollinatable;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import forestry.api.genetics.ISpeciesType;
import forestry.core.config.Config;
import forestry.api.genetics.IIndividual;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import forestry.api.genetics.IAlleleSpecies;
import forestry.core.utils.Translator;
import forestry.arboriculture.genetics.TreeGenome;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import javax.annotation.Nullable;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ITree;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.core.items.IColoredItem;
import forestry.api.recipes.IVariableFermentable;
import forestry.core.genetics.ItemGE;

public class ItemGermlingGE extends ItemGE implements IVariableFermentable, IColoredItem
{
    private final EnumGermlingType type;
    
    public ItemGermlingGE(final EnumGermlingType type) {
        super(Tabs.tabArboriculture);
        this.type = type;
    }
    
    @Nullable
    @Override
    public ITree getIndividual(final ItemStack itemstack) {
        return TreeManager.treeRoot.getMember(itemstack);
    }
    
    @Override
    protected IAlleleTreeSpecies getSpecies(final ItemStack itemStack) {
        return TreeGenome.getSpecies(itemStack);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        if (itemstack.func_77978_p() == null) {
            return "Unknown";
        }
        final IAlleleSpecies species = this.getSpecies(itemstack);
        final String customTreeKey = "for.trees.custom." + this.type.getName() + "." + species.getUnlocalizedName().replace("trees.species.", "");
        if (Translator.canTranslateToLocal(customTreeKey)) {
            return Translator.translateToLocal(customTreeKey);
        }
        final String typeString = Translator.translateToLocal("for.trees.grammar." + this.type.getName() + ".type");
        return Translator.translateToLocal("for.trees.grammar." + this.type.getName()).replaceAll("%SPECIES", species.getAlleleName()).replaceAll("%TYPE", typeString);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.addCreativeItems(subItems, true);
        }
    }
    
    public void addCreativeItems(final NonNullList<ItemStack> subItems, final boolean hideSecrets) {
        for (final IIndividual individual : TreeManager.treeRoot.getIndividualTemplates()) {
            if (hideSecrets && individual.isSecret() && !Config.isDebug) {
                continue;
            }
            subItems.add((Object)TreeManager.treeRoot.getMemberStack(individual, this.type));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack itemstack, final int renderPass) {
        return TreeGenome.getSpecies(itemstack).getGermlingColour(this.type, renderPass);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, (ItemMeshDefinition)new GermlingMeshDefinition());
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleTreeSpecies) {
                ((IAlleleTreeSpecies)allele).registerModels(item, manager, this.type);
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final RayTraceResult raytraceresult = this.func_77621_a(worldIn, playerIn, true);
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        if (raytraceresult != null && raytraceresult.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = raytraceresult.func_178782_a();
            final ITree tree = TreeManager.treeRoot.getMember(itemStack);
            if (tree != null) {
                if (this.type == EnumGermlingType.SAPLING) {
                    return onItemRightClickSapling(itemStack, worldIn, playerIn, pos, tree);
                }
                if (this.type == EnumGermlingType.POLLEN) {
                    return onItemRightClickPollen(itemStack, worldIn, playerIn, pos, tree);
                }
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemStack);
    }
    
    private static ActionResult<ItemStack> onItemRightClickPollen(final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final BlockPos pos, final ITree tree) {
        final ICheckPollinatable checkPollinatable = GeneticsUtil.getCheckPollinatable(worldIn, pos);
        if (checkPollinatable == null || !checkPollinatable.canMateWith(tree)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        final IPollinatable pollinatable = GeneticsUtil.getOrCreatePollinatable(playerIn.func_146103_bH(), worldIn, pos, true);
        if (pollinatable == null || !pollinatable.canMateWith(tree)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        if (worldIn.field_72995_K) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
        }
        pollinatable.mateWith(tree);
        final IBlockState blockState = worldIn.func_180495_p(pos);
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, worldIn);
        if (!playerIn.field_71075_bZ.field_75098_d) {
            itemStackIn.func_190918_g(1);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    private static ActionResult<ItemStack> onItemRightClickSapling(final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, BlockPos pos, final ITree tree) {
        final IBlockState hitBlock = worldIn.func_180495_p(pos);
        if (!hitBlock.func_177230_c().func_176200_f((IBlockAccess)worldIn, pos)) {
            if (!worldIn.func_175623_d(pos.func_177984_a())) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
            }
            pos = pos.func_177984_a();
        }
        if (tree.canStay((IBlockAccess)worldIn, pos) && TreeManager.treeRoot.plantSapling(worldIn, tree, playerIn.func_146103_bH(), pos)) {
            if (!playerIn.field_71075_bZ.field_75098_d) {
                itemStackIn.func_190918_g(1);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
    }
    
    @Override
    public float getFermentationModifier(ItemStack itemstack) {
        itemstack = GeneticsUtil.convertToGeneticEquivalent(itemstack);
        final ITree tree = TreeManager.treeRoot.getMember(itemstack);
        if (tree == null) {
            return 1.0f;
        }
        return tree.getGenome().getSappiness() * 10.0f;
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        return 100;
    }
    
    @SideOnly(Side.CLIENT)
    private class GermlingMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            IAlleleTreeSpecies treeSpecies;
            if (!stack.func_77942_o()) {
                treeSpecies = TreeDefinition.Oak.getGenome().getPrimary();
            }
            else {
                treeSpecies = ItemGermlingGE.this.getSpecies(stack);
            }
            return treeSpecies.getGermlingModel(ItemGermlingGE.this.type);
        }
    }
}
