// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.tileentity.TileEntity;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.Item;

public class ItemKey extends Item
{
    @CapabilityInject(IDrawerAttributes.class)
    public static Capability<IDrawerAttributes> DRAWER_ATTRIBUTES_CAPABILITY;
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemStack, @Nullable final World world, final List<String> list, final ITooltipFlag advanced) {
        final String name = this.func_77667_c(itemStack);
        list.add(I18n.func_135052_a(name + ".description", new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, @Nonnull final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemKey.field_111210_e, "Weapon modifier", 2.0, 0));
        }
        return multimap;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return EnumActionResult.PASS;
        }
        final IDrawerAttributes attrs = (IDrawerAttributes)tile.getCapability((Capability)ItemKey.DRAWER_ATTRIBUTES_CAPABILITY, (EnumFacing)null);
        if (!(attrs instanceof IDrawerAttributesModifiable)) {
            return EnumActionResult.PASS;
        }
        this.handleDrawerAttributes((IDrawerAttributesModifiable)attrs);
        return EnumActionResult.SUCCESS;
    }
    
    protected void handleDrawerAttributes(final IDrawerAttributesModifiable attrs) {
    }
    
    static {
        ItemKey.DRAWER_ATTRIBUTES_CAPABILITY = null;
    }
}
