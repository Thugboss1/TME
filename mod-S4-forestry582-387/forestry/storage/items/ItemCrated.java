// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.items;

import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.Preconditions;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.utils.Translator;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.core.items.IColoredItem;
import forestry.core.items.ItemForestry;

public class ItemCrated extends ItemForestry implements IColoredItem
{
    private final ItemStack contained;
    @Nullable
    private final String oreDictName;
    
    public ItemCrated(final ItemStack contained, @Nullable final String oreDictName) {
        this.contained = contained;
        this.oreDictName = oreDictName;
    }
    
    public ItemStack getContained() {
        return this.contained;
    }
    
    @Nullable
    public String getOreDictName() {
        return this.oreDictName;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack heldItem = playerIn.func_184586_b(handIn);
        if (!worldIn.field_72995_K) {
            if (this.contained.func_190926_b() || heldItem.func_190926_b()) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)heldItem);
            }
            heldItem.func_190918_g(1);
            final ItemStack dropStack = this.contained.func_77946_l();
            dropStack.func_190920_e(9);
            ItemStackUtil.dropItemStackAsEntity(dropStack, worldIn, playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, 40);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)heldItem);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        if (this.contained.func_190926_b()) {
            return Translator.translateToLocal("item.for.crate.name");
        }
        final String containedName = this.contained.func_82833_r();
        return Translator.translateToLocalFormatted("for.item.crated.grammar", containedName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        if (this.contained.func_190926_b()) {
            manager.registerItemModel(item, 0);
            manager.registerItemModel(item, 1, "crate-filled");
        }
        else {
            final ResourceLocation location = (ResourceLocation)Preconditions.checkNotNull((Object)this.getRegistryName());
            final ModelResourceLocation modelLocation = new ModelResourceLocation("forestry:crate-filled", location.func_110623_a());
            ModelLoader.setCustomModelResourceLocation(item, 0, modelLocation);
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)modelLocation });
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int renderPass) {
        final ItemColors colors = Minecraft.func_71410_x().getItemColors();
        if (this.contained.func_190926_b() || renderPass == 100) {
            return -1;
        }
        final int color = colors.func_186728_a(this.contained, renderPass);
        if (color != -1) {
            return color;
        }
        return -1;
    }
}
