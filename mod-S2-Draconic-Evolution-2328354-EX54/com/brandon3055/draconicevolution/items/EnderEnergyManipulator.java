// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.item.IItemRenderer;
import net.minecraft.item.Item;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemEnderEnergyManipulator;
import com.brandon3055.brandonscore.registry.Feature;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.EntitySelectors;
import com.brandon3055.draconicevolution.entity.EntityEnderEnergyManipulator;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.items.ItemBCore;

public class EnderEnergyManipulator extends ItemBCore implements IRenderOverride
{
    public EnderEnergyManipulator() {
        this.func_77625_d(8);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        final List<EntityEnderEnergyManipulator> list = world.func_175644_a((Class)EntityEnderEnergyManipulator.class, EntitySelectors.field_94557_a);
        if (world.field_73011_w.getDimension() == 1 && Utils.getDistanceAtoB(Vec3D.getCenter(pos), new Vec3D(0.0, (double)pos.func_177956_o(), 0.0)) <= 8.0 && state.func_177230_c() == Blocks.field_150357_h && list.isEmpty()) {
            if (!world.field_72995_K) {
                final EntityEnderEnergyManipulator entity = new EntityEnderEnergyManipulator(world);
                entity.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
                world.func_72838_d((Entity)entity);
            }
            InventoryUtils.consumeHeldItem(player, stack, hand);
            return EnumActionResult.SUCCESS;
        }
        if (!world.field_72995_K) {
            if (!list.isEmpty()) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("info.de.ender_energy_manipulator.running.msg", new Object[0]));
            }
            else {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("info.de.ender_energy_manipulator.location.msg", new Object[0]));
            }
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ModelRegistryHelper.registerItemRenderer((Item)this, (IItemRenderer)new RenderItemEnderEnergyManipulator());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(I18n.func_135052_a("info.de.ender_energy_manipulator.info.txt", new Object[0]));
        tooltip.add(I18n.func_135052_a("info.de.ender_energy_manipulator.info2.txt", new Object[0]));
    }
}
