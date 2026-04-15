// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

import cofh.thermalexpansion.block.storage.BlockCell;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.render.BakeryFrame;
import codechicken.lib.model.bakery.generation.IBakery;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.item.ItemStack;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemFrame extends ItemMulti implements IInitializer, IBakeryProvider
{
    public static final int MACHINE = 0;
    public static final int DEVICE = 64;
    public static final int CELL = 128;
    public static final int LIGHT = 160;
    public static ItemStack frameMachine;
    public static ItemStack frameApparatus;
    public static ItemStack frameDevice;
    public static ItemStack frameCell0;
    public static ItemStack frameCell1;
    public static ItemStack frameCell2;
    public static ItemStack frameCell3;
    public static ItemStack frameCell4;
    public static ItemStack frameCell2Filled;
    public static ItemStack frameCell3Filled;
    public static ItemStack frameCell4Filled;
    public static ItemStack frameLight;
    
    public ItemFrame() {
        super("thermalexpansion");
        this.func_77655_b("frame");
        this.func_77637_a(ThermalExpansion.tabItems);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public IBakery getBakery() {
        return (IBakery)BakeryFrame.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final ModelResourceLocation location = new ModelResourceLocation("thermalexpansion:frame", "frame");
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, location);
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> location);
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("frame"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        ItemFrame.frameMachine = this.addItem(0, "frameMachine");
        ItemFrame.frameDevice = this.addItem(64, "frameDevice");
        ItemFrame.frameCell0 = this.addItem(128, "frameCell");
        ItemFrame.frameCell1 = this.addItem(129, "frameCell1");
        ItemFrame.frameCell2 = this.addItem(130, "frameCell2", EnumRarity.UNCOMMON);
        ItemFrame.frameCell3 = this.addItem(131, "frameCell3", EnumRarity.UNCOMMON);
        ItemFrame.frameCell4 = this.addItem(132, "frameCell4", EnumRarity.RARE);
        ItemFrame.frameCell2Filled = this.addItem(146, "frameCell2Filled", EnumRarity.UNCOMMON);
        ItemFrame.frameCell3Filled = this.addItem(147, "frameCell3Filled", EnumRarity.UNCOMMON);
        ItemFrame.frameCell4Filled = this.addItem(148, "frameCell4Filled", EnumRarity.RARE);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(ItemFrame.frameMachine, new Object[] { "IGI", "GCG", "IGI", 'C', "gearTin", 'G', "blockGlass", 'I', "ingotIron" });
        RecipeHelper.addShapedRecipe(ItemFrame.frameDevice, new Object[] { "IGI", "GCG", "IGI", 'C', "gearCopper", 'G', "blockGlass", 'I', "ingotTin" });
        RecipeHelper.addShapedRecipe(ItemFrame.frameCell0, new Object[] { "IGI", "GCG", "IGI", 'C', "gearLead", 'G', "blockGlass", 'I', "ingotIron" });
        if (BlockCell.enableClassicRecipes) {
            RecipeHelper.addShapedRecipe(ItemFrame.frameCell1, new Object[] { " I ", "ICI", " I ", 'C', ItemFrame.frameCell0, 'I', "ingotInvar" });
            RecipeHelper.addShapedRecipe(ItemFrame.frameCell2, new Object[] { "IGI", "GCG", "IGI", 'C', "gemDiamond", 'G', "blockGlassHardened", 'I', "ingotElectrum" });
            RecipeHelper.addShapedRecipe(ItemFrame.frameCell3, new Object[] { " I ", "ICI", " I ", 'C', ItemFrame.frameCell2, 'I', "ingotSignalum" });
            RecipeHelper.addShapedRecipe(ItemFrame.frameCell3Filled, new Object[] { " I ", "ICI", " I ", 'C', ItemFrame.frameCell2Filled, 'I', "ingotSignalum" });
            RecipeHelper.addShapedRecipe(ItemFrame.frameCell4, new Object[] { " I ", "ICI", " I ", 'C', ItemFrame.frameCell3, 'I', "ingotEnderium" });
            RecipeHelper.addShapedRecipe(ItemFrame.frameCell4Filled, new Object[] { " I ", "ICI", " I ", 'C', ItemFrame.frameCell3Filled, 'I', "ingotEnderium" });
        }
        return true;
    }
}
