// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import binnie.botany.genetics.FlowerDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import binnie.botany.modules.ModuleFlowers;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import forestry.api.genetics.IPollinatable;
import binnie.botany.api.BotanyAPI;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import binnie.botany.api.genetics.IFlowerType;
import binnie.botany.blocks.BlockFlower;
import forestry.api.core.IModelManager;
import java.util.Iterator;
import forestry.api.genetics.ISpeciesType;
import forestry.core.config.Config;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import binnie.botany.core.BotanyCore;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import net.minecraft.nbt.NBTTagCompound;
import binnie.botany.genetics.Flower;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.genetics.IFlowerGenome;
import net.minecraft.client.gui.GuiScreen;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.genetics.IFlower;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import binnie.botany.CreativeTabBotany;
import binnie.botany.api.genetics.EnumFlowerStage;
import forestry.api.core.IItemModelRegister;
import forestry.core.items.IColoredItem;
import net.minecraft.item.Item;

public class ItemFlowerGE extends Item implements IColoredItem, IItemModelRegister
{
    private final EnumFlowerStage type;
    private final String tag;
    
    public ItemFlowerGE(final String name, final EnumFlowerStage type, final String tag) {
        this.type = type;
        this.tag = tag;
        this.func_77637_a(CreativeTabBotany.INSTANCE);
        this.func_77655_b(name);
        this.setRegistryName(name);
        this.field_77787_bX = true;
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    public boolean func_77636_d(final ItemStack itemstack) {
        if (!itemstack.func_77942_o()) {
            return false;
        }
        final IIndividual individual = this.getIndividual(itemstack);
        return individual != null && individual.hasEffect();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemStack, @Nullable final World worldIn, final List<String> list, final ITooltipFlag flagIn) {
        final IFlower individual = (IFlower)this.getIndividual(itemStack);
        if (individual == null) {
            list.add(TextFormatting.DARK_RED + I18N.localise("item.botany.flower.destroy"));
            return;
        }
        final IFlowerGenome genome = individual.getGenome();
        final String primaryColor = genome.getPrimaryColor().getColorName();
        final String secondaryColor = genome.getSecondaryColor().getColorName();
        final String stemColor = genome.getStemColor().getColorName();
        String colorInfo;
        if (!primaryColor.equals(secondaryColor)) {
            colorInfo = I18N.localise("item.botany.grammar.flower.secondary", primaryColor, secondaryColor, stemColor);
        }
        else {
            colorInfo = I18N.localise("item.botany.grammar.flower", primaryColor, stemColor);
        }
        list.add(TextFormatting.YELLOW + colorInfo);
        if (individual.isAnalyzed()) {
            if (GuiScreen.func_146272_n()) {
                individual.addTooltip((List)list);
            }
            else {
                list.add(TextFormatting.ITALIC + "<" + I18N.localise("for.gui.tooltip.tmi") + '>');
            }
        }
        else {
            list.add('<' + I18N.localise("for.gui.unknown") + '>');
        }
    }
    
    @Nullable
    public String getCreatorModId(final ItemStack itemStack) {
        final IIndividual individual = this.getIndividual(itemStack);
        if (individual != null) {
            final IAlleleSpecies species = individual.getGenome().getPrimary();
            return species.getModID();
        }
        return super.getCreatorModId(itemStack);
    }
    
    @Nullable
    protected IIndividual getIndividual(final ItemStack itemstack) {
        final NBTTagCompound tagCompound = itemstack.func_77978_p();
        if (tagCompound == null) {
            return null;
        }
        return (IIndividual)new Flower(tagCompound);
    }
    
    private IAlleleFlowerSpecies getPrimarySpecies(final ItemStack itemstack) {
        final IFlower flower = BotanyCore.getFlowerRoot().getMember(itemstack);
        if (flower == null) {
            return (IAlleleFlowerSpecies)BotanyCore.getFlowerRoot().getDefaultTemplate()[EnumFlowerChromosome.SPECIES.ordinal()];
        }
        return flower.getGenome().getPrimary();
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        if (!itemstack.func_77942_o()) {
            return I18N.localise("item.botany.flower.corrupted.name");
        }
        final IIndividual individual = this.getIndividual(itemstack);
        if (individual != null) {
            return individual.getDisplayName() + (this.tag.isEmpty() ? "" : (' ' + I18N.localise("item.botany." + this.tag + ".name")));
        }
        return I18N.localise("item.botany.flower.corrupted.name");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            this.addCreativeItems(items, true);
        }
    }
    
