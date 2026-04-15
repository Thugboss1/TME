// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

import cofh.core.util.DefaultedHashMap;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Items;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalexpansion.util.BehaviorFlorbDispense;
import net.minecraft.block.BlockDispenser;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.render.item.ModelFlorb;
import codechicken.lib.model.bakery.generation.IBakery;
import java.util.Iterator;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import java.util.Arrays;
import javax.annotation.Nonnull;
import cofh.core.util.CoreUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import cofh.thermalexpansion.entity.projectile.EntityFlorb;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import java.util.Collection;
import net.minecraft.item.Item;
import cofh.thermalexpansion.init.TEProps;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import cofh.core.util.ConfigHandler;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemFlorb extends ItemMulti implements IInitializer, IBakeryProvider
{
    public static final ConfigHandler CONFIG_FLORBS;
    public static ArrayList<ItemStack> florbList;
    public static Map<String, ItemStack> florbMap;
    public static String[] blacklist;
    public static boolean enable;
    public static ItemStack florbStandard;
    public static ItemStack florbMagmatic;
    
    public static ItemStack setTag(final ItemStack container, final Fluid fluid) {
        if (fluid != null && fluid.canBePlacedInWorld()) {
            container.func_77982_d(new NBTTagCompound());
            container.func_77978_p().func_74778_a("Fluid", fluid.getName());
        }
        return container;
    }
    
    public ItemFlorb() {
        super("thermalexpansion");
        this.func_77655_b("florb");
        this.func_77637_a(ThermalExpansion.tabFlorbs);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77978_p() != null) {
            final Fluid fluid = FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("Fluid"));
            if (fluid == null || fluid.getDensity() >= 0) {
                return;
            }
        }
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        if (stack.func_77978_p() == null) {
            if (ItemHelper.getItemDamage(stack) == 0) {
                tooltip.add(StringHelper.localize("info.thermalexpansion.florb.a.0"));
            }
            else {
                tooltip.add(StringHelper.localize("info.thermalexpansion.florb.b.0"));
            }
            tooltip.add(StringHelper.localize("info.thermalexpansion.florb.c.0"));
            tooltip.add(StringHelper.localize("info.thermalexpansion.florb.c.1"));
        }
        else {
            tooltip.add(StringHelper.localize("info.thermalexpansion.florb.d.0"));
            tooltip.add(StringHelper.localize("info.thermalexpansion.florb.d.1"));
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (TEProps.creativeTabHideFlorbs) {
            return;
        }
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
            items.add((Object)new ItemStack((Item)this, 1, 1));
            items.addAll((Collection)ItemFlorb.florbList);
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        String fluidName = "info.cofh.empty";
        String openParen = " (";
        final String closeParen = "§r)";
        if (stack.func_77978_p() != null) {
            final Fluid fluid = FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("Fluid"));
            if (fluid != null) {
                fluidName = fluid.getUnlocalizedName();
                if (fluid.getRarity() == EnumRarity.UNCOMMON) {
                    openParen += "§e";
                }
                else if (fluid.getRarity() == EnumRarity.RARE) {
                    openParen += "§b";
                }
                else if (fluid.getRarity() == EnumRarity.EPIC) {
                    openParen += "§d";
                }
            }
        }
        return super.func_77653_i(stack) + openParen + StringHelper.localize(fluidName) + closeParen;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_77942_o()) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        final Fluid fluid = FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("Fluid"));
        if (fluid == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 1.0f, 1.0f / (ItemFlorb.field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (ServerHelper.isServerWorld(world)) {
            final EntityFlorb florb = new EntityFlorb(world, (EntityLivingBase)player, fluid);
            florb.func_184538_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 1.5f, 1.0f);
            world.func_72838_d((Entity)florb);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static void addFlorb(final ItemStack florb, final Fluid fluid) {
        setTag(florb, fluid);
        ItemFlorb.florbList.add(florb);
        ItemFlorb.florbMap.put(fluid.getName(), florb);
    }
    
    public static void dropFlorb(final Fluid fluid, final World world, final BlockPos pos) {
        CoreUtils.dropItemStackIntoWorldWithVelocity(getFlorb(fluid), world, pos);
    }
    
    @Nonnull
    public static ItemStack getFlorb(final Fluid fluid) {
        if (!ItemFlorb.florbMap.containsKey(fluid.getName())) {
            return ItemFlorb.florbStandard.func_77946_l();
        }
        return ItemFlorb.florbMap.get(fluid.getName());
    }
    
    public static void parseFlorbs() {
        final List<String> list = Arrays.asList(ItemFlorb.blacklist);
        for (final Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
            if (!fluid.canBePlacedInWorld()) {
                continue;
            }
            if (list.contains(fluid.getName())) {
                continue;
            }
            if (fluid.getTemperature() < 1000) {
                addFlorb(ItemHelper.cloneStack(ItemFlorb.florbStandard), fluid);
                TransposerManager.addFillRecipe(1600, ItemFlorb.florbStandard, ItemFlorb.florbList.get(ItemFlorb.florbList.size() - 1), new FluidStack(fluid, 1000), false);
            }
            else {
                addFlorb(ItemHelper.cloneStack(ItemFlorb.florbMagmatic), fluid);
                TransposerManager.addFillRecipe(1600, ItemFlorb.florbMagmatic, ItemFlorb.florbList.get(ItemFlorb.florbList.size() - 1), new FluidStack(fluid, 1000), false);
            }
        }
        ItemFlorb.CONFIG_FLORBS.cleanUp(false, true);
    }
    
    @SideOnly(Side.CLIENT)
    public IBakery getBakery() {
        return (IBakery)ModelFlorb.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final ModelResourceLocation location = new ModelResourceLocation("thermalexpansion:florb", "type=florb");
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> location);
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, location);
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerItemKeyGenerator((Item)this, stack -> {
            String fluid = "";
            if (stack.func_77978_p() != null) {
                fluid = "," + stack.func_77978_p().func_74779_i("Fluid");
            }
            return ModelBakery.defaultItemKeyGenerator.generateKey(stack) + fluid;
        });
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("florb"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemFlorb.florbStandard = this.addItem(0, "standard");
        ItemFlorb.florbMagmatic = this.addItem(1, "magmatic");
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)new BehaviorFlorbDispense());
        return true;
    }
    
    public boolean initialize() {
        if (!ItemFlorb.enable) {
            return false;
        }
        final ItemStack florbStack = ItemHelper.cloneStack(ItemFlorb.florbStandard, 4);
        final ItemStack florbMagmaticStack = ItemHelper.cloneStack(ItemFlorb.florbMagmatic, 4);
        RecipeHelper.addShapelessRecipe(florbStack, new Object[] { "dustWood", "crystalSlag", "slimeball" });
        RecipeHelper.addShapelessRecipe(florbMagmaticStack, new Object[] { "dustWood", "crystalSlag", "slimeball", Items.field_151065_br });
        RecipeHelper.addShapelessRecipe(florbMagmaticStack, new Object[] { "dustWood", "crystalSlag", Items.field_151064_bs });
        RecipeHelper.addShapelessRecipe(florbStack, new Object[] { "dustWood", "crystalSlag", ItemMaterial.globRosin });
        RecipeHelper.addShapelessRecipe(florbMagmaticStack, new Object[] { "dustWood", "crystalSlag", ItemMaterial.globRosin, Items.field_151065_br });
        return true;
    }
    
    private static void config() {
        ItemFlorb.CONFIG_FLORBS.setConfiguration(new Configuration(new File(CoreProps.configDir, "cofh/thermalexpansion/florbs.cfg"), true));
        String category = "General";
        String comment = "If TRUE, the recipes for Florbs are enabled. Setting this to FALSE means that you actively dislike fun things.";
        ItemFlorb.enable = ItemFlorb.CONFIG_FLORBS.getConfiguration().getBoolean("EnableRecipe", category, ItemFlorb.enable, comment);
        category = "Blacklist";
        comment = "List of fluids that are not allowed to be placed in Florbs.";
        ItemFlorb.blacklist = ItemFlorb.CONFIG_FLORBS.getConfiguration().getStringList("Blacklist", category, ItemFlorb.blacklist, comment);
    }
    
    static {
        CONFIG_FLORBS = new ConfigHandler("5.5.4");
        ItemFlorb.florbList = new ArrayList<ItemStack>();
        ItemFlorb.florbMap = (Map<String, ItemStack>)new DefaultedHashMap((Object)ItemStack.field_190927_a);
        ItemFlorb.blacklist = new String[0];
        ItemFlorb.enable = true;
    }
}
