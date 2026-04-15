// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.Nullable;
import com.buuz135.industrial.book.BookCategory;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.tile.misc.BlackHoleTankTile;

public class BlackHoleTankBlock extends CustomOrientedBlock<BlackHoleTankTile>
{
    private static final String FLUID_NBT = "FluidName";
    
    public BlackHoleTankBlock() {
        super("black_hole_tank", BlackHoleTankTile.class);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "ppp", "eae", "cmc", 'p', ItemRegistry.plastic, 'e', Items.field_151061_bv, 'a', Items.field_151079_bi, 'c', Items.field_151133_ar, 'm', MachineCaseItem.INSTANCE);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public void func_180663_b(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state) {
        if (world.func_175625_s(pos) instanceof BlackHoleTankTile) {
            final BlackHoleTankTile tile = (BlackHoleTankTile)world.func_175625_s(pos);
            final ItemStack stack = new ItemStack(Item.func_150898_a((Block)this), 1);
            if (tile.getAmount() > 0) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                if (tile.getTank().getFluid() != null) {
                    stack.func_77982_d(tile.getTank().getFluid().writeToNBT(new NBTTagCompound()));
                }
            }
            final float f = 0.7f;
            final float d0 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
            final float d2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
            final float d3 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
            final EntityItem entityitem = new EntityItem(world, (double)(pos.func_177958_n() + d0), (double)(pos.func_177956_o() + d2), (double)(pos.func_177952_p() + d3), stack);
            entityitem.func_174869_p();
            if (stack.func_77942_o()) {
                entityitem.func_92059_d().func_77982_d(stack.func_77978_p().func_74737_b());
            }
            world.func_72838_d((Entity)entityitem);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
        if (stack.func_77942_o() && world.func_175625_s(pos) != null && world.func_175625_s(pos) instanceof BlackHoleTankTile && FluidRegistry.isFluidRegistered(stack.func_77978_p().func_74779_i("FluidName"))) {
            final BlackHoleTankTile tile = (BlackHoleTankTile)world.func_175625_s(pos);
            tile.getTank().fill(new FluidStack(FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("FluidName")), stack.func_77978_p().func_74762_e("Amount"), (stack.func_77978_p().func_74764_b("Tag") && !stack.func_77978_p().func_74781_a("Tag").func_82582_d()) ? stack.func_77978_p().func_74775_l("Tag") : null), true);
        }
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> tooltip = super.getTooltip(stack);
        if (stack.func_77942_o() && FluidRegistry.isFluidRegistered(stack.func_77978_p().func_74779_i("FluidName"))) {
            tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.fluid", new Object[0]).func_150260_c() + " " + new TextComponentTranslation(FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("FluidName")).getUnlocalizedName(), new Object[0]).func_150260_c());
            tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.amount", new Object[0]).func_150260_c() + " " + stack.func_77978_p().func_74762_e("Amount"));
        }
        return tooltip;
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
    
    public boolean func_180639_a(@Nullable final World worldIn, @Nullable final BlockPos pos, @Nullable final IBlockState state, @Nullable final EntityPlayer playerIn, @Nullable final EnumHand hand, @Nullable final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (playerIn != null && hand != null && worldIn != null && pos != null) {
            final ItemStack stack = playerIn.func_184586_b(hand);
            if (!stack.func_190926_b() && stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null) && worldIn.func_175625_s(pos) instanceof BlackHoleTankTile) {
                final BlackHoleTankTile tile = (BlackHoleTankTile)worldIn.func_175625_s(pos);
                final FluidActionResult result = FluidUtil.tryFillContainer(stack, (IFluidHandler)tile.getTank(), Integer.MAX_VALUE, playerIn, true);
                if (result.isSuccess()) {
                    stack.func_190918_g(1);
                    if (stack.func_190926_b()) {
                        playerIn.func_184611_a(hand, result.result);
                    }
                    else {
                        playerIn.func_191521_c(result.result);
                    }
                    return true;
                }
            }
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public void registerItem(@NotNull final IForgeRegistry<Item> registry) {
        registry.register(new BlockTankItem((Block)this).setRegistryName(this.getRegistryName()));
    }
    
    public class BlockTankItem extends ItemBlock
    {
        public BlockTankItem(final Block block) {
            super(block);
            this.func_77625_d(1);
        }
        
        @javax.annotation.Nullable
        public ICapabilityProvider initCapabilities(final ItemStack stack, @javax.annotation.Nullable final NBTTagCompound nbt) {
            return (ICapabilityProvider)new TankCapabilityProvider(stack);
        }
    }
    
    public class TankCapabilityProvider implements ICapabilityProvider
    {
        public final ItemStack itemStack;
        public final FluidHandlerItemStack fluidHandlerItemStack;
        
        public TankCapabilityProvider(final ItemStack itemStack) {
            this.itemStack = itemStack;
            this.fluidHandlerItemStack = new FluidHandlerItemStack(this.itemStack, Integer.MAX_VALUE) {
                @javax.annotation.Nullable
                public FluidStack getFluid() {
                    final NBTTagCompound tagCompound = this.container.func_77978_p();
                    if (tagCompound == null || !tagCompound.func_74764_b("FluidName") || !FluidRegistry.isFluidRegistered(tagCompound.func_74779_i("FluidName"))) {
                        return null;
                    }
                    return new FluidStack(FluidRegistry.getFluid(tagCompound.func_74779_i("FluidName")), itemStack.func_77978_p().func_74762_e("Amount"), (itemStack.func_77978_p().func_74764_b("Tag") && !itemStack.func_77978_p().func_74781_a("Tag").func_82582_d()) ? itemStack.func_77978_p().func_74775_l("Tag") : null);
                }
                
                protected void setFluid(final FluidStack fluid) {
                    if (!this.container.func_77942_o()) {
                        this.container.func_77982_d(new NBTTagCompound());
                    }
                    final NBTTagCompound fluidTag = new NBTTagCompound();
                    fluid.writeToNBT(fluidTag);
                    this.container.func_77982_d(fluidTag);
                }
                
                protected void setContainerToEmpty() {
                    final FluidStack fluid = this.getFluid();
                    if (fluid == null) {
                        this.container.func_77982_d((NBTTagCompound)null);
                    }
                    else {
                        this.setFluid(new FluidStack(fluid.getFluid(), 0));
                    }
                }
            };
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @javax.annotation.Nullable final EnumFacing facing) {
            return capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY;
        }
        
        @javax.annotation.Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @javax.annotation.Nullable final EnumFacing facing) {
            if (capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY) {
                return (T)this.fluidHandlerItemStack;
            }
            return null;
        }
    }
}
