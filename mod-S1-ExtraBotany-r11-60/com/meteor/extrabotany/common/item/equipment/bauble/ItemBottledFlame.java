// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.BlockFluidClassic;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import java.util.regex.Pattern;

public class ItemBottledFlame extends ItemBauble
{
    private static final Pattern TORCH_PATTERN;
    
    public ItemBottledFlame() {
        super("bottledflame");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final World world = entity.field_70170_p;
            final BlockPos pos = entity.func_180425_c();
            if (world.func_175724_o(pos) < 0.25f) {
                if (world.func_180495_p(pos.func_177982_a(0, -1, 0)).func_177230_c() == Blocks.field_150350_a) {
                    return;
                }
                if (world.func_180495_p(pos.func_177982_a(0, -1, 0)).func_177230_c() instanceof BlockFluidClassic || world.func_180495_p(pos).func_177230_c() instanceof BlockFluidClassic) {
                    return;
                }
                if (world.func_180495_p(pos.func_177982_a(0, -1, 0)).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos).func_185904_a() == Material.field_151586_h) {
                    return;
                }
                if (world.func_180495_p(pos.func_177982_a(0, -1, 0)).func_185904_a() == Material.field_151587_i || world.func_180495_p(pos).func_185904_a() == Material.field_151587_i) {
                    return;
                }
                for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                    final ItemStack stackAt = player.field_71071_by.func_70301_a(i);
                    if (!stackAt.func_190926_b() && ItemBottledFlame.TORCH_PATTERN.matcher(stackAt.func_77973_b().func_77658_a()).find()) {
                        final ItemStack saveHeldStack = player.func_184586_b(EnumHand.OFF_HAND);
                        player.func_184611_a(EnumHand.OFF_HAND, stackAt);
                        stackAt.func_77973_b().func_180614_a(player, world, pos, EnumHand.OFF_HAND, EnumFacing.DOWN, 0.0f, 0.0f, 0.0f);
                        player.func_184611_a(EnumHand.OFF_HAND, saveHeldStack);
                    }
                }
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.CHARM;
    }
    
    static {
        TORCH_PATTERN = Pattern.compile("(?:(?:(?:[A-Z-_.:]|^)torch)|(?:(?:[a-z-_.:]|^)Torch))(?:[A-Z-_.:]|$)");
    }
}
