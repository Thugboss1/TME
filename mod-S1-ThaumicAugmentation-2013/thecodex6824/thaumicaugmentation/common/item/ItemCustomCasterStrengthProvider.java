// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemCustomCasterStrengthProvider extends ItemTABase
{
    public ItemCustomCasterStrengthProvider() {
        super(new String[0]);
        this.func_77627_a(true);
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        return "item." + getID(stack).replace(':', '.') + ".name";
    }
    
    public String func_77657_g(final ItemStack stack) {
        return "item." + getID(stack).replace(':', '.');
    }
    
    public String getCreatorModId(final ItemStack stack) {
        return getIDNamespace(stack);
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (final ResourceLocation loc : CasterAugmentBuilder.getAllStrengthProviders()) {
                if (loc.func_110624_b().equals("thaumicaugmentation")) {
                    items.add((Object)create(loc));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        CasterAugmentBuilder.getStrengthProvider(getProviderID(stack)).appendAdditionalTooltip(stack, tooltip);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("ta_special:strength_provider", "inventory"));
    }
    
    protected static String getID(final ItemStack stack) {
        return stack.func_77942_o() ? stack.func_77978_p().func_74779_i("id") : "";
    }
    
    protected static String getIDNamespace(final ItemStack stack) {
        final String id = getID(stack);
        final int index = id.indexOf(58);
        return (index != -1) ? id.substring(0, index) : id;
    }
    
    protected static String getIDPath(final ItemStack stack) {
        final String id = getID(stack);
        final int index = id.indexOf(58);
        return (index != -1) ? id.substring(index + 1) : id;
    }
    
    public static ResourceLocation getProviderID(final ItemStack stack) {
        final String id = getID(stack);
        return id.isEmpty() ? new ResourceLocation("thaumicaugmentation", "null") : new ResourceLocation(id);
    }
    
    public static String getProviderIDString(final ItemStack stack) {
        final String id = getID(stack);
        return id.isEmpty() ? "thaumicaugmentation:null" : id;
    }
    
    public static ItemStack create(final ResourceLocation id) {
        final ItemStack stack = new ItemStack(TAItems.AUGMENT_BUILDER_POWER);
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("id", id.toString());
        stack.func_77982_d(tag);
        return stack;
    }
}
