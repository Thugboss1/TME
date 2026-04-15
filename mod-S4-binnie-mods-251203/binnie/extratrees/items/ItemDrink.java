// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import binnie.core.liquid.AlcoholEffect;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import binnie.core.liquid.IDrinkLiquid;
import binnie.core.liquid.DrinkManager;
import net.minecraftforge.fluids.FluidUtil;
import binnie.extratrees.liquid.Alcohol;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.extratrees.alcohol.drink.FluidHandlerItemGlassware;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import binnie.extratrees.alcohol.GlasswareType;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemFood;

public class ItemDrink extends ItemFood implements IItemModelRegister
{
    public static final String TYPE_NBT_KEY = "glassware";
    
    public ItemDrink() {
        super(0, 0.0f, false);
        this.func_77637_a(Tabs.tabArboriculture);
        this.func_77655_b("drink");
        this.setRegistryName("drink");
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.func_77848_i();
    }
    
    public GlasswareType getGlassware(final ItemStack container) {
        final NBTTagCompound nbt = container.func_77978_p();
        if (nbt == null || !nbt.func_74764_b("glassware")) {
            return GlasswareType.BEER_MUG;
        }
        return GlasswareType.values()[nbt.func_74765_d("glassware")];
    }
    
    public ItemStack getStack(final GlasswareType glass, @Nullable final FluidStack fluid, final int amount) {
        final ItemStack stack = new ItemStack((Item)this, amount);
        this.saveGlassware(glass, stack);
        this.saveFluid(fluid, stack);
        return stack;
    }
    
    public ItemStack getStack(final GlasswareType glass, @Nullable final FluidStack fluid) {
        return this.getStack(glass, fluid, 1);
    }
    
    public void saveGlassware(final GlasswareType container, final ItemStack stack) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            stack.func_77982_d(nbt = new NBTTagCompound());
        }
        nbt.func_74777_a("glassware", (short)container.ordinal());
    }
    
    public void saveFluid(@Nullable final FluidStack fluid, final ItemStack stack) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            stack.func_77982_d(nbt = new NBTTagCompound());
        }
        if (fluid == null) {
            nbt.func_82580_o("Fluid");
        }
        else {
            final IFluidHandler handler = (IFluidHandler)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            handler.fill(fluid, true);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final GlasswareType glasswareType : GlasswareType.values()) {
            ModelLoader.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)glasswareType.getModelLocation() });
        }
        manager.registerItemModel(item, stack -> {
            final GlasswareType glasswareType = this.getGlassware(stack);
            return glasswareType.getModelLocation();
        });
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemGlassware(stack, this.getGlassware(stack));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final GlasswareType glasswareType : GlasswareType.values()) {
                items.add((Object)this.getStack(glasswareType, null));
            }
            items.add((Object)this.getStack(GlasswareType.WINE, Alcohol.RedWine.get(GlasswareType.WINE.getCapacity())));
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        final FluidStack fluid = FluidUtil.getFluidContained(stack);
        final IDrinkLiquid liquid = (fluid == null) ? null : DrinkManager.getLiquid(fluid.getFluid());
        final String liquidName = (liquid == null) ? null : liquid.getName();
        return this.getGlassware(stack).getName(liquidName);
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        final IFluidHandler handler = (IFluidHandler)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        if (handler != null && entityLiving instanceof EntityPlayer) {
            final EntityPlayer entityplayer = (EntityPlayer)entityLiving;
            entityplayer.func_71024_bL().func_151686_a((ItemFood)this, stack);
            worldIn.func_184148_a((EntityPlayer)null, entityplayer.field_70165_t, entityplayer.field_70163_u, entityplayer.field_70161_v, SoundEvents.field_187664_bz, SoundCategory.PLAYERS, 0.5f, worldIn.field_73012_v.nextFloat() * 0.1f + 0.9f);
            this.func_77849_c(stack, worldIn, entityplayer);
            entityplayer.func_71029_a(StatList.func_188057_b((Item)this));
            handler.drain(Integer.MAX_VALUE, true);
            if (entityplayer instanceof EntityPlayerMP) {
                CriteriaTriggers.field_193138_y.func_193148_a((EntityPlayerMP)entityplayer, stack);
            }
            return stack;
        }
        return super.func_77654_b(stack, worldIn, entityLiving);
    }
    
    protected void func_77849_c(final ItemStack stack, final World world, final EntityPlayer player) {
        super.func_77849_c(stack, world, player);
        final FluidStack fluid = FluidUtil.getFluidContained(stack);
        final IDrinkLiquid liquid = (fluid == null) ? null : DrinkManager.getLiquid(fluid.getFluid());
        final float strength = (liquid == null) ? 0.0f : liquid.getABV();
        if (strength > 0.0f) {
            AlcoholEffect.makeDrunk(player, strength);
        }
    }
    
    public EnumAction func_77661_b(final ItemStack itemStack) {
        if (FluidUtil.getFluidContained(itemStack) != null) {
            return EnumAction.DRINK;
        }
        return EnumAction.NONE;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 16;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
}
