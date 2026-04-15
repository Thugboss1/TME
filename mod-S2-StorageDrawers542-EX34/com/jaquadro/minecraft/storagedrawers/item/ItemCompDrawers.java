// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import com.jaquadro.minecraft.storagedrawers.block.EnumCompDrawer;
import java.util.ArrayList;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.client.resources.I18n;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.chameleon.resources.IItemVariantProvider;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;
import net.minecraft.item.ItemBlock;

public class ItemCompDrawers extends ItemBlock implements IItemMeshMapper, IItemVariantProvider
{
    public ItemCompDrawers(final Block block) {
        super(block);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            return false;
        }
        final TileEntityDrawers tile = (TileEntityDrawers)world.func_175625_s(pos);
        if (tile != null) {
            if (side != EnumFacing.UP && side != EnumFacing.DOWN) {
                tile.setDirection(side.ordinal());
            }
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("tile")) {
                tile.readFromPortableNBT(stack.func_77978_p().func_74775_l("tile"));
            }
            tile.setIsSealed(false);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemStack, @Nullable final World world, final List<String> list, final ITooltipFlag advanced) {
        final ConfigManager config = StorageDrawers.config;
        final int count = config.getBlockBaseStorage("compdrawers");
        list.add(I18n.func_135052_a("storagedrawers.drawers.description", new Object[] { count }));
        if (itemStack.func_77942_o() && itemStack.func_77978_p().func_74764_b("tile")) {
            list.add(ChatFormatting.YELLOW + I18n.func_135052_a("storagedrawers.drawers.sealed", new Object[0]));
        }
    }
    
    public List<ResourceLocation> getItemVariants() {
        final ResourceLocation location = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)this);
        final List<ResourceLocation> variants = new ArrayList<ResourceLocation>();
        for (final EnumCompDrawer type : EnumCompDrawer.values()) {
            variants.add(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + '_' + type.func_176610_l()));
        }
        return variants;
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final EnumCompDrawer type : EnumCompDrawer.values()) {
            final ModelResourceLocation location = new ModelResourceLocation("storagedrawers:compDrawers_" + type.func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, type.getMetadata()), (Object)location));
        }
        return mappings;
    }
}
