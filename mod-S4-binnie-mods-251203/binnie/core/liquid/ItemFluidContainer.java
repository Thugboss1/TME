// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.util.Iterator;
import binnie.core.Binnie;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemFood;

public class ItemFluidContainer extends ItemFood implements IItemModelRegister
{
    private final FluidContainerType container;
    
    public ItemFluidContainer(final FluidContainerType container) {
        super(0, false);
        (this.container = container).setItem(this);
        this.field_77777_bU = container.getMaxStackSize();
        this.func_77627_a(true);
        this.func_77655_b("container" + container.getName());
        this.func_77637_a(CreativeTabs.field_78035_l);
        this.setRegistryName(container.getName());
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final FluidStack fluid = this.getContained(itemstack);
        if (fluid == null) {
            return "Empty " + this.container.getDisplayName();
        }
        return fluid.getFluid().getLocalizedName(fluid) + ' ' + this.container.getDisplayName();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        super.func_150895_a(tab, (NonNullList)items);
        if (this.func_194125_a(tab)) {
            for (final FluidType type : Binnie.LIQUID.getFluids().values()) {
                if (!type.canPlaceIn(this.container)) {
                    continue;
                }
                if (!type.showInCreative(this.container)) {
                    continue;
                }
                items.add((Object)this.getContainer(type));
            }
        }
    }
    
    @Nullable
    protected FluidStack getContained(ItemStack itemStack) {
        if (itemStack.func_190916_E() != 1) {
            itemStack = itemStack.func_77946_l();
            itemStack.func_190920_e(1);
        }
        final IFluidHandler fluidHandler = (IFluidHandler)new FluidHandlerItemBinnie(itemStack, this.container);
        return fluidHandler.drain(Integer.MAX_VALUE, false);
    }
    
    public ItemStack getContainer(final FluidType type) {
        final ItemStack itemStack = new ItemStack((Item)this);
        final IFluidHandler fluidHandler = (IFluidHandler)new FluidHandlerItemBinnie(itemStack, this.container);
        final FluidStack fluidStack = type.get();
        if (fluidStack == null) {
            return this.container.getEmpty();
        }
        if (fluidHandler.fill(fluidStack, true) == 1000) {
            return itemStack;
        }
        return this.container.getEmpty();
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase entityLiving) {
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            player.func_71024_bL().func_151686_a((ItemFood)this, stack);
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
            this.func_77849_c(stack, world, player);
            player.field_71071_by.func_70441_a(this.container.getEmpty());
            stack.func_190918_g(1);
        }
        return stack;
    }
    
    protected void func_77849_c(final ItemStack itemStack, final World world, final EntityPlayer player) {
        if (!world.field_72995_K) {
            final FluidStack fluid = this.getContained(itemStack);
            if (fluid != null) {
                final IDrinkLiquid liquid = DrinkManager.getLiquid(fluid);
                if (liquid != null) {
                    AlcoholEffect.makeDrunk(player, liquid.getABV() * fluid.amount);
                }
            }
        }
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        if (this.isDrinkable(stack)) {
            return EnumAction.DRINK;
        }
        return EnumAction.NONE;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        if (this.isDrinkable(stack) && playerIn.func_71043_e(false)) {
            playerIn.func_184598_c(handIn);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public int func_77626_a(final ItemStack stack) {
        if (this.isDrinkable(stack)) {
            return 32;
        }
        return 0;
    }
    
    public float func_150906_h(final ItemStack stack) {
        return 0.0f;
    }
    
    public int func_150905_g(final ItemStack stack) {
        return 0;
    }
    
    private boolean isDrinkable(final ItemStack stack) {
        final FluidStack fluid = this.getContained(stack);
        if (fluid == null) {
            return false;
        }
        final IDrinkLiquid liquid = DrinkManager.getLiquid(fluid);
        return liquid != null && liquid.isConsumable();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        final FluidContainerMeshDefinition meshDefinition = new FluidContainerMeshDefinition();
        manager.registerItemModel(item, (ItemMeshDefinition)meshDefinition);
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)meshDefinition.location, (ResourceLocation)meshDefinition.empty });
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemBinnie(stack, this.container);
    }
    
    @SideOnly(Side.CLIENT)
    private class FluidContainerMeshDefinition implements ItemMeshDefinition
    {
        private final ModelResourceLocation location;
        private final ModelResourceLocation empty;
        
        public FluidContainerMeshDefinition() {
            final ResourceLocation location = ItemFluidContainer.this.getRegistryName();
            this.location = new ModelResourceLocation(location, "inventory");
            this.empty = new ModelResourceLocation(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + "_empty"), "inventory");
        }
        
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            if (stack.func_77952_i() == 0) {
                return this.empty;
            }
            return this.location;
        }
    }
}
