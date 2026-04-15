// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.util.ResourceLocation;
import baubles.api.BaubleType;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.common.block.tile.TileSpecialFlower;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemManaDriverRing extends ItemBauble implements IManaUsingItem, IAdvancementRequired
{
    private static final int rangeXZ = 7;
    private static final int rangeY = 3;
    
    public ItemManaDriverRing() {
        super("manadriverring");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        if (entity.field_70173_aa % 60 != 0) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        for (int x = -7; x < 7; ++x) {
            for (int y = -3; y < 3; ++y) {
                for (int z = -7; z < 7; ++z) {
                    final TileEntity te = player.func_130014_f_().func_175625_s(new BlockPos((Vec3i)player.func_180425_c().func_177982_a(x, y, z)));
                    if (te instanceof TileSpecialFlower) {
                        final TileSpecialFlower f = (TileSpecialFlower)te;
                        if (f.getSubTile() instanceof SubTileFunctional) {
                            final SubTileFunctional subt = (SubTileFunctional)f.getSubTile();
                            final int manaToUse = subt.getMaxMana() - subt.mana;
                            if (ManaItemHandler.requestManaExact(stack, player, manaToUse, true)) {
                                subt.addMana(manaToUse);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
    
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.MANA_DRIVER_RING_ID;
    }
}
