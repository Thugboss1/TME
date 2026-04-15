// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import binnie.core.gui.IBinnieGUID;
import binnie.core.gui.BinnieCoreGUI;
import binnie.core.BinnieCore;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class ItemFieldKit extends ItemCore
{
    private ModelResourceLocation fieldKit;
    private ModelResourceLocation fieldKit1;
    private ModelResourceLocation fieldKit2;
    private ModelResourceLocation fieldKit3;
    
    public ItemFieldKit() {
        super("field_kit");
        this.func_77655_b("field_kit");
        this.func_77637_a(CreativeTabs.field_78040_i);
        this.func_77625_d(1);
        this.func_77656_e(64);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, (ItemMeshDefinition)new FieldKitMeshDefinition());
        this.fieldKit = new ModelResourceLocation("binniecore:field_kit", "inventory");
        this.fieldKit1 = new ModelResourceLocation("binniecore:field_kit1", "inventory");
        this.fieldKit2 = new ModelResourceLocation("binniecore:field_kit2", "inventory");
        this.fieldKit3 = new ModelResourceLocation("binniecore:field_kit3", "inventory");
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)this.fieldKit, (ResourceLocation)this.fieldKit1, (ResourceLocation)this.fieldKit2, (ResourceLocation)this.fieldKit3 });
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!playerIn.func_70093_af() && handIn == EnumHand.MAIN_HAND) {
            BinnieCore.getBinnieProxy().openGui(BinnieCoreGUI.FIELD_KIT, playerIn, playerIn.func_180425_c());
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final int i = stack.func_77958_k() - stack.func_77952_i();
        if (i == 0) {
            tooltip.add("No paper");
        }
        else {
            tooltip.add(i + " sheet" + ((i > 1) ? "s" : "") + " of paper");
        }
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public String func_77653_i(final ItemStack p_77653_1_) {
        return "Field Kit";
    }
    
    @SideOnly(Side.CLIENT)
    private class FieldKitMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            final int damage = stack.func_77952_i();
            if (damage < 24) {
                return ItemFieldKit.this.fieldKit3;
            }
            if (damage < 48) {
                return ItemFieldKit.this.fieldKit2;
            }
            if (damage < 64) {
                return ItemFieldKit.this.fieldKit1;
            }
            return ItemFieldKit.this.fieldKit;
        }
    }
}
