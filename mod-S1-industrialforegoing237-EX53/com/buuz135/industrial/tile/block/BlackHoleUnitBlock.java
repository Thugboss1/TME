// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.ItemHandlerHelper;
import javax.annotation.Nonnull;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.item.ItemBlock;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.registries.IForgeRegistry;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.BlackHoleUnitTile;

public class BlackHoleUnitBlock extends CustomOrientedBlock<BlackHoleUnitTile>
{
    public BlackHoleUnitBlock() {
        super("black_hole_unit", BlackHoleUnitTile.class, Material.field_151576_e, 0, 0);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (world.func_175625_s(pos) instanceof BlackHoleUnitTile) {
            final BlackHoleUnitTile tile = (BlackHoleUnitTile)world.func_175625_s(pos);
            final ItemStack stack = new ItemStack(Item.func_150898_a((Block)this), 1);
            if (tile.getAmount() > 0) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74768_a("amount", tile.getAmount());
                stack.func_77978_p().func_74778_a("itemstack", tile.getItemStack().func_77973_b().getRegistryName().toString());
                stack.func_77978_p().func_74768_a("meta", tile.getItemStack().func_77960_j());
                if (tile.getItemStack().func_77942_o()) {
                    stack.func_77978_p().func_74782_a("stack_nbt", (NBTBase)tile.getItemStack().func_77978_p());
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
        world.func_175713_t(pos);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
        if (stack.func_77942_o() && world.func_175625_s(pos) != null && world.func_175625_s(pos) instanceof BlackHoleUnitTile && Item.func_111206_d(stack.func_77978_p().func_74779_i("itemstack")) != null) {
            final BlackHoleUnitTile tile = (BlackHoleUnitTile)world.func_175625_s(pos);
            if (stack.func_77978_p().func_74764_b("itemstack") && stack.func_77978_p().func_74764_b("meta")) {
                final ItemStack item = new ItemStack(Item.func_111206_d(stack.func_77978_p().func_74779_i("itemstack")), 1, stack.func_77978_p().func_74762_e("meta"));
                if (stack.func_77978_p().func_74764_b("stack_nbt")) {
                    item.func_77982_d(stack.func_77978_p().func_74775_l("stack_nbt"));
                }
                tile.setStack(item);
            }
            if (stack.func_77978_p().func_74764_b("amount")) {
                tile.setAmount(stack.func_77978_p().func_74762_e("amount"));
            }
        }
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> tooltip = super.getTooltip(stack);
        if (stack.func_77942_o() && Item.func_111206_d(stack.func_77978_p().func_74779_i("itemstack")) != null) {
            if (stack.func_77978_p().func_74764_b("itemstack") && stack.func_77978_p().func_74764_b("meta")) {
                tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.item", new Object[0]).func_150260_c() + " " + new TextComponentTranslation(new ItemStack(Item.func_111206_d(stack.func_77978_p().func_74779_i("itemstack")), 1, stack.func_77978_p().func_74762_e("meta")).func_77977_a() + ".name", new Object[0]).func_150260_c());
            }
            if (stack.func_77978_p().func_74764_b("amount")) {
                tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.amount", new Object[0]).func_150260_c() + " " + stack.func_77978_p().func_74762_e("amount"));
            }
        }
        return tooltip;
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "ppp", "eae", "cmc", 'p', ItemRegistry.plastic, 'e', Items.field_151061_bv, 'a', Items.field_151079_bi, 'c', "chestWood", 'm', MachineCaseItem.INSTANCE);
    }
    
    public ItemStack getItemStack(final ItemStack blackHole) {
        final NBTTagCompound compound = blackHole.func_77978_p();
        ItemStack stack = ItemStack.field_190927_a;
        if (compound == null || !compound.func_74764_b("itemstack")) {
            return stack;
        }
        final Item item = Item.func_111206_d(compound.func_74779_i("itemstack"));
        if (item != null) {
            stack = new ItemStack(item, 1, compound.func_74764_b("meta") ? compound.func_74762_e("meta") : 0);
            if (compound.func_74764_b("stack_nbt")) {
                stack.func_77982_d(compound.func_74775_l("stack_nbt"));
            }
        }
        return stack;
    }
    
    public int getAmount(final ItemStack blackHole) {
        final NBTTagCompound compound = blackHole.func_77978_p();
        int amount = 0;
        if (compound != null && compound.func_74764_b("amount")) {
            amount = compound.func_74762_e("amount");
        }
        return amount;
    }
    
    public void setAmount(final ItemStack blackHole, final int amount) {
        final NBTTagCompound compound = blackHole.func_77978_p();
        if (compound != null) {
            compound.func_74768_a("amount", amount);
        }
    }
    
    public void setItemStack(final ItemStack hole, final ItemStack item) {
        if (!hole.func_77942_o()) {
            hole.func_77982_d(new NBTTagCompound());
        }
        hole.func_77978_p().func_74778_a("itemstack", item.func_77973_b().getRegistryName().toString());
        hole.func_77978_p().func_74768_a("meta", item.func_77960_j());
        if (item.func_77942_o()) {
            hole.func_77978_p().func_74782_a("stack_nbt", (NBTBase)item.func_77978_p());
        }
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
    
    public void registerItem(@NotNull final IForgeRegistry<Item> registry) {
        registry.register(new BlockStorageItem((Block)this).setRegistryName(this.getRegistryName()));
    }
    
    public class BlockStorageItem extends ItemBlock
    {
        public BlockStorageItem(final Block block) {
            super(block);
            this.func_77625_d(1);
        }
        
        @Nullable
        public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
            return (ICapabilityProvider)new StorageItemHandler(stack);
        }
    }
    
    public class StorageItemHandler implements ICapabilityProvider
    {
        private final ItemStack itemStack;
        private final IItemHandler itemHandler;
        
        public StorageItemHandler(final ItemStack itemStack) {
            this.itemStack = itemStack;
            this.itemHandler = (IItemHandler)new IItemHandler() {
                public int getSlots() {
                    return 1;
                }
                
                @Nonnull
                public ItemStack getStackInSlot(final int slot) {
                    final ItemStack inside = BlackHoleUnitBlock.this.getItemStack(itemStack);
                    inside.func_190920_e(BlackHoleUnitBlock.this.getAmount(itemStack));
                    return inside;
                }
                
                @Nonnull
                public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                    if (stack.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    if (2147483647L < stack.func_190916_E() + (long)BlackHoleUnitBlock.this.getAmount(itemStack)) {
                        return stack;
                    }
                    if (!BlackHoleUnitBlock.this.getItemStack(itemStack).func_190926_b() && !ItemHandlerHelper.canItemStacksStack(stack, BlackHoleUnitBlock.this.getItemStack(itemStack))) {
                        return stack;
                    }
                    if (!simulate) {
                        if (BlackHoleUnitBlock.this.getItemStack(itemStack).func_190926_b()) {
                            BlackHoleUnitBlock.this.setItemStack(itemStack, stack);
                        }
                        BlackHoleUnitBlock.this.setAmount(itemStack, stack.func_190916_E() + BlackHoleUnitBlock.this.getAmount(itemStack));
                    }
                    return ItemStack.field_190927_a;
                }
                
                @Nonnull
                public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                    final int extracted = Math.min(BlackHoleUnitBlock.this.getAmount(itemStack), amount);
                    final ItemStack extractedStack = BlackHoleUnitBlock.this.getItemStack(itemStack).func_77946_l();
                    extractedStack.func_190920_e(extracted);
                    if (!simulate) {
                        BlackHoleUnitBlock.this.setAmount(itemStack, Math.max(0, BlackHoleUnitBlock.this.getAmount(itemStack) - extracted));
                    }
                    return extractedStack;
                }
                
                public int getSlotLimit(final int slot) {
                    return Integer.MAX_VALUE;
                }
            };
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
                return (T)this.itemHandler;
            }
            return null;
        }
    }
}
