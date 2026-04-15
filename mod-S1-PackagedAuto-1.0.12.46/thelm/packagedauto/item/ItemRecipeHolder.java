// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import java.util.Iterator;
import org.apache.commons.lang3.StringUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thelm.packagedauto.util.RecipeListHelper;
import thelm.packagedauto.api.IRecipeList;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.PackagedAuto;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import thelm.packagedauto.client.IModelRegister;
import thelm.packagedauto.api.IRecipeListItem;
import net.minecraft.item.Item;

public class ItemRecipeHolder extends Item implements IRecipeListItem, IModelRegister
{
    public static final ItemRecipeHolder INSTANCE;
    public static final ModelResourceLocation MODEL_LOCATION;
    public static final ModelResourceLocation MODEL_LOCATION_FILLED;
    
    public ItemRecipeHolder() {
        this.func_77655_b("packagedauto.recipe_holder");
        this.setRegistryName("packagedauto:recipe_holder");
        this.func_77637_a(PackagedAuto.CREATIVE_TAB);
    }
    
    public IRecipeList getRecipeList(final ItemStack stack) {
        return new RecipeListHelper(stack.func_77978_p());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!worldIn.field_72995_K && playerIn.func_70093_af()) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)new ItemStack((Item)ItemRecipeHolder.INSTANCE, playerIn.func_184586_b(handIn).func_190916_E()));
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)playerIn.func_184586_b(handIn));
    }
    
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o()) {
            final List<IRecipeInfo> recipeList = this.getRecipeList(stack).getRecipeList();
            tooltip.add(I18n.func_74838_a("item.packagedauto.recipe_holder.recipes"));
            for (final IRecipeInfo recipe : recipeList) {
                final StringBuilder sb = new StringBuilder();
                sb.append(recipe.getRecipeType().getLocalizedName()).append(": ");
                final List<String> stackNames = recipe.getOutputs().stream().map(is -> is.func_190916_E() + " " + is.func_82833_r()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                sb.append(StringUtils.abbreviate(StringUtils.join((Iterable)stackNames, ", "), 64));
                tooltip.add(sb.toString());
            }
        }
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> stack.func_77942_o() ? ItemRecipeHolder.MODEL_LOCATION_FILLED : ItemRecipeHolder.MODEL_LOCATION);
        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)ItemRecipeHolder.MODEL_LOCATION, (ResourceLocation)ItemRecipeHolder.MODEL_LOCATION_FILLED });
    }
    
    static {
        INSTANCE = new ItemRecipeHolder();
        MODEL_LOCATION = new ModelResourceLocation("packagedauto:recipe_holder#inventory");
        MODEL_LOCATION_FILLED = new ModelResourceLocation("packagedauto:recipe_holder_filled#inventory");
    }
}
