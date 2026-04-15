// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import vazkii.botania.api.item.ISortableTool;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ItemSwapRing extends ItemBauble
{
    public ItemSwapRing() {
        super("swapRing");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        final ItemStack currentStack = player.func_184614_ca();
        if (currentStack.func_190926_b() || !(currentStack.func_77973_b() instanceof ISortableTool)) {
            return;
        }
        final ISortableTool tool = (ISortableTool)currentStack.func_77973_b();
        final RayTraceResult pos = ToolCommons.raytraceFromEntity(entity.field_70170_p, (Entity)entity, true, 4.5);
        ISortableTool.ToolType typeToFind = null;
        if (player.field_82175_bq && pos != null && pos.func_178782_a() != null) {
            final IBlockState state = entity.field_70170_p.func_180495_p(pos.func_178782_a());
            final Material mat = state.func_185904_a();
            if (ToolCommons.materialsPick.contains(mat)) {
                typeToFind = ISortableTool.ToolType.PICK;
            }
            else if (ToolCommons.materialsShovel.contains(mat)) {
                typeToFind = ISortableTool.ToolType.SHOVEL;
            }
            else if (ToolCommons.materialsAxe.contains(mat)) {
                typeToFind = ISortableTool.ToolType.AXE;
            }
        }
        if (typeToFind == null) {
            return;
        }
        ItemStack bestTool = currentStack;
        int bestToolPriority = (tool.getSortingType(currentStack) == typeToFind) ? tool.getSortingPriority(currentStack) : -1;
        int bestSlot = -1;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = player.field_71071_by.func_70301_a(i);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof ISortableTool && stackInSlot != currentStack) {
                final ISortableTool toolInSlot = (ISortableTool)stackInSlot.func_77973_b();
                if (toolInSlot.getSortingType(stackInSlot).equals(typeToFind)) {
                    final int priority = toolInSlot.getSortingPriority(stackInSlot);
                    if (priority > bestToolPriority) {
                        bestTool = stackInSlot;
                        bestToolPriority = priority;
                        bestSlot = i;
                    }
                }
            }
        }
        if (bestSlot != -1) {
            player.func_184611_a(EnumHand.MAIN_HAND, bestTool);
            player.field_71071_by.func_70299_a(bestSlot, currentStack);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
