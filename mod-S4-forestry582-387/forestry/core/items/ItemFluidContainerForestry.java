// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.RayTraceResult;
import forestry.core.config.Config;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import forestry.core.fluids.Fluids;
import net.minecraft.util.FoodStats;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import forestry.core.utils.Translator;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.CreativeTabForestry;

public class ItemFluidContainerForestry extends ItemForestry
{
    private final EnumContainerType type;
    
    public ItemFluidContainerForestry(final EnumContainerType type) {
        super(CreativeTabForestry.tabForestry);
        this.type = type;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        final String identifier = "liquids/" + this.type.toString().toLowerCase(Locale.ENGLISH);
        manager.registerItemModel(item, 0, identifier + "_empty");
        ModelLoader.setCustomModelResourceLocation(item, 1, new ModelResourceLocation(new ResourceLocation("forestry", identifier), "inventory"));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
            for (final Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
                final ItemStack itemStack = new ItemStack((Item)this);
                final IFluidHandlerItem fluidHandler = (IFluidHandlerItem)new FluidHandlerItemForestry(itemStack, this.type);
                if (fluidHandler.fill(new FluidStack(fluid, 1000), true) == 1000) {
                    final ItemStack filled = fluidHandler.getContainer();
                    subItems.add((Object)filled);
                }
            }
        }
    }
    
    public EnumContainerType getType() {
        return this.type;
    }
    
    @Nullable
    protected FluidStack getContained(ItemStack itemStack) {
        if (itemStack.func_190916_E() != 1) {
            itemStack = itemStack.func_77946_l();
            itemStack.func_190920_e(1);
        }
        final IFluidHandler fluidHandler = (IFluidHandler)new FluidHandlerItemForestry(itemStack, this.type);
        return fluidHandler.drain(Integer.MAX_VALUE, false);
    }
    
    public String func_77653_i(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (!(item instanceof ItemFluidContainerForestry)) {
            return super.func_77653_i(stack);
        }
        final FluidStack fluid = this.getContained(stack);
        if (fluid == null) {
            final String unlocalizedname = "item.for." + this.type.getName() + ".empty.name";
            return Translator.translateToLocal(unlocalizedname);
        }
        final String exactTranslationKey = "item.for." + this.type.getName() + '.' + fluid.getFluid().getName() + ".name";
        if (Translator.canTranslateToLocal(exactTranslationKey)) {
            return Translator.translateToLocal(exactTranslationKey);
        }
        final String grammarKey = "item.for." + this.type.getName() + ".grammar";
        return Translator.translateToLocalFormatted(grammarKey, fluid.getLocalizedName());
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        final DrinkProperties drinkProperties = this.getDrinkProperties(stack);
        if (drinkProperties != null && entityLiving instanceof EntityPlayer && !((EntityPlayer)entityLiving).field_71075_bZ.field_75098_d) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            if (!worldIn.field_72995_K) {
                final FoodStats foodStats = player.func_71024_bL();
                foodStats.func_75122_a(drinkProperties.getHealAmount(), drinkProperties.getSaturationModifier());
                worldIn.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 0.5f, worldIn.field_73012_v.nextFloat() * 0.1f + 0.9f);
            }
            player.func_71029_a(StatList.func_188057_b((Item)this));
        }
        return stack;
    }
    
    @Nullable
    protected DrinkProperties getDrinkProperties(final ItemStack itemStack) {
        final FluidStack contained = this.getContained(itemStack);
        if (contained != null) {
            final Fluids definition = Fluids.getFluidDefinition(contained);
            if (definition != null) {
                return definition.getDrinkProperties();
            }
        }
        return null;
    }
    
    public int func_77626_a(final ItemStack itemstack) {
        final DrinkProperties drinkProperties = this.getDrinkProperties(itemstack);
        if (drinkProperties != null) {
            return drinkProperties.getMaxItemUseDuration();
        }
        return super.func_77626_a(itemstack);
    }
    
    public EnumAction func_77661_b(final ItemStack itemstack) {
        final DrinkProperties drinkProperties = this.getDrinkProperties(itemstack);
        if (drinkProperties != null) {
            return EnumAction.DRINK;
        }
        return EnumAction.NONE;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand handIn) {
        final ItemStack heldItem = player.func_184586_b(handIn);
        final DrinkProperties drinkProperties = this.getDrinkProperties(heldItem);
        if (drinkProperties == null) {
            if (Config.CapsuleFluidPickup) {
                final RayTraceResult target = this.func_77621_a(world, player, true);
                if (target == null || target.field_72313_a != RayTraceResult.Type.BLOCK) {
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)heldItem);
                }
                final ItemStack singleBucket = heldItem.func_77946_l();
                singleBucket.func_190920_e(1);
                final FluidActionResult filledResult = FluidUtil.tryPickUpFluid(singleBucket, player, world, target.func_178782_a(), target.field_178784_b);
                if (filledResult.isSuccess()) {
                    ItemHandlerHelper.giveItemToPlayer(player, filledResult.result);
                    if (!player.field_71075_bZ.field_75098_d) {
                        heldItem.func_190918_g(1);
                    }
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)heldItem);
                }
            }
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, handIn);
        }
        if (player.func_71043_e(false)) {
            player.func_184598_c(handIn);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)heldItem);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)heldItem);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemForestry(stack, this.type);
    }
}
