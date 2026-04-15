// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import java.util.Iterator;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import thelm.packagedauto.api.IPackagePattern;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import thelm.packagedauto.client.IModelRegister;
import thelm.packagedauto.api.IPackageItem;
import net.minecraft.item.Item;

public class ItemPackage extends Item implements IPackageItem, IModelRegister
{
    public static final ItemPackage INSTANCE;
    public static final ModelResourceLocation MODEL_LOCATION;
    
    protected ItemPackage() {
        this.setRegistryName("packagedauto:package");
        this.func_77655_b("packagedauto.package");
        this.func_77637_a((CreativeTabs)null);
    }
    
    public static ItemStack makePackage(final IRecipeInfo recipeInfo, final int index) {
        final ItemStack stack = new ItemStack((Item)ItemPackage.INSTANCE);
        final NBTTagCompound tag = MiscUtil.writeRecipeToNBT(new NBTTagCompound(), recipeInfo);
        tag.func_74774_a("Index", (byte)index);
        stack.func_77982_d(tag);
        return stack;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!worldIn.field_72995_K && playerIn.func_70093_af()) {
            final ItemStack stack = playerIn.func_184586_b(handIn).func_77946_l();
            final ItemStack stack2 = stack.func_77979_a(1);
            final IRecipeInfo recipe = this.getRecipeInfo(stack2);
            final int index = this.getIndex(stack2);
            if (recipe != null && recipe.validPatternIndex(index)) {
                final List<ItemStack> inputs = recipe.getPatterns().get(index).getInputs();
                for (int i = 0; i < inputs.size(); ++i) {
                    final ItemStack input = inputs.get(i).func_77946_l();
                    if (!playerIn.field_71071_by.func_70441_a(input)) {
                        final EntityItem item = new EntityItem(worldIn, playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, input);
                        item.func_145799_b(playerIn.func_70005_c_());
                        worldIn.func_72838_d((Entity)item);
                    }
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)playerIn.func_184586_b(handIn));
    }
    
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final IRecipeInfo recipe = this.getRecipeInfo(stack);
        final int index = this.getIndex(stack);
        if (recipe != null && recipe.validPatternIndex(index)) {
            tooltip.add(recipe.getRecipeType().getLocalizedName() + ": ");
            for (final ItemStack is : recipe.getOutputs()) {
                tooltip.add(is.func_190916_E() + " " + is.func_82833_r());
            }
            tooltip.add(I18n.func_74837_a("item.packagedauto.package.index", new Object[] { index }));
            tooltip.add(I18n.func_74838_a("item.packagedauto.package.items"));
            final List<ItemStack> recipeInputs = recipe.getInputs();
            final List<ItemStack> packageItems = recipeInputs.subList(9 * index, Math.min(9 * index + 9, recipeInputs.size()));
            for (final ItemStack is2 : packageItems) {
                tooltip.add(is2.func_190916_E() + " " + is2.func_82833_r());
            }
        }
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public IRecipeInfo getRecipeInfo(final ItemStack stack) {
        if (stack.func_77942_o()) {
            final NBTTagCompound tag = stack.func_77978_p();
            return MiscUtil.readRecipeFromNBT(tag);
        }
        return null;
    }
    
    public int getIndex(final ItemStack stack) {
        if (stack.func_77942_o()) {
            return stack.func_77978_p().func_74771_c("Index");
        }
        return -1;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, ItemPackage.MODEL_LOCATION);
    }
    
    static {
        INSTANCE = new ItemPackage();
        MODEL_LOCATION = new ModelResourceLocation("packagedauto:package#inventory");
    }
}
