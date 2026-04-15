// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraftforge.fluids.FluidRegistry;
import com.rwtema.extrautils2.fluids.FluidColors;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;
import com.rwtema.extrautils2.backend.model.Textures;
import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.world.biome.Biome;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.XUItemFlat;

public class ItemBiomeMarker extends XUItemFlat
{
    public ItemBiomeMarker() {
        this.func_77625_d(1);
    }
    
    @Nullable
    public static Biome getBiome(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return null;
        }
        final NBTTagCompound tagCompound = stack.func_77978_p();
        if (tagCompound == null || !tagCompound.func_150297_b("Biome", 8)) {
            return null;
        }
        return (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation(tagCompound.func_74779_i("Biome")));
    }
    
    @Nonnull
    public static ItemStack setBiome(@Nonnull ItemStack itemStackIn, final Biome biome) {
        itemStackIn = itemStackIn.func_77946_l();
        final ResourceLocation nameForObject = (ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome);
        if (nameForObject == null) {
            throw new IllegalStateException(biome + " is not registered");
        }
        NBTHelper.getOrInitTagCompound(itemStackIn).func_74778_a("Biome", nameForObject.toString());
        return itemStackIn;
    }
    
    @Nonnull
    @Override
    public String func_77653_i(@Nonnull final ItemStack stack) {
        return super.func_77653_i(stack);
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final Biome biome = getBiome(stack);
        if (biome != null) {
            tooltip.add(biome.func_185359_l());
        }
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        final ItemStack stack = new ItemStack(itemIn);
        subItems.add(stack);
        for (final Biome biome : Biome.field_185377_q) {
            subItems.add(setBiome(stack, biome));
        }
    }
    
    @Override
    public void registerTextures() {
        Textures.register("biome_marker", "biome_marker_active", "biome_marker_active_0", "biome_marker_active_1", "biome_marker_active_2", "biome_marker_active_3");
    }
    
    @SideOnly(Side.CLIENT)
    public void addItemColors(final ItemColors itemColors, final BlockColors blockColors) {
        itemColors.func_186730_a((IItemColor)new IItemColor() {
            public int func_186726_a(@Nonnull final ItemStack stack, final int tintIndex) {
                final Biome biome = ItemBiomeMarker.getBiome(stack);
                if (biome != null) {
                    final float d0 = MathHelper.func_76131_a(biome.func_185353_n(), 0.0f, 1.0f);
                    final float d2 = MathHelper.func_76131_a(biome.func_76727_i(), 0.0f, 1.0f);
                    final int color = ColorizerGrass.func_77480_a((double)d0, (double)d2);
                    switch (tintIndex) {
                        case 0: {
                            return biome.getModdedBiomeFoliageColor(color);
                        }
                        case 2: {
                            return biome.getModdedBiomeGrassColor(color);
                        }
                        case 1: {
                            return biome.func_76731_a(d0);
                        }
                        case 3: {
                            final int col = (int)FluidColors.FLUID_COLOR.getUnchecked((Object)FluidRegistry.WATER);
                            final int waterColor = biome.func_185361_o();
                            if (waterColor == -1) {
                                return col;
                            }
                            return ColorHelper.colorClamp(ColorHelper.getRF(col) * ColorHelper.getRF(waterColor), ColorHelper.getGF(col) * ColorHelper.getGF(waterColor), ColorHelper.getBF(col) * ColorHelper.getBF(waterColor), 1.0f);
                        }
                    }
                }
                return -1;
            }
        }, new Item[] { this });
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final Biome biome = getBiome(itemStackIn);
        if (biome == null) {
            final Biome biomeForCoordsBody = worldIn.getBiomeForCoordsBody(new BlockPos((Entity)playerIn));
            itemStackIn = setBiome(itemStackIn, biomeForCoordsBody);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
        }
        if (!playerIn.func_70093_af()) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
        }
        final NBTTagCompound nbt = itemStackIn.func_77978_p();
        if (nbt != null) {
            nbt.func_82580_o("Biome");
            if (nbt.func_82582_d()) {
                itemStackIn.func_77982_d((NBTTagCompound)null);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        if (StackHelper.isNull(itemStack) || getBiome(itemStack) == null) {
            return "biome_marker";
        }
        switch (renderPass) {
            default: {
                return "biome_marker_active";
            }
            case 1: {
                return "biome_marker_active_0";
            }
            case 2: {
                return "biome_marker_active_1";
            }
            case 3: {
                return "biome_marker_active_2";
            }
            case 4: {
                return "biome_marker_active_3";
            }
        }
    }
    
    @Override
    public int getRenderLayers(@Nullable final ItemStack itemStack) {
        if (StackHelper.isNull(itemStack) || getBiome(itemStack) == null) {
            return 1;
        }
        return 5;
    }
    
    @Override
    public int getTint(final ItemStack stack, final int i) {
        if (i == 0 || StackHelper.isNull(stack) || getBiome(stack) == null) {
            return -1;
        }
        return i - 1;
    }
    
    @Override
    public TextureAtlasSprite getBaseTexture() {
        return Textures.getSprite("biome_marker");
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    public static class ItemBiomeHandler extends SingleStackHandler
    {
        @Override
        protected int getStackLimit(@Nonnull final ItemStack stack) {
            return (stack.func_77973_b() == XU2Entries.biomeMarker.value) ? super.getStackLimit(stack) : 0;
        }
        
        public WidgetSlotItemHandler getSlot(final int x, final int y) {
            return new WidgetSlotItemHandler(this, 0, x, y) {
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    super.renderBackground(manager, gui, guiLeft, guiTop);
                    if (!this.func_75216_d()) {
                        final ItemStack stack = ItemIngredients.Type.BIOME_MARKER_BLANK.newStack();
                        gui.renderStack(stack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
                    }
                }
                
                @Override
                public List<String> getToolTip() {
                    if (ItemBiomeHandler.this.isEmpty()) {
                        return (List<String>)ImmutableList.of((Object)new ItemStack((Item)XU2Entries.biomeMarker.value).func_82833_r());
                    }
                    return null;
                }
            };
        }
        
        @Nullable
        public Biome getBiome() {
            return ItemBiomeMarker.getBiome(this.getStack());
        }
    }
}