    public void addCreativeItems(final NonNullList<ItemStack> itemList, final boolean hideSecrets) {
        for (final IIndividual individual : BotanyCore.getFlowerRoot().getIndividualTemplates()) {
            if (hideSecrets && individual.isSecret() && !Config.isDebug) {
                continue;
            }
            itemList.add((Object)BotanyCore.getFlowerRoot().getMemberStack(individual.copy(), (ISpeciesType)this.type));
        }
    }
    
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final IFlower flower = BotanyCore.getFlowerRoot().getMember(stack);
        if (flower == null) {
            return 16777215;
        }
        if (tintIndex == 0) {
            return flower.getGenome().getStemColor().getColor(flower.isWilted());
        }
        return (tintIndex == 1) ? flower.getGenome().getPrimaryColor().getColor(flower.isWilted()) : flower.getGenome().getSecondaryColor().getColor(flower.isWilted());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IFlowerType flowerType : BlockFlower.FLOWER.getAllowedValues()) {
            flowerType.registerModels(item, manager, this.type);
        }
        manager.registerItemModel(item, (ItemMeshDefinition)new BotanyMeshDefinition());
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (this.type == EnumFlowerStage.POLLEN) {
            return this.pollinateFlower(world, pos, player, stack);
        }
        return this.placeFlower(player, stack, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    private EnumActionResult pollinateFlower(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack stack) {
        final IFlower flower = BotanyAPI.flowerRoot.getMember(stack);
        final TileEntity target = world.func_175625_s(pos);
        if (!(target instanceof IPollinatable)) {
            return EnumActionResult.PASS;
        }
        final IPollinatable pollinatable = (IPollinatable)target;
        if (!pollinatable.canMateWith((IIndividual)flower)) {
            return EnumActionResult.FAIL;
        }
        pollinatable.mateWith((IIndividual)flower);
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }
    
    private EnumActionResult placeFlower(final EntityPlayer player, final ItemStack stack, final World world, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(facing);
        }
        if (stack.func_190916_E() != 0 && player.func_175151_a(pos, facing, stack) && world.func_190527_a((Block)ModuleFlowers.flower, pos, false, facing, (Entity)null)) {
            final int i = this.func_77647_b(stack.func_77960_j());
            final IBlockState stateForPlacement = ModuleFlowers.flower.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, i, (EntityLivingBase)player, hand);
            if (this.placeBlockAt(stack, player, world, pos, facing, hitX, hitY, hitZ, stateForPlacement)) {
                final SoundType soundType = block.getSoundType(stateForPlacement, world, pos, (Entity)player);
                world.func_184133_a(player, pos, soundType.func_185841_e(), SoundCategory.BLOCKS, (soundType.func_185843_a() + 1.0f) / 2.0f, soundType.func_185847_b() * 0.8f);
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!world.func_180501_a(pos, newState, 3)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == ModuleFlowers.flower) {
            ItemBlock.func_179224_a(world, player, pos, stack);
            ModuleFlowers.flower.func_180633_a(world, pos, state, (EntityLivingBase)player, stack);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    private class BotanyMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            IFlower flower = BotanyCore.getFlowerRoot().getMember(stack);
            if (flower == null) {
                flower = FlowerDefinition.Poppy.getIndividual();
            }
            final IAlleleFlowerSpecies flowerSpecies = flower.getGenome().getPrimary();
            return flowerSpecies.getFlowerModel(ItemFlowerGE.this.type, flower.hasFlowered());
        }
    }
}
